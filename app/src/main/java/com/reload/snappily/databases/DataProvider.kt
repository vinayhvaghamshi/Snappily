package com.reload.snappily.databases

import ai.api.model.AIResponse
import android.annotation.SuppressLint
import android.content.ContentValues
import android.database.Cursor
import android.database.sqlite.SQLiteDatabase
import android.util.Log
import com.google.gson.Gson
import com.reload.snappily.adapters.LiveChatAdapter
import com.reload.snappily.configs.AppConfig
import com.snappily.models.AppDownload
import com.reload.snappily.models.AppMessages
import com.reload.snappily.models.BestWishesPost
import com.reload.snappily.models.GalleryWishesPost
import com.snappily.databases.DatabaseHelper
import com.snappily.utils.DateUtils
import com.snappily.utils.DateUtils.getCurrentTimeSpan
import org.json.JSONArray
import com.google.gson.reflect.TypeToken


/*
 * Created by Administer on 24 December 2018.
 *
 * Copyright (C) 2018 Reload Incursor!!.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

class DataProvider {
    companion object {
        var ListOfMessages = ArrayList<AppMessages>()

        var ListOfDownloads = ArrayList<AppDownload>()

        lateinit var key_from_remote_jid: String
        lateinit var key_from_remote_jid_name: String

        private lateinit var mThisUpdateListener: OnDatabaseUpdatedListener

        @SuppressLint("StaticFieldLeak")
        private var ourInstance: DataProvider? = null

        @Synchronized
        fun getInstance(): DataProvider {
            if (ourInstance == null) {
                ourInstance = DataProvider()
            }
            return ourInstance as DataProvider
        }
    }

    fun clearDataProvider() {
        ListOfMessages.clear()
    }

    fun setUpDataProvider() {
        clearDataProvider()
        getDatabaseHelper()
    }

    private var cursor: Cursor? = null
    private val hashTag: String? = "DataProvider"

    @SuppressLint("Recycle")
    private fun getDatabaseHelper() {
        objDatabaseHelper()

        try {
            val sql = "SELECT * FROM messages WHERE key_remote_jid=='$key_from_remote_jid'"

            @SuppressLint("Recycle")
            cursor = uMyDatabase.rawQuery(sql, null)
            if (cursor!!.count == 0) {
                Log.d(hashTag, "No record found from @MESSAGES")
            } else {
                while (cursor!!.moveToNext()) {
                    val messageItem = AppMessages()
                    messageItem.key_remote_jid = cursor!!.getString(1)
                    messageItem.key_from_me = cursor!!.getInt(2)
                    messageItem.key_id = cursor!!.getString(3)
                    messageItem.status = cursor!!.getInt(4)
                    messageItem.needs_push = cursor!!.getInt(5)
                    messageItem.data = cursor!!.getString(6)
                    messageItem.message = cursor!!.getString(7)
                    messageItem.speak = cursor!!.getString(8)
                    messageItem.other_media_url_for_message = cursor!!.getString(9)

                    try {
                        val otherMediaUrlForMessage = ArrayList<AppMessages.OtherMediaUrlForMessage>()

                        val jsonArray = JSONArray(messageItem.other_media_url_for_message)
                        for (i in 0 until jsonArray.length()) {
                            val mediaUrlForMessage = AppMessages.OtherMediaUrlForMessage()
                            val jsonObject = jsonArray.getJSONObject(i)
                            mediaUrlForMessage.media_url = jsonObject.getString("media_url")
                            mediaUrlForMessage.media_base_url = jsonObject.getString("media_base_url")
                            mediaUrlForMessage.media_sort_url = jsonObject.getString("media_sort_url")
                            mediaUrlForMessage.media_thumbnail_url = jsonObject.getString("media_thumbnail_url")
                            mediaUrlForMessage.media_mime_type = jsonObject.getString("media_mime_type")
                            mediaUrlForMessage.media_mime_type_int = jsonObject.getInt("media_mime_type_int")
                            mediaUrlForMessage.size = jsonObject.getInt("size")
                            mediaUrlForMessage.type = jsonObject.getInt("type")

                            otherMediaUrlForMessage.add(mediaUrlForMessage)
                        }
                        messageItem.otherMediaUrlForMessage = otherMediaUrlForMessage

                    } catch (e: Exception) {
                        val otherMediaUrlForMessage = ArrayList<AppMessages.OtherMediaUrlForMessage>()

                        val mediaUrlForMessage = AppMessages.OtherMediaUrlForMessage()
                        mediaUrlForMessage.media_url = "media_url"
                        mediaUrlForMessage.media_base_url = "media_base_url"
                        mediaUrlForMessage.media_sort_url = "media_sort_url"
                        mediaUrlForMessage.media_thumbnail_url = "media_thumbnail_url"
                        mediaUrlForMessage.media_mime_type = "media_mime_type"
                        mediaUrlForMessage.media_mime_type_int = 0
                        mediaUrlForMessage.size = 201
                        mediaUrlForMessage.type = AppConfig.message_for_multiple_picture_western_item_ads
                        otherMediaUrlForMessage.add(mediaUrlForMessage)

                        messageItem.otherMediaUrlForMessage = otherMediaUrlForMessage

                        e.printStackTrace()
                    }

                    messageItem.media_url = cursor!!.getString(10)
                    messageItem.media_base_url = cursor!!.getString(11)
                    messageItem.media_sort_url = cursor!!.getString(12)
                    messageItem.media_thumbnail_url = cursor!!.getString(13)
                    messageItem.media_mime_type = cursor!!.getString(14)
                    messageItem.media_mime_type_int = cursor!!.getInt(15)
                    messageItem.size = cursor!!.getInt(16)
                    messageItem.timestamp = cursor!!.getString(17)
                    messageItem.place_id = cursor!!.getString(18)
                    messageItem.latitude = cursor!!.getDouble(19)
                    messageItem.longitude = cursor!!.getDouble(20)
                    messageItem.type = cursor!!.getInt(21)

//                Log.d(hashTag, messageItem.data + " AND " + cursor!!.getString(4))
                    ListOfMessages.add(messageItem)
                }
            }
        } finally {
            cursor!!.close()
        }
    }

    fun sendMessageRemote(key_from_remote_jid: String, message: String, messageItem: AppMessages, ListOfMessages: ArrayList<AppMessages>) {
        try {
            addToLiveChatNewMessage(ListOfMessages, messageItem)
        } catch (ex: Exception) {
            ex.printStackTrace()
        }
    }

    private lateinit var uMyDatabase: SQLiteDatabase

    private fun objDatabaseHelper() {
        val mDatabaseHelper = DatabaseHelper.mInstance

        uMyDatabase = mDatabaseHelper!!.writableDatabase
    }

    private fun addToDatabaseNewMessage(messageItem: AppMessages) {
        objDatabaseHelper()
        val row = ContentValues()
        row.put(AppConfig.key_remote_jid, messageItem.key_remote_jid)
        row.put(AppConfig.key_from_me, messageItem.key_from_me)
        row.put(AppConfig.key_id, messageItem.key_id)
        row.put(AppConfig.status, messageItem.status)
        row.put(AppConfig.needs_push, messageItem.needs_push)

        row.put(AppConfig.data, messageItem.data)
        row.put(AppConfig.message, messageItem.message)
        row.put(AppConfig.speak, messageItem.speak)
        row.put(AppConfig.other_media_url_for_message, messageItem.other_media_url_for_message)

        row.put(AppConfig.media_url, messageItem.media_url)
        row.put(AppConfig.media_base_url, messageItem.media_base_url)
        row.put(AppConfig.media_sort_url, messageItem.media_sort_url)
        row.put(AppConfig.media_mime_type, messageItem.media_mime_type)
        row.put(AppConfig.media_thumbnail_url, messageItem.media_thumbnail_url)
        row.put(AppConfig.media_mime_type_int, messageItem.media_mime_type_int)
        row.put(AppConfig.size, messageItem.size)

        row.put(AppConfig.timestamp, messageItem.timestamp)
        row.put(AppConfig.place_id, messageItem.place_id)
        row.put(AppConfig.latitude, messageItem.latitude)
        row.put(AppConfig.longitude, messageItem.longitude)

        row.put(AppConfig.type, messageItem.type)
        uMyDatabase.insert("messages", null, row)

        Log.d(hashTag, "Record has been inserted @messages")
    }

    interface OnDatabaseUpdatedListener {
        fun onDatabaseUpdated(position: Int)
    }

    fun setOnDatabaseUpdatedListener(mUpdateListener: OnDatabaseUpdatedListener) {
        mThisUpdateListener = mUpdateListener
    }

    private fun addToLiveChatNewMessage(listOfMessages: ArrayList<AppMessages>, messageItem: AppMessages) {
        try {
            val otherMediaUrlForMessage = ArrayList<AppMessages.OtherMediaUrlForMessage>()

            val jsonArray = JSONArray(messageItem.other_media_url_for_message)
            for (i in 0 until jsonArray.length()) {
                val mediaUrlForMessage = AppMessages.OtherMediaUrlForMessage()
                val jsonObject = jsonArray.getJSONObject(i)
                mediaUrlForMessage.media_url = jsonObject.getString("media_url")
                mediaUrlForMessage.media_base_url = jsonObject.getString("media_base_url")
                mediaUrlForMessage.media_sort_url = jsonObject.getString("media_sort_url")
                mediaUrlForMessage.media_thumbnail_url = jsonObject.getString("media_thumbnail_url")
                mediaUrlForMessage.media_mime_type = jsonObject.getString("media_mime_type")
                mediaUrlForMessage.media_mime_type_int = jsonObject.getInt("media_mime_type_int")
                mediaUrlForMessage.size = jsonObject.getInt("size")
                mediaUrlForMessage.type = jsonObject.getInt("type")

                otherMediaUrlForMessage.add(mediaUrlForMessage)
            }
            messageItem.otherMediaUrlForMessage = otherMediaUrlForMessage

        } catch (e: Exception) {
            val otherMediaUrlForMessage = ArrayList<AppMessages.OtherMediaUrlForMessage>()

            val mediaUrlForMessage = AppMessages.OtherMediaUrlForMessage()
            mediaUrlForMessage.media_url = "media_url"
            mediaUrlForMessage.media_base_url = "media_base_url"
            mediaUrlForMessage.media_sort_url = "media_sort_url"
            mediaUrlForMessage.media_thumbnail_url = "media_thumbnail_url"
            mediaUrlForMessage.media_mime_type = "media_mime_type"
            mediaUrlForMessage.media_mime_type_int = 0
            mediaUrlForMessage.size = 201
            mediaUrlForMessage.type = AppConfig.message_for_multiple_picture_western_item_ads
            otherMediaUrlForMessage.add(mediaUrlForMessage)

            messageItem.otherMediaUrlForMessage = otherMediaUrlForMessage

            e.printStackTrace()
        }

        if (!getNewDateTime(messageItem.timestamp, messageItem)) {
            listOfMessages.add(messageItem)
            LiveChatAdapter.ourInstance.notifyDataSetChangedOnUI()
            addToDatabaseNewMessage(messageItem)
        } else {
            val mMsgNewDate = AppMessages()
            mMsgNewDate.key_remote_jid = messageItem.key_remote_jid
            mMsgNewDate.status = AppConfig.message_for_chg_date
            mMsgNewDate.timestamp = messageItem.timestamp
            mMsgNewDate.data = "Chg date"
            mMsgNewDate.type = AppConfig.message_for_chg_date
            listOfMessages.add(mMsgNewDate)
            LiveChatAdapter.ourInstance.notifyDataSetChangedOnUI()
            addToDatabaseNewMessage(mMsgNewDate)

            listOfMessages.add(messageItem)
            LiveChatAdapter.ourInstance.notifyDataSetChangedOnUI()
            addToDatabaseNewMessage(messageItem)
        }
    }

    private fun getNewDateTime(timestamp: String, messageItem: AppMessages): Boolean {
        if (ListOfMessages.size == 0) {
            val mMsgNewDate = AppMessages()
            mMsgNewDate.key_remote_jid = messageItem.key_remote_jid
            mMsgNewDate.status = AppConfig.message_for_ads
            mMsgNewDate.key_from_me = AppConfig.message_for_ads
            mMsgNewDate.timestamp = DateUtils.getCurrentTimeSpan()
            mMsgNewDate.data = "Ads"
            mMsgNewDate.type = AppConfig.message_for_ads
            ListOfMessages.add(mMsgNewDate)

            addToDatabaseNewMessage(mMsgNewDate)

            return true
        } else if (ListOfMessages.size > 1) {
            if (!DateUtils.hasSameDate(ListOfMessages.get(ListOfMessages.size - 1).timestamp + "", timestamp + "")) {
                return true
            } else {
                return false
            }
        } else if (ListOfMessages.size == 100) {
            if (!DateUtils.hasSameDate(ListOfMessages.get(ListOfMessages.size - 2).timestamp + "", ListOfMessages.get(ListOfMessages.size - 1).timestamp + "")) {
                return true
            } else {
                return false
            }
        } else {
            return false
        }
    }

    fun sendMessageAssistant(mFromCHat: String, key_from_jid: String, mTextMessage: String) {
        try {
            val messageItem = AppMessages()
            messageItem.key_remote_jid = key_from_remote_jid
            messageItem.key_from_me = AppConfig.key_send_from_me
            messageItem.key_id = AppConfig.simpleData
            messageItem.status = AppConfig.message_for_text_to
            messageItem.needs_push = 0
            messageItem.data = mTextMessage
            messageItem.timestamp = getCurrentTimeSpan()
            messageItem.type = AppConfig.message_for_text_to

            if (messageItem.key_remote_jid == key_from_jid) {
                addToLiveChatNewMessage(ListOfMessages, messageItem)
//                addToDatabaseNewMessage(messageItem)
            } else {
                addToDatabaseNewMessage(messageItem)
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun putMessageAssistant(key_from_jid: String, response: AIResponse) {
        try {
            val result = response.result
            var reply: String = ""
//            val reply = result.fulfillment.speech

            val messageItem = AppMessages()
            messageItem.key_from_me = AppConfig.key_received_from_me
            messageItem.key_id = AppConfig.simpleData
            messageItem.status = AppConfig.message_for_text_from
            messageItem.needs_push = 0
//            var temp_name = ""

//            val data = ""
            val items = result.fulfillment.speech.split("#")
            for (item in items) {
                reply = reply + "\n" + item
//                println("item = $item")
            }
//            val temp_name = reply
//            messageItem!!.data = "Hhd \n jej"
            messageItem.data = reply.trim()
//            messageItem!!.data = result.fulfillment.speech
            messageItem.timestamp = getCurrentTimeSpan()
            messageItem.type = AppConfig.message_for_text_from

            if (key_from_remote_jid == key_from_jid) {
                messageItem.key_remote_jid = key_from_remote_jid

                addToLiveChatNewMessage(ListOfMessages, messageItem)
//                addToDatabaseNewMessage(messageItem)
            } else {
                messageItem.key_remote_jid = key_from_jid
                addToDatabaseNewMessage(messageItem)
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun addToDatabaseNewDownload(appDownload: AppDownload) {
        objDatabaseHelper()
        val row = ContentValues()
        row.put("publisher_name", appDownload.publisher_name)
        row.put("publisher_for_what", appDownload.publisher_for_what)
        row.put("data", appDownload.data)
        row.put("message", appDownload.message)
        row.put("media_url", appDownload.media_url)
        row.put("media_mime_type", appDownload.media_mime_type)
        row.put("media_mime_type_int", appDownload.media_mime_type_int)
        row.put("time_stamp", appDownload.time_stamp)
        row.put("width", appDownload.width)
        row.put("height", appDownload.height)
        row.put("status", appDownload.status)
        row.put("type", appDownload.type)
        uMyDatabase.insert("download", null, row)

        Log.d(hashTag, "Record has been inserted @download")

        onBottomReachedListener!!.onBottomReached(2)

        /*if (DownloadedFragment.ourInstance == null) {
            Toast.makeText(MainActivity.ourContext, "Error", Toast.LENGTH_LONG).show()
        } else {*/
        // DownloadedFragment.onAttachAllDownloadedPostIntoRecycler()
//        }
    }

    private var onBottomReachedListener: OnBottomReachedListener? = null

    interface OnBottomReachedListener {
        fun onBottomReached(position: Int)
    }

    fun setOnBottomReachedListener(onBottomReachedListener: OnBottomReachedListener) {
        this.onBottomReachedListener = onBottomReachedListener
    }

    fun getOnlyOneBestWishesPostDataRecordToDatabaseHelper(): ArrayList<BestWishesPost.Result> {
        val tempBestWishesPostResults = ArrayList<BestWishesPost.Result>()
        var cursor: Cursor? = null

        objDatabaseHelper()

        try {
            val sql = "SELECT * FROM best_wishes_post_local"
            @SuppressLint("Recycle")
            cursor = uMyDatabase.rawQuery(sql, null)
            if (cursor!!.count == 0) {
                Log.d(hashTag, "No record found from @best_wishes_post_local")
            } else {
                while (cursor!!.moveToNext()) {
                    return Gson().fromJson(cursor!!.getString(2), object : TypeToken<ArrayList<BestWishesPost.Result>>() {
                    }.type)
                }
            }
        } finally {
            cursor!!.close()
        }

        return tempBestWishesPostResults
    }

    fun setOnlyOneBestWishesPostDataRecordToDatabaseHelper(tempBestWishesPostResults: ArrayList<BestWishesPost.Result>) {
        val row = ContentValues()
        row.put("data", Gson().toJson(tempBestWishesPostResults))
        uMyDatabase.update("best_wishes_post_local", row, "data_id = 1", null)
    }

    fun getOnlyOneGalleryWishesPostDataRecordToDatabaseHelper(): ArrayList<GalleryWishesPost.Result> {
        val tempGalleryPostArrayList = ArrayList<GalleryWishesPost.Result>()
        var cursor: Cursor? = null

        objDatabaseHelper()

        try {
            val sql = "SELECT * FROM gallery_wishes_post_local"
            @SuppressLint("Recycle")
            cursor = uMyDatabase.rawQuery(sql, null)
            if (cursor!!.count == 0) {
                Log.d(hashTag, "No record found from @gallery_wishes_post_local")
            } else {
                while (cursor!!.moveToNext()) {
                    return Gson().fromJson(cursor!!.getString(2), object : TypeToken<ArrayList<GalleryWishesPost.Result>>() {
                    }.type)
                }
            }
        } finally {
            cursor!!.close()
        }

        return tempGalleryPostArrayList
    }

    fun setOnlyOneGalleryWishesPostDataRecordToDatabaseHelper(tempGalleryPostArrayList: ArrayList<GalleryWishesPost.Result>) {
        val row = ContentValues()
        row.put("data", Gson().toJson(tempGalleryPostArrayList))
        uMyDatabase.update("gallery_wishes_post_local", row, "data_id = 1", null)
    }

    fun setRecordForBestWishesPostFromDatabaseHelper(appPost: BestWishesPost.Result) {
        objDatabaseHelper()
        try {
            val sql = "SELECT * FROM best_wishes_post WHERE post_id=" + appPost._id
            @SuppressLint("Recycle")
            cursor = uMyDatabase.rawQuery(sql, null)
            if (cursor!!.count == 0) {
                val row = ContentValues()
                row.put("post_id", appPost._id)
                if (appPost.is_liked) {
                    row.put("post_id_value", 1)
                } else {
                    row.put("post_id_value", 0)
                }
                uMyDatabase.insert("best_wishes_post", null, row)
            } else {
                while (cursor!!.moveToNext()) {
                    val row = ContentValues()
                    if (appPost.is_liked) {
                        row.put("post_id_value", 1)
                    } else {
                        row.put("post_id_value", 0)
                    }
                    uMyDatabase.update("best_wishes_post", row, "post_id=" + appPost._id, null)
                }
            }
        } finally {
            cursor!!.close();
        }

    }

    @SuppressLint("UseSparseArrays")
    fun getRecordForBestWishesPostFromDatabaseHelper(): HashMap<Long, Int> {
        val returnHashMap = HashMap<Long, Int>()
        returnHashMap.clear()

        objDatabaseHelper()
        val sql = "SELECT * FROM best_wishes_post"

        try {
            @SuppressLint("Recycle")
            cursor = uMyDatabase.rawQuery(sql, null)
            if (cursor!!.count == 0) {
                Log.d(hashTag, "No record found from @DOWNLOAD")
            } else {
                while (cursor!!.moveToNext()) {
                    returnHashMap[cursor!!.getLong(1)] = cursor!!.getInt(2)
                }
            }
        } finally {
            cursor!!.close()
        }

        return returnHashMap
    }

    fun setRecordForGalleryWishesPostFromDatabaseHelper(result: GalleryWishesPost.Result) {
        objDatabaseHelper()
        try {
            val sql = "SELECT * FROM gallery_wishes_post WHERE post_id=" + result._id
            @SuppressLint("Recycle")
            cursor = uMyDatabase.rawQuery(sql, null)
            if (cursor!!.count == 0) {
                val row = ContentValues()
                row.put("post_id", result._id)
                if (result.is_liked) {
                    row.put("post_id_value", 1)
                } else {
                    row.put("post_id_value", 0)
                }
                uMyDatabase.insert("gallery_wishes_post", null, row)
            } else {
                while (cursor!!.moveToNext()) {
                    val row = ContentValues()
                    if (result.is_liked) {
                        row.put("post_id_value", 1)
                    } else {
                        row.put("post_id_value", 0)
                    }
                    uMyDatabase.update("gallery_wishes_post", row, "post_id=" + result._id, null);
                }
            }
        } finally {
            cursor!!.close();
        }
    }

    @SuppressLint("UseSparseArrays")
    fun getRecordForGalleryWishesPostFromDatabaseHelper(): HashMap<Long, Int> {
        val returnHashMap = HashMap<Long, Int>()
        returnHashMap.clear()

        objDatabaseHelper()
        val sql = "SELECT * FROM gallery_wishes_post"
        var cursor: Cursor? = null
        try {
            @SuppressLint("Recycle")
            cursor = uMyDatabase.rawQuery(sql, null)
            if (cursor!!.count == 0) {
                Log.d(hashTag, "No record found from @DOWNLOAD")
            } else {
                while (cursor!!.moveToNext()) {
                    returnHashMap[cursor!!.getLong(1)] = cursor!!.getInt(2);
                }
            }
        } finally {
            cursor!!.close()
        }

        return returnHashMap
    }

    fun getDataForDownloadedFromDatabaseHelper() {
        objDatabaseHelper()

        try {
            val sql = "SELECT * FROM download ORDER BY _id DESC"

            @SuppressLint("Recycle")
            cursor = uMyDatabase.rawQuery(sql, null)
            if (cursor!!.count == 0) {
                Log.d(hashTag, "No record found from @DOWNLOAD")
                val appDownload = AppDownload()
                appDownload._id = 0
                appDownload.data = ""
                appDownload.type = AppConfig.post_board_downloaded_not_downloaded_any
                ListOfDownloads.add(appDownload)
            } else {
                while (cursor!!.moveToNext()) {
                    val appDownload = AppDownload()
                    appDownload._id = cursor!!.getInt(0)
                    appDownload.publisher_name = cursor!!.getString(1)
                    appDownload.publisher_for_what = cursor!!.getString(2)
                    appDownload.data = cursor!!.getString(3)
                    appDownload.message = cursor!!.getString(4)
                    appDownload.media_url = cursor!!.getString(5)
                    appDownload.media_mime_type = cursor!!.getString(6)
                    appDownload.media_mime_type_int = cursor!!.getInt(7)
                    appDownload.time_stamp = cursor!!.getString(8)
                    appDownload.width = cursor!!.getInt(9)
                    appDownload.height = cursor!!.getInt(10)
                    appDownload.status = cursor!!.getInt(11)
                    appDownload.type = cursor!!.getInt(12)

//                Log.d(hashTag, appDownload.data + " AND " + appDownload.media_url)
                    ListOfDownloads.add(appDownload)
                }
                val appDownload = AppDownload()
                appDownload.data = ""
                appDownload.type = AppConfig.post_board_downloaded_extra_bottom
                ListOfDownloads.add(appDownload)
            }
        } catch (ex: java.lang.Exception) {
            Log.d("Error", ex.message + " and " + ex.toString())
        } finally {
            cursor!!.close()
        }
    }

    fun clearDataForDownloadFromDataProvider() {
        ListOfDownloads.clear()
    }

    fun putMessageAssistant(key_from_jid: String, response: AIResponse, appMessages: AppMessages) {
        try {
            val messageItem = AppMessages()
            messageItem.key_from_me = AppConfig.key_received_from_me
            messageItem.key_id = AppConfig.simpleData
            messageItem.status = appMessages.status
            messageItem.needs_push = 0
            messageItem.data = appMessages.data
            messageItem.message = appMessages.message
            messageItem.speak = appMessages.speak
            messageItem.other_media_url_for_message = appMessages.other_media_url_for_message

            messageItem.media_url = appMessages.media_url
            messageItem.media_base_url = appMessages.media_base_url
            messageItem.media_sort_url = appMessages.media_sort_url
            messageItem.media_thumbnail_url = appMessages.media_thumbnail_url
            messageItem.media_mime_type = appMessages.media_mime_type
            messageItem.media_mime_type_int = appMessages.media_mime_type_int
            messageItem.size = appMessages.size

            messageItem.timestamp = getCurrentTimeSpan()
            messageItem.type = appMessages.type

            if (key_from_remote_jid == key_from_jid) {
                messageItem.key_remote_jid = key_from_remote_jid

                addToLiveChatNewMessage(ListOfMessages, messageItem)
            } else {
                messageItem.key_remote_jid = key_from_jid
                addToDatabaseNewMessage(messageItem)
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}