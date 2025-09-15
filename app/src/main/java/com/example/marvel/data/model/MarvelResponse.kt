package com.example.marvel.data.model

// --- Generic wrappers from Marvel API ---
data class ApiList<T>(val available: Int, val returned: Int, val collectionURI: String?, val items: List<ApiSummary<T>>?)
data class ApiSummary<T>(val resourceURI: String, val name: String)

data class Thumbnail(val path: String, val extension: String) {
    fun url(variant: String = "standard_fantastic"): String =
        // variants: portrait_small/medium/xlarge | standard_small/medium/large/xlarge/fantastic | landscape_...
        "${path.replace("http://", "https://")}/$variant.$extension"
}

data class UrlRef(val type: String, val url: String)

// --- Character ---
data class Character(
    val id: Int,
    val name: String,
    val description: String?,
    val thumbnail: Thumbnail?,
    val comics: ApiList<Comic>?,
    val series: ApiList<Series>?,
    val stories: ApiList<Story>?,
    val events: ApiList<Event>?,
    val urls: List<UrlRef>?
)

data class Comic(val id: Int?, val title: String?, val thumbnail: Thumbnail?)
data class Series(val id: Int?, val title: String?, val thumbnail: Thumbnail?)
data class Story(val id: Int?, val title: String?, val thumbnail: Thumbnail?)
data class Event(val id: Int?, val title: String?, val thumbnail: Thumbnail?)

// --- Response envelopes ---
data class DataContainer<T>(val results: List<T>)
data class ApiEnvelope<T>(val data: DataContainer<T>)

// Characters list
typealias CharacterResponse = ApiEnvelope<Character>

// Single character by id returns list with one item
typealias SingleCharacterResponse = ApiEnvelope<Character>

// A generic “any” response you can drill into on demand
typealias WrappedAnyResponse = Map<String, Any?>
