package com.toolbox.schonfeld.presentation.common

open class ViewState {
    data object Init : ViewState()
    data object IsLoading : ViewState()
    data object ConnectionError : ViewState()
}