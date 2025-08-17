package com.example.widget

import groovy.transform.CompileStatic
import groovy.util.logging.Slf4j
import io.micronaut.http.HttpResponse
import io.micronaut.http.annotation.Body
import io.micronaut.http.annotation.Controller
import io.micronaut.http.annotation.Delete
import io.micronaut.http.annotation.Get
import io.micronaut.http.annotation.Post
import io.micronaut.http.annotation.Put
import io.micronaut.scheduling.TaskExecutors
import io.micronaut.scheduling.annotation.ExecuteOn

import jakarta.validation.Valid
import java.time.LocalDate
import java.util.concurrent.ConcurrentHashMap

@Slf4j
@CompileStatic
@Controller("/widgets")
@ExecuteOn(TaskExecutors.BLOCKING)
class WidgetController {

    private static final Map<String, WidgetData> WIDGET_STORE = new ConcurrentHashMap<>()

    @Get
    Collection<WidgetData> list() {
        log.info("Listing all widgets")

        return WIDGET_STORE.values()
    }

    @Get("/{id}")
    HttpResponse<WidgetData> get(String id) {
        log.info("Getting widget with id: {}", id)

        WidgetData widget = WIDGET_STORE.get(id)

        if (widget) {

            return HttpResponse.ok(widget)
        }

        return HttpResponse.notFound()
    }

    @Post
    HttpResponse<WidgetData> create(@Body @Valid WidgetCreateCommand command) {
        log.info("Creating new widget: {}", command)

        WidgetData widget = new WidgetData(
                id: UUID.randomUUID().toString(),
                name: command.name,
                description: command.description,
                weight: command.weight,
                color: command.color,
                createdDate: LocalDate.now()
        )

        WIDGET_STORE.put(widget.id, widget)

        return HttpResponse.created(widget)
    }

    @Put("/{id}")
    HttpResponse<WidgetData> update(String id, @Body @Valid WidgetUpdateCommand command) {
        log.info("Updating widget with id: {}", id)

        if (!WIDGET_STORE.containsKey(id)) {

            return HttpResponse.notFound()
        }

        WidgetData existingWidget = WIDGET_STORE.get(id)
        WidgetData updatedWidget = new WidgetData(
                id: existingWidget.id,
                name: command.name,
                description: command.description,
                weight: command.weight,
                color: command.color,
                createdDate: existingWidget.createdDate
        )

        WIDGET_STORE.put(id, updatedWidget)

        return HttpResponse.ok(updatedWidget)
    }

    @Delete("/{id}")
    HttpResponse<Void> delete(String id) {
        log.info("Deleting widget with id: {}", id)

        if (WIDGET_STORE.remove(id) != null) {

            return HttpResponse.noContent()
        }

        return HttpResponse.notFound()
    }
}