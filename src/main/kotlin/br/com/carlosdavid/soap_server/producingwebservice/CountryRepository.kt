package br.com.carlosdavid.soap_server.producingwebservice

import org.springframework.stereotype.Component
import org.springframework.util.Assert
import io.spring.guides.gs_producing_web_service.Country
import io.spring.guides.gs_producing_web_service.Currency

@Component
class CountryRepository {
    companion object {
        private val countries: MutableMap<String, Country> = mutableMapOf(
            "Spain" to Country().apply {
                name = "Spain"
                capital = "Madrid"
                currency = Currency.EUR
                population = 46704314
            },
            "Poland" to Country().apply {
                name = "Poland"
                capital = "Warsaw"
                currency = Currency.PLN
                population = 38186860
            },
            "United Kingdom" to Country().apply {
                name = "United Kingdom"
                capital = "London"
                currency = Currency.GBP
                population = 63705000
            }
        )
    }

    fun findCountry(name: String): Country? {
        Assert.notNull(name, "The country's name must not be null")
        return countries[name]
    }
}
