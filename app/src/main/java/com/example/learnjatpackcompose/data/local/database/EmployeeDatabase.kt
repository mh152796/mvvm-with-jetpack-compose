package com.example.learnjatpackcompose.data.local.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.learnjatpackcompose.data.local.dao.EmployeeDao
import com.example.learnjatpackcompose.data.local.entity.EmployeeEntity

@Database(entities = [EmployeeEntity::class], version = 1)
abstract class EmployeeDatabase : RoomDatabase() {
    abstract fun employeeDao(): EmployeeDao

    companion object {
        @Volatile
        private var INSTANCE: EmployeeDatabase? = null
       fun getDatabase(context: Context): EmployeeDatabase {
           return INSTANCE ?: synchronized(this) {
               val instance = Room.databaseBuilder(
                   context.applicationContext,
                   EmployeeDatabase::class.java,
                   "employee_database"
               ).fallbackToDestructiveMigration().build()
               INSTANCE = instance
               instance
           }
       }
    }
}
