//// data/repository/CharacterRepository.kt
//package com.example.marvel.data.repository
//
//import androidx.paging.Pager
//import androidx.paging.PagingConfig
//import androidx.paging.PagingData
//import com.example.marvel.BuildConfig
//import com.example.marvel.data.model.*
//import com.example.marvel.data.paging.CharacterPagingSource
//import com.example.marvel.data.remote.MarvelApiService
//import com.example.marvel.HashUtils
//import com.example.marvel.ResourceUtils
//import kotlinx.coroutines.flow.Flow
//import javax.inject.Inject
//import javax.inject.Singleton
//
//@Singleton
//class CharacterRepository @Inject constructor(
//    private val apiService: MarvelApiService
//) {
//
//    fun getCharacters(): Flow<PagingData<Character>> {
//        return Pager(
//            config = PagingConfig(
//                pageSize = 20,
//                prefetchDistance = 5,
//                enablePlaceholders = false
//            ),
//            pagingSourceFactory = { CharacterPagingSource(apiService) }
//        ).flow
//    }
//
//    suspend fun getCharacterById(id: Int): Result<Character> {
//        return try {
//            val timestamp = HashUtils.generateTimestamp()
//            val hash = HashUtils.generateHash(
//                timestamp,
//                BuildConfig.MARVEL_PRIVATE_KEY,
//                BuildConfig.MARVEL_PUBLIC_KEY
//            )
//
//            val response = apiService.getCharacter(
//                characterId = id,
//                apiKey = BuildConfig.MARVEL_PUBLIC_KEY,
//                timestamp = timestamp,
//                hash = hash
//            )
//
//            if (response.isSuccessful && response.body()?.data?.results?.isNotEmpty() == true) {
//                Result.success(response.body()!!.data.results.first())
//            } else {
//                Result.failure(Exception("Character not found"))
//            }
//        } catch (e: Exception) {
//            Result.failure(e)
//        }
//    }
//
//    suspend fun getComicWithImage(resourceURI: String): Result<Comic> {
//        return try {
//            val comicId = ResourceUtils.extractIdFromResourceURI(resourceURI)
//                ?: return Result.failure(Exception("Invalid resource URI"))
//
//            val timestamp = HashUtils.generateTimestamp()
//            val hash = HashUtils.generateHash(
//                timestamp,
//                BuildConfig.MARVEL_PRIVATE_KEY,
//                BuildConfig.MARVEL_PUBLIC_KEY
//            )
//
//            val response = apiService.getComicById(
//                comicId = comicId,
//                apiKey = BuildConfig.MARVEL_PUBLIC_KEY,
//                timestamp = timestamp,
//                hash = hash
//            )
//
//            if (response.isSuccessful && response.body()?.data?.results?.isNotEmpty() == true) {
//                Result.success(response.body()!!.data.results.first())
//            } else {
//                Result.failure(Exception("Comic not found"))
//            }
//        } catch (e: Exception) {
//            Result.failure(e)
//        }
//    }
//
//    suspend fun getSeriesWithImage(resourceURI: String): Result<Series> {
//        return try {
//            val seriesId = ResourceUtils.extractIdFromResourceURI(resourceURI)
//                ?: return Result.failure(Exception("Invalid resource URI"))
//
//            val timestamp = HashUtils.generateTimestamp()
//            val hash = HashUtils.generateHash(
//                timestamp,
//                BuildConfig.MARVEL_PRIVATE_KEY,
//                BuildConfig.MARVEL_PUBLIC_KEY
//            )
//
//            val response = apiService.getSeriesById(
//                seriesId = seriesId,
//                apiKey = BuildConfig.MARVEL_PUBLIC_KEY,
//                timestamp = timestamp,
//                hash = hash
//            )
//
//            if (response.isSuccessful && response.body()?.data?.results?.isNotEmpty() == true) {
//                Result.success(response.body()!!.data.results.first())
//            } else {
//                Result.failure(Exception("Series not found"))
//            }
//        } catch (e: Exception) {
//            Result.failure(e)
//        }
//    }
//
//    suspend fun getStoryWithImage(resourceURI: String): Result<Story> {
//        return try {
//            val storyId = ResourceUtils.extractIdFromResourceURI(resourceURI)
//                ?: return Result.failure(Exception("Invalid resource URI"))
//
//            val timestamp = HashUtils.generateTimestamp()
//            val hash = HashUtils.generateHash(
//                timestamp,
//                BuildConfig.MARVEL_PRIVATE_KEY,
//                BuildConfig.MARVEL_PUBLIC_KEY
//            )
//
//            val response = apiService.getStoryById(
//                storyId = storyId,
//                apiKey = BuildConfig.MARVEL_PUBLIC_KEY,
//                timestamp = timestamp,
//                hash = hash
//            )
//
//            if (response.isSuccessful && response.body()?.data?.results?.isNotEmpty() == true) {
//                Result.success(response.body()!!.data.results.first())
//            } else {
//                Result.failure(Exception("Story not found"))
//            }
//        } catch (e: Exception) {
//            Result.failure(e)
//        }
//    }
//
//    suspend fun getEventWithImage(resourceURI: String): Result<Event> {
//        return try {
//            val eventId = ResourceUtils.extractIdFromResourceURI(resourceURI)
//                ?: return Result.failure(Exception("Invalid resource URI"))
//
//            val timestamp = HashUtils.generateTimestamp()
//            val hash = HashUtils.generateHash(
//                timestamp,
//                BuildConfig.MARVEL_PRIVATE_KEY,
//                BuildConfig.MARVEL_PUBLIC_KEY
//            )
//
//            val response = apiService.getEventById(
//                eventId = eventId,
//                apiKey = BuildConfig.MARVEL_PUBLIC_KEY,
//                timestamp = timestamp,
//                hash = hash
//            )
//
//            if (response.isSuccessful && response.body()?.data?.results?.isNotEmpty() == true) {
//                Result.success(response.body()!!.data.results.first())
//            } else {
//                Result.failure(Exception("Event not found"))
//            }
//        } catch (e: Exception) {
//            Result.failure(e)
//        }
//    }
//}

package com.example.marvel.data.repository

import androidx.paging.Pager
import androidx.paging.PagingConfig
import com.example.marvel.data.api.MarvelAPIService
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CharacterRepository @Inject constructor(
    private val api: MarvelAPIService
) {
    fun pager(query: String?): Pager<Int, com.example.marvel.data.model.Character> =
        Pager(
            config = PagingConfig(pageSize = 20, prefetchDistance = 5, enablePlaceholders = false),
            pagingSourceFactory = { CharacterPagingSource(api, query) }
        )

    suspend fun characterById(id: Int) = api.getCharacterById(id)

    suspend fun fetchByResourceUrl(resourceUrl: String) = api.getByUrl(resourceUrl)
}
