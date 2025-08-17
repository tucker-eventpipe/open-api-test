package com.mycompany.api.gadget

import groovy.transform.CompileStatic
import groovy.util.logging.Slf4j
import io.micronaut.http.HttpResponse
import io.micronaut.http.annotation.Body
import io.micronaut.http.annotation.Controller
import io.micronaut.http.annotation.Delete
import io.micronaut.http.annotation.Get
import io.micronaut.http.annotation.Post
import io.micronaut.http.annotation.Put
import io.micronaut.openapi.annotation.OpenAPIExtraSchema
import io.micronaut.openapi.annotation.OpenAPIGroup
import io.micronaut.scheduling.TaskExecutors
import io.micronaut.scheduling.annotation.ExecuteOn

import jakarta.validation.Valid
import java.time.ZonedDateTime
import java.util.concurrent.ConcurrentHashMap
@OpenAPIExtraSchema(
//        // classes to add
//        classes = UnusedModel1.class,
//        // excluded classes, which marked with `@OpenAPIExtraSchema` annotation
//        excludeClasses = ExcludedModel.class,
//        // exclude classes by packages
        excludePackages = "com.example.widget"
        // include classes by packages
)
@OpenAPIGroup("v1")
@Slf4j
@CompileStatic
@Controller("/gadgets")
@ExecuteOn(TaskExecutors.BLOCKING)
class GadgetController {

    private static final Map<String, GadgetData> GADGET_STORE = new ConcurrentHashMap<>()

    @Get
    Collection<GadgetData> list() {
        log.info("Listing all gadgets")

        return GADGET_STORE.values()
    }

    @Get("/{id}")
    HttpResponse<GadgetData> get(String id) {
        log.info("Getting gadget with id: {}", id)

        GadgetData gadget = GADGET_STORE.get(id)

        if (gadget) {
            return HttpResponse.ok(gadget)
        }

        return HttpResponse.notFound()
    }

    @Post
    HttpResponse<GadgetData> create(@Body @Valid GadgetCreateCommand command) {
        log.info("Creating new gadget: {}", command)

        GadgetData gadget = new GadgetData(
                id: UUID.randomUUID().toString(),
                modelNumber: command.modelNumber,
                releaseDate: ZonedDateTime.now(),
                isWireless: command.isWireless,
                features: command.features
        )

        GADGET_STORE.put(gadget.id, gadget)

        return HttpResponse.created(gadget)
    }

    @Put("/{id}")
    HttpResponse<GadgetData> update(String id, @Body @Valid GadgetUpdateCommand command) {
        log.info("Updating gadget with id: {}", id)

        if (!GADGET_STORE.containsKey(id)) {
            return HttpResponse.notFound()
        }

        GadgetData existingGadget = GADGET_STORE.get(id)
        GadgetData updatedGadget = new GadgetData(
                id: existingGadget.id,
                modelNumber: command.modelNumber,
                releaseDate: existingGadget.releaseDate,
                isWireless: command.isWireless,
                features: command.features
        )

        GADGET_STORE.put(id, updatedGadget)

        return HttpResponse.ok(updatedGadget)
    }

    @Delete("/{id}")
    HttpResponse<Void> delete(String id) {
        log.info("Deleting gadget with id: {}", id)

        if (GADGET_STORE.remove(id) != null) {
            return HttpResponse.noContent()
        }

        return HttpResponse.notFound()
    }
}