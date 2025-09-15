//package com.example.marvel.data.remote
//
//import com.example.marvel.BuildConfig
//import com.example.marvel.HashUtils
//import okhttp3.Interceptor
//import okhttp3.Response
//
//class AuthInterceptor : Interceptor {
//    override fun intercept(chain: Interceptor.Chain): Response {
//        val original = chain.request()
//        val originalUrl = original.url
//
//        // Skip if already has auth parameters
//        if (originalUrl.queryParameter("apikey") != null) {
//            return chain.proceed(original)
//        }
//
//        val timestamp = HashUtils.generateTimestamp()
//        val hash = HashUtils.generateHash(
//            timestamp,
//            BuildConfig.MARVEL_PRIVATE_KEY,
//            BuildConfig.MARVEL_PUBLIC_KEY
//        )
//
//        val newUrl = originalUrl.newBuilder()
//            .addQueryParameter("apikey", BuildConfig.MARVEL_PUBLIC_KEY)
//            .addQueryParameter("ts", timestamp)
//            .addQueryParameter("hash", hash)
//            .build()
//
//        val newRequest = original.newBuilder()
//            .url(newUrl)
//            .build()
//
//        return chain.proceed(newRequest)
//    }
//}

package com.example.marvel.data.api

import com.example.marvel.BuildConfig
//import com.example.marvel.HashUtils
import okhttp3.Interceptor
import okhttp3.Response
import java.security.MessageDigest
import android.util.Log

class AuthInterceptor : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        Log.d("AuthInterceptor", "Interceptor is running!")

        val ts = System.currentTimeMillis().toString()
        val publicKey = BuildConfig.MARVEL_PUBLIC_KEY
        val privateKey = BuildConfig.MARVEL_PRIVATE_KEY
        val hash = md5(ts + privateKey + publicKey)

        Log.d("AuthInterceptor", "publicKey=$publicKey, hash=$hash")

        val original = chain.request()
        val newUrl = original.url.newBuilder()
            .addQueryParameter("ts", ts)
            .addQueryParameter("apikey", publicKey)
            .addQueryParameter("hash", hash)
            .build()

        val newReq = original.newBuilder().url(newUrl).build()
        return chain.proceed(newReq)
    }

    fun md5(input: String): String {
        val md = MessageDigest.getInstance("MD5")
        val bytes = md.digest(input.toByteArray())
        return bytes.joinToString("") { "%02x".format(it) }
    }
}
