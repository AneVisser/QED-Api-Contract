package qed.contract.http

import kotlinx.serialization.Serializable

// Contact form of every LUKRA website (2026-12-03): POST api/contact/send, public.
// Moved from QED-Shared-DairyMax (qed.testbaseclass.sut.dairymax_REST.dto, which keeps typealiases)
// so Lukra and LUKRA Livestock share one handler in LUKRA-Server-Core (ContactHandlers).

/** The visitor's message; captchaToken is the Google reCAPTCHA response from the page */
@Serializable
data class ContactRequest(
    val name: String,
    val email: String,
    val subject: String,
    val message: String,
    val captchaToken: String
)

/** success false with a message for the visitor (400 invalid, 429 rate limit, 503 not configured) */
@Serializable
data class ContactResponse(
    val success: Boolean,
    val message: String
)
