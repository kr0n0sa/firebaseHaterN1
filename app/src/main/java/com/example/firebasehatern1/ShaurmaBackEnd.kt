package com.example.firebasehatern1

data class ShaurmaBackEnd(
    var id: String? = null,
    var shaurmaName: String? = "",
    var shaurmaSize: Int? = 0,
    var without: List<String>? = emptyList(),
    var extra: List<String>? = emptyList(),
    var address: String? = ""
)