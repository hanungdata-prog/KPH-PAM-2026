package com.hanung.handson.p11.di

import com.hanung.handson.p11.ClockProvider
import com.hanung.handson.p11.Counter
import com.hanung.handson.p11.RealClockProvider
import com.hanung.handson.p11.SessionLogger
import org.koin.dsl.module

val appModule = module {
    single { Counter() }
    single<ClockProvider> { RealClockProvider() }
    single { SessionLogger(get()) }
}
