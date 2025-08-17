package com.mycompany.api.gadget

import groovy.transform.CompileStatic
import io.micronaut.core.annotation.Introspected
import io.micronaut.serde.annotation.Serdeable

import java.time.ZonedDateTime

@CompileStatic
@Serdeable
@Introspected
class GadgetData {
    String id
    String modelNumber
    ZonedDateTime releaseDate
    Boolean isWireless
    List<String> features
}