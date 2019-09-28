package com.snappily.databases;

import android.annotation.SuppressLint;
import android.content.Context;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {
    private Context context;
    private static final String DATABASE_NAME = "DATABASE10.db";
    private static final int DATABASE_VERSION = 2;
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
        sqLiteDatabase.execSQL("CREATE TABLE gallery_wishes_post_local(_id INTEGER PRIMARY KEY AUTOINCREMENT, data_id INTEGER, data TEXT);");

        sqLiteDatabase.execSQL("CREATE TABLE best_wishes_post_local(_id INTEGER PRIMARY KEY AUTOINCREMENT, data_id INTEGER, data TEXT);");

        sqLiteDatabase.execSQL("CREATE TABLE best_wishes_post(_id INTEGER PRIMARY KEY AUTOINCREMENT, post_id INTEGER, post_id_value INTEGER);");

        sqLiteDatabase.execSQL("CREATE TABLE gallery_wishes_post(_id INTEGER PRIMARY KEY AUTOINCREMENT, post_id INTEGER, post_id_value INTEGER);");

        sqLiteDatabase.execSQL("CREATE TABLE download(_id INTEGER PRIMARY KEY AUTOINCREMENT, publisher_name TEXT, publisher_for_what TEXT, data TEXT, message TEXT, media_url TEXT, media_mime_type TEXT, media_mime_type_int INTEGER, time_stamp TEXT, width INTEGER, height INTEGER, status INTEGER, type INTEGER);");

        sqLiteDatabase.execSQL("CREATE TABLE messages(_id INTEGER PRIMARY KEY AUTOINCREMENT, key_remote_jid TEXT, key_from_me INTEGER, key_id TEXT, status INTEGER, needs_push INTEGER, data TEXT, message TEXT, speak TEXT, other_media_url_for_message TEXT, media_url TEXT, media_base_url TEXT, media_sort_url TEXT, media_thumbnail_url TEXT, media_mime_type TEXT, media_mime_type_int INTEGER, size INTEGER, timestamp TEXT, place_id TEXT, latitude REAL, longitude REAL, type INTEGER)");


        sqLiteDatabase.execSQL("INSERT INTO gallery_wishes_post_local(data_id, data) VALUES(1, '[\n" +
                "  {\n" +
                "    \"_id\": 91,\n" +
                "    \"color_code\": -1090293764,\n" +
                "    \"count_comments\": 0,\n" +
                "    \"count_copies\": 0,\n" +
                "    \"count_downloads\": 1,\n" +
                "    \"count_likes\": 0,\n" +
                "    \"count_shares\": 0,\n" +
                "    \"data\": \"Data\",\n" +
                "    \"date\": \"Aug 1, 2019 11:37:25 AM\",\n" +
                "    \"height\": 1080,\n" +
                "    \"is_comment_updated\": false,\n" +
                "    \"is_download_updated\": false,\n" +
                "    \"is_like_updated\": false,\n" +
                "    \"is_liked\": false,\n" +
                "    \"is_share_updated\": false,\n" +
                "    \"media_base_url\": \"http://18.222.225.148/\",\n" +
                "    \"media_file_size\": 7433278,\n" +
                "    \"media_mime_type\": \".mp4\",\n" +
                "    \"media_mime_type_int\": 111,\n" +
                "    \"media_short_url\": \"openapi/based/video/gallerywishes/1/QfJqJeqAz0_VIDEO_Chamma Chamma.mp4\",\n" +
                "    \"media_thumbnail_base_url\": \"http://18.222.225.148/\",\n" +
                "    \"media_thumbnail_short_url\": \"openapi/based/image/gallerywishes/1/QfJqJeqAz0_VIDEO_Chamma Chamma.jpg\",\n" +
                "    \"message\": \"Chamma Chamma\uD83D\uDE18\uD83D\uDC93 \",\n" +
                "    \"music_album_name\": \"Original music - Chamma Chamma\",\n" +
                "    \"order_by\": 0,\n" +
                "    \"publisher_for_what\": \"Just for fun!!\",\n" +
                "    \"publisher_name\": \"Snappily\",\n" +
                "    \"status\": 1,\n" +
                "    \"time_stamp\": 0,\n" +
                "    \"to_scroll\": 0,\n" +
                "    \"type\": 1112,\n" +
                "    \"width\": 608\n" +
                "  },\n" +
                "  {\n" +
                "    \"_id\": 158,\n" +
                "    \"color_code\": -1076818570,\n" +
                "    \"count_comments\": 0,\n" +
                "    \"count_copies\": 0,\n" +
                "    \"count_downloads\": 0,\n" +
                "    \"count_likes\": 0,\n" +
                "    \"count_shares\": 0,\n" +
                "    \"data\": \"Data\",\n" +
                "    \"date\": \"Aug 9, 2019 6:44:36 AM\",\n" +
                "    \"height\": 720,\n" +
                "    \"is_comment_updated\": false,\n" +
                "    \"is_download_updated\": false,\n" +
                "    \"is_like_updated\": false,\n" +
                "    \"is_liked\": false,\n" +
                "    \"is_share_updated\": false,\n" +
                "    \"media_base_url\": \"http://18.222.225.148/\",\n" +
                "    \"media_file_size\": 2185756,\n" +
                "    \"media_mime_type\": \".mp4\",\n" +
                "    \"media_mime_type_int\": 111,\n" +
                "    \"media_short_url\": \"openapi/based/video/gallerywishes/3/madya-aanshoo-darad-na-asok-thakor-11659(FullScreen_Video_Status).mp4\",\n" +
                "    \"media_thumbnail_base_url\": \"http://18.222.225.148/\",\n" +
                "    \"media_thumbnail_short_url\": \"openapi/based/image/gallerywishes/3/madya-aanshoo-darad-na-asok-thakor-11659(FullScreen_Video_Status).jpg\",\n" +
                "    \"message\": \"Madya aanshoo\uD83D\uDE0D\uD83D\uDC96 darad na asok thakor \",\n" +
                "    \"music_album_name\": \"Original music - Madya aanshoo darad na asok thakor \",\n" +
                "    \"order_by\": 0,\n" +
                "    \"publisher_for_what\": \"Just for fun!!\",\n" +
                "    \"publisher_name\": \"Snappily\",\n" +
                "    \"status\": 1,\n" +
                "    \"time_stamp\": 0,\n" +
                "    \"to_scroll\": 0,\n" +
                "    \"type\": 1112,\n" +
                "    \"width\": 406\n" +
                "  },\n" +
                "  {\n" +
                "    \"_id\": 76,\n" +
                "    \"color_code\": -1086836056,\n" +
                "    \"count_comments\": 0,\n" +
                "    \"count_copies\": 0,\n" +
                "    \"count_downloads\": 0,\n" +
                "    \"count_likes\": 0,\n" +
                "    \"count_shares\": 0,\n" +
                "    \"data\": \"Data\",\n" +
                "    \"date\": \"Aug 1, 2019 11:36:50 AM\",\n" +
                "    \"height\": 720,\n" +
                "    \"is_comment_updated\": false,\n" +
                "    \"is_download_updated\": false,\n" +
                "    \"is_like_updated\": false,\n" +
                "    \"is_liked\": false,\n" +
                "    \"is_share_updated\": false,\n" +
                "    \"media_base_url\": \"http://18.222.225.148/\",\n" +
                "    \"media_file_size\": 2327822,\n" +
                "    \"media_mime_type\": \".mp4\",\n" +
                "    \"media_mime_type_int\": 111,\n" +
                "    \"media_short_url\": \"openapi/based/video/gallerywishes/1/NFdp3m9uU8_VIDEO_Dil De Diya Hai.mp4\",\n" +
                "    \"media_thumbnail_base_url\": \"http://18.222.225.148/\",\n" +
                "    \"media_thumbnail_short_url\": \"openapi/based/image/gallerywishes/1/NFdp3m9uU8_VIDEO_Dil De Diya Hai.jpg\",\n" +
                "    \"message\": \"Dil De Diya\uD83D\uDE00 Hai \",\n" +
                "    \"music_album_name\": \"Original music - Dil De Diya Hai\",\n" +
                "    \"order_by\": 0,\n" +
                "    \"publisher_for_what\": \"Just for fun!!\",\n" +
                "    \"publisher_name\": \"Snappily\",\n" +
                "    \"status\": 1,\n" +
                "    \"time_stamp\": 0,\n" +
                "    \"to_scroll\": 0,\n" +
                "    \"type\": 1112,\n" +
                "    \"width\": 406\n" +
                "  },\n" +
                "  {\n" +
                "    \"_id\": 0,\n" +
                "    \"color_code\": 0,\n" +
                "    \"count_comments\": 0,\n" +
                "    \"count_copies\": 0,\n" +
                "    \"count_downloads\": 0,\n" +
                "    \"count_likes\": 0,\n" +
                "    \"count_shares\": 0,\n" +
                "    \"height\": 0,\n" +
                "    \"is_comment_updated\": false,\n" +
                "    \"is_download_updated\": false,\n" +
                "    \"is_like_updated\": false,\n" +
                "    \"is_liked\": false,\n" +
                "    \"is_share_updated\": false,\n" +
                "    \"media_file_size\": 0,\n" +
                "    \"media_mime_type_int\": 0,\n" +
                "    \"order_by\": 0,\n" +
                "    \"status\": 0,\n" +
                "    \"time_stamp\": 0,\n" +
                "    \"to_scroll\": 0,\n" +
                "    \"type\": 1116,\n" +
                "    \"width\": 0\n" +
                "  },\n" +
                "  {\n" +
                "    \"_id\": 81,\n" +
                "    \"color_code\": -1088156207,\n" +
                "    \"count_comments\": 0,\n" +
                "    \"count_copies\": 0,\n" +
                "    \"count_downloads\": 0,\n" +
                "    \"count_likes\": 0,\n" +
                "    \"count_shares\": 0,\n" +
                "    \"data\": \"Data\",\n" +
                "    \"date\": \"Aug 1, 2019 11:37:02 AM\",\n" +
                "    \"height\": 1080,\n" +
                "    \"is_comment_updated\": false,\n" +
                "    \"is_download_updated\": false,\n" +
                "    \"is_like_updated\": false,\n" +
                "    \"is_liked\": false,\n" +
                "    \"is_share_updated\": false,\n" +
                "    \"media_base_url\": \"http://18.222.225.148/\",\n" +
                "    \"media_file_size\": 4951830,\n" +
                "    \"media_mime_type\": \".mp4\",\n" +
                "    \"media_mime_type_int\": 111,\n" +
                "    \"media_short_url\": \"openapi/based/video/gallerywishes/1/oyP3JlE7Jb_VIDEO_Ladki Badi Anjani Hai.mp4\",\n" +
                "    \"media_thumbnail_base_url\": \"http://18.222.225.148/\",\n" +
                "    \"media_thumbnail_short_url\": \"openapi/based/image/gallerywishes/1/oyP3JlE7Jb_VIDEO_Ladki Badi Anjani Hai.jpg\",\n" +
                "    \"message\": \"Ladki Badi Anjani Hai \",\n" +
                "    \"music_album_name\": \"Original music - Ladki Badi Anjani Hai\",\n" +
                "    \"order_by\": 0,\n" +
                "    \"publisher_for_what\": \"Just for fun!!\",\n" +
                "    \"publisher_name\": \"Snappily\",\n" +
                "    \"status\": 1,\n" +
                "    \"time_stamp\": 0,\n" +
                "    \"to_scroll\": 0,\n" +
                "    \"type\": 1112,\n" +
                "    \"width\": 608\n" +
                "  },\n" +
                "  {\n" +
                "    \"_id\": 30,\n" +
                "    \"color_code\": -1090257739,\n" +
                "    \"count_comments\": 0,\n" +
                "    \"count_copies\": 0,\n" +
                "    \"count_downloads\": 0,\n" +
                "    \"count_likes\": 0,\n" +
                "    \"count_shares\": 0,\n" +
                "    \"data\": \"Data\",\n" +
                "    \"date\": \"Aug 1, 2019 11:35:51 AM\",\n" +
                "    \"height\": 1080,\n" +
                "    \"is_comment_updated\": false,\n" +
                "    \"is_download_updated\": false,\n" +
                "    \"is_like_updated\": false,\n" +
                "    \"is_liked\": false,\n" +
                "    \"is_share_updated\": false,\n" +
                "    \"media_base_url\": \"http://18.222.225.148/\",\n" +
                "    \"media_file_size\": 4717911,\n" +
                "    \"media_mime_type\": \".mp4\",\n" +
                "    \"media_mime_type_int\": 111,\n" +
                "    \"media_short_url\": \"openapi/based/video/gallerywishes/1/cTk5ScReMx_VIDEO_Mera Ishq.mp4\",\n" +
                "    \"media_thumbnail_base_url\": \"http://18.222.225.148/\",\n" +
                "    \"media_thumbnail_short_url\": \"openapi/based/image/gallerywishes/1/cTk5ScReMx_VIDEO_Mera Ishq.jpg\",\n" +
                "    \"message\": \"Mera Ishq\uD83D\uDE0E\uD83D\uDC8F\uD83D\uDE18\uD83D\uDC95\uD83D\uDC93 \",\n" +
                "    \"music_album_name\": \"Original music - Mera Ishq\",\n" +
                "    \"order_by\": 0,\n" +
                "    \"publisher_for_what\": \"Just for fun!!\",\n" +
                "    \"publisher_name\": \"Snappily\",\n" +
                "    \"status\": 1,\n" +
                "    \"time_stamp\": 0,\n" +
                "    \"to_scroll\": 0,\n" +
                "    \"type\": 1112,\n" +
                "    \"width\": 608\n" +
                "  },\n" +
                "  {\n" +
                "    \"_id\": 167,\n" +
                "    \"color_code\": -1076818570,\n" +
                "    \"count_comments\": 0,\n" +
                "    \"count_copies\": 0,\n" +
                "    \"count_downloads\": 0,\n" +
                "    \"count_likes\": 0,\n" +
                "    \"count_shares\": 0,\n" +
                "    \"data\": \"Data\",\n" +
                "    \"date\": \"Aug 9, 2019 6:44:47 AM\",\n" +
                "    \"height\": 720,\n" +
                "    \"is_comment_updated\": false,\n" +
                "    \"is_download_updated\": false,\n" +
                "    \"is_like_updated\": false,\n" +
                "    \"is_liked\": false,\n" +
                "    \"is_share_updated\": false,\n" +
                "    \"media_base_url\": \"http://18.222.225.148/\",\n" +
                "    \"media_file_size\": 1236516,\n" +
                "    \"media_mime_type\": \".mp4\",\n" +
                "    \"media_mime_type_int\": 111,\n" +
                "    \"media_short_url\": \"openapi/based/video/gallerywishes/3/meri-jaan-meri-dilbar-11588(FullScreen_Video_Status).mp4\",\n" +
                "    \"media_thumbnail_base_url\": \"http://18.222.225.148/\",\n" +
                "    \"media_thumbnail_short_url\": \"openapi/based/image/gallerywishes/3/meri-jaan-meri-dilbar-11588(FullScreen_Video_Status).jpg\",\n" +
                "    \"message\": \"Meri jaan\uD83D\uDE0E\uD83D\uDC8F\uD83D\uDE18\uD83D\uDC95\uD83D\uDC93 meri\uD83D\uDE0E dilbar \",\n" +
                "    \"music_album_name\": \"Original music - Meri jaan meri dilbar \",\n" +
                "    \"order_by\": 0,\n" +
                "    \"publisher_for_what\": \"Just for fun!!\",\n" +
                "    \"publisher_name\": \"Snappily\",\n" +
                "    \"status\": 1,\n" +
                "    \"time_stamp\": 0,\n" +
                "    \"to_scroll\": 0,\n" +
                "    \"type\": 1112,\n" +
                "    \"width\": 408\n" +
                "  },\n" +
                "  {\n" +
                "    \"_id\": 66,\n" +
                "    \"color_code\": -1083808001,\n" +
                "    \"count_comments\": 0,\n" +
                "    \"count_copies\": 0,\n" +
                "    \"count_downloads\": 0,\n" +
                "    \"count_likes\": 0,\n" +
                "    \"count_shares\": 0,\n" +
                "    \"data\": \"Data\",\n" +
                "    \"date\": \"Aug 1, 2019 11:36:33 AM\",\n" +
                "    \"height\": 1080,\n" +
                "    \"is_comment_updated\": false,\n" +
                "    \"is_download_updated\": false,\n" +
                "    \"is_like_updated\": false,\n" +
                "    \"is_liked\": false,\n" +
                "    \"is_share_updated\": false,\n" +
                "    \"media_base_url\": \"http://18.222.225.148/\",\n" +
                "    \"media_file_size\": 2548245,\n" +
                "    \"media_mime_type\": \".mp4\",\n" +
                "    \"media_mime_type_int\": 111,\n" +
                "    \"media_short_url\": \"openapi/based/video/gallerywishes/1/m2yAeyflyH_VIDEO_Kati Jeher Hai.mp4\",\n" +
                "    \"media_thumbnail_base_url\": \"http://18.222.225.148/\",\n" +
                "    \"media_thumbnail_short_url\": \"openapi/based/image/gallerywishes/1/m2yAeyflyH_VIDEO_Kati Jeher Hai.jpg\",\n" +
                "    \"message\": \"Kati\uD83D\uDE00 Jeher\uD83D\uDE18\uD83D\uDC93 Hai\uD83D\uDE00\uD83D\uDE0D\uD83D\uDE02\uD83D\uDE04\uD83D\uDE05 \",\n" +
                "    \"music_album_name\": \"Original music - Kati Jeher Hai\",\n" +
                "    \"order_by\": 0,\n" +
                "    \"publisher_for_what\": \"Just for fun!!\",\n" +
                "    \"publisher_name\": \"Snappily\",\n" +
                "    \"status\": 1,\n" +
                "    \"time_stamp\": 0,\n" +
                "    \"to_scroll\": 0,\n" +
                "    \"type\": 1112,\n" +
                "    \"width\": 608\n" +
                "  },\n" +
                "  {\n" +
                "    \"_id\": 0,\n" +
                "    \"color_code\": 0,\n" +
                "    \"count_comments\": 0,\n" +
                "    \"count_copies\": 0,\n" +
                "    \"count_downloads\": 0,\n" +
                "    \"count_likes\": 0,\n" +
                "    \"count_shares\": 0,\n" +
                "    \"height\": 0,\n" +
                "    \"is_comment_updated\": false,\n" +
                "    \"is_download_updated\": false,\n" +
                "    \"is_like_updated\": false,\n" +
                "    \"is_liked\": false,\n" +
                "    \"is_share_updated\": false,\n" +
                "    \"media_file_size\": 0,\n" +
                "    \"media_mime_type_int\": 0,\n" +
                "    \"order_by\": 0,\n" +
                "    \"status\": 0,\n" +
                "    \"time_stamp\": 0,\n" +
                "    \"to_scroll\": 0,\n" +
                "    \"type\": 1115,\n" +
                "    \"width\": 0\n" +
                "  },\n" +
                "  {\n" +
                "    \"_id\": 58,\n" +
                "    \"color_code\": -1085198753,\n" +
                "    \"count_comments\": 0,\n" +
                "    \"count_copies\": 0,\n" +
                "    \"count_downloads\": 0,\n" +
                "    \"count_likes\": 0,\n" +
                "    \"count_shares\": 0,\n" +
                "    \"data\": \"Data\",\n" +
                "    \"date\": \"Aug 1, 2019 11:36:22 AM\",\n" +
                "    \"height\": 1080,\n" +
                "    \"is_comment_updated\": false,\n" +
                "    \"is_download_updated\": false,\n" +
                "    \"is_like_updated\": false,\n" +
                "    \"is_liked\": false,\n" +
                "    \"is_share_updated\": false,\n" +
                "    \"media_base_url\": \"http://18.222.225.148/\",\n" +
                "    \"media_file_size\": 3125464,\n" +
                "    \"media_mime_type\": \".mp4\",\n" +
                "    \"media_mime_type_int\": 111,\n" +
                "    \"media_short_url\": \"openapi/based/video/gallerywishes/1/KH27KcXX60_VIDEO_Aye Khuda Tune Mohabbat.mp4\",\n" +
                "    \"media_thumbnail_base_url\": \"http://18.222.225.148/\",\n" +
                "    \"media_thumbnail_short_url\": \"openapi/based/image/gallerywishes/1/KH27KcXX60_VIDEO_Aye Khuda Tune Mohabbat.jpg\",\n" +
                "    \"message\": \"Aye Khuda Tune Mohabbat\uD83D\uDE18\uD83D\uDC83 \",\n" +
                "    \"music_album_name\": \"Original music - Aye Khuda Tune Mohabbat\",\n" +
                "    \"order_by\": 0,\n" +
                "    \"publisher_for_what\": \"Just for fun!!\",\n" +
                "    \"publisher_name\": \"Snappily\",\n" +
                "    \"status\": 1,\n" +
                "    \"time_stamp\": 0,\n" +
                "    \"to_scroll\": 0,\n" +
                "    \"type\": 1112,\n" +
                "    \"width\": 608\n" +
                "  },\n" +
                "  {\n" +
                "    \"_id\": 176,\n" +
                "    \"color_code\": -1085977493,\n" +
                "    \"count_comments\": 0,\n" +
                "    \"count_copies\": 0,\n" +
                "    \"count_downloads\": 0,\n" +
                "    \"count_likes\": 0,\n" +
                "    \"count_shares\": 0,\n" +
                "    \"data\": \"Data\",\n" +
                "    \"date\": \"Aug 9, 2019 6:44:55 AM\",\n" +
                "    \"height\": 720,\n" +
                "    \"is_comment_updated\": false,\n" +
                "    \"is_download_updated\": false,\n" +
                "    \"is_like_updated\": false,\n" +
                "    \"is_liked\": false,\n" +
                "    \"is_share_updated\": false,\n" +
                "    \"media_base_url\": \"http://18.222.225.148/\",\n" +
                "    \"media_file_size\": 4266845,\n" +
                "    \"media_mime_type\": \".mp4\",\n" +
                "    \"media_mime_type_int\": 111,\n" +
                "    \"media_short_url\": \"openapi/based/video/gallerywishes/3/tere-bina-beswaadi-beswaadi-11453(FullScreen_Video_Status).mp4\",\n" +
                "    \"media_thumbnail_base_url\": \"http://18.222.225.148/\",\n" +
                "    \"media_thumbnail_short_url\": \"openapi/based/image/gallerywishes/3/tere-bina-beswaadi-beswaadi-11453(FullScreen_Video_Status).jpg\",\n" +
                "    \"message\": \"Tere\uD83D\uDE0D\uD83D\uDC96 bina beswaadi\uD83D\uDE00 beswaadi \",\n" +
                "    \"music_album_name\": \"Original music - Tere bina beswaadi beswaadi \",\n" +
                "    \"order_by\": 0,\n" +
                "    \"publisher_for_what\": \"Just for fun!!\",\n" +
                "    \"publisher_name\": \"Snappily\",\n" +
                "    \"status\": 1,\n" +
                "    \"time_stamp\": 0,\n" +
                "    \"to_scroll\": 0,\n" +
                "    \"type\": 1112,\n" +
                "    \"width\": 408\n" +
                "  },\n" +
                "  {\n" +
                "    \"_id\": 134,\n" +
                "    \"color_code\": -1090257739,\n" +
                "    \"count_comments\": 0,\n" +
                "    \"count_copies\": 0,\n" +
                "    \"count_downloads\": 0,\n" +
                "    \"count_likes\": 1,\n" +
                "    \"count_shares\": 0,\n" +
                "    \"data\": \"Data\",\n" +
                "    \"date\": \"Aug 9, 2019 6:33:58 AM\",\n" +
                "    \"height\": 720,\n" +
                "    \"is_comment_updated\": false,\n" +
                "    \"is_download_updated\": false,\n" +
                "    \"is_like_updated\": false,\n" +
                "    \"is_liked\": false,\n" +
                "    \"is_share_updated\": false,\n" +
                "    \"media_base_url\": \"http://18.222.225.148/\",\n" +
                "    \"media_file_size\": 3341096,\n" +
                "    \"media_mime_type\": \".mp4\",\n" +
                "    \"media_mime_type_int\": 111,\n" +
                "    \"media_short_url\": \"openapi/based/video/gallerywishes/2/True Love.mp4\",\n" +
                "    \"media_thumbnail_base_url\": \"http://18.222.225.148/\",\n" +
                "    \"media_thumbnail_short_url\": \"openapi/based/image/gallerywishes/2/True Love.jpg\",\n" +
                "    \"message\": \"True Love \",\n" +
                "    \"music_album_name\": \"Original music - True Love\",\n" +
                "    \"order_by\": 0,\n" +
                "    \"publisher_for_what\": \"Just for fun!!\",\n" +
                "    \"publisher_name\": \"Snappily\",\n" +
                "    \"status\": 1,\n" +
                "    \"time_stamp\": 0,\n" +
                "    \"to_scroll\": 0,\n" +
                "    \"type\": 1112,\n" +
                "    \"width\": 408\n" +
                "  },\n" +
                "  {\n" +
                "    \"_id\": 0,\n" +
                "    \"color_code\": 0,\n" +
                "    \"count_comments\": 0,\n" +
                "    \"count_copies\": 0,\n" +
                "    \"count_downloads\": 0,\n" +
                "    \"count_likes\": 0,\n" +
                "    \"count_shares\": 0,\n" +
                "    \"height\": 0,\n" +
                "    \"is_comment_updated\": false,\n" +
                "    \"is_download_updated\": false,\n" +
                "    \"is_like_updated\": false,\n" +
                "    \"is_liked\": false,\n" +
                "    \"is_share_updated\": false,\n" +
                "    \"media_file_size\": 0,\n" +
                "    \"media_mime_type_int\": 0,\n" +
                "    \"order_by\": 0,\n" +
                "    \"status\": 0,\n" +
                "    \"time_stamp\": 0,\n" +
                "    \"to_scroll\": 0,\n" +
                "    \"type\": 1118,\n" +
                "    \"width\": 0\n" +
                "  },\n" +
                "  {\n" +
                "    \"_id\": 41,\n" +
                "    \"color_code\": -1090515055,\n" +
                "    \"count_comments\": 0,\n" +
                "    \"count_copies\": 0,\n" +
                "    \"count_downloads\": 0,\n" +
                "    \"count_likes\": 0,\n" +
                "    \"count_shares\": 0,\n" +
                "    \"data\": \"Data\",\n" +
                "    \"date\": \"Aug 1, 2019 11:36:01 AM\",\n" +
                "    \"height\": 1080,\n" +
                "    \"is_comment_updated\": false,\n" +
                "    \"is_download_updated\": false,\n" +
                "    \"is_like_updated\": false,\n" +
                "    \"is_liked\": false,\n" +
                "    \"is_share_updated\": false,\n" +
                "    \"media_base_url\": \"http://18.222.225.148/\",\n" +
                "    \"media_file_size\": 3201289,\n" +
                "    \"media_mime_type\": \".mp4\",\n" +
                "    \"media_mime_type_int\": 111,\n" +
                "    \"media_short_url\": \"openapi/based/video/gallerywishes/1/f0LCsKYHcQ_VIDEO_Tik Tok Queen.mp4\",\n" +
                "    \"media_thumbnail_base_url\": \"http://18.222.225.148/\",\n" +
                "    \"media_thumbnail_short_url\": \"openapi/based/image/gallerywishes/1/f0LCsKYHcQ_VIDEO_Tik Tok Queen.jpg\",\n" +
                "    \"message\": \"Tik Tok Queen\uD83E\uDD17\uD83D\uDC96\uD83E\uDD14 \",\n" +
                "    \"music_album_name\": \"Original music - Tik Tok Queen\",\n" +
                "    \"order_by\": 0,\n" +
                "    \"publisher_for_what\": \"Just for fun!!\",\n" +
                "    \"publisher_name\": \"Snappily\",\n" +
                "    \"status\": 1,\n" +
                "    \"time_stamp\": 0,\n" +
                "    \"to_scroll\": 0,\n" +
                "    \"type\": 1112,\n" +
                "    \"width\": 608\n" +
                "  },\n" +
                "  {\n" +
                "    \"_id\": 95,\n" +
                "    \"color_code\": -1075101644,\n" +
                "    \"count_comments\": 0,\n" +
                "    \"count_copies\": 0,\n" +
                "    \"count_downloads\": 0,\n" +
                "    \"count_likes\": 0,\n" +
                "    \"count_shares\": 0,\n" +
                "    \"data\": \"Data\",\n" +
                "    \"date\": \"Aug 1, 2019 11:37:38 AM\",\n" +
                "    \"height\": 1080,\n" +
                "    \"is_comment_updated\": false,\n" +
                "    \"is_download_updated\": false,\n" +
                "    \"is_like_updated\": false,\n" +
                "    \"is_liked\": false,\n" +
                "    \"is_share_updated\": false,\n" +
                "    \"media_base_url\": \"http://18.222.225.148/\",\n" +
                "    \"media_file_size\": 4999308,\n" +
                "    \"media_mime_type\": \".mp4\",\n" +
                "    \"media_mime_type_int\": 111,\n" +
                "    \"media_short_url\": \"openapi/based/video/gallerywishes/1/rDw2MCMmRm_VIDEO_Mera Ishq.mp4\",\n" +
                "    \"media_thumbnail_base_url\": \"http://18.222.225.148/\",\n" +
                "    \"media_thumbnail_short_url\": \"openapi/based/image/gallerywishes/1/rDw2MCMmRm_VIDEO_Mera Ishq.jpg\",\n" +
                "    \"message\": \"Mera Ishq \",\n" +
                "    \"music_album_name\": \"Original music - Mera Ishq\",\n" +
                "    \"order_by\": 0,\n" +
                "    \"publisher_for_what\": \"Just for fun!!\",\n" +
                "    \"publisher_name\": \"Snappily\",\n" +
                "    \"status\": 1,\n" +
                "    \"time_stamp\": 0,\n" +
                "    \"to_scroll\": 0,\n" +
                "    \"type\": 1112,\n" +
                "    \"width\": 608\n" +
                "  },\n" +
                "  {\n" +
                "    \"_id\": 106,\n" +
                "    \"color_code\": -1083298816,\n" +
                "    \"count_comments\": 0,\n" +
                "    \"count_copies\": 0,\n" +
                "    \"count_downloads\": 0,\n" +
                "    \"count_likes\": 2,\n" +
                "    \"count_shares\": 0,\n" +
                "    \"data\": \"Data\",\n" +
                "    \"date\": \"Aug 1, 2019 11:37:55 AM\",\n" +
                "    \"height\": 1080,\n" +
                "    \"is_comment_updated\": false,\n" +
                "    \"is_download_updated\": false,\n" +
                "    \"is_like_updated\": false,\n" +
                "    \"is_liked\": false,\n" +
                "    \"is_share_updated\": false,\n" +
                "    \"media_base_url\": \"http://18.222.225.148/\",\n" +
                "    \"media_file_size\": 7290885,\n" +
                "    \"media_mime_type\": \".mp4\",\n" +
                "    \"media_mime_type_int\": 111,\n" +
                "    \"media_short_url\": \"openapi/based/video/gallerywishes/1/VdR5dbL8Nk_VIDEO_O Saki Saki.mp4\",\n" +
                "    \"media_thumbnail_base_url\": \"http://18.222.225.148/\",\n" +
                "    \"media_thumbnail_short_url\": \"openapi/based/image/gallerywishes/1/VdR5dbL8Nk_VIDEO_O Saki Saki.jpg\",\n" +
                "    \"message\": \"O\uD83E\uDD17\uD83D\uDC96\uD83E\uDD14 Saki Saki \",\n" +
                "    \"music_album_name\": \"Original music - O Saki Saki\",\n" +
                "    \"order_by\": 0,\n" +
                "    \"publisher_for_what\": \"Just for fun!!\",\n" +
                "    \"publisher_name\": \"Snappily\",\n" +
                "    \"status\": 1,\n" +
                "    \"time_stamp\": 0,\n" +
                "    \"to_scroll\": 0,\n" +
                "    \"type\": 1112,\n" +
                "    \"width\": 612\n" +
                "  },\n" +
                "  {\n" +
                "    \"_id\": 0,\n" +
                "    \"color_code\": 0,\n" +
                "    \"count_comments\": 0,\n" +
                "    \"count_copies\": 0,\n" +
                "    \"count_downloads\": 0,\n" +
                "    \"count_likes\": 0,\n" +
                "    \"count_shares\": 0,\n" +
                "    \"height\": 0,\n" +
                "    \"is_comment_updated\": false,\n" +
                "    \"is_download_updated\": false,\n" +
                "    \"is_like_updated\": false,\n" +
                "    \"is_liked\": false,\n" +
                "    \"is_share_updated\": false,\n" +
                "    \"media_file_size\": 0,\n" +
                "    \"media_mime_type_int\": 0,\n" +
                "    \"order_by\": 0,\n" +
                "    \"status\": 0,\n" +
                "    \"time_stamp\": 0,\n" +
                "    \"to_scroll\": 0,\n" +
                "    \"type\": 1115,\n" +
                "    \"width\": 0\n" +
                "  },\n" +
                "  {\n" +
                "    \"_id\": 93,\n" +
                "    \"color_code\": -1076818675,\n" +
                "    \"count_comments\": 0,\n" +
                "    \"count_copies\": 0,\n" +
                "    \"count_downloads\": 0,\n" +
                "    \"count_likes\": 0,\n" +
                "    \"count_shares\": 0,\n" +
                "    \"data\": \"Data\",\n" +
                "    \"date\": \"Aug 1, 2019 11:37:33 AM\",\n" +
                "    \"height\": 1080,\n" +
                "    \"is_comment_updated\": false,\n" +
                "    \"is_download_updated\": false,\n" +
                "    \"is_like_updated\": false,\n" +
                "    \"is_liked\": false,\n" +
                "    \"is_share_updated\": false,\n" +
                "    \"media_base_url\": \"http://18.222.225.148/\",\n" +
                "    \"media_file_size\": 4076371,\n" +
                "    \"media_mime_type\": \".mp4\",\n" +
                "    \"media_mime_type_int\": 111,\n" +
                "    \"media_short_url\": \"openapi/based/video/gallerywishes/1/qw7o8Frdr5_VIDEO_Surili Akhiyon Wale.mp4\",\n" +
                "    \"media_thumbnail_base_url\": \"http://18.222.225.148/\",\n" +
                "    \"media_thumbnail_short_url\": \"openapi/based/image/gallerywishes/1/qw7o8Frdr5_VIDEO_Surili Akhiyon Wale.jpg\",\n" +
                "    \"message\": \"Surili Akhiyon Wale\uD83D\uDE0D\uD83D\uDC96 \",\n" +
                "    \"music_album_name\": \"Original music - Surili Akhiyon Wale\",\n" +
                "    \"order_by\": 0,\n" +
                "    \"publisher_for_what\": \"Just for fun!!\",\n" +
                "    \"publisher_name\": \"Snappily\",\n" +
                "    \"status\": 1,\n" +
                "    \"time_stamp\": 0,\n" +
                "    \"to_scroll\": 0,\n" +
                "    \"type\": 1112,\n" +
                "    \"width\": 608\n" +
                "  }\n" +
                "]');");

        sqLiteDatabase.execSQL("INSERT INTO best_wishes_post_local(data_id, data) VALUES(1, '[\n" +
                "  {\n" +
                "    \"_id\": 34,\n" +
                "    \"count_comments\": 0,\n" +
                "    \"count_copies\": 0,\n" +
                "    \"count_downloads\": 0,\n" +
                "    \"count_likes\": 0,\n" +
                "    \"count_shares\": 0,\n" +
                "    \"data\": \"Data\",\n" +
                "    \"date\": \"Aug 1, 2019 11:35:44 AM\",\n" +
                "    \"height\": 360,\n" +
                "    \"is_comment_updated\": false,\n" +
                "    \"is_download_updated\": false,\n" +
                "    \"is_like_updated\": false,\n" +
                "    \"is_liked\": false,\n" +
                "    \"is_share_updated\": false,\n" +
                "    \"media_base_url\": \"http://18.222.225.148/\",\n" +
                "    \"media_file_size\": 987539,\n" +
                "    \"media_mime_type\": \".mp4\",\n" +
                "    \"media_mime_type_int\": 111,\n" +
                "    \"media_short_url\": \"openapi/based/video/bestwishes/1/Hamari Kami.mp4\",\n" +
                "    \"media_thumbnail_base_url\": \"http://18.222.225.148/\",\n" +
                "    \"media_thumbnail_short_url\": \"openapi/based/image/bestwishes/1/Hamari Kami.jpg\",\n" +
                "    \"message\": \"Hamari Kami\uD83D\uDE00 \",\n" +
                "    \"music_album_name\": \"Original music - Hamari Kami\",\n" +
                "    \"order_by\": 0,\n" +
                "    \"other_media_url\": [\n" +
                "      {\n" +
                "        \"count_comments\": 100,\n" +
                "        \"count_copies\": 1000,\n" +
                "        \"count_downloads\": 1000,\n" +
                "        \"count_likes\": 100,\n" +
                "        \"count_shares\": 100,\n" +
                "        \"media_base_url\": \"http://192.168.15.231/\",\n" +
                "        \"media_mime_type\": \".jpg\",\n" +
                "        \"media_mime_type_int\": 11,\n" +
                "        \"media_sort_url\": \"openapi/based/image/bestwishes/IMG_0043.JPG\",\n" +
                "        \"media_thumbnail_url\": \"http://192.168.15.231/openapi/based/image/bestwishes/IMG_0043.JPG\",\n" +
                "        \"media_url\": \"http://192.168.15.231/openapi/based/image/bestwishes/IMG_0043.JPG\",\n" +
                "        \"size\": 1000,\n" +
                "        \"type\": 811\n" +
                "      },\n" +
                "      {\n" +
                "        \"count_comments\": 100,\n" +
                "        \"count_copies\": 1000,\n" +
                "        \"count_downloads\": 1000,\n" +
                "        \"count_likes\": 100,\n" +
                "        \"count_shares\": 100,\n" +
                "        \"media_base_url\": \"http://192.168.15.231/\",\n" +
                "        \"media_mime_type\": \".jpg\",\n" +
                "        \"media_mime_type_int\": 11,\n" +
                "        \"media_sort_url\": \"openapi/based/image/bestwishes/IMG_1721.JPG\",\n" +
                "        \"media_thumbnail_url\": \"http://192.168.15.231/openapi/based/image/bestwishes/IMG_1721.JPG\",\n" +
                "        \"media_url\": \"http://192.168.15.231/openapi/based/image/bestwishes/IMG_1721.JPG\",\n" +
                "        \"size\": 1000,\n" +
                "        \"type\": 811\n" +
                "      },\n" +
                "      {\n" +
                "        \"count_comments\": 100,\n" +
                "        \"count_copies\": 1000,\n" +
                "        \"count_downloads\": 1000,\n" +
                "        \"count_likes\": 100,\n" +
                "        \"count_shares\": 100,\n" +
                "        \"media_base_url\": \"http://192.168.15.231/\",\n" +
                "        \"media_mime_type\": \".jpg\",\n" +
                "        \"media_mime_type_int\": 11,\n" +
                "        \"media_sort_url\": \"openapi/based/image/bestwishes/IMG_1737.JPG\",\n" +
                "        \"media_thumbnail_url\": \"http://192.168.15.231/openapi/based/image/bestwishes/IMG_1737.JPG\",\n" +
                "        \"media_url\": \"http://192.168.15.231/openapi/based/image/bestwishes/IMG_1737.JPG\",\n" +
                "        \"size\": 1000,\n" +
                "        \"type\": 811\n" +
                "      },\n" +
                "      {\n" +
                "        \"count_comments\": 100,\n" +
                "        \"count_copies\": 1000,\n" +
                "        \"count_downloads\": 1000,\n" +
                "        \"count_likes\": 100,\n" +
                "        \"count_shares\": 100,\n" +
                "        \"media_base_url\": \"http://192.168.15.231/\",\n" +
                "        \"media_mime_type\": \".jpg\",\n" +
                "        \"media_mime_type_int\": 11,\n" +
                "        \"media_sort_url\": \"openapi/based/image/bestwishes/IMG_1815.JPG\",\n" +
                "        \"media_thumbnail_url\": \"http://192.168.15.231/openapi/based/image/bestwishes/IMG_1815.JPG\",\n" +
                "        \"media_url\": \"http://192.168.15.231/openapi/based/image/bestwishes/IMG_1815.JPG\",\n" +
                "        \"size\": 1000,\n" +
                "        \"type\": 811\n" +
                "      }\n" +
                "    ],\n" +
                "    \"publisher_for_what\": \"For just fun!!\",\n" +
                "    \"publisher_name\": \"Snappily\",\n" +
                "    \"status\": 1,\n" +
                "    \"time_stamp\": 0,\n" +
                "    \"to_scroll\": 0,\n" +
                "    \"type\": 1115,\n" +
                "    \"width\": 480\n" +
                "  },\n" +
                "  {\n" +
                "    \"_id\": 62,\n" +
                "    \"count_comments\": 0,\n" +
                "    \"count_copies\": 0,\n" +
                "    \"count_downloads\": 0,\n" +
                "    \"count_likes\": 0,\n" +
                "    \"count_shares\": 0,\n" +
                "    \"data\": \"Data\",\n" +
                "    \"date\": \"Aug 1, 2019 11:36:12 AM\",\n" +
                "    \"height\": 360,\n" +
                "    \"is_comment_updated\": false,\n" +
                "    \"is_download_updated\": false,\n" +
                "    \"is_like_updated\": false,\n" +
                "    \"is_liked\": false,\n" +
                "    \"is_share_updated\": false,\n" +
                "    \"media_base_url\": \"http://18.222.225.148/\",\n" +
                "    \"media_file_size\": 2087493,\n" +
                "    \"media_mime_type\": \".mp4\",\n" +
                "    \"media_mime_type_int\": 111,\n" +
                "    \"media_short_url\": \"openapi/based/video/bestwishes/1/Meri Wali Sardarni - Female.mp4\",\n" +
                "    \"media_thumbnail_base_url\": \"http://18.222.225.148/\",\n" +
                "    \"media_thumbnail_short_url\": \"openapi/based/image/bestwishes/1/Meri Wali Sardarni - Female.jpg\",\n" +
                "    \"message\": \"Meri Wali\uD83D\uDE18\uD83D\uDC83 Sardarni\uD83D\uDE07\uD83D\uDC95\uD83D\uDC93 -\uD83D\uDE18\uD83D\uDC83 Female \",\n" +
                "    \"music_album_name\": \"Original music - Meri Wali Sardarni - Female\",\n" +
                "    \"order_by\": 0,\n" +
                "    \"other_media_url\": [\n" +
                "      {\n" +
                "        \"count_comments\": 100,\n" +
                "        \"count_copies\": 1000,\n" +
                "        \"count_downloads\": 1000,\n" +
                "        \"count_likes\": 100,\n" +
                "        \"count_shares\": 100,\n" +
                "        \"media_base_url\": \"http://192.168.15.231/\",\n" +
                "        \"media_mime_type\": \".jpg\",\n" +
                "        \"media_mime_type_int\": 11,\n" +
                "        \"media_sort_url\": \"openapi/based/image/bestwishes/IMG_0043.JPG\",\n" +
                "        \"media_thumbnail_url\": \"http://192.168.15.231/openapi/based/image/bestwishes/IMG_0043.JPG\",\n" +
                "        \"media_url\": \"http://192.168.15.231/openapi/based/image/bestwishes/IMG_0043.JPG\",\n" +
                "        \"size\": 1000,\n" +
                "        \"type\": 811\n" +
                "      },\n" +
                "      {\n" +
                "        \"count_comments\": 100,\n" +
                "        \"count_copies\": 1000,\n" +
                "        \"count_downloads\": 1000,\n" +
                "        \"count_likes\": 100,\n" +
                "        \"count_shares\": 100,\n" +
                "        \"media_base_url\": \"http://192.168.15.231/\",\n" +
                "        \"media_mime_type\": \".jpg\",\n" +
                "        \"media_mime_type_int\": 11,\n" +
                "        \"media_sort_url\": \"openapi/based/image/bestwishes/IMG_1721.JPG\",\n" +
                "        \"media_thumbnail_url\": \"http://192.168.15.231/openapi/based/image/bestwishes/IMG_1721.JPG\",\n" +
                "        \"media_url\": \"http://192.168.15.231/openapi/based/image/bestwishes/IMG_1721.JPG\",\n" +
                "        \"size\": 1000,\n" +
                "        \"type\": 811\n" +
                "      },\n" +
                "      {\n" +
                "        \"count_comments\": 100,\n" +
                "        \"count_copies\": 1000,\n" +
                "        \"count_downloads\": 1000,\n" +
                "        \"count_likes\": 100,\n" +
                "        \"count_shares\": 100,\n" +
                "        \"media_base_url\": \"http://192.168.15.231/\",\n" +
                "        \"media_mime_type\": \".jpg\",\n" +
                "        \"media_mime_type_int\": 11,\n" +
                "        \"media_sort_url\": \"openapi/based/image/bestwishes/IMG_1737.JPG\",\n" +
                "        \"media_thumbnail_url\": \"http://192.168.15.231/openapi/based/image/bestwishes/IMG_1737.JPG\",\n" +
                "        \"media_url\": \"http://192.168.15.231/openapi/based/image/bestwishes/IMG_1737.JPG\",\n" +
                "        \"size\": 1000,\n" +
                "        \"type\": 811\n" +
                "      },\n" +
                "      {\n" +
                "        \"count_comments\": 100,\n" +
                "        \"count_copies\": 1000,\n" +
                "        \"count_downloads\": 1000,\n" +
                "        \"count_likes\": 100,\n" +
                "        \"count_shares\": 100,\n" +
                "        \"media_base_url\": \"http://192.168.15.231/\",\n" +
                "        \"media_mime_type\": \".jpg\",\n" +
                "        \"media_mime_type_int\": 11,\n" +
                "        \"media_sort_url\": \"openapi/based/image/bestwishes/IMG_1815.JPG\",\n" +
                "        \"media_thumbnail_url\": \"http://192.168.15.231/openapi/based/image/bestwishes/IMG_1815.JPG\",\n" +
                "        \"media_url\": \"http://192.168.15.231/openapi/based/image/bestwishes/IMG_1815.JPG\",\n" +
                "        \"size\": 1000,\n" +
                "        \"type\": 811\n" +
                "      }\n" +
                "    ],\n" +
                "    \"publisher_for_what\": \"For just fun!!\",\n" +
                "    \"publisher_name\": \"Snappily\",\n" +
                "    \"status\": 1,\n" +
                "    \"time_stamp\": 0,\n" +
                "    \"to_scroll\": 0,\n" +
                "    \"type\": 1115,\n" +
                "    \"width\": 640\n" +
                "  },\n" +
                "  {\n" +
                "    \"_id\": 69,\n" +
                "    \"count_comments\": 0,\n" +
                "    \"count_copies\": 0,\n" +
                "    \"count_downloads\": 0,\n" +
                "    \"count_likes\": 0,\n" +
                "    \"count_shares\": 0,\n" +
                "    \"data\": \"Data\",\n" +
                "    \"date\": \"Aug 1, 2019 11:36:17 AM\",\n" +
                "    \"height\": 360,\n" +
                "    \"is_comment_updated\": false,\n" +
                "    \"is_download_updated\": false,\n" +
                "    \"is_like_updated\": false,\n" +
                "    \"is_liked\": false,\n" +
                "    \"is_share_updated\": false,\n" +
                "    \"media_base_url\": \"http://18.222.225.148/\",\n" +
                "    \"media_file_size\": 1691816,\n" +
                "    \"media_mime_type\": \".mp4\",\n" +
                "    \"media_mime_type_int\": 111,\n" +
                "    \"media_short_url\": \"openapi/based/video/bestwishes/1/Reply To Vaaste.mp4\",\n" +
                "    \"media_thumbnail_base_url\": \"http://18.222.225.148/\",\n" +
                "    \"media_thumbnail_short_url\": \"openapi/based/image/bestwishes/1/Reply To Vaaste.jpg\",\n" +
                "    \"message\": \"Reply To Vaaste \",\n" +
                "    \"music_album_name\": \"Original music - Reply To Vaaste\",\n" +
                "    \"order_by\": 0,\n" +
                "    \"other_media_url\": [\n" +
                "      {\n" +
                "        \"count_comments\": 100,\n" +
                "        \"count_copies\": 1000,\n" +
                "        \"count_downloads\": 1000,\n" +
                "        \"count_likes\": 100,\n" +
                "        \"count_shares\": 100,\n" +
                "        \"media_base_url\": \"http://192.168.15.231/\",\n" +
                "        \"media_mime_type\": \".jpg\",\n" +
                "        \"media_mime_type_int\": 11,\n" +
                "        \"media_sort_url\": \"openapi/based/image/bestwishes/IMG_0043.JPG\",\n" +
                "        \"media_thumbnail_url\": \"http://192.168.15.231/openapi/based/image/bestwishes/IMG_0043.JPG\",\n" +
                "        \"media_url\": \"http://192.168.15.231/openapi/based/image/bestwishes/IMG_0043.JPG\",\n" +
                "        \"size\": 1000,\n" +
                "        \"type\": 811\n" +
                "      },\n" +
                "      {\n" +
                "        \"count_comments\": 100,\n" +
                "        \"count_copies\": 1000,\n" +
                "        \"count_downloads\": 1000,\n" +
                "        \"count_likes\": 100,\n" +
                "        \"count_shares\": 100,\n" +
                "        \"media_base_url\": \"http://192.168.15.231/\",\n" +
                "        \"media_mime_type\": \".jpg\",\n" +
                "        \"media_mime_type_int\": 11,\n" +
                "        \"media_sort_url\": \"openapi/based/image/bestwishes/IMG_1721.JPG\",\n" +
                "        \"media_thumbnail_url\": \"http://192.168.15.231/openapi/based/image/bestwishes/IMG_1721.JPG\",\n" +
                "        \"media_url\": \"http://192.168.15.231/openapi/based/image/bestwishes/IMG_1721.JPG\",\n" +
                "        \"size\": 1000,\n" +
                "        \"type\": 811\n" +
                "      },\n" +
                "      {\n" +
                "        \"count_comments\": 100,\n" +
                "        \"count_copies\": 1000,\n" +
                "        \"count_downloads\": 1000,\n" +
                "        \"count_likes\": 100,\n" +
                "        \"count_shares\": 100,\n" +
                "        \"media_base_url\": \"http://192.168.15.231/\",\n" +
                "        \"media_mime_type\": \".jpg\",\n" +
                "        \"media_mime_type_int\": 11,\n" +
                "        \"media_sort_url\": \"openapi/based/image/bestwishes/IMG_1737.JPG\",\n" +
                "        \"media_thumbnail_url\": \"http://192.168.15.231/openapi/based/image/bestwishes/IMG_1737.JPG\",\n" +
                "        \"media_url\": \"http://192.168.15.231/openapi/based/image/bestwishes/IMG_1737.JPG\",\n" +
                "        \"size\": 1000,\n" +
                "        \"type\": 811\n" +
                "      },\n" +
                "      {\n" +
                "        \"count_comments\": 100,\n" +
                "        \"count_copies\": 1000,\n" +
                "        \"count_downloads\": 1000,\n" +
                "        \"count_likes\": 100,\n" +
                "        \"count_shares\": 100,\n" +
                "        \"media_base_url\": \"http://192.168.15.231/\",\n" +
                "        \"media_mime_type\": \".jpg\",\n" +
                "        \"media_mime_type_int\": 11,\n" +
                "        \"media_sort_url\": \"openapi/based/image/bestwishes/IMG_1815.JPG\",\n" +
                "        \"media_thumbnail_url\": \"http://192.168.15.231/openapi/based/image/bestwishes/IMG_1815.JPG\",\n" +
                "        \"media_url\": \"http://192.168.15.231/openapi/based/image/bestwishes/IMG_1815.JPG\",\n" +
                "        \"size\": 1000,\n" +
                "        \"type\": 811\n" +
                "      }\n" +
                "    ],\n" +
                "    \"publisher_for_what\": \"For just fun!!\",\n" +
                "    \"publisher_name\": \"Snappily\",\n" +
                "    \"status\": 1,\n" +
                "    \"time_stamp\": 0,\n" +
                "    \"to_scroll\": 0,\n" +
                "    \"type\": 1115,\n" +
                "    \"width\": 640\n" +
                "  },\n" +
                "  {\n" +
                "    \"_id\": 0,\n" +
                "    \"count_comments\": 0,\n" +
                "    \"count_copies\": 0,\n" +
                "    \"count_downloads\": 0,\n" +
                "    \"count_likes\": 0,\n" +
                "    \"count_shares\": 0,\n" +
                "    \"height\": 0,\n" +
                "    \"is_comment_updated\": false,\n" +
                "    \"is_download_updated\": false,\n" +
                "    \"is_like_updated\": false,\n" +
                "    \"is_liked\": false,\n" +
                "    \"is_share_updated\": false,\n" +
                "    \"media_file_size\": 0,\n" +
                "    \"media_mime_type_int\": 0,\n" +
                "    \"order_by\": 0,\n" +
                "    \"status\": 0,\n" +
                "    \"time_stamp\": 0,\n" +
                "    \"to_scroll\": 0,\n" +
                "    \"type\": 1122,\n" +
                "    \"width\": 0\n" +
                "  },\n" +
                "  {\n" +
                "    \"_id\": 101,\n" +
                "    \"count_comments\": 0,\n" +
                "    \"count_copies\": 0,\n" +
                "    \"count_downloads\": 0,\n" +
                "    \"count_likes\": 0,\n" +
                "    \"count_shares\": 0,\n" +
                "    \"data\": \"Data\",\n" +
                "    \"date\": \"Aug 1, 2019 11:36:49 AM\",\n" +
                "    \"height\": 360,\n" +
                "    \"is_comment_updated\": false,\n" +
                "    \"is_download_updated\": false,\n" +
                "    \"is_like_updated\": false,\n" +
                "    \"is_liked\": false,\n" +
                "    \"is_share_updated\": false,\n" +
                "    \"media_base_url\": \"http://18.222.225.148/\",\n" +
                "    \"media_file_size\": 1682286,\n" +
                "    \"media_mime_type\": \".mp4\",\n" +
                "    \"media_mime_type_int\": 111,\n" +
                "    \"media_short_url\": \"openapi/based/video/bestwishes/1/Wo Pyaar Tha - Shayari.mp4\",\n" +
                "    \"media_thumbnail_base_url\": \"http://18.222.225.148/\",\n" +
                "    \"media_thumbnail_short_url\": \"openapi/based/image/bestwishes/1/Wo Pyaar Tha - Shayari.jpg\",\n" +
                "    \"message\": \"Wo\uD83D\uDE00\uD83D\uDE0D\uD83D\uDE02\uD83D\uDE04\uD83D\uDE05 Pyaar Tha\uD83D\uDE0E\uD83D\uDC8F\uD83D\uDE18\uD83D\uDC95\uD83D\uDC93 - Shayari \",\n" +
                "    \"music_album_name\": \"Original music - Wo Pyaar Tha - Shayari\",\n" +
                "    \"order_by\": 0,\n" +
                "    \"other_media_url\": [\n" +
                "      {\n" +
                "        \"count_comments\": 100,\n" +
                "        \"count_copies\": 1000,\n" +
                "        \"count_downloads\": 1000,\n" +
                "        \"count_likes\": 100,\n" +
                "        \"count_shares\": 100,\n" +
                "        \"media_base_url\": \"http://192.168.15.231/\",\n" +
                "        \"media_mime_type\": \".jpg\",\n" +
                "        \"media_mime_type_int\": 11,\n" +
                "        \"media_sort_url\": \"openapi/based/image/bestwishes/IMG_0043.JPG\",\n" +
                "        \"media_thumbnail_url\": \"http://192.168.15.231/openapi/based/image/bestwishes/IMG_0043.JPG\",\n" +
                "        \"media_url\": \"http://192.168.15.231/openapi/based/image/bestwishes/IMG_0043.JPG\",\n" +
                "        \"size\": 1000,\n" +
                "        \"type\": 811\n" +
                "      },\n" +
                "      {\n" +
                "        \"count_comments\": 100,\n" +
                "        \"count_copies\": 1000,\n" +
                "        \"count_downloads\": 1000,\n" +
                "        \"count_likes\": 100,\n" +
                "        \"count_shares\": 100,\n" +
                "        \"media_base_url\": \"http://192.168.15.231/\",\n" +
                "        \"media_mime_type\": \".jpg\",\n" +
                "        \"media_mime_type_int\": 11,\n" +
                "        \"media_sort_url\": \"openapi/based/image/bestwishes/IMG_1721.JPG\",\n" +
                "        \"media_thumbnail_url\": \"http://192.168.15.231/openapi/based/image/bestwishes/IMG_1721.JPG\",\n" +
                "        \"media_url\": \"http://192.168.15.231/openapi/based/image/bestwishes/IMG_1721.JPG\",\n" +
                "        \"size\": 1000,\n" +
                "        \"type\": 811\n" +
                "      },\n" +
                "      {\n" +
                "        \"count_comments\": 100,\n" +
                "        \"count_copies\": 1000,\n" +
                "        \"count_downloads\": 1000,\n" +
                "        \"count_likes\": 100,\n" +
                "        \"count_shares\": 100,\n" +
                "        \"media_base_url\": \"http://192.168.15.231/\",\n" +
                "        \"media_mime_type\": \".jpg\",\n" +
                "        \"media_mime_type_int\": 11,\n" +
                "        \"media_sort_url\": \"openapi/based/image/bestwishes/IMG_1737.JPG\",\n" +
                "        \"media_thumbnail_url\": \"http://192.168.15.231/openapi/based/image/bestwishes/IMG_1737.JPG\",\n" +
                "        \"media_url\": \"http://192.168.15.231/openapi/based/image/bestwishes/IMG_1737.JPG\",\n" +
                "        \"size\": 1000,\n" +
                "        \"type\": 811\n" +
                "      },\n" +
                "      {\n" +
                "        \"count_comments\": 100,\n" +
                "        \"count_copies\": 1000,\n" +
                "        \"count_downloads\": 1000,\n" +
                "        \"count_likes\": 100,\n" +
                "        \"count_shares\": 100,\n" +
                "        \"media_base_url\": \"http://192.168.15.231/\",\n" +
                "        \"media_mime_type\": \".jpg\",\n" +
                "        \"media_mime_type_int\": 11,\n" +
                "        \"media_sort_url\": \"openapi/based/image/bestwishes/IMG_1815.JPG\",\n" +
                "        \"media_thumbnail_url\": \"http://192.168.15.231/openapi/based/image/bestwishes/IMG_1815.JPG\",\n" +
                "        \"media_url\": \"http://192.168.15.231/openapi/based/image/bestwishes/IMG_1815.JPG\",\n" +
                "        \"size\": 1000,\n" +
                "        \"type\": 811\n" +
                "      }\n" +
                "    ],\n" +
                "    \"publisher_for_what\": \"For just fun!!\",\n" +
                "    \"publisher_name\": \"Snappily\",\n" +
                "    \"status\": 1,\n" +
                "    \"time_stamp\": 0,\n" +
                "    \"to_scroll\": 0,\n" +
                "    \"type\": 1115,\n" +
                "    \"width\": 640\n" +
                "  },\n" +
                "  {\n" +
                "    \"_id\": 0,\n" +
                "    \"count_comments\": 0,\n" +
                "    \"count_copies\": 0,\n" +
                "    \"count_downloads\": 0,\n" +
                "    \"count_likes\": 0,\n" +
                "    \"count_shares\": 0,\n" +
                "    \"height\": 0,\n" +
                "    \"is_comment_updated\": false,\n" +
                "    \"is_download_updated\": false,\n" +
                "    \"is_like_updated\": false,\n" +
                "    \"is_liked\": false,\n" +
                "    \"is_share_updated\": false,\n" +
                "    \"media_file_size\": 0,\n" +
                "    \"media_mime_type_int\": 0,\n" +
                "    \"order_by\": 0,\n" +
                "    \"status\": 0,\n" +
                "    \"stories\": [\n" +
                "      {\n" +
                "        \"media_creation_date\": \"36 mins ago\",\n" +
                "        \"media_mime_type\": \".mp4\",\n" +
                "        \"media_name\": \"\",\n" +
                "        \"media_url\": \"/storage/emulated/0/WhatsApp/Media/.Statuses/VID-20190927120043.mp4\",\n" +
                "        \"type\": 2112\n" +
                "      },\n" +
                "      {\n" +
                "        \"media_creation_date\": \"1 day ago\",\n" +
                "        \"media_mime_type\": \".mp4\",\n" +
                "        \"media_name\": \"\",\n" +
                "        \"media_url\": \"/storage/emulated/0/WhatsApp/Media/.Statuses/a411d71af2284a33beccbf161969ebb7.mp4\",\n" +
                "        \"type\": 2112\n" +
                "      },\n" +
                "      {\n" +
                "        \"media_creation_date\": \"36 mins ago\",\n" +
                "        \"media_mime_type\": \".mp4\",\n" +
                "        \"media_name\": \"\",\n" +
                "        \"media_url\": \"/storage/emulated/0/WhatsApp/Media/.Statuses/VIDEO_20190926_214344.mp4\",\n" +
                "        \"type\": 2112\n" +
                "      },\n" +
                "      {\n" +
                "        \"media_creation_date\": \"13 hrs ago\",\n" +
                "        \"media_mime_type\": \".jpg\",\n" +
                "        \"media_name\": \"\",\n" +
                "        \"media_url\": \"/storage/emulated/0/WhatsApp/Media/.Statuses/3a8d1d757a2c4892a07a2f50521feced.jpg\",\n" +
                "        \"type\": 2111\n" +
                "      },\n" +
                "      {\n" +
                "        \"media_creation_date\": \"36 mins ago\",\n" +
                "        \"media_mime_type\": \".mp4\",\n" +
                "        \"media_name\": \"\",\n" +
                "        \"media_url\": \"/storage/emulated/0/WhatsApp/Media/.Statuses/VID-20190928001752.mp4\",\n" +
                "        \"type\": 2112\n" +
                "      },\n" +
                "      {\n" +
                "        \"media_creation_date\": \"12 hrs ago\",\n" +
                "        \"media_mime_type\": \".jpg\",\n" +
                "        \"media_name\": \"\",\n" +
                "        \"media_url\": \"/storage/emulated/0/WhatsApp/Media/.Statuses/bf981058fcb04da681da38e6a2598636.jpg\",\n" +
                "        \"type\": 2111\n" +
                "      },\n" +
                "      {\n" +
                "        \"media_creation_date\": \"12 hrs ago\",\n" +
                "        \"media_mime_type\": \".jpg\",\n" +
                "        \"media_name\": \"\",\n" +
                "        \"media_url\": \"/storage/emulated/0/WhatsApp/Media/.Statuses/84d2df738653480586df64e31cb74b08.jpg\",\n" +
                "        \"type\": 2111\n" +
                "      }\n" +
                "    ],\n" +
                "    \"time_stamp\": 0,\n" +
                "    \"to_scroll\": 1,\n" +
                "    \"type\": 1116,\n" +
                "    \"width\": 0\n" +
                "  },\n" +
                "  {\n" +
                "    \"_id\": 33,\n" +
                "    \"count_comments\": 0,\n" +
                "    \"count_copies\": 0,\n" +
                "    \"count_downloads\": 0,\n" +
                "    \"count_likes\": 0,\n" +
                "    \"count_shares\": 0,\n" +
                "    \"data\": \"Data\",\n" +
                "    \"date\": \"Aug 1, 2019 11:35:43 AM\",\n" +
                "    \"height\": 720,\n" +
                "    \"is_comment_updated\": false,\n" +
                "    \"is_download_updated\": false,\n" +
                "    \"is_like_updated\": false,\n" +
                "    \"is_liked\": false,\n" +
                "    \"is_share_updated\": false,\n" +
                "    \"media_base_url\": \"http://18.222.225.148/\",\n" +
                "    \"media_file_size\": 4188659,\n" +
                "    \"media_mime_type\": \".mp4\",\n" +
                "    \"media_mime_type_int\": 111,\n" +
                "    \"media_short_url\": \"openapi/based/video/bestwishes/1/Good Bye.mp4\",\n" +
                "    \"media_thumbnail_base_url\": \"http://18.222.225.148/\",\n" +
                "    \"media_thumbnail_short_url\": \"openapi/based/image/bestwishes/1/Good Bye.jpg\",\n" +
                "    \"message\": \"Good Bye \",\n" +
                "    \"music_album_name\": \"Original music - Good Bye\",\n" +
                "    \"order_by\": 0,\n" +
                "    \"other_media_url\": [\n" +
                "      {\n" +
                "        \"count_comments\": 100,\n" +
                "        \"count_copies\": 1000,\n" +
                "        \"count_downloads\": 1000,\n" +
                "        \"count_likes\": 100,\n" +
                "        \"count_shares\": 100,\n" +
                "        \"media_base_url\": \"http://192.168.15.231/\",\n" +
                "        \"media_mime_type\": \".jpg\",\n" +
                "        \"media_mime_type_int\": 11,\n" +
                "        \"media_sort_url\": \"openapi/based/image/bestwishes/IMG_0043.JPG\",\n" +
                "        \"media_thumbnail_url\": \"http://192.168.15.231/openapi/based/image/bestwishes/IMG_0043.JPG\",\n" +
                "        \"media_url\": \"http://192.168.15.231/openapi/based/image/bestwishes/IMG_0043.JPG\",\n" +
                "        \"size\": 1000,\n" +
                "        \"type\": 811\n" +
                "      },\n" +
                "      {\n" +
                "        \"count_comments\": 100,\n" +
                "        \"count_copies\": 1000,\n" +
                "        \"count_downloads\": 1000,\n" +
                "        \"count_likes\": 100,\n" +
                "        \"count_shares\": 100,\n" +
                "        \"media_base_url\": \"http://192.168.15.231/\",\n" +
                "        \"media_mime_type\": \".jpg\",\n" +
                "        \"media_mime_type_int\": 11,\n" +
                "        \"media_sort_url\": \"openapi/based/image/bestwishes/IMG_1721.JPG\",\n" +
                "        \"media_thumbnail_url\": \"http://192.168.15.231/openapi/based/image/bestwishes/IMG_1721.JPG\",\n" +
                "        \"media_url\": \"http://192.168.15.231/openapi/based/image/bestwishes/IMG_1721.JPG\",\n" +
                "        \"size\": 1000,\n" +
                "        \"type\": 811\n" +
                "      },\n" +
                "      {\n" +
                "        \"count_comments\": 100,\n" +
                "        \"count_copies\": 1000,\n" +
                "        \"count_downloads\": 1000,\n" +
                "        \"count_likes\": 100,\n" +
                "        \"count_shares\": 100,\n" +
                "        \"media_base_url\": \"http://192.168.15.231/\",\n" +
                "        \"media_mime_type\": \".jpg\",\n" +
                "        \"media_mime_type_int\": 11,\n" +
                "        \"media_sort_url\": \"openapi/based/image/bestwishes/IMG_1737.JPG\",\n" +
                "        \"media_thumbnail_url\": \"http://192.168.15.231/openapi/based/image/bestwishes/IMG_1737.JPG\",\n" +
                "        \"media_url\": \"http://192.168.15.231/openapi/based/image/bestwishes/IMG_1737.JPG\",\n" +
                "        \"size\": 1000,\n" +
                "        \"type\": 811\n" +
                "      },\n" +
                "      {\n" +
                "        \"count_comments\": 100,\n" +
                "        \"count_copies\": 1000,\n" +
                "        \"count_downloads\": 1000,\n" +
                "        \"count_likes\": 100,\n" +
                "        \"count_shares\": 100,\n" +
                "        \"media_base_url\": \"http://192.168.15.231/\",\n" +
                "        \"media_mime_type\": \".jpg\",\n" +
                "        \"media_mime_type_int\": 11,\n" +
                "        \"media_sort_url\": \"openapi/based/image/bestwishes/IMG_1815.JPG\",\n" +
                "        \"media_thumbnail_url\": \"http://192.168.15.231/openapi/based/image/bestwishes/IMG_1815.JPG\",\n" +
                "        \"media_url\": \"http://192.168.15.231/openapi/based/image/bestwishes/IMG_1815.JPG\",\n" +
                "        \"size\": 1000,\n" +
                "        \"type\": 811\n" +
                "      }\n" +
                "    ],\n" +
                "    \"publisher_for_what\": \"For just fun!!\",\n" +
                "    \"publisher_name\": \"Snappily\",\n" +
                "    \"status\": 1,\n" +
                "    \"time_stamp\": 0,\n" +
                "    \"to_scroll\": 0,\n" +
                "    \"type\": 1115,\n" +
                "    \"width\": 1280\n" +
                "  },\n" +
                "  {\n" +
                "    \"_id\": 74,\n" +
                "    \"count_comments\": 0,\n" +
                "    \"count_copies\": 0,\n" +
                "    \"count_downloads\": 0,\n" +
                "    \"count_likes\": 0,\n" +
                "    \"count_shares\": 0,\n" +
                "    \"data\": \"Data\",\n" +
                "    \"date\": \"Aug 1, 2019 11:36:20 AM\",\n" +
                "    \"height\": 360,\n" +
                "    \"is_comment_updated\": false,\n" +
                "    \"is_download_updated\": false,\n" +
                "    \"is_like_updated\": false,\n" +
                "    \"is_liked\": false,\n" +
                "    \"is_share_updated\": false,\n" +
                "    \"media_base_url\": \"http://18.222.225.148/\",\n" +
                "    \"media_file_size\": 2189419,\n" +
                "    \"media_mime_type\": \".mp4\",\n" +
                "    \"media_mime_type_int\": 111,\n" +
                "    \"media_short_url\": \"openapi/based/video/bestwishes/1/Soniyo - Cover.mp4\",\n" +
                "    \"media_thumbnail_base_url\": \"http://18.222.225.148/\",\n" +
                "    \"media_thumbnail_short_url\": \"openapi/based/image/bestwishes/1/Soniyo - Cover.jpg\",\n" +
                "    \"message\": \"Soniyo -\uD83E\uDD17\uD83D\uDC96\uD83E\uDD14 Cover \",\n" +
                "    \"music_album_name\": \"Original music - Soniyo - Cover\",\n" +
                "    \"order_by\": 0,\n" +
                "    \"other_media_url\": [\n" +
                "      {\n" +
                "        \"count_comments\": 100,\n" +
                "        \"count_copies\": 1000,\n" +
                "        \"count_downloads\": 1000,\n" +
                "        \"count_likes\": 100,\n" +
                "        \"count_shares\": 100,\n" +
                "        \"media_base_url\": \"http://192.168.15.231/\",\n" +
                "        \"media_mime_type\": \".jpg\",\n" +
                "        \"media_mime_type_int\": 11,\n" +
                "        \"media_sort_url\": \"openapi/based/image/bestwishes/IMG_0043.JPG\",\n" +
                "        \"media_thumbnail_url\": \"http://192.168.15.231/openapi/based/image/bestwishes/IMG_0043.JPG\",\n" +
                "        \"media_url\": \"http://192.168.15.231/openapi/based/image/bestwishes/IMG_0043.JPG\",\n" +
                "        \"size\": 1000,\n" +
                "        \"type\": 811\n" +
                "      },\n" +
                "      {\n" +
                "        \"count_comments\": 100,\n" +
                "        \"count_copies\": 1000,\n" +
                "        \"count_downloads\": 1000,\n" +
                "        \"count_likes\": 100,\n" +
                "        \"count_shares\": 100,\n" +
                "        \"media_base_url\": \"http://192.168.15.231/\",\n" +
                "        \"media_mime_type\": \".jpg\",\n" +
                "        \"media_mime_type_int\": 11,\n" +
                "        \"media_sort_url\": \"openapi/based/image/bestwishes/IMG_1721.JPG\",\n" +
                "        \"media_thumbnail_url\": \"http://192.168.15.231/openapi/based/image/bestwishes/IMG_1721.JPG\",\n" +
                "        \"media_url\": \"http://192.168.15.231/openapi/based/image/bestwishes/IMG_1721.JPG\",\n" +
                "        \"size\": 1000,\n" +
                "        \"type\": 811\n" +
                "      },\n" +
                "      {\n" +
                "        \"count_comments\": 100,\n" +
                "        \"count_copies\": 1000,\n" +
                "        \"count_downloads\": 1000,\n" +
                "        \"count_likes\": 100,\n" +
                "        \"count_shares\": 100,\n" +
                "        \"media_base_url\": \"http://192.168.15.231/\",\n" +
                "        \"media_mime_type\": \".jpg\",\n" +
                "        \"media_mime_type_int\": 11,\n" +
                "        \"media_sort_url\": \"openapi/based/image/bestwishes/IMG_1737.JPG\",\n" +
                "        \"media_thumbnail_url\": \"http://192.168.15.231/openapi/based/image/bestwishes/IMG_1737.JPG\",\n" +
                "        \"media_url\": \"http://192.168.15.231/openapi/based/image/bestwishes/IMG_1737.JPG\",\n" +
                "        \"size\": 1000,\n" +
                "        \"type\": 811\n" +
                "      },\n" +
                "      {\n" +
                "        \"count_comments\": 100,\n" +
                "        \"count_copies\": 1000,\n" +
                "        \"count_downloads\": 1000,\n" +
                "        \"count_likes\": 100,\n" +
                "        \"count_shares\": 100,\n" +
                "        \"media_base_url\": \"http://192.168.15.231/\",\n" +
                "        \"media_mime_type\": \".jpg\",\n" +
                "        \"media_mime_type_int\": 11,\n" +
                "        \"media_sort_url\": \"openapi/based/image/bestwishes/IMG_1815.JPG\",\n" +
                "        \"media_thumbnail_url\": \"http://192.168.15.231/openapi/based/image/bestwishes/IMG_1815.JPG\",\n" +
                "        \"media_url\": \"http://192.168.15.231/openapi/based/image/bestwishes/IMG_1815.JPG\",\n" +
                "        \"size\": 1000,\n" +
                "        \"type\": 811\n" +
                "      }\n" +
                "    ],\n" +
                "    \"publisher_for_what\": \"For just fun!!\",\n" +
                "    \"publisher_name\": \"Snappily\",\n" +
                "    \"status\": 1,\n" +
                "    \"time_stamp\": 0,\n" +
                "    \"to_scroll\": 0,\n" +
                "    \"type\": 1115,\n" +
                "    \"width\": 640\n" +
                "  },\n" +
                "  {\n" +
                "    \"_id\": 63,\n" +
                "    \"count_comments\": 0,\n" +
                "    \"count_copies\": 0,\n" +
                "    \"count_downloads\": 0,\n" +
                "    \"count_likes\": 0,\n" +
                "    \"count_shares\": 0,\n" +
                "    \"data\": \"Data\",\n" +
                "    \"date\": \"Aug 1, 2019 11:36:12 AM\",\n" +
                "    \"height\": 360,\n" +
                "    \"is_comment_updated\": false,\n" +
                "    \"is_download_updated\": false,\n" +
                "    \"is_like_updated\": false,\n" +
                "    \"is_liked\": false,\n" +
                "    \"is_share_updated\": false,\n" +
                "    \"media_base_url\": \"http://18.222.225.148/\",\n" +
                "    \"media_file_size\": 2302462,\n" +
                "    \"media_mime_type\": \".mp4\",\n" +
                "    \"media_mime_type_int\": 111,\n" +
                "    \"media_short_url\": \"openapi/based/video/bestwishes/1/Miss You Status.mp4\",\n" +
                "    \"media_thumbnail_base_url\": \"http://18.222.225.148/\",\n" +
                "    \"media_thumbnail_short_url\": \"openapi/based/image/bestwishes/1/Miss You Status.jpg\",\n" +
                "    \"message\": \"Miss You Status \",\n" +
                "    \"music_album_name\": \"Original music - Miss You Status\",\n" +
                "    \"order_by\": 0,\n" +
                "    \"other_media_url\": [\n" +
                "      {\n" +
                "        \"count_comments\": 100,\n" +
                "        \"count_copies\": 1000,\n" +
                "        \"count_downloads\": 1000,\n" +
                "        \"count_likes\": 100,\n" +
                "        \"count_shares\": 100,\n" +
                "        \"media_base_url\": \"http://192.168.15.231/\",\n" +
                "        \"media_mime_type\": \".jpg\",\n" +
                "        \"media_mime_type_int\": 11,\n" +
                "        \"media_sort_url\": \"openapi/based/image/bestwishes/IMG_0043.JPG\",\n" +
                "        \"media_thumbnail_url\": \"http://192.168.15.231/openapi/based/image/bestwishes/IMG_0043.JPG\",\n" +
                "        \"media_url\": \"http://192.168.15.231/openapi/based/image/bestwishes/IMG_0043.JPG\",\n" +
                "        \"size\": 1000,\n" +
                "        \"type\": 811\n" +
                "      },\n" +
                "      {\n" +
                "        \"count_comments\": 100,\n" +
                "        \"count_copies\": 1000,\n" +
                "        \"count_downloads\": 1000,\n" +
                "        \"count_likes\": 100,\n" +
                "        \"count_shares\": 100,\n" +
                "        \"media_base_url\": \"http://192.168.15.231/\",\n" +
                "        \"media_mime_type\": \".jpg\",\n" +
                "        \"media_mime_type_int\": 11,\n" +
                "        \"media_sort_url\": \"openapi/based/image/bestwishes/IMG_1721.JPG\",\n" +
                "        \"media_thumbnail_url\": \"http://192.168.15.231/openapi/based/image/bestwishes/IMG_1721.JPG\",\n" +
                "        \"media_url\": \"http://192.168.15.231/openapi/based/image/bestwishes/IMG_1721.JPG\",\n" +
                "        \"size\": 1000,\n" +
                "        \"type\": 811\n" +
                "      },\n" +
                "      {\n" +
                "        \"count_comments\": 100,\n" +
                "        \"count_copies\": 1000,\n" +
                "        \"count_downloads\": 1000,\n" +
                "        \"count_likes\": 100,\n" +
                "        \"count_shares\": 100,\n" +
                "        \"media_base_url\": \"http://192.168.15.231/\",\n" +
                "        \"media_mime_type\": \".jpg\",\n" +
                "        \"media_mime_type_int\": 11,\n" +
                "        \"media_sort_url\": \"openapi/based/image/bestwishes/IMG_1737.JPG\",\n" +
                "        \"media_thumbnail_url\": \"http://192.168.15.231/openapi/based/image/bestwishes/IMG_1737.JPG\",\n" +
                "        \"media_url\": \"http://192.168.15.231/openapi/based/image/bestwishes/IMG_1737.JPG\",\n" +
                "        \"size\": 1000,\n" +
                "        \"type\": 811\n" +
                "      },\n" +
                "      {\n" +
                "        \"count_comments\": 100,\n" +
                "        \"count_copies\": 1000,\n" +
                "        \"count_downloads\": 1000,\n" +
                "        \"count_likes\": 100,\n" +
                "        \"count_shares\": 100,\n" +
                "        \"media_base_url\": \"http://192.168.15.231/\",\n" +
                "        \"media_mime_type\": \".jpg\",\n" +
                "        \"media_mime_type_int\": 11,\n" +
                "        \"media_sort_url\": \"openapi/based/image/bestwishes/IMG_1815.JPG\",\n" +
                "        \"media_thumbnail_url\": \"http://192.168.15.231/openapi/based/image/bestwishes/IMG_1815.JPG\",\n" +
                "        \"media_url\": \"http://192.168.15.231/openapi/based/image/bestwishes/IMG_1815.JPG\",\n" +
                "        \"size\": 1000,\n" +
                "        \"type\": 811\n" +
                "      }\n" +
                "    ],\n" +
                "    \"publisher_for_what\": \"For just fun!!\",\n" +
                "    \"publisher_name\": \"Snappily\",\n" +
                "    \"status\": 1,\n" +
                "    \"time_stamp\": 0,\n" +
                "    \"to_scroll\": 0,\n" +
                "    \"type\": 1115,\n" +
                "    \"width\": 640\n" +
                "  },\n" +
                "  {\n" +
                "    \"_id\": 0,\n" +
                "    \"count_comments\": 0,\n" +
                "    \"count_copies\": 0,\n" +
                "    \"count_downloads\": 0,\n" +
                "    \"count_likes\": 0,\n" +
                "    \"count_shares\": 0,\n" +
                "    \"height\": 0,\n" +
                "    \"is_comment_updated\": false,\n" +
                "    \"is_download_updated\": false,\n" +
                "    \"is_like_updated\": false,\n" +
                "    \"is_liked\": false,\n" +
                "    \"is_share_updated\": false,\n" +
                "    \"media_file_size\": 0,\n" +
                "    \"media_mime_type_int\": 0,\n" +
                "    \"order_by\": 0,\n" +
                "    \"other_media_url\": [\n" +
                "      {\n" +
                "        \"count_comments\": 100,\n" +
                "        \"count_copies\": 1000,\n" +
                "        \"count_downloads\": 1000,\n" +
                "        \"count_likes\": 100,\n" +
                "        \"count_shares\": 100,\n" +
                "        \"media_base_url\": \"http://192.168.15.231/\",\n" +
                "        \"media_mime_type\": \".jpg\",\n" +
                "        \"media_mime_type_int\": 11,\n" +
                "        \"media_sort_url\": \"openapi/based/image/bestwishes/IMG_0043.JPG\",\n" +
                "        \"media_thumbnail_url\": \"http://192.168.15.231/openapi/based/image/bestwishes/IMG_0043.JPG\",\n" +
                "        \"media_url\": \"http://192.168.15.231/openapi/based/image/bestwishes/IMG_0043.JPG\",\n" +
                "        \"size\": 1000,\n" +
                "        \"type\": 811\n" +
                "      },\n" +
                "      {\n" +
                "        \"count_comments\": 100,\n" +
                "        \"count_copies\": 1000,\n" +
                "        \"count_downloads\": 1000,\n" +
                "        \"count_likes\": 100,\n" +
                "        \"count_shares\": 100,\n" +
                "        \"media_base_url\": \"http://192.168.15.231/\",\n" +
                "        \"media_mime_type\": \".jpg\",\n" +
                "        \"media_mime_type_int\": 11,\n" +
                "        \"media_sort_url\": \"openapi/based/image/bestwishes/IMG_1721.JPG\",\n" +
                "        \"media_thumbnail_url\": \"http://192.168.15.231/openapi/based/image/bestwishes/IMG_1721.JPG\",\n" +
                "        \"media_url\": \"http://192.168.15.231/openapi/based/image/bestwishes/IMG_1721.JPG\",\n" +
                "        \"size\": 1000,\n" +
                "        \"type\": 811\n" +
                "      },\n" +
                "      {\n" +
                "        \"count_comments\": 100,\n" +
                "        \"count_copies\": 1000,\n" +
                "        \"count_downloads\": 1000,\n" +
                "        \"count_likes\": 100,\n" +
                "        \"count_shares\": 100,\n" +
                "        \"media_base_url\": \"http://192.168.15.231/\",\n" +
                "        \"media_mime_type\": \".jpg\",\n" +
                "        \"media_mime_type_int\": 11,\n" +
                "        \"media_sort_url\": \"openapi/based/image/bestwishes/IMG_1737.JPG\",\n" +
                "        \"media_thumbnail_url\": \"http://192.168.15.231/openapi/based/image/bestwishes/IMG_1737.JPG\",\n" +
                "        \"media_url\": \"http://192.168.15.231/openapi/based/image/bestwishes/IMG_1737.JPG\",\n" +
                "        \"size\": 1000,\n" +
                "        \"type\": 811\n" +
                "      },\n" +
                "      {\n" +
                "        \"count_comments\": 100,\n" +
                "        \"count_copies\": 1000,\n" +
                "        \"count_downloads\": 1000,\n" +
                "        \"count_likes\": 100,\n" +
                "        \"count_shares\": 100,\n" +
                "        \"media_base_url\": \"http://192.168.15.231/\",\n" +
                "        \"media_mime_type\": \".jpg\",\n" +
                "        \"media_mime_type_int\": 11,\n" +
                "        \"media_sort_url\": \"openapi/based/image/bestwishes/IMG_1815.JPG\",\n" +
                "        \"media_thumbnail_url\": \"http://192.168.15.231/openapi/based/image/bestwishes/IMG_1815.JPG\",\n" +
                "        \"media_url\": \"http://192.168.15.231/openapi/based/image/bestwishes/IMG_1815.JPG\",\n" +
                "        \"size\": 1000,\n" +
                "        \"type\": 811\n" +
                "      }\n" +
                "    ],\n" +
                "    \"status\": 0,\n" +
                "    \"time_stamp\": 0,\n" +
                "    \"to_scroll\": 0,\n" +
                "    \"type\": 1124,\n" +
                "    \"width\": 0\n" +
                "  },\n" +
                "  {\n" +
                "    \"_id\": 72,\n" +
                "    \"count_comments\": 0,\n" +
                "    \"count_copies\": 0,\n" +
                "    \"count_downloads\": 0,\n" +
                "    \"count_likes\": 0,\n" +
                "    \"count_shares\": 0,\n" +
                "    \"data\": \"Data\",\n" +
                "    \"date\": \"Aug 1, 2019 11:36:19 AM\",\n" +
                "    \"height\": 352,\n" +
                "    \"is_comment_updated\": false,\n" +
                "    \"is_download_updated\": false,\n" +
                "    \"is_like_updated\": false,\n" +
                "    \"is_liked\": false,\n" +
                "    \"is_share_updated\": false,\n" +
                "    \"media_base_url\": \"http://18.222.225.148/\",\n" +
                "    \"media_file_size\": 2038687,\n" +
                "    \"media_mime_type\": \".mp4\",\n" +
                "    \"media_mime_type_int\": 111,\n" +
                "    \"media_short_url\": \"openapi/based/video/bestwishes/1/Shayari For Boys.mp4\",\n" +
                "    \"media_thumbnail_base_url\": \"http://18.222.225.148/\",\n" +
                "    \"media_thumbnail_short_url\": \"openapi/based/image/bestwishes/1/Shayari For Boys.jpg\",\n" +
                "    \"message\": \"Shayari\uD83D\uDE07\uD83D\uDC95\uD83D\uDC93 For\uD83D\uDE00 Boys \",\n" +
                "    \"music_album_name\": \"Original music - Shayari For Boys\",\n" +
                "    \"order_by\": 0,\n" +
                "    \"other_media_url\": [\n" +
                "      {\n" +
                "        \"count_comments\": 100,\n" +
                "        \"count_copies\": 1000,\n" +
                "        \"count_downloads\": 1000,\n" +
                "        \"count_likes\": 100,\n" +
                "        \"count_shares\": 100,\n" +
                "        \"media_base_url\": \"http://192.168.15.231/\",\n" +
                "        \"media_mime_type\": \".jpg\",\n" +
                "        \"media_mime_type_int\": 11,\n" +
                "        \"media_sort_url\": \"openapi/based/image/bestwishes/IMG_0043.JPG\",\n" +
                "        \"media_thumbnail_url\": \"http://192.168.15.231/openapi/based/image/bestwishes/IMG_0043.JPG\",\n" +
                "        \"media_url\": \"http://192.168.15.231/openapi/based/image/bestwishes/IMG_0043.JPG\",\n" +
                "        \"size\": 1000,\n" +
                "        \"type\": 811\n" +
                "      },\n" +
                "      {\n" +
                "        \"count_comments\": 100,\n" +
                "        \"count_copies\": 1000,\n" +
                "        \"count_downloads\": 1000,\n" +
                "        \"count_likes\": 100,\n" +
                "        \"count_shares\": 100,\n" +
                "        \"media_base_url\": \"http://192.168.15.231/\",\n" +
                "        \"media_mime_type\": \".jpg\",\n" +
                "        \"media_mime_type_int\": 11,\n" +
                "        \"media_sort_url\": \"openapi/based/image/bestwishes/IMG_1721.JPG\",\n" +
                "        \"media_thumbnail_url\": \"http://192.168.15.231/openapi/based/image/bestwishes/IMG_1721.JPG\",\n" +
                "        \"media_url\": \"http://192.168.15.231/openapi/based/image/bestwishes/IMG_1721.JPG\",\n" +
                "        \"size\": 1000,\n" +
                "        \"type\": 811\n" +
                "      },\n" +
                "      {\n" +
                "        \"count_comments\": 100,\n" +
                "        \"count_copies\": 1000,\n" +
                "        \"count_downloads\": 1000,\n" +
                "        \"count_likes\": 100,\n" +
                "        \"count_shares\": 100,\n" +
                "        \"media_base_url\": \"http://192.168.15.231/\",\n" +
                "        \"media_mime_type\": \".jpg\",\n" +
                "        \"media_mime_type_int\": 11,\n" +
                "        \"media_sort_url\": \"openapi/based/image/bestwishes/IMG_1737.JPG\",\n" +
                "        \"media_thumbnail_url\": \"http://192.168.15.231/openapi/based/image/bestwishes/IMG_1737.JPG\",\n" +
                "        \"media_url\": \"http://192.168.15.231/openapi/based/image/bestwishes/IMG_1737.JPG\",\n" +
                "        \"size\": 1000,\n" +
                "        \"type\": 811\n" +
                "      },\n" +
                "      {\n" +
                "        \"count_comments\": 100,\n" +
                "        \"count_copies\": 1000,\n" +
                "        \"count_downloads\": 1000,\n" +
                "        \"count_likes\": 100,\n" +
                "        \"count_shares\": 100,\n" +
                "        \"media_base_url\": \"http://192.168.15.231/\",\n" +
                "        \"media_mime_type\": \".jpg\",\n" +
                "        \"media_mime_type_int\": 11,\n" +
                "        \"media_sort_url\": \"openapi/based/image/bestwishes/IMG_1815.JPG\",\n" +
                "        \"media_thumbnail_url\": \"http://192.168.15.231/openapi/based/image/bestwishes/IMG_1815.JPG\",\n" +
                "        \"media_url\": \"http://192.168.15.231/openapi/based/image/bestwishes/IMG_1815.JPG\",\n" +
                "        \"size\": 1000,\n" +
                "        \"type\": 811\n" +
                "      }\n" +
                "    ],\n" +
                "    \"publisher_for_what\": \"For just fun!!\",\n" +
                "    \"publisher_name\": \"Snappily\",\n" +
                "    \"status\": 1,\n" +
                "    \"time_stamp\": 0,\n" +
                "    \"to_scroll\": 0,\n" +
                "    \"type\": 1115,\n" +
                "    \"width\": 640\n" +
                "  },\n" +
                "  {\n" +
                "    \"_id\": 4,\n" +
                "    \"count_comments\": 0,\n" +
                "    \"count_copies\": 0,\n" +
                "    \"count_downloads\": 0,\n" +
                "    \"count_likes\": 0,\n" +
                "    \"count_shares\": 0,\n" +
                "    \"data\": \"Data\",\n" +
                "    \"date\": \"Aug 1, 2019 11:35:19 AM\",\n" +
                "    \"height\": 480,\n" +
                "    \"is_comment_updated\": false,\n" +
                "    \"is_download_updated\": false,\n" +
                "    \"is_like_updated\": false,\n" +
                "    \"is_liked\": false,\n" +
                "    \"is_share_updated\": false,\n" +
                "    \"media_base_url\": \"http://18.222.225.148/\",\n" +
                "    \"media_file_size\": 8307076,\n" +
                "    \"media_mime_type\": \".mp4\",\n" +
                "    \"media_mime_type_int\": 111,\n" +
                "    \"media_short_url\": \"openapi/based/video/bestwishes/1/aVaDZ5yk8F_VIDEO_Yeh Mumkin To Nahi.mp4\",\n" +
                "    \"media_thumbnail_base_url\": \"http://18.222.225.148/\",\n" +
                "    \"media_thumbnail_short_url\": \"openapi/based/image/bestwishes/1/aVaDZ5yk8F_VIDEO_Yeh Mumkin To Nahi.jpg\",\n" +
                "    \"message\": \"Yeh Mumkin\uD83D\uDE07\uD83D\uDC95\uD83D\uDC93 To Nahi \",\n" +
                "    \"music_album_name\": \"Original music - Yeh Mumkin To Nahi\",\n" +
                "    \"order_by\": 0,\n" +
                "    \"other_media_url\": [\n" +
                "      {\n" +
                "        \"count_comments\": 100,\n" +
                "        \"count_copies\": 1000,\n" +
                "        \"count_downloads\": 1000,\n" +
                "        \"count_likes\": 100,\n" +
                "        \"count_shares\": 100,\n" +
                "        \"media_base_url\": \"http://192.168.15.231/\",\n" +
                "        \"media_mime_type\": \".jpg\",\n" +
                "        \"media_mime_type_int\": 11,\n" +
                "        \"media_sort_url\": \"openapi/based/image/bestwishes/IMG_0043.JPG\",\n" +
                "        \"media_thumbnail_url\": \"http://192.168.15.231/openapi/based/image/bestwishes/IMG_0043.JPG\",\n" +
                "        \"media_url\": \"http://192.168.15.231/openapi/based/image/bestwishes/IMG_0043.JPG\",\n" +
                "        \"size\": 1000,\n" +
                "        \"type\": 811\n" +
                "      },\n" +
                "      {\n" +
                "        \"count_comments\": 100,\n" +
                "        \"count_copies\": 1000,\n" +
                "        \"count_downloads\": 1000,\n" +
                "        \"count_likes\": 100,\n" +
                "        \"count_shares\": 100,\n" +
                "        \"media_base_url\": \"http://192.168.15.231/\",\n" +
                "        \"media_mime_type\": \".jpg\",\n" +
                "        \"media_mime_type_int\": 11,\n" +
                "        \"media_sort_url\": \"openapi/based/image/bestwishes/IMG_1721.JPG\",\n" +
                "        \"media_thumbnail_url\": \"http://192.168.15.231/openapi/based/image/bestwishes/IMG_1721.JPG\",\n" +
                "        \"media_url\": \"http://192.168.15.231/openapi/based/image/bestwishes/IMG_1721.JPG\",\n" +
                "        \"size\": 1000,\n" +
                "        \"type\": 811\n" +
                "      },\n" +
                "      {\n" +
                "        \"count_comments\": 100,\n" +
                "        \"count_copies\": 1000,\n" +
                "        \"count_downloads\": 1000,\n" +
                "        \"count_likes\": 100,\n" +
                "        \"count_shares\": 100,\n" +
                "        \"media_base_url\": \"http://192.168.15.231/\",\n" +
                "        \"media_mime_type\": \".jpg\",\n" +
                "        \"media_mime_type_int\": 11,\n" +
                "        \"media_sort_url\": \"openapi/based/image/bestwishes/IMG_1737.JPG\",\n" +
                "        \"media_thumbnail_url\": \"http://192.168.15.231/openapi/based/image/bestwishes/IMG_1737.JPG\",\n" +
                "        \"media_url\": \"http://192.168.15.231/openapi/based/image/bestwishes/IMG_1737.JPG\",\n" +
                "        \"size\": 1000,\n" +
                "        \"type\": 811\n" +
                "      },\n" +
                "      {\n" +
                "        \"count_comments\": 100,\n" +
                "        \"count_copies\": 1000,\n" +
                "        \"count_downloads\": 1000,\n" +
                "        \"count_likes\": 100,\n" +
                "        \"count_shares\": 100,\n" +
                "        \"media_base_url\": \"http://192.168.15.231/\",\n" +
                "        \"media_mime_type\": \".jpg\",\n" +
                "        \"media_mime_type_int\": 11,\n" +
                "        \"media_sort_url\": \"openapi/based/image/bestwishes/IMG_1815.JPG\",\n" +
                "        \"media_thumbnail_url\": \"http://192.168.15.231/openapi/based/image/bestwishes/IMG_1815.JPG\",\n" +
                "        \"media_url\": \"http://192.168.15.231/openapi/based/image/bestwishes/IMG_1815.JPG\",\n" +
                "        \"size\": 1000,\n" +
                "        \"type\": 811\n" +
                "      }\n" +
                "    ],\n" +
                "    \"publisher_for_what\": \"For just fun!!\",\n" +
                "    \"publisher_name\": \"Snappily\",\n" +
                "    \"status\": 1,\n" +
                "    \"time_stamp\": 0,\n" +
                "    \"to_scroll\": 0,\n" +
                "    \"type\": 1115,\n" +
                "    \"width\": 856\n" +
                "  },\n" +
                "  {\n" +
                "    \"_id\": 85,\n" +
                "    \"count_comments\": 0,\n" +
                "    \"count_copies\": 0,\n" +
                "    \"count_downloads\": 0,\n" +
                "    \"count_likes\": 0,\n" +
                "    \"count_shares\": 0,\n" +
                "    \"data\": \"Data\",\n" +
                "    \"date\": \"Aug 1, 2019 11:36:31 AM\",\n" +
                "    \"height\": 360,\n" +
                "    \"is_comment_updated\": false,\n" +
                "    \"is_download_updated\": false,\n" +
                "    \"is_like_updated\": false,\n" +
                "    \"is_liked\": false,\n" +
                "    \"is_share_updated\": false,\n" +
                "    \"media_base_url\": \"http://18.222.225.148/\",\n" +
                "    \"media_file_size\": 1662899,\n" +
                "    \"media_mime_type\": \".mp4\",\n" +
                "    \"media_mime_type_int\": 111,\n" +
                "    \"media_short_url\": \"openapi/based/video/bestwishes/1/Teri Muskurahat Hai.mp4\",\n" +
                "    \"media_thumbnail_base_url\": \"http://18.222.225.148/\",\n" +
                "    \"media_thumbnail_short_url\": \"openapi/based/image/bestwishes/1/Teri Muskurahat Hai.jpg\",\n" +
                "    \"message\": \"Teri\uD83D\uDE0E Muskurahat Hai\uD83D\uDE00 \",\n" +
                "    \"music_album_name\": \"Original music - Teri Muskurahat Hai\",\n" +
                "    \"order_by\": 0,\n" +
                "    \"other_media_url\": [\n" +
                "      {\n" +
                "        \"count_comments\": 100,\n" +
                "        \"count_copies\": 1000,\n" +
                "        \"count_downloads\": 1000,\n" +
                "        \"count_likes\": 100,\n" +
                "        \"count_shares\": 100,\n" +
                "        \"media_base_url\": \"http://192.168.15.231/\",\n" +
                "        \"media_mime_type\": \".jpg\",\n" +
                "        \"media_mime_type_int\": 11,\n" +
                "        \"media_sort_url\": \"openapi/based/image/bestwishes/IMG_0043.JPG\",\n" +
                "        \"media_thumbnail_url\": \"http://192.168.15.231/openapi/based/image/bestwishes/IMG_0043.JPG\",\n" +
                "        \"media_url\": \"http://192.168.15.231/openapi/based/image/bestwishes/IMG_0043.JPG\",\n" +
                "        \"size\": 1000,\n" +
                "        \"type\": 811\n" +
                "      },\n" +
                "      {\n" +
                "        \"count_comments\": 100,\n" +
                "        \"count_copies\": 1000,\n" +
                "        \"count_downloads\": 1000,\n" +
                "        \"count_likes\": 100,\n" +
                "        \"count_shares\": 100,\n" +
                "        \"media_base_url\": \"http://192.168.15.231/\",\n" +
                "        \"media_mime_type\": \".jpg\",\n" +
                "        \"media_mime_type_int\": 11,\n" +
                "        \"media_sort_url\": \"openapi/based/image/bestwishes/IMG_1721.JPG\",\n" +
                "        \"media_thumbnail_url\": \"http://192.168.15.231/openapi/based/image/bestwishes/IMG_1721.JPG\",\n" +
                "        \"media_url\": \"http://192.168.15.231/openapi/based/image/bestwishes/IMG_1721.JPG\",\n" +
                "        \"size\": 1000,\n" +
                "        \"type\": 811\n" +
                "      },\n" +
                "      {\n" +
                "        \"count_comments\": 100,\n" +
                "        \"count_copies\": 1000,\n" +
                "        \"count_downloads\": 1000,\n" +
                "        \"count_likes\": 100,\n" +
                "        \"count_shares\": 100,\n" +
                "        \"media_base_url\": \"http://192.168.15.231/\",\n" +
                "        \"media_mime_type\": \".jpg\",\n" +
                "        \"media_mime_type_int\": 11,\n" +
                "        \"media_sort_url\": \"openapi/based/image/bestwishes/IMG_1737.JPG\",\n" +
                "        \"media_thumbnail_url\": \"http://192.168.15.231/openapi/based/image/bestwishes/IMG_1737.JPG\",\n" +
                "        \"media_url\": \"http://192.168.15.231/openapi/based/image/bestwishes/IMG_1737.JPG\",\n" +
                "        \"size\": 1000,\n" +
                "        \"type\": 811\n" +
                "      },\n" +
                "      {\n" +
                "        \"count_comments\": 100,\n" +
                "        \"count_copies\": 1000,\n" +
                "        \"count_downloads\": 1000,\n" +
                "        \"count_likes\": 100,\n" +
                "        \"count_shares\": 100,\n" +
                "        \"media_base_url\": \"http://192.168.15.231/\",\n" +
                "        \"media_mime_type\": \".jpg\",\n" +
                "        \"media_mime_type_int\": 11,\n" +
                "        \"media_sort_url\": \"openapi/based/image/bestwishes/IMG_1815.JPG\",\n" +
                "        \"media_thumbnail_url\": \"http://192.168.15.231/openapi/based/image/bestwishes/IMG_1815.JPG\",\n" +
                "        \"media_url\": \"http://192.168.15.231/openapi/based/image/bestwishes/IMG_1815.JPG\",\n" +
                "        \"size\": 1000,\n" +
                "        \"type\": 811\n" +
                "      }\n" +
                "    ],\n" +
                "    \"publisher_for_what\": \"For just fun!!\",\n" +
                "    \"publisher_name\": \"Snappily\",\n" +
                "    \"status\": 1,\n" +
                "    \"time_stamp\": 0,\n" +
                "    \"to_scroll\": 0,\n" +
                "    \"type\": 1115,\n" +
                "    \"width\": 640\n" +
                "  }\n" +
                "]');");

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
