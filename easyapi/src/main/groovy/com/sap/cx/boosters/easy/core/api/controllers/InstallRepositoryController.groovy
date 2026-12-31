package com.sap.cx.boosters.easy.core.api.controllers

class InstallRepositoryController extends AbstractEasyEventController {

    @Override
    protected String getEventId(Map<String, Object> eventData) {
        def configurations = (eventData.configuration ?: [:]) as Map<String, Map<String, Object>>
        configurations.each { extensionId, configuration ->
            if (!(configuration instanceof Map)) {
                throw new IllegalArgumentException("The configuration of extension '$extensionId' must be an object.")
            }
        }
        return easyInstaller.installRepository(eventData.repository as String, configurations, eventData.exclude as Set<String>, eventData.async as boolean)
    }

    @Override
    protected String getEventType() {
        return "Full installation"
    }
}
