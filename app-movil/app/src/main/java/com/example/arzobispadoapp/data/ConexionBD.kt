package com.example.arzobispadoapp.data

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import com.example.arzobispadoapp.model.EstadoRecinto
import com.example.arzobispadoapp.model.Evento
import com.example.arzobispadoapp.model.Templo
import com.example.arzobispadoapp.model.Visita

object ConexionBD {
    // Se cambia el nombre cada vez que el esquema cambia (se agregaron columnas/tablas).
    // Así cada instalación parte con la BD nueva en vez de fallar por columnas inexistentes
    // en una BD vieja ya creada en el dispositivo/emulador.
    private const val DB_NAME = "arzobispado_v3.db"

    fun obtenerBaseDeDatos(context: Context): SQLiteDatabase {
        val dbFile = context.getDatabasePath(DB_NAME)
        if (!dbFile.exists()) {
            dbFile.parentFile?.mkdirs()
        }
        val db = SQLiteDatabase.openOrCreateDatabase(dbFile, null)
        db.execSQL(
            "CREATE TABLE IF NOT EXISTS templos (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "nombre TEXT, " +
                    "direccion TEXT, " +
                    "comuna TEXT, " +
                    "latitud REAL, " +
                    "longitud REAL, " +
                    "horarioApertura TEXT, " +
                    "horarioCierre TEXT, " +
                    "descripcion TEXT, " +
                    "imagenRes TEXT, " +
                    "estado TEXT, " +
                    "esFavorito INTEGER DEFAULT 0)"
        )
        db.execSQL(
            "CREATE TABLE IF NOT EXISTS eventos (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "temploId INTEGER, " +
                    "titulo TEXT, " +
                    "descripcion TEXT, " +
                    "fecha TEXT, " +
                    "tipo TEXT)"
        )
        db.execSQL(
            "CREATE TABLE IF NOT EXISTS visitas (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "temploId INTEGER, " +
                    "temploNombre TEXT, " +
                    "fecha TEXT, " +
                    "hora TEXT, " +
                    "cantidadPersonas INTEGER, " +
                    "requiereGuia INTEGER, " +
                    "guiaAsignado TEXT)"
        )
        db.execSQL(
            "CREATE TABLE IF NOT EXISTS rutas (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "titulo TEXT, " +
                    "descripcion TEXT, " +
                    "temploIds TEXT, " +
                    "tiempoEstimadoMinutos INTEGER)"
        )
        return db
    }

    fun obtenerTemplos(context: Context): List<Templo> {
        val lista = mutableListOf<Templo>()
        val db = obtenerBaseDeDatos(context)
        val cursor = db.rawQuery(
            "SELECT id, nombre, direccion, comuna, latitud, longitud, horarioApertura, " +
                    "horarioCierre, descripcion, imagenRes, estado, esFavorito FROM templos",
            null
        )

        if (cursor.moveToFirst()) {
            do {
                lista.add(
                    Templo(
                        id = cursor.getInt(0),
                        nombre = cursor.getString(1) ?: "",
                        direccion = cursor.getString(2) ?: "",
                        comuna = cursor.getString(3) ?: "",
                        latitud = cursor.getDouble(4),
                        longitud = cursor.getDouble(5),
                        horarioApertura = cursor.getString(6) ?: "",
                        horarioCierre = cursor.getString(7) ?: "",
                        descripcion = cursor.getString(8) ?: "",
                        imagenRes = cursor.getString(9) ?: "",
                        estado = runCatching {
                            EstadoRecinto.valueOf(cursor.getString(10) ?: EstadoRecinto.ABIERTO.name)
                        }.getOrDefault(EstadoRecinto.ABIERTO),
                        esFavorito = cursor.getInt(11) == 1
                    )
                )
            } while (cursor.moveToNext())
        }
        cursor.close()
        db.close()
        return lista
    }

    fun agregarTemplo(context: Context, templo: Templo): Boolean {
        val db = obtenerBaseDeDatos(context)
        val values = ContentValues().apply {
            put("nombre", templo.nombre)
            put("direccion", templo.direccion)
            put("comuna", templo.comuna)
            put("latitud", templo.latitud)
            put("longitud", templo.longitud)
            put("horarioApertura", templo.horarioApertura)
            put("horarioCierre", templo.horarioCierre)
            put("descripcion", templo.descripcion)
            put("imagenRes", templo.imagenRes)
            put("estado", templo.estado.name)
            put("esFavorito", if (templo.esFavorito) 1 else 0)
        }
        val resultado = db.insert("templos", null, values)
        db.close()
        return resultado != -1L
    }

    fun actualizarEstadoTemplo(context: Context, temploId: Int, nuevoEstado: EstadoRecinto): Boolean {
        val db = obtenerBaseDeDatos(context)
        val values = ContentValues().apply {
            put("estado", nuevoEstado.name)
        }
        val filasActualizadas = db.update("templos", values, "id = ?", arrayOf(temploId.toString()))
        db.close()
        return filasActualizadas > 0
    }

    fun actualizarFavorito(context: Context, temploId: Int, esFavorito: Boolean): Boolean {
        val db = obtenerBaseDeDatos(context)
        val values = ContentValues().apply {
            put("esFavorito", if (esFavorito) 1 else 0)
        }
        val filasActualizadas = db.update("templos", values, "id = ?", arrayOf(temploId.toString()))
        db.close()
        return filasActualizadas > 0
    }

    fun obtenerEventos(context: Context): List<Evento> {
        val lista = mutableListOf<Evento>()
        val db = obtenerBaseDeDatos(context)
        val cursor = db.rawQuery(
            "SELECT id, temploId, titulo, descripcion, fecha, tipo FROM eventos",
            null
        )
        if (cursor.moveToFirst()) {
            do {
                lista.add(
                    Evento(
                        id = cursor.getInt(0),
                        temploId = cursor.getInt(1),
                        titulo = cursor.getString(2) ?: "",
                        descripcion = cursor.getString(3) ?: "",
                        fecha = cursor.getString(4) ?: "",
                        tipo = cursor.getString(5) ?: ""
                    )
                )
            } while (cursor.moveToNext())
        }
        cursor.close()
        db.close()
        return lista
    }

    fun agregarEvento(context: Context, evento: Evento): Boolean {
        val db = obtenerBaseDeDatos(context)
        val values = ContentValues().apply {
            put("temploId", evento.temploId)
            put("titulo", evento.titulo)
            put("descripcion", evento.descripcion)
            put("fecha", evento.fecha)
            put("tipo", evento.tipo)
        }
        val resultado = db.insert("eventos", null, values)
        db.close()
        return resultado != -1L
    }

    fun obtenerVisitas(context: Context): List<Visita> {
        val lista = mutableListOf<Visita>()
        val db = obtenerBaseDeDatos(context)
        val cursor = db.rawQuery(
            "SELECT id, temploId, temploNombre, fecha, hora, cantidadPersonas, requiereGuia, guiaAsignado FROM visitas",
            null
        )
        if (cursor.moveToFirst()) {
            do {
                lista.add(
                    Visita(
                        id = cursor.getInt(0),
                        temploId = cursor.getInt(1),
                        temploNombre = cursor.getString(2) ?: "",
                        fecha = cursor.getString(3) ?: "",
                        hora = cursor.getString(4) ?: "",
                        cantidadPersonas = cursor.getInt(5),
                        requiereGuia = cursor.getInt(6) == 1,
                        guiaAsignado = cursor.getString(7) ?: ""
                    )
                )
            } while (cursor.moveToNext())
        }
        cursor.close()
        db.close()
        return lista
    }

    fun agregarVisita(context: Context, visita: Visita): Boolean {
        val db = obtenerBaseDeDatos(context)
        val values = ContentValues().apply {
            put("temploId", visita.temploId)
            put("temploNombre", visita.temploNombre)
            put("fecha", visita.fecha)
            put("hora", visita.hora)
            put("cantidadPersonas", visita.cantidadPersonas)
            put("requiereGuia", if (visita.requiereGuia) 1 else 0)
            put("guiaAsignado", visita.guiaAsignado)
        }
        val resultado = db.insert("visitas", null, values)
        db.close()
        return resultado != -1L
    }

    fun obtenerRutas(context: Context): List<RutaGuardada> {
        val lista = mutableListOf<RutaGuardada>()
        val db = obtenerBaseDeDatos(context)
        val cursor = db.rawQuery(
            "SELECT id, titulo, descripcion, temploIds, tiempoEstimadoMinutos FROM rutas",
            null
        )
        if (cursor.moveToFirst()) {
            do {
                lista.add(
                    RutaGuardada(
                        id = cursor.getInt(0),
                        titulo = cursor.getString(1) ?: "",
                        descripcion = cursor.getString(2) ?: "",
                        temploIds = (cursor.getString(3) ?: "")
                            .split(",")
                            .mapNotNull { it.trim().toIntOrNull() },
                        tiempoEstimadoMinutos = cursor.getInt(4)
                    )
                )
            } while (cursor.moveToNext())
        }
        cursor.close()
        db.close()
        return lista
    }

    fun agregarRuta(context: Context, titulo: String, descripcion: String, temploIds: List<Int>, tiempoEstimadoMinutos: Int): Boolean {
        val db = obtenerBaseDeDatos(context)
        val values = ContentValues().apply {
            put("titulo", titulo)
            put("descripcion", descripcion)
            put("temploIds", temploIds.joinToString(","))
            put("tiempoEstimadoMinutos", tiempoEstimadoMinutos)
        }
        val resultado = db.insert("rutas", null, values)
        db.close()
        return resultado != -1L
    }
}

/** Fila cruda leída de la tabla "rutas" (los ids de templo se resuelven en el repositorio). */
data class RutaGuardada(
    val id: Int,
    val titulo: String,
    val descripcion: String,
    val temploIds: List<Int>,
    val tiempoEstimadoMinutos: Int
)
