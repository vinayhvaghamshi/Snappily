package com.reload.snappily.connections;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.reload.snappily.configs.ApiConfig;
import com.reload.snappily.configs.AppConfig;
import com.reload.snappily.models.AppUser;
import com.reload.snappily.models.BestWishesPost;
import com.reload.snappily.models.GalleryWishesPost;

import okhttp3.OkHttpClient;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Call;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import retrofit2.http.Body;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.Streaming;
import retrofit2.http.Url;

public class RetrofitConnection {
    private static RetrofitConnection ourInstance;

//    private static final String baseUrl = "https://www.gettyimages.com/";
//    private static final String baseUrl = "http://hips.telemerge.services/";

    private final APIInterface apiInterface;

    public RetrofitConnection(String baseUrl) {
        apiInterface = createAdapter(baseUrl).build().create(APIInterface.class);
    }

    private Retrofit.Builder createAdapter(String baseUrl) {
        /*Gson gson = new GsonBuilder()
                .setLenient()
                .create();

        OkHttpClient.Builder httpClient = new OkHttpClient.Builder();
        HttpLoggingInterceptor interceptor = new HttpLoggingInterceptor();
        interceptor.setLevel(HttpLoggingInterceptor.Level.BODY);
        httpClient.interceptors().add(interceptor);

        return new Retrofit.Builder()
                .baseUrl(baseUrl);*/

        Gson gson = new GsonBuilder()
                .setLenient()
                .create();

        OkHttpClient.Builder httpClient = new OkHttpClient.Builder();
        HttpLoggingInterceptor interceptor = new HttpLoggingInterceptor();
        interceptor.setLevel(HttpLoggingInterceptor.Level.NONE);
        httpClient.interceptors().add(interceptor);

        return new Retrofit.Builder()
                .baseUrl(baseUrl)
                .addConverterFactory(GsonConverterFactory.create(gson))
                .client(httpClient.build());
    }

    @POST(ApiConfig.api_server_for_user_create_or_update)
    @Headers({ "Content-Type: application/json;charset=UTF-8"})
    public Call<AppUser.Result> userCreateOrUpdate(@Body AppUser.Result data) {
        return apiInterface.userCreateOrUpdate(data);
    }

    @Streaming
    @GET
    public Call<ResponseBody> getImageFromServer(@Url String imageUrl) {
        return apiInterface.getImageFromServer(imageUrl);
    }

    @POST(ApiConfig.api_server_for_best_wishes_post_sort_url)
    public Call<BestWishesPost> getBestWishesDataFromServer(@Path("randomId") String randomId) {
        return apiInterface.getBestWishesDataFromServer(randomId);
    }

    @POST(ApiConfig.api_server_for_gallery_wishes_post_sort_url)
    public Call<GalleryWishesPost> getStaggeredGridGalleryDataFromServer(@Path("randomId") String randomId) {
        return apiInterface.getStaggeredGridGalleryDataFromServer(randomId);
    }


    //Gallery Post
    @POST(ApiConfig.api_server_for_best_wishes_post_increase_like_value_url)
    public Call<ResponseBody> getBestWishesIncreaseLikeValue(@Path("id") long id) {
        return apiInterface.getBestWishesIncreaseLikeValue(id);
    }

    @POST(ApiConfig.api_server_for_best_wishes_post_increase_share_value_url)
    public Call<ResponseBody> getBestWishesIncreaseShareValue(@Path("id") long id) {
        return apiInterface.getBestWishesIncreaseShareValue(id);
    }


    //Gallery Post
    @POST(ApiConfig.api_server_for_gallery_wishes_post_increase_like_value_url)
    public Call<ResponseBody> getGalleryWishesIncreaseLikeValue(@Path("id") long id) {
        return apiInterface.getGalleryWishesIncreaseLikeValue(id);
    }

    @POST(ApiConfig.api_server_for_gallery_wishes_post_increase_share_value_url)
    public Call<ResponseBody> getGalleryWishesIncreaseShareValue(@Path("id") long id) {
        return apiInterface.getGalleryWishesIncreaseShareValue(id);
    }

    @POST(ApiConfig.api_server_for_gallery_wishes_post_increase_download_value_url)
    public Call<ResponseBody> getGalleryWishesIncreaseDownloadValue(@Path("id") long id) {
        return apiInterface.getGalleryWishesIncreaseDownloadValue(id);
    }
}
