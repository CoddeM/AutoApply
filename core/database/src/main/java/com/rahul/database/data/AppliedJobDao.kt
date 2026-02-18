package com.rahul.database.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.rahul.database.entity.AppliedJobEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface AppliedJobDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAppliedJob(job: AppliedJobEntity)

    @Query("SELECT * FROM applied_jobs ORDER BY appliedDate DESC")
    fun getAllAppliedJobs(): Flow<List<AppliedJobEntity>>
}