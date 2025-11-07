package com.paola.myapplication.ViewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.paola.myapplication.Room.Entity.User
import com.paola.myapplication.Room.Repository.Repository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class UserViewModel @Inject constructor(private val repository: Repository): ViewModel() {
  var userList: MutableStateFlow<List<User>> = MutableStateFlow(emptyList())
        private set

    init{
        viewModelScope.launch(Dispatchers.IO){
            repository.getAllUsers().collect{
                if(it.isEmpty()){
                    userList.value = emptyList()
                    return@collect
                }
                userList.value = it
                }
        }
    }

    fun addUser(user: User) = viewModelScope.launch {
        repository.insert(user)
    }

}
