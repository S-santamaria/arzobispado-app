package com.example.arzobispadoapp.data

import org.junit.Test
import org.junit.Assert.*

class RepositorioDatosTest {

    @Test
    fun `login con credenciales correctas devuelve el usuario`() {
        val usuario = RepositorioDatos.validarLogin("turista@arzobispado.cl", "123456")
        assertNotNull(usuario)
        assertEquals("María Torres", usuario?.nombreCompleto)
    }

    @Test
    fun `login con clave incorrecta devuelve null`() {
        val usuario = RepositorioDatos.validarLogin("turista@arzobispado.cl", "claveMala")
        assertNull(usuario)
    }

    @Test
    fun `login con correo inexistente devuelve null`() {
        val usuario = RepositorioDatos.validarLogin("noexiste@arzobispado.cl", "123456")
        assertNull(usuario)
    }

    @Test
    fun `asignar guia cuando se requiere devuelve un nombre valido`() {
        val guia = RepositorioDatos.asignarGuiaSiCorresponde(true)
        assertTrue(guia.isNotBlank())
        assertNotEquals("Sin guías disponibles", guia)
    }

    @Test
    fun `asignar guia cuando no se requiere devuelve vacio`() {
        val guia = RepositorioDatos.asignarGuiaSiCorresponde(false)
        assertEquals("", guia)
    }
}