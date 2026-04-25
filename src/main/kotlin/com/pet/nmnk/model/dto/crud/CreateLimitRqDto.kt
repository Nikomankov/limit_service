package com.pet.nmnk.model.dto.crud

import com.fasterxml.jackson.annotation.JsonIgnoreProperties
import com.pet.nmnk.model.blank.LimitDto
import com.pet.nmnk.model.blank.SelectorDto
import com.pet.nmnk.model.constants.LimitStatus
import com.pet.nmnk.model.constants.PeriodType
import com.pet.nmnk.model.constants.RestoreAction
import com.pet.nmnk.model.dto.crud.RequestDto.RequestDataDto
import java.math.BigDecimal

@JsonIgnoreProperties(ignoreUnknown = true)
data class CreateLimitRqDto(
    override val rId: String,
    override val operationType: String,
    override val requestData: RequestDataDto
): RequestDto(
    rId = rId,
    operationType = operationType,
    requestData = RequestDataDto()
) {

    @JsonIgnoreProperties(ignoreUnknown = true)
    data class RequestDataDto(
        val limit: List<AddLimit>,
    ): RequestDto.RequestDataDto(){

        /**
         * TODO: validation by fields
         *  one of fields cardId, accountId, userId must be defined
         *  one of fields sum, count must be defined
         */
        @JsonIgnoreProperties(ignoreUnknown = true)
        data class AddLimit(
            override val cardId: String?,
            override val accountId: String?,
            override val userId: String?,
            override val periodType: PeriodType,
            override val periodLen: Long,
            override val codeSelector: String? = null,
            override val sum: BigDecimal? = null,
            override val count: Long? = null,
            override val selector: SelectorDto? = null,
            override val status: LimitStatus,
            override val priority: Int? = null,
            override val restoreAction: RestoreAction,
        ): LimitDto(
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
            restoreAction = restoreAction
        ) {
            override fun toString() =
                buildString {
                    append("Limit(cardId=")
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
                    append(")")
                }
        }

        override fun toString(): String {
            return "RequestDataDto(limit=$limit)"
        }
    }
}