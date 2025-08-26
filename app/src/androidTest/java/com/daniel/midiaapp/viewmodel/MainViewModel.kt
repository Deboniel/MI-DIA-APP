package com.daniel.midiaapp.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import com.daniel.midiaapp.model.EstadoRepository

class  MainViewModel : ViewModel() {
    private val repository = EstadoRepository()
    val estado: LiveData<String> = repository.estado
    fun actualizarEstado(etapa: String) {
        repository.actualizarEstado(etapa)
    }
}