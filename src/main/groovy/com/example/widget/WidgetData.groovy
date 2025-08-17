package com.example.widget

import groovy.transform.CompileStatic
import io.micronaut.core.annotation.Introspected
import io.micronaut.serde.annotation.Serdeable

import java.time.LocalDate

@CompileStatic
@Serdeable
@Introspected
class WidgetData {
    String id
    String name
    String description
    BigDecimal weight
    String color
    LocalDate createdDate
}
