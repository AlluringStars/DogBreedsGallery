package com.example.dogbreedsgallery.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dogbreedsgallery.data.repository.BreedRepository
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class BreedViewModel(
    private val repository: BreedRepository
) : ViewModel() {

    private val _isLoading = MutableStateFlow(true)
    private val _error = MutableStateFlow<String?>(null)

    private val _events = MutableSharedFlow<String>(
        extraBufferCapacity = 1
    )

    val events = _events.asSharedFlow()

    private var refreshJob: Job? = null

    val uiState: StateFlow<BreedUiState> = combine(
        repository.getBreeds(),
        _isLoading,
        _error
    ) { breeds, isLoading, error ->

        BreedUiState(
            breeds = breeds,
            isLoading = isLoading,
            error = error
        )

    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = BreedUiState()
    )

    init {
        refresh()
    }

    fun refresh() {

        if (refreshJob?.isActive == true) return

        refreshJob = viewModelScope.launch {

            _isLoading.value = true
            _error.value = null

            try {
                repository.refreshBreeds()

            } catch (e: CancellationException) {
                throw e

            } catch (e: Exception) {

                val message = e.message
                    ?: "Не удалось загрузить данные"

                _error.value = message
                _events.tryEmit(message)

            } finally {
                _isLoading.value = false
            }
        }
    }
}