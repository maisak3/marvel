//package com.example.marvel
//
//import java.math.BigInteger
//import java.security.MessageDigest
//
//object HashUtils {
//    fun generateHash(timestamp: String, privateKey: String, publicKey: String): String {
//        val input = timestamp + privateKey + publicKey
//        val md = MessageDigest.getInstance("MD5")
//        return BigInteger(1, md.digest(input.toByteArray())).toString(16).padStart(32, '0')
//    }
//
//    fun generateTimestamp(): String {
//        return System.currentTimeMillis().toString()
//    }
//}

package com.example.marvel

import java.security.MessageDigest

object HashUtils {
    fun md5(input: String): String {
        val md = MessageDigest.getInstance("MD5")
        val bytes = md.digest(input.toByteArray())
        return bytes.joinToString("") { "%02x".format(it) }
    }
}
