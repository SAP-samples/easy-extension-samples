package com.sap.cx.boosters.easy.core.api.controllers

class UninstallRepositoryController extends AbstractEasyEventController {

    @Override
    protected String getEventId(Map<String, Object> eventData) {
        return easyInstaller.uninstallRepository(eventData.repository as String, eventData.async as boolean)
    }

    @Override
    protected String getEventType() {
        return "Full uninstallation"
    }
}
