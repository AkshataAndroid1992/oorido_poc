package com.akshata.oorido.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import com.akshata.oorido.data.model.TransferStatus
import com.akshata.oorido.data.repository.StatusRepository

class StatusViewModel(private val statusRepository: StatusRepository) : ViewModel() {
    
    private val _transferStatus = MutableStateFlow<TransferStatus?>(null)
    val transferStatus: StateFlow<TransferStatus?> = _transferStatus.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _showSnackbar = MutableStateFlow<String?>(null)
    val showSnackbar: StateFlow<String?> = _showSnackbar.asStateFlow()

    private val _isDetailsExpanded = MutableStateFlow(false)
    val isDetailsExpanded: StateFlow<Boolean> = _isDetailsExpanded.asStateFlow()

    private var currentScenario = TransferScenario.NORMAL

    init {
        loadNormalTransferStatus()
    }

    fun loadNormalTransferStatus() {
        viewModelScope.launch {
            _isLoading.value = true
            currentScenario = TransferScenario.NORMAL
            statusRepository.getNormalTransferStatus().collect { status ->
                _transferStatus.value = status
                _isLoading.value = false
            }
        }
    }

    fun loadOnHoldTransferStatus() {
        viewModelScope.launch {
            _isLoading.value = true
            currentScenario = TransferScenario.ON_HOLD
            statusRepository.getOnHoldTransferStatus().collect { status ->
                _transferStatus.value = status
                _isLoading.value = false
            }
        }
    }

    fun submitAdditionalInformation() {
        viewModelScope.launch {
            _isLoading.value = true
            _showSnackbar.value = "Information submitted successfully!"
            currentScenario = TransferScenario.SUBMITTED
            statusRepository.getSubmittedTransferStatus().collect { status ->
                _transferStatus.value = status
                _isLoading.value = false
            }
        }
    }

    fun toggleDetails() {
        _isDetailsExpanded.value = !_isDetailsExpanded.value
    }

    fun clearSnackbar() {
        _showSnackbar.value = null
    }
}

enum class TransferScenario {
    NORMAL,
    ON_HOLD,
    SUBMITTED
}
