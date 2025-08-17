package com.mycompany.api.sprocket

import groovy.transform.CompileStatic
import groovy.util.logging.Slf4j
import io.micronaut.http.HttpResponse
import io.micronaut.http.annotation.Body
import io.micronaut.http.annotation.Controller
import io.micronaut.http.annotation.Delete
import io.micronaut.http.annotation.Get
import io.micronaut.http.annotation.Post
import io.micronaut.http.annotation.Put
import io.micronaut.openapi.annotation.OpenAPIGroup
import io.micronaut.scheduling.TaskExecutors
import io.micronaut.scheduling.annotation.ExecuteOn

import jakarta.validation.Valid
import java.util.concurrent.ConcurrentHashMap
@OpenAPIGroup(exclude = "")
@OpenAPIGroup("v2")
@Slf4j
@CompileStatic
@Controller("/sprockets")
@ExecuteOn(TaskExecutors.BLOCKING)
class SprocketController {

    private static final Map<String, SprocketData> SPROCKET_STORE = new ConcurrentHashMap<>()

    @Get
    Collection<SprocketData> list() {
        log.info("Listing all sprockets")

        return SPROCKET_STORE.values()
    }

    @Get("/{id}")
    HttpResponse<SprocketData> get(String id) {
        log.info("Getting sprocket with id: {}", id)

        SprocketData sprocket = SPROCKET_STORE.get(id)

        if (sprocket) {
            return HttpResponse.ok(sprocket)
        }

        return HttpResponse.notFound()
    }

    @Post
    HttpResponse<SprocketData> create(@Body @Valid SprocketCreateCommand command) {
        log.info("Creating new sprocket: {}", command)

        SprocketData sprocket = new SprocketData(
                id: UUID.randomUUID().toString(),
                gearCount: command.gearCount,
                material: command.material,
                diameter: command.diameter,
                manufacturer: command.manufacturer
        )

        SPROCKET_STORE.put(sprocket.id, sprocket)

        return HttpResponse.created(sprocket)
    }

    @Put("/{id}")
    HttpResponse<SprocketData> update(String id, @Body @Valid SprocketUpdateCommand command) {
        log.info("Updating sprocket with id: {}", id)

        if (!SPROCKET_STORE.containsKey(id)) {
            return HttpResponse.notFound()
        }

        SprocketData updatedSprocket = new SprocketData(
                id: id,
                gearCount: command.gearCount,
                material: command.material,
                diameter: command.diameter,
                manufacturer: command.manufacturer
        )

        SPROCKET_STORE.put(id, updatedSprocket)

        return HttpResponse.ok(updatedSprocket)
    }

    @Delete("/{id}")
    HttpResponse<Void> delete(String id) {
        log.info("Deleting sprocket with id: {}", id)

        if (SPROCKET_STORE.remove(id) != null) {
            return HttpResponse.noContent()
        }

        return HttpResponse.notFound()
    }
}