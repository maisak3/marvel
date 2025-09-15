package com.example.marvel

object ResourceUtils {
    fun extractIdFromResourceURI(resourceURI: String): Int? {
        return try {
            resourceURI.split("/").lastOrNull()?.toIntOrNull()
        } catch (e: Exception) {
            null
        }
    }
}