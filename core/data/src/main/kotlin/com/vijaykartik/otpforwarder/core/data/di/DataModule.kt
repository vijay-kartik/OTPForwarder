package com.vijaykartik.otpforwarder.core.data.di

import com.vijaykartik.otpforwarder.core.common.coroutines.ApplicationScope
import com.vijaykartik.otpforwarder.core.database.RoomEmailDestinationRepository
import com.vijaykartik.otpforwarder.core.database.RoomForwardingRepository
import com.vijaykartik.otpforwarder.core.database.RoomSmsDestinationRepository
import com.vijaykartik.otpforwarder.core.datastore.DataStoreSettingsRepository
import com.vijaykartik.otpforwarder.core.domain.EmailDestinationRepository
import com.vijaykartik.otpforwarder.core.domain.ForwardingRepository
import com.vijaykartik.otpforwarder.core.domain.SettingsRepository
import com.vijaykartik.otpforwarder.core.domain.SmsDestinationRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.SupervisorJob
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class DataBindModule {

    @Binds
    @Singleton
    abstract fun bindForwardingRepository(
        impl: RoomForwardingRepository,
    ): ForwardingRepository

    @Binds
    @Singleton
    abstract fun bindSettingsRepository(
        impl: DataStoreSettingsRepository,
    ): SettingsRepository

    @Binds
    @Singleton
    abstract fun bindSmsDestinationRepository(
        impl: RoomSmsDestinationRepository,
    ): SmsDestinationRepository

    @Binds
    @Singleton
    abstract fun bindEmailDestinationRepository(
        impl: RoomEmailDestinationRepository,
    ): EmailDestinationRepository
}

@Module
@InstallIn(SingletonComponent::class)
object DataProvideModule {

    /**
     * Application-scoped [CoroutineScope] for work that must outlive ViewModels
     * (e.g. collecting from [com.vijaykartik.otpforwarder.core.sms.SmsEventBus]
     * to trigger forwarding, or writing to repositories from background services).
     *
     * Uses [SupervisorJob] so that a child failure does not cancel sibling collectors.
     */
    @Provides
    @Singleton
    @ApplicationScope
    fun provideApplicationScope(): CoroutineScope =
        CoroutineScope(SupervisorJob())
}
