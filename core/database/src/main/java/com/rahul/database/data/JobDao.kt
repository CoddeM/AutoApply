package com.rahul.database.data

import androidx.paging.PagingSource
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.rahul.database.entity.JobEntity

@Dao
interface JobDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertJobs(jobs: List<JobEntity>)

    @Query("SELECT * FROM jobs ORDER BY dateAdded DESC")
    fun getPagingJobs(): PagingSource<Int, JobEntity>

    @Query("DELETE FROM jobs")
    suspend fun clearAllJobs()
}