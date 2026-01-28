package com.laioffer.spotify.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.laioffer.spotify.datamodel.Section
import com.laioffer.spotify.repository.HomeRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject
//ViewModel
@HiltViewModel
class HomeViewModel @Inject constructor(
    private val repository: HomeRepository
): ViewModel() {//ViewModel 用来保存和管理 UI 状态

    // model / state
    //MutableStateFlow：可修改的状态流
    private val _uiState = MutableStateFlow(HomeUiState(feed = emptyList(), isLoading = true))
    //对外暴露只读状态 uiState
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()
    // handle event
    fun fetchHomeScreen() {
        //1
        viewModelScope.launch {//// 协程会在 ViewModel 销毁时自动取消
            //以下任务会在viewScope被删除时cancel
            //2
            val sections = repository.getHomeSections()//已经分配了dispatcher//4
            //5
            _uiState.value = HomeUiState(feed = sections, isLoading = false)
        }
        //3
    }
}


data class HomeUiState(
    val feed: List<Section>,
    val isLoading: Boolean
)