//package com.example.marvel.data.remote
//
//import com.example.marvel.data.model.*
//import retrofit2.Response
//import retrofit2.http.GET
//import retrofit2.http.Path
//import retrofit2.http.Query
//
//interface MarvelApiService {
//    @GET("characters")
//    suspend fun getCharacters(
//        @Query("apikey") apiKey: String,
//        @Query("ts") timestamp: String,
//        @Query("hash") hash: String,
//        @Query("offset") offset: Int = 0,
//        @Query("limit") limit: Int = 20
//    ): Response<MarvelResponse<Character>>
//
//    @GET("characters/{characterId}")
//    suspend fun getCharacter(
//        @Path("characterId") characterId: Int,
//        @Query("apikey") apiKey: String,
//        @Query("ts") timestamp: String,
//        @Query("hash") hash: String
//    ): Response<MarvelResponse<Character>>
//
//    @GET("comics")
//    suspend fun getComics(
//        @Query("characters") characterId: Int,
//        @Query("apikey") apiKey: String,
//        @Query("ts") timestamp: String,
//        @Query("hash") hash: String,
//        @Query("limit") limit: Int = 10
//    ): Response<MarvelResponse<Comic>>
//
//    @GET("series")
//    suspend fun getSeries(
//        @Query("characters") characterId: Int,
//        @Query("apikey") apiKey: String,
//        @Query("ts") timestamp: String,
//        @Query("hash") hash: String,
//        @Query("limit") limit: Int = 10
//    ): Response<MarvelResponse<Series>>
//
//    @GET("stories")
//    suspend fun getStories(
//        @Query("characters") characterId: Int,
//        @Query("apikey") apiKey: String,
//        @Query("ts") timestamp: String,
//        @Query("hash") hash: String,
//        @Query("limit") limit: Int = 10
//    ): Response<MarvelResponse<Story>>
//
//    @GET("events")
//    suspend fun getEvents(
//        @Query("characters") characterId: Int,
//        @Query("apikey") apiKey: String,
//        @Query("ts") timestamp: String,
//        @Query("hash") hash: String,
//        @Query("limit") limit: Int = 10
//    ): Response<MarvelResponse<Event>>
//
//    // Add these methods to your existing MarvelApiService interface:
//
//    @GET("comics/{comicId}")
//    suspend fun getComicById(
//        @Path("comicId") comicId: Int,
//        @Query("apikey") apiKey: String,
//        @Query("ts") timestamp: String,
//        @Query("hash") hash: String
//    ): Response<MarvelResponse<Comic>>
//
//    @GET("series/{seriesId}")
//    suspend fun getSeriesById(
//        @Path("seriesId") seriesId: Int,
//        @Query("apikey") apiKey: String,
//        @Query("ts") timestamp: String,
//        @Query("hash") hash: String
//    ): Response<MarvelResponse<Series>>
//
//    @GET("stories/{storyId}")
//    suspend fun getStoryById(
//        @Path("storyId") storyId: Int,
//        @Query("apikey") apiKey: String,
//        @Query("ts") timestamp: String,
//        @Query("hash") hash: String
//    ): Response<MarvelResponse<Story>>
//
//    @GET("events/{eventId}")
//    suspend fun getEventById(
//        @Path("eventId") eventId: Int,
//        @Query("apikey") apiKey: String,
//        @Query("ts") timestamp: String,
//        @Query("hash") hash: String
//    ): Response<MarvelResponse<Event>>
//}

package com.example.marvel.data.api

import com.example.marvel.data.model.CharacterResponse
import com.example.marvel.data.model.SingleCharacterResponse
import com.example.marvel.data.model.WrappedAnyResponse
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query
import retrofit2.http.Url

interface MarvelAPIService {

    @GET("characters")
    suspend fun getCharacters(
        @Query("limit") limit: Int,
        @Query("offset") offset: Int,
        @Query("nameStartsWith") nameStartsWith: String? = null
    ): CharacterResponse

    @GET("characters/{id}")
    suspend fun getCharacterById(@Path("id") id: Int): SingleCharacterResponse

    // Generic fetch for a full resource using resourceURI (absolute URL)
    @GET
    suspend fun getByUrl(@Url url: String): WrappedAnyResponse
}
