package br.com.carlosdavid.soap_server.producingwebservice

import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.ws.wsdl.wsdl11.DefaultWsdl11Definition
import org.springframework.xml.xsd.SimpleXsdSchema

@Configuration(proxyBeanMethods = false)
class WebServiceConfig {
    @Bean
    fun countries(countriesWs: SimpleXsdSchema): DefaultWsdl11Definition {
        return DefaultWsdl11Definition().apply {
            setPortTypeName("CountriesPort")
            setLocationUri("/services")
            setTargetNamespace("https://spring.io/guides/gs-producing-web-service")
            setSchema(countriesWs)
        }
    }
}