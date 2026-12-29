package com.sepehrirl.phonexray.ai

import com.sepehrirl.phonexray.data.AdvancedDiagnosticsSnapshot
import com.sepehrirl.phonexray.data.AdvancedMetric
import com.sepehrirl.phonexray.data.SensorInfo
import com.sepehrirl.phonexray.domain.DiagnosticReport
import com.sepehrirl.phonexray.domain.ReadingStatus

internal const val MAX_AI_DEVICE_CONTEXT_CHARS = MAX_AI_REQUEST_CONTEXT_CHARS

private val privateReportFields = setOf(
    "Bootloader",
    "Build fingerprint",
    "Build tags",
    "Incremental build",
    "Device identifier",
    "Product identifier"
)

private val phoneOnlyTerms = listOf(
    "camera", "rear camera", "front camera", "mobile radio", "cellular", "imei",
    "sim card", "phone number", "telephony", "mobile network", "گوشی", "دوربین"
)

/**
 * Builds a compact, privacy-minimized snapshot from diagnostics exposed by the Android TV host.
 * It excludes phone-centric metrics and unique build identifiers; unavailable readings stay unavailable.
 */
internal fun buildAiDeviceContext(
    report: DiagnosticReport?,
    advanced: AdvancedDiagnosticsSnapshot?,
    sensors: List<SensorInfo>,
    storageBenchmark: AdvancedMetric? = null
): String? {
    if (report == null) return null

    val lines = mutableListOf(
        "TV XRAY CURRENT ANDROID TV SNAPSHOT",
        "Device: ${report.deviceLabel}",
        "Captured at epoch ms: ${report.generatedAtEpochMs}",
        "Platform: Android TV / Google TV host device",
        "Reading rule: AVAILABLE values are reported by Android; unavailable, restricted, unsupported and error values are not measurements.",
        "Scope note: Android display output data does not necessarily describe the physical TV panel or an HDMI-connected device.",
        "Use these facts when answering TV-specific questions. Do not ask for a value already present."
    )

    report.entries
        .filterNot { entry ->
            entry.title in privateReportFields ||
                phoneOnlyTerms.any { term -> entry.title.contains(term, ignoreCase = true) }
        }
        .forEach { entry ->
            val value = if (entry.status == ReadingStatus.AVAILABLE) {
                entry.value?.take(240) ?: "unavailable"
            } else {
                "unavailable (${entry.status.name.lowercase()})"
            }
            lines += "${entry.title}: $value"
        }

    advanced?.let { snapshot ->
        val groups = listOf(
            "Advanced CPU" to snapshot.cpu,
            "Advanced GPU" to snapshot.gpu,
            "Advanced thermal" to snapshot.battery,
            "Android display output" to snapshot.display,
            "Network diagnostics" to snapshot.network.filterNot { metric ->
                phoneOnlyTerms.any { term -> metric.title.contains(term, ignoreCase = true) }
            },
            "Storage diagnostics" to snapshot.storage
        )
        groups.forEach { (label, metrics) ->
            metrics.forEach { metric -> lines += "$label — ${metric.title}: ${metric.contextValue()}" }
        }
    }

    storageBenchmark?.let { metric ->
        lines += "User-requested TV storage benchmark — ${metric.title}: ${metric.contextValue()}"
    }

    if (sensors.isNotEmpty()) {
        val sensorNames = sensors.take(30).map { sensor ->
            "${sensor.typeLabel}: ${sensor.name.take(70)}"
        }
        val remaining = (sensors.size - sensorNames.size).coerceAtLeast(0)
        lines += "Android-reported sensors (${sensors.size}): ${sensorNames.joinToString("; ")}" +
            if (remaining > 0) " (+$remaining more)" else ""
    } else {
        lines += "Android-reported sensors: unavailable"
    }

    val complete = lines.joinToString("\n")
    if (complete.length <= MAX_AI_DEVICE_CONTEXT_CHARS) return complete

    val suffix = "\n[additional TV diagnostics omitted due to context size limit]"
    return complete.take(MAX_AI_DEVICE_CONTEXT_CHARS - suffix.length) + suffix
}

private fun AdvancedMetric.contextValue(): String =
    if (reading.status == ReadingStatus.AVAILABLE) {
        reading.value?.take(240) ?: "unavailable"
    } else {
        "unavailable (${reading.status.name.lowercase()})"
    }
