package com.example.jetpackcomposenew.mvvm.domain.repository

import com.example.jetpackcomposenew.mvvm.domain.model.ChampionResponse
import com.skydoves.sandwich.ApiResponse

interface ApiRepository {

    suspend fun getAllChampions(): ApiResponse<ChampionResponse>

    suspend fun getChampionByName(name: String): ApiResponse<ChampionResponse>
}