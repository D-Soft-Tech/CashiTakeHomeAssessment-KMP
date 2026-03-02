package com.adebayo.cashitakehomeassessment.presentation.viewModels

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.adebayo.cashitakehomeassessment.domain.usecases.TransactionHistoryUseCase
import com.adebayo.cashitakehomeassessment.presentation.events.TransactionHistoryScreenEvent
import com.adebayo.cashitakehomeassessment.presentation.states.TransactionHistoryUIState
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import kotlinx.serialization.json.Json
import kotlin.coroutines.CoroutineContext

class FetchTransactionHistoryViewModel(
    private val transactionHistoryUseCase: TransactionHistoryUseCase,
    private val ioDispatcher: CoroutineContext
) : ViewModel() {
    private val _uiState: MutableStateFlow<TransactionHistoryUIState> =
        MutableStateFlow(TransactionHistoryUIState())
    val uiState: StateFlow<TransactionHistoryUIState> = _uiState.asStateFlow()

    private val _event: MutableSharedFlow<TransactionHistoryScreenEvent> = MutableSharedFlow()
    val event: SharedFlow<TransactionHistoryScreenEvent> = _event.asSharedFlow()

    init {
        viewModelScope.launch {
            _uiState.emit(
                _uiState.value.copy(isLoading = true, error = null, emptyList())
            )
            transactionHistoryUseCase.invoke()
                .catch { e ->
                    Log.d("ERROR_TAG==>", e.message ?: "it is null")
                    _uiState.emit(
                        _uiState.value.copy(
                            isLoading = false,
                            error = e.localizedMessage,
                            data = emptyList()
                        )
                    )
                }
                .collectLatest { list ->
                    _uiState.emit(_uiState.value.copy(isLoading = false, error = null, data = list))
                }
        }
    }

    fun onEvent(uiEvent: TransactionHistoryScreenEvent) {
        viewModelScope.launch(ioDispatcher) {
            _event.emit(uiEvent)
        }
    }
}