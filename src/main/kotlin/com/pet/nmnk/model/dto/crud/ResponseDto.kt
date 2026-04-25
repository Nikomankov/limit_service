package com.pet.nmnk.model.dto.crud

import com.fasterxml.jackson.annotation.JsonInclude
import com.fasterxml.jackson.annotation.JsonProperty
import com.pet.nmnk.model.blank.LimitDto
import com.pet.nmnk.model.blank.SelectorDto
import com.pet.nmnk.model.constants.LimitStatus
import com.pet.nmnk.model.constants.PeriodType
import com.pet.nmnk.model.constants.ResponseStatus
import com.pet.nmnk.model.constants.RestoreAction
import java.math.BigDecimal
import java.time.OffsetDateTime
import java.util.*

@JsonInclude(JsonInclude.Include.NON_NULL)
data class ResponseDto(
    val responseStatus: ResponseStatusDto,
    val responseData: ResponseData? = null,
) {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    data class ResponseStatusDto(
        val status: ResponseStatus,
        val message: String? = null,
    )

    @JsonInclude(JsonInclude.Include.NON_NULL)
    data class ResponseData(
        @field:JsonProperty("rId")
        val rId: String,
        val operationType: String,
        val limit: List<LimitRsDto>? = null,
    ){

        @JsonInclude(JsonInclude.Include.NON_NULL)
        data class LimitRsDto(
            override val id: UUID,
            override val cardId: String? = null,
            override val accountId: String? = null,
            override val userId: String? = null,
            override val periodType: PeriodType,
            override val periodLen: Long,
            override val codeSelector: String? = null,
            override val sum: BigDecimal? = null,
            override val count: Long? = null,
            override val selector: SelectorDto? = null,
            override val status: LimitStatus,
            override val priority: Int? = null,
            override val restoreAction: RestoreAction? = null,
            override val updatedAt: OffsetDateTime,
        ): LimitDto(
            id = id,
            cardId = cardId,
            accountId = accountId,
            userId = userId,
            periodType = periodType,
            periodLen = periodLen,
            codeSelector = codeSelector,
            sum = sum,
            count = count,
            selector = selector,
            status = status,
            priority = priority,
            restoreAction = restoreAction,
            updatedAt = updatedAt,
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
                    append(", periodType=")
                    append(periodType)
                    append(", periodLen=")
                    append(periodLen)
                    append(", codeSelector=")
                    append(codeSelector)
                    append(", sum=")
                    append(sum)
                    append(", count=")
                    append(count)
                    append(", selector=")
                    append(selector)
                    append(", status=")
                    append(status)
                    append(", priority=")
                    append(priority)
                    append(", restoreAction=")
                    append(restoreAction)
                    append(", updatedAt=")
                    append(updatedAt)
                    append(")")
                }
        }
    }
}