package com.mycompany.api.sprocket

import groovy.transform.CompileStatic
import io.micronaut.core.annotation.Introspected
import io.micronaut.serde.annotation.Serdeable

@CompileStatic
@Serdeable
@Introspected
class SprocketData {
    String id
    Integer gearCount
    SprocketMaterial material
    Double diameter
    String manufacturer
}