package ir.bamap.blu.adapter.config.error.handler

import ir.bamap.blu.adapter.config.model.JsonResponseModel
import ir.bamap.blu.exception.AccessDeniedException
import ir.bamap.blu.exception.BluException
import ir.bamap.blu.exception.ExternalServiceApiAccessDeniedException
import ir.bamap.blu.exception.ExternalServiceException
import org.springframework.http.HttpStatus

class ByStatusErrorDecoderStrategy : ErrorDecoderStrategy {

    override fun getExceptionOrNull(response: JsonResponseModel): BluException? {
        if (response.statusCode == HttpStatus.FORBIDDEN)
            return ExternalServiceApiAccessDeniedException(500, "", response.jsonBody)

        return null
    }
}