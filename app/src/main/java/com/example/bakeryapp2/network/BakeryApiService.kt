package com.example.bakeryapp2.network

import retrofit2.Retrofit
import retrofit2.converter.scalars.ScalarsConverterFactory
import retrofit2.http.GET

//This was when trying to implement api using supabase. Did not work
private const val BASE_URL = "https://vadbusuupgqfrkuwlqfo.supabase.co" // need a url

private val retrofit = Retrofit.Builder()
    .addConverterFactory(ScalarsConverterFactory.create())
    .baseUrl(BASE_URL)
    .build()

interface BakeryApiService { //return String of the URL of the photo
    @GET("photos")
    fun getPhotos(): String
}

object MarsApi {
    val retrofitService : BakeryApiService by lazy {
        retrofit.create(BakeryApiService::class.java)
    }
}