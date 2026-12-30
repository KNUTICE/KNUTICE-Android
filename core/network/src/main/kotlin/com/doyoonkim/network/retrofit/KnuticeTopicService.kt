package com.doyoonkim.network.retrofit

import com.doyoonkim.network.model.TopicSubscriptionUpdateRequest
import model.TopicInfoFetchResult
import model.TopicSubscriptionStatusResponse
import model.TopicSubscriptionUpdateResponse
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.PATCH
import retrofit2.http.Query

private const val legacyVersion = "open-api/v1/"
private const val version = "open-api/v2/"
private const val service = "topics"
private const val legacyPath = legacyVersion + service
private const val path = version + service

interface KnuticeTopicService {

    @GET(path)
    suspend fun getAvailableTopic(
        @Header("fcmToken") token: String,
        @Query("type") type: String
    ): TopicSubscriptionStatusResponse

    @PATCH(path)
    suspend fun updateTopicSubscription(
        @Header("fcmToken") token: String,
        @Query("type") type: String,
        @Body request: TopicSubscriptionUpdateRequest
    ): TopicSubscriptionUpdateResponse

    @GET("$legacyPath/types")
    suspend fun getTopicIdByName(
        @Header("Accept-Language") locale: String,
        @Query("topic") topicName: String
    ): TopicInfoFetchResult
}
