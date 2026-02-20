# Room entities and DAOs
-keep class com.panicpal.data.db.entity.** { *; }
-keep class com.panicpal.data.db.dao.** { *; }
-keep class com.panicpal.data.db.converter.** { *; }
-keep class com.panicpal.data.db.PanicPalDatabase { *; }

# Room
-keep class * extends androidx.room.RoomDatabase
-dontwarn androidx.room.paging.**
