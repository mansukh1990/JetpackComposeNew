package com.example.jetpackcomposenew.mvvm.data.repository

import com.example.jetpackcomposenew.mvvm.domain.model.ChampionResponse
import com.example.jetpackcomposenew.mvvm.domain.repository.ApiRepository
import com.skydoves.sandwich.ApiResponse
import com.skydoves.sandwich.ktor.getApiResponse
import io.ktor.client.HttpClient

class ApiRepositoryImp(
    private val httpClient: HttpClient
) : ApiRepository {

    companion object {
        const val BASE_URL = "https://ddragon.leagueoflegends.com/cdn/15.24.1/data/en_US/"
    }

    override suspend fun getAllChampions(): ApiResponse<ChampionResponse> =
        httpClient.getApiResponse("champion.json")


    override suspend fun getChampionByName(name: String): ApiResponse<ChampionResponse> =
        httpClient.getApiResponse("$name.json")
}