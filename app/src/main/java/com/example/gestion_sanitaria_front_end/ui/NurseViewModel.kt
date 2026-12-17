package com.example.gestion_sanitaria_front_end.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.gestion_sanitaria_front_end.data.Nurse
import com.example.gestion_sanitaria_front_end.data.NurseApi
import com.example.gestion_sanitaria_front_end.data.RetrofitClient
import kotlinx.coroutines.launch

/** Resultado de pulsar Entrar en el login. */
enum class EstadoLogin { CARGANDO, CORRECTO, INCORRECTO, CAMPOS_VACIOS, ERROR_CONEXION }

/** Resultado de una búsqueda por nombre. */
sealed interface EstadoBusqueda {
    data object Cargando : EstadoBusqueda
    data class Encontrado(val enfermero: Nurse) : EstadoBusqueda
    data object NoEncontrado : EstadoBusqueda
    data object Error : EstadoBusqueda
}


sealed interface EstadoRegistro {
    data object Cargando : EstadoRegistro
    data object Registrado : EstadoRegistro
    data object DatosInvalidos : EstadoRegistro
    data object Error : EstadoRegistro
}
/**
 * ViewModel compartido por todas las pantallas: guarda los datos que llegan
 * del back-end para que no se pierdan al navegar o al girar la pantalla.
 */
class NurseViewModel(private val api: NurseApi = RetrofitClient.nurseApi) : ViewModel() {

    // ---------- Lista de enfermeros ----------
    var enfermeros by mutableStateOf<List<Nurse>>(emptyList())
        private set
    var cargandoLista by mutableStateOf(false)
        private set
    var errorLista by mutableStateOf(false)
        private set

    fun cargarEnfermeros() {
        cargandoLista = true
        errorLista = false
        viewModelScope.launch {
            try {
                enfermeros = api.listar()
            } catch (e: Exception) {
                errorLista = true
            } finally {
                cargandoLista = false
            }
        }
    }

    // ---------- Login ----------
    var estadoLogin by mutableStateOf<EstadoLogin?>(null)
        private set
    /** Usuario que ha iniciado sesión (null si nadie). */
    var usuarioLogueado by mutableStateOf<String?>(null)
        private set

    fun login(usuario: String, password: String) {
        if (usuario.isBlank() || password.isBlank()) {
            estadoLogin = EstadoLogin.CAMPOS_VACIOS
            return
        }
        estadoLogin = EstadoLogin.CARGANDO
        viewModelScope.launch {
            estadoLogin = try {
                val correcto = api.login(Nurse(username = usuario.trim(), password = password))
                if (correcto) {
                    usuarioLogueado = usuario.trim()
                    EstadoLogin.CORRECTO
                } else {
                    EstadoLogin.INCORRECTO
                }
            } catch (e: Exception) {
                EstadoLogin.ERROR_CONEXION
            }
        }
    }

    fun reiniciarLogin() {
        estadoLogin = null
    }

    // ---------- Búsqueda ----------
    var estadoBusqueda by mutableStateOf<EstadoBusqueda?>(null)
        private set

    fun buscar(nombre: String) {
        if (nombre.isBlank()) {
            estadoBusqueda = null
            return
        }
        estadoBusqueda = EstadoBusqueda.Cargando
        viewModelScope.launch {
            estadoBusqueda = try {
                val respuesta = api.buscarPorNombre(nombre.trim())
                val enfermero = respuesta.body()
                when {
                    respuesta.isSuccessful && enfermero != null -> EstadoBusqueda.Encontrado(enfermero)
                    respuesta.code() == 404 -> EstadoBusqueda.NoEncontrado
                    else -> EstadoBusqueda.Error
                }
            } catch (e: Exception) {
                EstadoBusqueda.Error
            }
        }
    }

    fun limpiarBusqueda() {
        estadoBusqueda = null
    }

    // ---------- Registro ----------
    var estadoRegistro by mutableStateOf<EstadoRegistro?>(null)
        private set

    fun registrarEnfermero(enfermero: Nurse) {
        if (enfermero.fullName.isBlank() ||
            enfermero.username.isBlank() ||
            enfermero.password.isNullOrBlank()
        ) {
            estadoRegistro = EstadoRegistro.DatosInvalidos
            return
        }

        estadoRegistro = EstadoRegistro.Cargando

        viewModelScope.launch {
            estadoRegistro = try {
                val respuesta = api.registrar(enfermero)

                when {
                    respuesta.isSuccessful -> EstadoRegistro.Registrado
                    respuesta.code() == 400 -> EstadoRegistro.DatosInvalidos
                    else -> EstadoRegistro.Error
                }
            } catch (e: Exception) {
                android.util.Log.e("REGISTRO_ERROR", "Error al registrar enfermero", e)
                EstadoRegistro.Error
            }
        }
    }

    fun reiniciarRegistro() {
        estadoRegistro = null
    }
}
