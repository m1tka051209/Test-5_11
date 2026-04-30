package ru.myitschool.mte;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;
import retrofit2.http.Query;

public interface MuseumService {
    @GET("public/collection/v1/search")
    Call<Objects> findObjectByAuthor(@Query("q") String query);

    @GET("public/collection/v1/objects/{id}")
    Call<ArtObject> getObject(@Path("id") int id);
}