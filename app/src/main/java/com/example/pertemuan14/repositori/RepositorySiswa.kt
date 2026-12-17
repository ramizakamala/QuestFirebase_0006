package com.example.pertemuan14.repositori

import com.example.pertemuan14.modeldata.Siswa
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await
import kotlin.math.abs

interface RepositorySiswa {
    suspend fun getDataSiswa(): List<Siswa>
    suspend fun postDataSiswa(siswa: Siswa)
    suspend fun getSiswaById(id: Long): Siswa?
    suspend fun updateSiswa(siswa: Siswa)
    suspend fun deleteSiswa(id: Long)
}

class FirebaseRepositorySiswa : RepositorySiswa {
    private val db = FirebaseFirestore.getInstance()
    private val collection = db.collection("siswa")

    override suspend fun getDataSiswa(): List<Siswa> {
        return try {
            collection.get().await().documents.map { doc ->
                val idLong = doc.getLong("id") ?: abs(doc.id.hashCode().toLong())
                Siswa(
                    id = idLong,
                    nama = doc.getString("nama") ?: "",
                    alamat = doc.getString("alamat") ?: "",
                    telpon = doc.getString("telpon") ?: ""
                )
            }
        } catch (e: Exception) {
            e.printStackTrace()
            emptyList()
        }
    }

    override suspend fun postDataSiswa(siswa: Siswa) {
        try {
            val docRef = if (siswa.id == 0L) {
                collection.document()
            } else {
                collection.document(siswa.id.toString())
            }

            val generatedId = if (siswa.id != 0L) siswa.id else abs(docRef.id.hashCode().toLong())

            val data = hashMapOf(
                "id" to generatedId,
                "nama" to siswa.nama,
                "alamat" to siswa.alamat,
                "telpon" to siswa.telpon
            )

            docRef.set(data).await()
        } catch (e: Exception) {
            e.printStackTrace()
            throw e
        }
    }

    override suspend fun getSiswaById(id: Long): Siswa? {
        return try {
            val snapshot = collection.whereEqualTo("id", id).get().await()
            if (!snapshot.isEmpty) {
                val doc = snapshot.documents[0]
                Siswa(
                    id = doc.getLong("id") ?: id,
                    nama = doc.getString("nama") ?: "",
                    alamat = doc.getString("alamat") ?: "",
                    telpon = doc.getString("telpon") ?: ""
                )
            } else {
                null
            }
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    override suspend fun updateSiswa(siswa: Siswa) {
        try {
            val snapshot = collection.whereEqualTo("id", siswa.id).get().await()
            if (!snapshot.isEmpty) {
                val docId = snapshot.documents[0].id
                collection.document(docId).set(
                    hashMapOf(
                        "id" to siswa.id,
                        "nama" to siswa.nama,
                        "alamat" to siswa.alamat,
                        "telpon" to siswa.telpon
                    )
                ).await()
            }
        } catch (e: Exception) {
            e.printStackTrace()
            throw e
        }
    }

    override suspend fun deleteSiswa(id: Long) {
        try {
            val snapshot = collection.whereEqualTo("id", id).get().await()
            if (!snapshot.isEmpty) {
                val docId = snapshot.documents[0].id
                collection.document(docId).delete().await()
            }
        } catch (e: Exception) {
            e.printStackTrace()
            throw e
        }
    }
}