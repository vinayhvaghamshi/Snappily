package com.snappily.databases;

import android.annotation.SuppressLint;
import android.content.Context;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {
    private Context context;
    private static final String DATABASE_NAME = "DATABASE10.db";
    private static final int DATABASE_VERSION = 1;
    private static final SQLiteDatabase.CursorFactory CURSOR_FACTORY = null;
    @SuppressLint("StaticFieldLeak")
    public static DatabaseHelper mInstance = null;

    public static DatabaseHelper getInstance(Context context) {
        if (mInstance == null) {
            synchronized (DatabaseHelper.class) {
                mInstance = new DatabaseHelper(context.getApplicationContext());
            }
        }
        return mInstance;
    }

    private DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, CURSOR_FACTORY, DATABASE_VERSION);
        this.context = context;
    }

    public DatabaseHelper(Context context, String name, SQLiteDatabase.CursorFactory factory, int version) {
        super(context, name, factory, version);
    }

    public DatabaseHelper(Context context, String name, SQLiteDatabase.CursorFactory factory, int version, DatabaseErrorHandler errorHandler) {
        super(context, name, factory, version, errorHandler);
    }

    @SuppressLint("NewApi")
    public DatabaseHelper(Context context, String name, int version, SQLiteDatabase.OpenParams openParams) {
        super(context, name, version, openParams);
    }

    @Override
    public void onCreate(SQLiteDatabase sqLiteDatabase) {
        sqLiteDatabase.execSQL("CREATE TABLE best_wishes_post (_id INTEGER PRIMARY KEY AUTOINCREMENT, post_id INTEGER, post_id_value INTEGER);");

        sqLiteDatabase.execSQL("CREATE TABLE gallery_wishes_post (_id INTEGER PRIMARY KEY AUTOINCREMENT, post_id INTEGER, post_id_value INTEGER);");

        sqLiteDatabase.execSQL("CREATE TABLE download (_id INTEGER PRIMARY KEY AUTOINCREMENT, publisher_name TEXT, publisher_for_what TEXT, data TEXT, message TEXT, media_url TEXT, media_mime_type TEXT, media_mime_type_int INTEGER, time_stamp TEXT, width INTEGER, height INTEGER, status INTEGER, type INTEGER);");

        sqLiteDatabase.execSQL("CREATE TABLE messages(_id INTEGER PRIMARY KEY AUTOINCREMENT, key_remote_jid TEXT, key_from_me INTEGER, key_id TEXT, status INTEGER, needs_push INTEGER, data TEXT, message TEXT, speak TEXT, other_media_url_for_message TEXT, media_url TEXT, media_base_url TEXT, media_sort_url TEXT, media_thumbnail_url TEXT, media_mime_type TEXT, media_mime_type_int INTEGER, size INTEGER, timestamp TEXT, place_id TEXT, latitude REAL, longitude REAL, type INTEGER)");


//        db?.execSQL("DROP TABLE IF EXISTS CONTACTS")

//        db?.execSQL("CREATE TABLE IF NOT EXISTS datetime_text (d1 text, d2 text)")
//        db?.execSQL("CREATE TABLE CHAT_LIST (_id INTEGER PRIMARY KEY AUTOINCREMENT, key_remote_jid TEXT UNIQUE, message_table_id INTEGER, subject TEXT, creation INTEGER, last_read_message_table_id INTEGER, last_read_receipt_sent_message_table_id INTEGER, archived INTEGER, sort_timestamp TEXT, last_message TEXT, priority INTEGER);")


//        db?.execSQL("CREATE TABLE messages(_id INTEGER PRIMARY KEY AUTOINCREMENT, key_remote_jid TEXT, key_from_me TEXT, key_id TEXT, status INTEGER, needs_push INTEGER, data TEXT, timestamp TEXT, media_url TEXT, media_mime_type TEXT)")

//        db?.execSQL("CREATE TRIGGER last_message_contact_trigger AFTER INSERT ON messages BEGIN UPDATE CHAT_LIST SET last_message = new.data, sort_timestamp = new.timestamp WHERE key_remote_jid=new.key_remote_jid; END;")
//        db?.execSQL("CREATE TRIGGER last_message_contact_trigger BEFORE INSERT ON messages BEGIN UPDATE CHAT_LIST SET last_message = new.data WHERE key_remote_jid='admin@mchat.in/Spark'; END;")

//        val mCurrentTime = DateUtils.getCurrentTimeSpan()

//        db?.execSQL("INSERT INTO CHAT_LIST(key_remote_jid, subject, sort_timestamp, last_message, creation, priority) VALUES('Assistant@mchat.in/App', 'Assistant', '$mCurrentTime', 'Hello Assistant', ${getRandomMaterialColor("400")}, 1)")

//        db?.execSQL("INSERT INTO CHAT_LIST(key_remote_jid, subject, sort_timestamp, last_message, creation, priority) VALUES('919067200660@mchat.in/Spark', 'Vinay', '$mCurrentTime', 'Hello vinay', ${getRandomMaterialColor("400")}, 0)")
        /*db?.execSQL("INSERT INTO CHAT_LIST(key_remote_jid, subject, sort_timestamp, last_message, creation, priority) VALUES('mehul@mchat.in/Android', 'Mehul', '$mCurrentTime', 'Hey mehul', ${getRandomMaterialColor("400")}, 0)")
        db?.execSQL("INSERT INTO CHAT_LIST(key_remote_jid, subject, sort_timestamp, last_message, creation, priority) VALUES('vinay@mchat.in/Android', 'Vinay', '$mCurrentTime', 'Hey vinay', ${getRandomMaterialColor("400")}, 0)")
        db?.execSQL("INSERT INTO CHAT_LIST(key_remote_jid, subject, sort_timestamp, last_message, creation, priority) VALUES('ashish@mchat.in/Android', 'Ashish', '$mCurrentTime', 'Dear ashish', ${getRandomMaterialColor("400")}, 0)")
        db?.execSQL("INSERT INTO CHAT_LIST(key_remote_jid, subject, sort_timestamp, last_message, creation, priority) VALUES('arnab@mchat.in/Android', 'Arnab', '$mCurrentTime','Mr arnab', ${getRandomMaterialColor("400")}, 0)")
        db?.execSQL("INSERT INTO CHAT_LIST(key_remote_jid, subject, sort_timestamp, last_message, creation, priority) VALUES('prashant@mchat.in/Android', 'Prashant', '$mCurrentTime','Mr prashant', ${getRandomMaterialColor("400")}, 0)")
        db?.execSQL("INSERT INTO CHAT_LIST(key_remote_jid, subject, sort_timestamp, last_message, creation, priority) VALUES('hardik@mchat.in/Android', 'Hardik', '$mCurrentTime','Mr hardik patel', ${getRandomMaterialColor("400")}, 0)")
        db?.execSQL("INSERT INTO CHAT_LIST(key_remote_jid, subject, sort_timestamp, last_message, creation, priority) VALUES('safari@mchat.in/Android', 'Safari', '$mCurrentTime', 'Yo safari', ${getRandomMaterialColor("400")}, 0)")*/

//
//
//
        /* db?.execSQL("INSERT INTO CHAT_LIST(key_remote_jid, subject, sort_timestamp, last_message, creation) VALUES('admin1@mchat.in/Spark', 'Admin', '$mCurrentTime', 'Hello admin', 0)")
         db?.execSQL("INSERT INTO CHAT_LIST(key_remote_jid, subject, sort_timestamp, last_message, creation) VALUES('mehul1@mchat.in/Android', 'Mehul', '$mCurrentTime', 'Hey mehul', 0)")
 //        db?.execSQL("INSERT INTO CHAT_LIST(key_remote_jid, subject, sort_timestamp, last_message, creation) VALUES('vinay@mchat.in/Android', 'Vinay', '$mCurrentTime', 'Hey vinay', 0)")
         db?.execSQL("INSERT INTO CHAT_LIST(key_remote_jid, subject, sort_timestamp, last_message, creation) VALUES('ashish1@mchat.in/Android', 'Ashish', '$mCurrentTime', 'Dear ashish', 0)")
         db?.execSQL("INSERT INTO CHAT_LIST(key_remote_jid, subject, sort_timestamp, last_message, creation) VALUES('hemant1@mchat.in/Android', 'Hemant', '$mCurrentTime','Mr hemant patel', 0)")
         db?.execSQL("INSERT INTO CHAT_LIST(key_remote_jid, subject, sort_timestamp, last_message, creation) VALUES('safari1@mchat.in/Android', 'Safari', '$mCurrentTime', 'Yo safari', 0)")

         db?.execSQL("INSERT INTO CHAT_LIST(key_remote_jid, subject, sort_timestamp, last_message, creation) VALUES('admin2@mchat.in/Spark', 'Admin', '$mCurrentTime', 'Hello admin', 0)")
         db?.execSQL("INSERT INTO CHAT_LIST(key_remote_jid, subject, sort_timestamp, last_message, creation) VALUES('mehul2@mchat.in/Android', 'Mehul', '$mCurrentTime', 'Hey mehul', 0)")
 //        db?.execSQL("INSERT INTO CHAT_LIST(key_remote_jid, subject, sort_timestamp, last_message, creation) VALUES('vinay@mchat.in/Android', 'Vinay', '$mCurrentTime', 'Hey vinay', 0)")
         db?.execSQL("INSERT INTO CHAT_LIST(key_remote_jid, subject, sort_timestamp, last_message, creation) VALUES('ashish2@mchat.in/Android', 'Ashish', '$mCurrentTime', 'Dear ashish', 0)")
         db?.execSQL("INSERT INTO CHAT_LIST(key_remote_jid, subject, sort_timestamp, last_message, creation) VALUES('hemant2@mchat.in/Android', 'Hemant', '$mCurrentTime','Mr hemant patel', 0)")
         db?.execSQL("INSERT INTO CHAT_LIST(key_remote_jid, subject, sort_timestamp, last_message, creation) VALUES('safari2@mchat.in/Android', 'Safari', '$mCurrentTime', 'Yo safari', 0)")

         db?.execSQL("INSERT INTO CHAT_LIST(key_remote_jid, subject, sort_timestamp, last_message, creation) VALUES('admin3@mchat.in/Spark', 'Admin', '$mCurrentTime', 'Hello admin', 0)")
         db?.execSQL("INSERT INTO CHAT_LIST(key_remote_jid, subject, sort_timestamp, last_message, creation) VALUES('mehul3@mchat.in/Android', 'Mehul', '$mCurrentTime', 'Hey mehul', 0)")
 //        db?.execSQL("INSERT INTO CHAT_LIST(key_remote_jid, subject, sort_timestamp, last_message, creation) VALUES('vinay@mchat.in/Android', 'Vinay', '$mCurrentTime', 'Hey vinay', 0)")
         db?.execSQL("INSERT INTO CHAT_LIST(key_remote_jid, subject, sort_timestamp, last_message, creation) VALUES('ashish3@mchat.in/Android', 'Ashish', '$mCurrentTime', 'Dear ashish', 0)")
         db?.execSQL("INSERT INTO CHAT_LIST(key_remote_jid, subject, sort_timestamp, last_message, creation) VALUES('hemant3@mchat.in/Android', 'Hemant', '$mCurrentTime','Mr hemant patel', 0)")
         db?.execSQL("INSERT INTO CHAT_LIST(key_remote_jid, subject, sort_timestamp, last_message, creation) VALUES('safari3@mchat.in/Android', 'Safari', '$mCurrentTime', 'Yo safari', 0)")

         db?.execSQL("INSERT INTO CHAT_LIST(key_remote_jid, subject, sort_timestamp, last_message, creation) VALUES('admin4@mchat.in/Spark', 'Admin', '$mCurrentTime', 'Hello admin', 0)")
         db?.execSQL("INSERT INTO CHAT_LIST(key_remote_jid, subject, sort_timestamp, last_message, creation) VALUES('mehul4@mchat.in/Android', 'Mehul', '$mCurrentTime', 'Hey mehul', 0)")
 //        db?.execSQL("INSERT INTO CHAT_LIST(key_remote_jid, subject, sort_timestamp, last_message, creation) VALUES('vinay@mchat.in/Android', 'Vinay', '$mCurrentTime', 'Hey vinay', 0)")
         db?.execSQL("INSERT INTO CHAT_LIST(key_remote_jid, subject, sort_timestamp, last_message, creation) VALUES('ashish4@mchat.in/Android', 'Ashish', '$mCurrentTime', 'Dear ashish', 0)")
         db?.execSQL("INSERT INTO CHAT_LIST(key_remote_jid, subject, sort_timestamp, last_message, creation) VALUES('hemant4@mchat.in/Android', 'Hemant', '$mCurrentTime','Mr hemant patel', 0)")
         db?.execSQL("INSERT INTO CHAT_LIST(key_remote_jid, subject, sort_timestamp, last_message, creation) VALUES('safari4@mchat.in/Android', 'Safari', '$mCurrentTime', 'Yo safari', 0)")

         db?.execSQL("INSERT INTO CHAT_LIST(key_remote_jid, subject, sort_timestamp, last_message, creation) VALUES('admin5@mchat.in/Spark', 'Admin', '$mCurrentTime', 'Hello admin', 0)")
         db?.execSQL("INSERT INTO CHAT_LIST(key_remote_jid, subject, sort_timestamp, last_message, creation) VALUES('mehul5@mchat.in/Android', 'Mehul', '$mCurrentTime', 'Hey mehul', 0)")
 //        db?.execSQL("INSERT INTO CHAT_LIST(key_remote_jid, subject, sort_timestamp, last_message, creation) VALUES('vinay@mchat.in/Android', 'Vinay', '$mCurrentTime', 'Hey vinay', 0)")
         db?.execSQL("INSERT INTO CHAT_LIST(key_remote_jid, subject, sort_timestamp, last_message, creation) VALUES('ashish5@mchat.in/Android', 'Ashish', '$mCurrentTime', 'Dear ashish', 0)")
         db?.execSQL("INSERT INTO CHAT_LIST(key_remote_jid, subject, sort_timestamp, last_message, creation) VALUES('hemant5@mchat.in/Android', 'Hemant', '$mCurrentTime','Mr hemant patel', 0)")
         db?.execSQL("INSERT INTO CHAT_LIST(key_remote_jid, subject, sort_timestamp, last_message, creation) VALUES('safari5@mchat.in/Android', 'Safari', '$mCurrentTime', 'Yo safari', 0)")*/

//
//        Toast.makeText(context, "Created database", Toast.LENGTH_SHORT).show()
//        context.startService(Intent(context, MyService::class.java))
//
//        db?.execSQL("DROP TABLE IF EXISTS uMessages")
//        db?.execSQL("CREATE TABLE `uMessages` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT, `uSender` TEXT NULL, `uReceiver` TEXT NULL, `uMessage` TEXT NULL, `uMessageImageURL` TEXT NULL, `uTimespan` TEXT NULL);")

    }

    @Override
    public void onUpgrade(SQLiteDatabase sqLiteDatabase, int i, int i1) {
        onCreate(sqLiteDatabase);
    }
}
