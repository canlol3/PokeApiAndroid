package com.example.prueba1.di

import com.example.prueba1.data.PokemonDataSource
import com.example.prueba1.data.local.PokemonLocalDataSource
import com.example.prueba1.data.remote.PokemonRemoteDataSource
import com.example.prueba1.data.repository.PokemonRepository
import com.example.prueba1.data.repository.PokemonRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Qualifier
import javax.inject.Singleton
@Module
@InstallIn(SingletonComponent::class)
abstract class AppModule {
    @Singleton
    @Binds
    @RemoteDataSource
    abstract fun bindsRemoteDataSource(
        ds: PokemonRemoteDataSource
    ): PokemonDataSource
    @Singleton
    @Binds
    @LocalDataSource
    abstract fun bindsLocalDataSource(
        ds: PokemonLocalDataSource
    ): PokemonDataSource
    @Binds
    @Singleton
    abstract fun bindRepository(
        repository: PokemonRepositoryImpl
    ): PokemonRepository
}
@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class LocalDataSource
@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class RemoteDataSource