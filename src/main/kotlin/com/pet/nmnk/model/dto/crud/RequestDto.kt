package com.pet.nmnk.model.dto.crud

import com.fasterxml.jackson.annotation.JsonIgnoreProperties
import com.fasterxml.jackson.annotation.JsonProperty
import jakarta.validation.constraints.NotBlank

@JsonIgnoreProperties(ignoreUnknown = true)
open class RequestDto(
    @field:JsonProperty("rId")
    open val rId: String,
    @field:NotBlank("'operationType' must be defined")
    open val operationType: String,
    open val requestData: RequestDataDto
) {
    @JsonIgnoreProperties(ignoreUnknown = true)
    open class RequestDataDto()
}
