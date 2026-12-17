package com.example.pertemuan14.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pertemuan14.modeldata.Siswa
import com.example.pertemuan14.repositori.RepositorySiswa
import kotlinx.coroutines.launch

sealed interface StatusUiSiswa {
    data object Loading : StatusUiSiswa
    data class Success(val siswa: List<Siswa>) : StatusUiSiswa
    data object Error : StatusUiSiswa
}

class HomeViewModel(
    private val repositorySiswa: RepositorySiswa
) : ViewModel() {

    var statusUiSiswa: StatusUiSiswa by
    mutableStateOf(StatusUiSiswa.Loading)
        private set

    fun loadSiswa() {
        viewModelScope.launch {
            statusUiSiswa = StatusUiSiswa.Loading

            statusUiSiswa = try {
                val data = repositorySiswa.getDataSiswa()
                StatusUiSiswa.Success(data)
            } catch (e: Exception) {
                StatusUiSiswa.Error
            }
        }
    }
}