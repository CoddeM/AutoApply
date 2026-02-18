package com.rahul.database.data

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.rahul.model.JobPost
import com.rahul.network.JobAggregator

class JobPagingSource(
    private val aggregator: JobAggregator,
    private val role: String,
    private val location: String
) : PagingSource<Int, JobPost>() {

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, JobPost> {
        val position = params.key ?: 0 // Start at page 0
        return try {
            val jobs = aggregator.fetchAllSources(role, location, position)
            LoadResult.Page(
                data = jobs,
                prevKey = if (position == 0) null else position - 25, // LinkedIn pagination steps by 25
                nextKey = if (jobs.isEmpty()) null else position + 25
            )
        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }

    override fun getRefreshKey(state: PagingState<Int, JobPost>): Int? = null
}