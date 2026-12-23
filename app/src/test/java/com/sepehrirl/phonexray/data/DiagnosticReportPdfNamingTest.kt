package com.sepehrirl.phonexray.data

import org.junit.Assert.assertEquals
import org.junit.Test

class DiagnosticReportPdfNamingTest {
    @Test
    fun exportedReportUsesTvXrayBrandInFileName() {
        assertEquals("tvxray-report-123456789.pdf", diagnosticReportPdfFileName(123456789L))
    }
}
