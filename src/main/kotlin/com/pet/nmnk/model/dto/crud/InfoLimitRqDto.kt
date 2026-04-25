package com.pet.nmnk.model.dto.crud

import com.fasterxml.jackson.annotation.JsonIgnoreProperties
import com.pet.nmnk.model.blank.LimitDto
import com.pet.nmnk.model.dto.crud.RequestDto.RequestDataDto
import java.util.*

@JsonIgnoreProperties(ignoreUnknown = true)
data class InfoLimitRqDto(
    override val rId: String,
    override val operationType: String,
    override val requestData: RequestDataDto
): RequestDto(
    rId = rId,
    operationType = operationType,
    requestData = RequestDataDto()
){

    @JsonIgnoreProperties(ignoreUnknown = true)
    data class RequestDataDto(
        val limit: InfoLimitDto
    ): RequestDto.RequestDataDto(){

        /**
         * TODO: validation by fields
         *  one of fields id, cardId, accountId, userId must be defined
         */
        @JsonIgnoreProperties(ignoreUnknown = true)
        data class InfoLimitDto(
            override val id: UUID? = null,
            override val cardId: String? = null,
            override val accountId: String? = null,
            override val userId: String? = null,
        ): LimitDto(
            id = id,
            cardId = cardId,
            accountId = accountId,
            userId = userId,
        ) {
            override fun toString() =
                buildString {
                    append("Limit(id=")
                    append(id.toString())
                    append(", cardId=")
                    append(cardId)
                    append(", accountId=")
                    append(accountId)
                    append(", userId=")
                    append(userId)
                    append(")")
                }
        }

        override fun toString() =
            buildString {
                append("RequestData(limit=")
                append(limit)
                append(")")
            }
    }
}