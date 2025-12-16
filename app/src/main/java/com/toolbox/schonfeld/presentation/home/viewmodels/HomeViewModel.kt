package com.toolbox.schonfeld.presentation.home.viewmodels

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.toolbox.schonfeld.domain.common.base.BaseResult
import com.toolbox.schonfeld.domain.home.usecase.HomeUseCase
import com.toolbox.schonfeld.presentation.common.ViewState
import com.toolbox.schonfeld.presentation.home.activities.HomeViewState.*
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import java.net.UnknownHostException
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val useCase: HomeUseCase,
) : ViewModel() {

    private val _state = MutableLiveData<ViewState>(ViewState.Init)
    val state: LiveData<ViewState> get() = _state

    init {
        _state.value = ViewState.Init
    }

    private fun setLoading() {
        _state.value = ViewState.IsLoading
    }

    fun getFilms() {
        viewModelScope.launch {
            setLoading()
            try {
                val response = useCase.getFilms()
                if (response is BaseResult.Success) {
                    _state.value = Success(response.data)
                } else if (response is BaseResult.Error){
                    _state.value = Error(response.message)
                }
            } catch (e: Exception) {
                if (e is UnknownHostException) {
                    _state.value = ViewState.ConnectionError
                }
            }
        }
    }
}