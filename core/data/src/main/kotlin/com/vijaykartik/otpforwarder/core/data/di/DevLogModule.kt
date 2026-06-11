package com.vijaykartik.otpforwarder.core.data.di

import com.vijaykartik.otpforwarder.core.data.InMemoryDevLogRepository
import com.vijaykartik.otpforwarder.core.domain.DevLogRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class DevLogModule {

    @Binds
    @Singleton
    abstract fun bindDevLogRepository(
        impl: InMemoryDevLogRepository,
    ): DevLogRepository
}
