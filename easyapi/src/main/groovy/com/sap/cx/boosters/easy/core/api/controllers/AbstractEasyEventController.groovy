package com.sap.cx.boosters.easy.core.api.controllers

import com.fasterxml.jackson.databind.ObjectMapper
import com.sap.cx.boosters.easy.core.api.data.EasyInstallerEventResponse
import com.sap.cx.boosters.easy.core.enums.EasyEventStatusType
import com.sap.cx.boosters.easy.core.event.service.EasyEventService
import com.sap.cx.boosters.easy.core.installer.EasyInstaller
import de.hybris.platform.servicelayer.model.ModelService

import jakarta.annotation.Resource

abstract class AbstractEasyEventController extends AbstractEasyApiController {
    @Resource
    protected EasyInstaller easyInstaller

    @Resource
    protected EasyEventService easyEventService

    @Resource
    protected ModelService modelService

    @Override
    def executeInternal(def ctx) {
        def eventData = [:] as Map<String, Object>
        eventData.repository = ctx.pathParameters.repositoryCode?.toString()
        eventData.extensionId = ctx.pathParameters.extensionCode?.toString()
        eventData.configuration = ctx.body
        if (ctx.parameters.async) {
            eventData.async = Boolean.valueOf(ctx.parameters.async as String)
        }
        eventData.exclude = (ctx.parameters.exclude ?: '').toString().split(',')*.trim().findAll() as Set<String>

        def responseBody = new EasyInstallerEventResponse()

        responseBody.eventId = getEventId(eventData)

        def messageFragment
        if (eventData.extensionId == null) {
            messageFragment = "repository '$eventData.repository'"
        } else {
            messageFragment = "repository '$eventData.repository' and extension '$eventData.extensionId'"
        }
        // The other nodes of a cluster can still be at work, also after a synchronous request
        def status = eventData.async ? EasyEventStatusType.RUNNING : getStatus(responseBody.eventId)
        if (status == EasyEventStatusType.FAILED) {
            return errorResponse(500, 'EventError', "${getEventType()} request for $messageFragment has failed. The reason is in the logs of event '$responseBody.eventId'.", [eventId: responseBody.eventId])
        }
        responseBody.message = "${getEventType()} request for $messageFragment ${status == EasyEventStatusType.RUNNING ? 'submitted' : 'processed'}."
        // As text, because the converters of the platform do not know the class of an easy extension
        return new ObjectMapper().writerWithDefaultPrettyPrinter().writeValueAsString([eventId: responseBody.eventId, message: responseBody.message])
    }

    private EasyEventStatusType getStatus(String eventId) {
        def event = easyEventService.getEventForCode(eventId)
        modelService.refresh(event)
        event.localEvents.each { localEvent ->
            modelService.refresh(localEvent)
            localEvent.tasks.each { modelService.refresh(it) }
        }
        return event.status
    }

    protected abstract String getEventId(Map<String, Object> eventData)

    protected abstract String getEventType()
}
