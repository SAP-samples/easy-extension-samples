package com.sap.cx.boosters.easy.core.api.controllers

import com.sap.cx.boosters.easy.core.api.services.EasyAPIService
import com.sap.cx.boosters.easy.core.exception.EasyCoreException
import com.sap.cx.boosters.easyrest.controller.EasyRestServiceController
import de.hybris.platform.core.locking.ItemLockedForProcessingException
import de.hybris.platform.servicelayer.exceptions.UnknownIdentifierException
import groovy.json.JsonOutput
import org.slf4j.LoggerFactory

import jakarta.annotation.Resource
import jakarta.validation.ValidationException

abstract class AbstractEasyApiController implements EasyRestServiceController {
    private static final def LOG = LoggerFactory.getLogger(getClass())

    /** What is not listed here is an error of the server, with the status 500 */
    private static final def ERRORS = [
            [code: 400, type: 'BadRequestError', exceptions: [IllegalArgumentException]],
            [code: 404, type: 'NotFoundError', exceptions: [UnknownIdentifierException]],
            [code: 409, type: 'ConflictError', exceptions: [ItemLockedForProcessingException]],
            [code: 422, type: 'ValidationError', exceptions: [ValidationException, EasyCoreException]]
    ]

    @Resource
    private EasyAPIService easyAPIService

    @Override
    Map<String, Object> execute(Map ctx) {
            try {
                def result = executeInternal(ctx)
                return (result instanceof Map ? result : [responseCode: 200, body: result]) as Map<String, Object>
            } catch (Exception exception) {
                def error = ERRORS.find { it.exceptions.any { type -> type.isInstance(exception) } }
                if (error) {
                    LOG.warn("Request refused with status {}: {}", error.code, exception.message)
                } else {
                    LOG.error("Unexpected error", exception)
                    error = [code: 500, type: 'SystemError']
                }
                return errorResponse(error.code, error.type, exception.message)
            }
    }

    protected static Map<String, Object> errorResponse(int code, String type, String message, Map<String, Object> details = [:]) {
        return [responseCode: code, body: JsonOutput.toJson(details + [errors: [[type: type, message: message]]])] as Map<String, Object>
    }

    /**
     * @return the body of a successful answer, or the whole answer as a map
     */
    abstract def executeInternal(def ctx)

}
