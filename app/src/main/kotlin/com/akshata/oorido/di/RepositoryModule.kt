package com.akshata.oorido.di

import dagger.Module
import dagger.Provides
import com.akshata.oorido.data.repository.CountryRepository
import com.akshata.oorido.data.repository.StatusRepository
import javax.inject.Singleton

@Module
class RepositoryModule {
    @Singleton
    @Provides
    fun provideCountryRepository(): CountryRepository {
        return CountryRepository()
    }

    @Singleton
    @Provides
    fun provideStatusRepository(): StatusRepository {
        return StatusRepository()
    }
}
