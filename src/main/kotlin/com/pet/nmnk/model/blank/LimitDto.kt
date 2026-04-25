package com.pet.nmnk.model.blank

import com.fasterxml.jackson.annotation.JsonIgnoreProperties
import com.fasterxml.jackson.annotation.JsonInclude
import com.pet.nmnk.model.constants.LimitStatus
import com.pet.nmnk.model.constants.PeriodType
import com.pet.nmnk.model.constants.ResetAction
import com.pet.nmnk.model.constants.RestoreAction
import java.math.BigDecimal
import java.time.OffsetDateTime
import java.util.*

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
open class LimitDto(
    open val id: UUID? = null,
    open val cardId: String? = null,
    open val accountId: String? = null,
    open val userId: String? = null,
    open val periodType: PeriodType? = null,
    open val periodLen: Long? = null,
    open val codeSelector: String? = null,
    open val sum: BigDecimal? = null,
    open val count: Long? = null,
    open val selector: SelectorDto? = null,
    open val status: LimitStatus? = null,
    open val priority: Int? = null,
    open val resetAction: ResetAction? = null,
    open val restoreAction: RestoreAction? = null,
    open val updatedAt: OffsetDateTime? = null,
)