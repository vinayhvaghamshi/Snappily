package com.reload.snappily.connections;

import com.reload.snappily.configs.ApiConfig;
import com.reload.snappily.configs.AppConfig;
import com.reload.snappily.models.AppUser;
import com.reload.snappily.models.BestWishesPost;
import com.reload.snappily.models.GalleryWishesPost;

import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.Streaming;
import retrofit2.http.Url;

interface APIInterface {

    @POST(ApiConfig.api_server_for_user_create_or_update)
    @Headers({ "Content-Type: application/json;charset=UTF-8"})
    Call<AppUser.Result> userCreateOrUpdate(@Body AppUser.Result data);

    @GET()
    @Streaming
    Call<ResponseBody> getImageFromServer(@Url String imageUrl);

    @POST(ApiConfig.api_server_for_best_wishes_post_sort_url)
    Call<BestWishesPost> getBestWishesDataFromServer(@Path("randomId") String randomId);

    @POST(ApiConfig.api_server_for_gallery_wishes_post_sort_url)
    Call<GalleryWishesPost> getStaggeredGridGalleryDataFromServer(@Path("randomId") String randomId);

    @POST(ApiConfig.api_server_for_best_wishes_post_increase_like_value_url)
    Call<ResponseBody> getBestWishesIncreaseLikeValue(@Path("id") long id);

    @POST(ApiConfig.api_server_for_best_wishes_post_increase_share_value_url)
    Call<ResponseBody> getBestWishesIncreaseShareValue(@Path("id") long id);

    @POST(ApiConfig.api_server_for_gallery_wishes_post_increase_like_value_url)
    Call<ResponseBody> getGalleryWishesIncreaseLikeValue(@Path("id") long id);

    @POST(ApiConfig.api_server_for_gallery_wishes_post_increase_download_value_url)
    Call<ResponseBody> getGalleryWishesIncreaseDownloadValue(@Path("id") long id);

    @POST(ApiConfig.api_server_for_gallery_wishes_post_increase_share_value_url)
    Call<ResponseBody> getGalleryWishesIncreaseShareValue(@Path("id") long id);
}
