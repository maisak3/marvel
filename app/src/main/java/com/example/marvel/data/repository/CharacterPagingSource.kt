package com.example.marvel.data.repository

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.example.marvel.data.api.MarvelAPIService
import com.example.marvel.data.model.Character

class CharacterPagingSource(
    private val api: MarvelAPIService,
    private val query: String?
) : PagingSource<Int, Character>() {

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Character> {
        val offset = params.key ?: 0
        return try {
            val resp = api.getCharacters(
                limit = params.loadSize.coerceAtMost(50), // Marvel allows up to 100; 20-50 is fine
                offset = offset,
                nameStartsWith = query?.takeIf { it.isNotBlank() }
            )
            val results = resp.data.results
            LoadResult.Page(
                data = results,
                prevKey = if (offset == 0) null else (offset - params.loadSize).coerceAtLeast(0),
                nextKey = if (results.isEmpty()) null else offset + params.loadSize
            )
        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }

    override fun getRefreshKey(state: PagingState<Int, Character>): Int? =
        state.anchorPosition
}
