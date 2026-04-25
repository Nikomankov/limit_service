package com.pet.nmnk.model.dto.crud

import com.fasterxml.jackson.annotation.JsonIgnoreProperties
import com.pet.nmnk.model.blank.LimitDto
import com.pet.nmnk.model.blank.SelectorDto
import com.pet.nmnk.model.constants.LimitStatus
import com.pet.nmnk.model.constants.PeriodType
import com.pet.nmnk.model.constants.ResetAction
import com.pet.nmnk.model.constants.RestoreAction
import com.pet.nmnk.model.dto.crud.RequestDto.RequestDataDto
import java.math.BigDecimal
import java.util.*

//TODO: think about using graphQl for update request
@JsonIgnoreProperties(ignoreUnknown = true)
data class UpdateLimitRqDto(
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
        val limit: List<UpdateLimit>,
    ): RequestDto.RequestDataDto(){

        @JsonIgnoreProperties(ignoreUnknown = true)
        data class UpdateLimit(
            override val id: UUID,
            override val cardId: String?,
            override val accountId: String?,
            override val userId: String?,
            override val periodType: PeriodType?,
            override val periodLen: Long?,
            override val codeSelector: String?,
            override val sum: BigDecimal?,
            override val count: Long?,
            override val selector: SelectorDto?,
            override val status: LimitStatus?,
            override val priority: Int?,
            override val resetAction: ResetAction,
            override val restoreAction: RestoreAction?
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
            resetAction = resetAction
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
                    append(", resetAction=")
                    append(resetAction)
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