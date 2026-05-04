package com.astra.sbta_client.retrofit;

import com.astra.sbta_client.models.Note;
import java.util.List;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;

public interface NotesAPI {

    @GET("/note/get-all")
    Call<List<Note>> getAllNotes();

    @POST("note/save")
    Call<Note> save(@Body Note note);
}
