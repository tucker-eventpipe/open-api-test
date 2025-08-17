package com.example.widget

import groovy.transform.CompileStatic
import io.micronaut.core.annotation.Introspected
import io.micronaut.serde.annotation.Serdeable

import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull
import jakarta.validation.constraints.Positive

@CompileStatic
@Serdeable
@Introspected
class WidgetCreateCommand {

    @NotBlank
    String name

    String description

    @NotNull
    @Positive
    BigDecimal weight

    @NotBlank
    String color
}