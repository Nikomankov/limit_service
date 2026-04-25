package com.pet.nmnk.model.blank

import com.fasterxml.jackson.annotation.JsonIgnoreProperties
import com.fasterxml.jackson.annotation.JsonInclude

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
open class SelectorDto(
    open val mcc: Int? = null,
    open val term: String? = null,
    open val area: Int? = null,
    open val currency: Int? = null,
    open val merchant: String? = null,
    open val paymentSystem: String? = null,
) {
}