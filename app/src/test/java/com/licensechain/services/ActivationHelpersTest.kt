package com.licensechain.services

import com.licensechain.exceptions.ValidationException
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertTrue
import org.junit.Assert.fail
import org.junit.Test

class ActivationHelpersTest {
    @Test
    fun rejectsEmptyActivationInputsBeforeCallingTheApi() = runBlocking {
        val service = LicenseService(
            apiKey = "test-api-key",
            baseUrl = "https://api.licensechain.app"
        )

        try {
            service.activate(" ")
            fail("expected empty license key to fail")
        } catch (error: ValidationException) {
            assertTrue(error.message!!.contains("license_key"))
        }

        try {
            service.deactivate("KEY-1", " ")
            fail("expected empty activation token to fail")
        } catch (error: ValidationException) {
            assertTrue(error.message!!.contains("activation_token"))
        }
    }
}
