package com.akshata.oorido.data.repository

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import com.akshata.oorido.data.model.Country
import com.akshata.oorido.data.model.CountryCategory

class CountryRepository {
    fun getCountries(): Flow<List<Country>> = flowOf(
        listOf(
            Country(1, "Philippines", "🇵🇭", CountryCategory.HOME),
            Country(2, "Algeria", "🇩🇿", CountryCategory.FREQUENTLY_USED),
            Country(3, "Argentina", "🇦🇷", CountryCategory.FREQUENTLY_USED),
            Country(4, "Australia", "🇦🇺", CountryCategory.FREQUENTLY_USED),
            Country(5, "Brazil", "🇧🇷", CountryCategory.FREQUENTLY_USED),
            Country(6, "Canada", "🇨🇦", CountryCategory.REST_OF_WORLD),
            Country(7, "France", "🇫🇷", CountryCategory.REST_OF_WORLD),
            Country(8, "Japan", "🇯🇵", CountryCategory.REST_OF_WORLD),
            Country(9, "Germany", "🇩🇪", CountryCategory.REST_OF_WORLD),
            Country(10, "India", "🇮🇳", CountryCategory.REST_OF_WORLD),
            Country(11, "Mexico", "🇲🇽", CountryCategory.REST_OF_WORLD),
            Country(12, "Spain", "🇪🇸", CountryCategory.REST_OF_WORLD),
            Country(13, "United Kingdom", "🇬🇧", CountryCategory.REST_OF_WORLD),
            Country(14, "United States", "🇺🇸", CountryCategory.REST_OF_WORLD),
            Country(15, "Thailand", "🇹🇭", CountryCategory.REST_OF_WORLD)
        )
    )

    fun searchCountries(query: String): Flow<List<Country>> = flowOf(
        listOf(
            Country(1, "Philippines", "🇵🇭", CountryCategory.HOME),
            Country(2, "Algeria", "🇩🇿", CountryCategory.FREQUENTLY_USED),
            Country(3, "Argentina", "🇦🇷", CountryCategory.FREQUENTLY_USED),
            Country(4, "Australia", "🇦🇺", CountryCategory.FREQUENTLY_USED),
            Country(5, "Brazil", "🇧🇷", CountryCategory.FREQUENTLY_USED),
            Country(6, "Canada", "🇨🇦", CountryCategory.REST_OF_WORLD),
            Country(7, "France", "🇫🇷", CountryCategory.REST_OF_WORLD),
            Country(8, "Japan", "🇯🇵", CountryCategory.REST_OF_WORLD),
            Country(9, "Germany", "🇩🇪", CountryCategory.REST_OF_WORLD),
            Country(10, "India", "🇮🇳", CountryCategory.REST_OF_WORLD),
            Country(11, "Mexico", "🇲🇽", CountryCategory.REST_OF_WORLD),
            Country(12, "Spain", "🇪🇸", CountryCategory.REST_OF_WORLD),
            Country(13, "United Kingdom", "🇬🇧", CountryCategory.REST_OF_WORLD),
            Country(14, "United States", "🇺🇸", CountryCategory.REST_OF_WORLD),
            Country(15, "Thailand", "🇹🇭", CountryCategory.REST_OF_WORLD)
        ).filter { it.name.contains(query, ignoreCase = true) }
    )
}
