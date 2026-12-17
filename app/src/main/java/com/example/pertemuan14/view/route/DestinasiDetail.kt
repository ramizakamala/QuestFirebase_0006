package com.example.pertemuan14.view.route

import com.example.pertemuan14.R

object DestinasiDetail : DestinasiNavigasi {
    override val route = "detail"
    override val titleRes = R.string.detail_siswa
    const val itemIdWithArgs = "itemId"
    val routeWithArgs = "$route/{$itemIdWithArgs}"
}