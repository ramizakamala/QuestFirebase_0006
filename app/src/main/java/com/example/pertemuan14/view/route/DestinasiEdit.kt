package com.example.pertemuan14.view.route

import com.example.pertemuan14.R

object DestinasiEdit : DestinasiNavigasi {
    override val route = "edit"
    override val titleRes = R.string.edit_siswa
    const val itemIdWithArgs = "itemId"
    val routeWithArgs = "$route/{$itemIdWithArgs}"
}