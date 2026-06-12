package pt.monstrinho.bibliotecadamecristina.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import pt.monstrinho.bibliotecadamecristina.data.dao.UserDao
import pt.monstrinho.bibliotecadamecristina.data.entities.AppUser

@Database(
    entities = [AppUser::class],
    version = 1
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
}