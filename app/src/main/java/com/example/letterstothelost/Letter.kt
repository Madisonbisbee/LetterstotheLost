
package com.example.letterstothelost

data class Letter(
    val date: String,
    val salutation: String,
    val message: String,
    val signature: String,
    val recipients: List<String>,
    val correctRecipient: String,
    val explanation: String
)
