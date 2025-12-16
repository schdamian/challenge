package com.toolbox.schonfeld.presentation.detail.viewmodels

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.toolbox.schonfeld.domain.common.base.BaseResult
import com.toolbox.schonfeld.domain.home.usecase.HomeUseCase
import com.toolbox.schonfeld.presentation.common.ViewState
import com.toolbox.schonfeld.presentation.detail.activities.DetailViewState
import com.toolbox.schonfeld.presentation.detail.activities.DetailViewState.Success
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import java.net.UnknownHostException
import javax.inject.Inject

@HiltViewModel
class DetailViewModel @Inject constructor(private val useCase: HomeUseCase) : ViewModel() {

    private val _state = MutableLiveData<ViewState>(ViewState.Init)
    val state: LiveData<ViewState> get() = _state

    init {
        _state.value = ViewState.Init
    }

    private fun setLoading() {
        _state.value = ViewState.IsLoading
    }

    fun getFilm(id: String) {
        viewModelScope.launch {
            setLoading()
            try {
                val response = useCase.getFilm(id)
                if (response is BaseResult.Success) {
                    _state.value = Success(response.data)
                } else {
                    _state.value = DetailViewState.Error
                }
            } catch (e: Exception) {
                if (e is UnknownHostException) {
                    _state.value = ViewState.ConnectionError
                }
            }
        }
    }
}