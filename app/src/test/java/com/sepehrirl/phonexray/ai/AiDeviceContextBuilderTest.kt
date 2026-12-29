package com.sepehrirl.phonexray.ai

import com.sepehrirl.phonexray.data.AdvancedDiagnosticsSnapshot
import com.sepehrirl.phonexray.data.AdvancedMetric
import com.sepehrirl.phonexray.data.SensorInfo
import com.sepehrirl.phonexray.domain.DiagnosticReading
import com.sepehrirl.phonexray.domain.DiagnosticReportEntry
import com.sepehrirl.phonexray.domain.DiagnosticReportFactory
import com.sepehrirl.phonexray.domain.ReadingStatus
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class AiDeviceContextBuilderTest {
    @Test
    fun includesTvRelevantFactsAndExcludesPhoneOnlyAndPrivateIdentifiers() {
        val report = DiagnosticReportFactory.create(
            "Android TV Test Device",
            1_800_000_000_000L,
            listOf(
                entry("Manufacturer", "Example"),
                entry("Model", "TV-BOX-01"),
                entry("Android version", "9"),
                entry("Total memory (bytes)", "2 GB"),
                entry("Free storage", "42 GB"),
                entry("Display resolution", "1920 × 1080"),
                entry("Battery level", "78%"),
                entry("Rear camera", "50 MP"),
                entry("Mobile radio", "LTE"),
                entry("Build fingerprint", "private-fingerprint"),
                entry("Incremental build", "private-incremental-id")
            )
        )
        val advanced = AdvancedDiagnosticsSnapshot(
            cpu = listOf(metric("CPU frequency", "1800 MHz")),
            gpu = listOf(metric("GPU model", "Mali-G31")),
            battery = listOf(metric("Thermal status", "Normal")),
            display = listOf(metric("Output resolution", "1920 × 1080")),
            cameras = listOf(metric("Rear camera", "50 MP")),
            network = listOf(metric("Wi-Fi signal", "-55 dBm"), metric("Mobile radio", "LTE")),
            storage = emptyList()
        )
        val context = buildAiDeviceContext(report, advanced, listOf(sensor()))

        assertNotNull(context)
        val facts = context.orEmpty()
        listOf("TV XRAY CURRENT ANDROID TV SNAPSHOT", "Android TV / Google TV", "Android version: 9",
            "CPU frequency: 1800 MHz", "GPU model: Mali-G31", "Thermal status: Normal",
            "Output resolution: 1920 × 1080", "Wi-Fi signal: -55 dBm", "Accelerometer").forEach { expected ->
            assertTrue("Expected context to contain: $expected", facts.contains(expected))
        }
        assertFalse(facts.contains("Rear camera"))
        assertFalse(facts.contains("Mobile radio"))
        assertFalse(facts.contains("private-fingerprint"))
        assertFalse(facts.contains("private-incremental-id"))
    }

    @Test
    fun explicitlyLabelsUnavailableValuesInsteadOfInventingReadings() {
        val report = DiagnosticReportFactory.create(
            "Test TV",
            1L,
            listOf(DiagnosticReportEntry("GPU model", null, ReadingStatus.UNAVAILABLE, "test", 0f, 1L, "Not exposed"))
        )
        val context = buildAiDeviceContext(report, null, emptyList()).orEmpty()
        assertTrue(context.contains("GPU model: unavailable"))
    }

    @Test
    fun keepsContextWithinTheDocumentedPayloadLimit() {
        val manyMetrics = (1..500).map { metric("Diagnostic metric $it", "value-" + "x".repeat(80)) }
        val advanced = AdvancedDiagnosticsSnapshot(
            cpu = manyMetrics, gpu = emptyList(), battery = emptyList(), display = emptyList(),
            cameras = emptyList(), network = emptyList(), storage = emptyList()
        )
        val report = DiagnosticReportFactory.create("Test TV", 1L, listOf(entry("Model", "Test")))
        val context = buildAiDeviceContext(report, advanced, emptyList()).orEmpty()
        assertTrue(context.length <= MAX_AI_DEVICE_CONTEXT_CHARS)
        assertTrue(context.contains("additional TV diagnostics omitted"))
    }

    private fun entry(title: String, value: String) =
        DiagnosticReportEntry(title, value, ReadingStatus.AVAILABLE, "test", 1f, 1L, null)

    private fun metric(title: String, value: String) =
        AdvancedMetric(title, DiagnosticReading(value, ReadingStatus.AVAILABLE, "test", 1f, 1L))

    private fun sensor() = SensorInfo(
        id = 1, type = 1, typeLabel = "Motion", name = "Accelerometer", vendor = "Example",
        version = 1, maximumRange = 20f, resolution = 0.01f, powerMilliAmps = 0.2f,
        minimumDelayMicroseconds = 10_000, reportingMode = "Continuous", isWakeUpSensor = false
    )
}
