package rachman.forniandi.testfeandroidnew.presentation

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import rachman.forniandi.testfeandroidnew.domain.UserEntity
import rachman.forniandi.testfeandroidnew.domain.usecase.ListUserUseCase
import rachman.forniandi.testfeandroidnew.networkUtils.NetworkResponse
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(private val useCase: ListUserUseCase): ViewModel(){

    private val _users = MutableLiveData<NetworkResponse<List<UserEntity>?>> ()

    val users : MutableLiveData<NetworkResponse<List<UserEntity>?>> get() = _users

    fun getDataUsers() = viewModelScope.launch {
            useCase.getListDataUsers().collect{
                _users.value = it as NetworkResponse<List<UserEntity>>
        }
    }
}