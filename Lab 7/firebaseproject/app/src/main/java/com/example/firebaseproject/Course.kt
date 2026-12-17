package com.example.firebaseproject

import com.google.firebase.firestore.Exclude

data class Course(
    // on below line creating variables.
    // courseID là id của document trên Firestore, không lưu thành một trường dữ liệu.
    @get:Exclude var courseID: String? = "",
    var courseName: String? = "",
    var courseDuration: String? = "",
    var courseDescription: String? = ""
)
