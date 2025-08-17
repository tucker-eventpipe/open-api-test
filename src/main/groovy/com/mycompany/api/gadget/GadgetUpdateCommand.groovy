package com.mycompany.api.gadget

import groovy.transform.CompileStatic
import io.micronaut.core.annotation.Introspected
import io.micronaut.serde.annotation.Serdeable

import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotEmpty
import jakarta.validation.constraints.NotNull

@CompileStatic
@Serdeable
@Introspected
class GadgetUpdateCommand {

    @NotBlank
    String modelNumber

    @NotNull
    Boolean isWireless

    @NotEmpty
    List<String> features
}