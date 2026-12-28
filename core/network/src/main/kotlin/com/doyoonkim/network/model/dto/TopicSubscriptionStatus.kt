package com.doyoonkim.network.model.dto

import com.doyoonkim.model.TopicInfoVO
import com.google.gson.annotations.SerializedName

data class TopicSubscriptionStatus(
    @SerializedName("subscribedTopics") val subscribed: List<TopicInfo>
)

data class TopicInfo(
    val topic: String,
    @SerializedName("topicId") val id: Int,
    val name: String,
    val college: String?
) {
    fun toVO() =
        TopicInfoVO(
            legacyId = this.topic,
            id = this.id,
            name = this.name,
            college = this.college
        )
}
