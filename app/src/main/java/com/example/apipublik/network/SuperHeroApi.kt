package com.example.apipublik.network

import com.example.apipublik.model.SuperHero
import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Path

interface SuperHeroApi {
    @GET("{accessToken}/{id}")
    fun getHeroById(
        @Path("accessToken") accessToken: String,
        @Path("id") id: Int
    ): Call<SuperHero>
}