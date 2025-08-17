package com.mycompany.api.sprocket

import groovy.transform.CompileStatic
import io.micronaut.core.annotation.Introspected
import io.micronaut.serde.annotation.Serdeable

import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull
import jakarta.validation.constraints.Positive

@CompileStatic
@Serdeable
@Introspected
class SprocketCreateCommand {

    @NotNull
    @Positive
    Integer gearCount

    @NotNull
    SprocketMaterial material

    @NotNull
    @Positive
    Double diameter

    @NotBlank
    String manufacturer
}