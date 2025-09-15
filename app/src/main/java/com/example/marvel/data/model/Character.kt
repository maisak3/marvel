//package com.example.marvel.data.model
//
//import com.squareup.moshi.Json
//import com.squareup.moshi.JsonClass
//@JsonClass(generateAdapter = true)
//data class Character(
//    @Json(name = "id") val id: Int,
//    @Json(name = "name") val name: String,
//    @Json(name = "description") val description: String,
//    @Json(name = "modified") val modified: String,
//    @Json(name = "thumbnail") val thumbnail: MarvelImage,
//    @Json(name = "resourceURI") val resourceURI: String,
//    @Json(name = "comics") val comics: ResourceList,
//    @Json(name = "series") val series: ResourceList,
//    @Json(name = "stories") val stories: ResourceList,
//    @Json(name = "events") val events: ResourceList,
//    @Json(name = "urls") val urls: List<MarvelUrl>
//)
//
//@JsonClass(generateAdapter = true)
//data class MarvelImage(
//    @Json(name = "path") val path: String,
//    @Json(name = "extension") val extension: String
//) {
//    fun getFullUrl(variant: String = "standard_xlarge"): String {
//        return "$path/$variant.$extension"
//    }
//}
//
//@JsonClass(generateAdapter = true)
//data class ResourceList(
//    @Json(name = "available") val available: Int,
//    @Json(name = "collectionURI") val collectionURI: String,
//    @Json(name = "items") val items: List<ResourceSummary>,
//    @Json(name = "returned") val returned: Int
//)
//
//@JsonClass(generateAdapter = true)
//data class ResourceSummary(
//    @Json(name = "resourceURI") val resourceURI: String,
//    @Json(name = "name") val name: String,
//    @Json(name = "type") val type: String? = null
//)
//
//@JsonClass(generateAdapter = true)
//data class MarvelUrl(
//    @Json(name = "type") val type: String,
//    @Json(name = "url") val url: String
//)