package com.toolbox.schonfeld.presentation.home.viewmodels

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import androidx.lifecycle.Observer
import com.toolbox.schonfeld.domain.common.base.BaseResult
import com.toolbox.schonfeld.domain.home.entity.CarouselItem
import com.toolbox.schonfeld.domain.home.usecase.HomeUseCase
import com.toolbox.schonfeld.presentation.common.ViewState
import com.toolbox.schonfeld.presentation.home.activities.HomeViewState
import io.mockk.coEvery
import io.mockk.mockk
import io.mockk.verifyOrder
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.mockito.MockitoAnnotations
import org.mockito.junit.MockitoJUnitRunner

@ExperimentalCoroutinesApi
@RunWith(MockitoJUnitRunner::class)
class HomeViewModelTest {

    @get:Rule
    val instantExecutorRule = InstantTaskExecutorRule()

    private var homeUseCase: HomeUseCase = mockk()

    private var observer: Observer<ViewState?> = mockk(relaxed = true)

    private lateinit var viewModel: HomeViewModel

    private val testDispatcher = StandardTestDispatcher()

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
        MockitoAnnotations.initMocks(this)
        viewModel = HomeViewModel(homeUseCase)
        viewModel.state.observeForever(observer)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `emits IsLoading then Success when init`() {
        val response = listOf<CarouselItem>()
        val result = BaseResult.Success(response)

        coEvery { homeUseCase.getFilms() } returns result

        viewModel.getFilms()
        testDispatcher.scheduler.advanceUntilIdle()

        verifyOrder {
            observer.onChanged(ViewState.IsLoading)
            observer.onChanged(HomeViewState.Success(response))
        }
    }
}