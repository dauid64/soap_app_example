package br.com.carlosdavid.soap_server.producingwebservice

import io.spring.guides.gs_producing_web_service.GetCountryRequest
import io.spring.guides.gs_producing_web_service.GetCountryResponse
import org.springframework.ws.server.endpoint.annotation.Endpoint
import org.springframework.ws.server.endpoint.annotation.PayloadRoot
import org.springframework.ws.server.endpoint.annotation.RequestPayload
import org.springframework.ws.server.endpoint.annotation.ResponsePayload

@Endpoint
class CountryEndpoint(
    private val countryRepository: CountryRepository
) {
    companion object {
        private const val NAMESPACE_URI = "https://spring.io/guides/gs-producing-web-service"
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "getCountryRequest")
    @ResponsePayload
    fun getCountry(@RequestPayload request: GetCountryRequest): GetCountryResponse {
        return GetCountryResponse().apply {
            country = countryRepository.findCountry(request.name)
        }
    }
}