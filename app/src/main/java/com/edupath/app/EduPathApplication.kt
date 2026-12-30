package com.edupath.app

import android.app.Application

class EduPathApplication : Application() {
    val container by lazy { AppContainer(this) }
}
