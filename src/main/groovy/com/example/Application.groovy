package com.example

import io.micronaut.openapi.annotation.OpenAPIExtraSchema
import io.micronaut.openapi.annotation.OpenAPIGroupInfo
import io.micronaut.runtime.Micronaut
import groovy.transform.CompileStatic
import io.swagger.v3.oas.annotations.*
import io.swagger.v3.oas.annotations.info.*


@OpenAPIExtraSchema(
//        // classes to add
//        classes = UnusedModel1.class,
//        // excluded classes, which marked with `@OpenAPIExtraSchema` annotation
//        excludeClasses = ExcludedModel.class,
//        // exclude classes by packages
        excludePackages = "com.example.widget"
        // include classes by packages
       // packages = "com.mycompany.api.gadget,com.mycompany.api.sprocket"
)
@OpenAPIGroupInfo(
        names = "v1",
        info = @OpenAPIDefinition(
                info = @Info(
                        title = "Public api v1",
                        version = "v1",
                        description = "This is API version 1",
                        license = @License(name = "Apache 2.0", url = "https://foo.bar"),
                        contact = @Contact(url = "https://gigantic-server.com", name = "Fred", email = "Fred@gigagantic-server.com")
                )
        )
)
@OpenAPIGroupInfo(
        names = "v2",
        info = @OpenAPIDefinition(
                info = @Info(
                        title = "Public api v2",
                        version = "v2",
                        description = "This is API version 2",
                        license = @License(name = "Apache 2.0", url = "https://foo.bar"),
                        contact = @Contact(url = "https://gigantic-server.com", name = "Fred", email = "Fred@gigagantic-server.com")
                )
        )
)
@OpenAPIDefinition(
        info = @Info(
                title = "Private api",
                version = "latest",
                description = "This is API version 2",
                license = @License(name = "Apache 2.0", url = "https://foo.bar"),
                contact = @Contact(url = "https://gigantic-server.com", name = "Fred", email = "Fred@gigagantic-server.com")
        )
)
@CompileStatic
class Application {

    static void main(String[] args) {
        Micronaut.run(Application, args)
    }
}
