package com.akshata.oorido.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import com.akshata.oorido.data.model.Country
import com.akshata.oorido.data.repository.CountryRepository

class CountryViewModel(private val countryRepository: CountryRepository) : ViewModel() {
    
    private val _countries = MutableStateFlow<List<Country>>(emptyList())
    val countries: StateFlow<List<Country>> = _countries.asStateFlow()

    private val _selectedCountry = MutableStateFlow<Country?>(null)
    val selectedCountry: StateFlow<Country?> = _selectedCountry.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    init {
        loadCountries()
    }

    private fun loadCountries() {
        viewModelScope.launch {
            _isLoading.value = true
            countryRepository.getCountries().collect { countryList ->
                _countries.value = countryList
                _isLoading.value = false
            }
        }
    }

    fun searchCountries(query: String) {
        viewModelScope.launch {
            _isLoading.value = true
            countryRepository.searchCountries(query).collect { countryList ->
                _countries.value = countryList
                _isLoading.value = false
            }
        }
    }

    fun selectCountry(country: Country) {
        _selectedCountry.value = country
    }

    fun clearSearch() {
        loadCountries()
    }
}
