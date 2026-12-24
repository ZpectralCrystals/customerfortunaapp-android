
package com.fortuna.customerfortuna.di

import com.fortuna.data.repository.AuthRepositoryImpl
import com.fortuna.data.repository.CatalogRepositoryImpl
import com.fortuna.data.repository.GuaranteeRepositoryImpl
import com.fortuna.data.repository.LoanRepositoryImpl
import com.fortuna.data.repository.MainRepositoryImpl
import com.fortuna.data.repository.PasswordRecoveryRepositoryImpl
import com.fortuna.data.repository.PointsRepositoryImpl
import com.fortuna.data.repository.RegisterRepositoryImpl
import com.fortuna.data.repository.UserRepositoryImpl

import com.fortuna.domain.repository.AuthRepository
import com.fortuna.domain.repository.CatalogRepository
import com.fortuna.domain.repository.GuaranteeRepository
import com.fortuna.domain.repository.LoanRepository
import com.fortuna.domain.repository.MainRepository
import com.fortuna.domain.repository.PasswordRecoveryRepository
import com.fortuna.domain.repository.PointsRepository
import com.fortuna.domain.repository.RegisterRepository
import com.fortuna.domain.repository.UserRepository

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindGuaranteeRepository(
        impl: GuaranteeRepositoryImpl
    ): GuaranteeRepository

    @Binds
    @Singleton
    abstract fun bindLoanRepository(
        impl: LoanRepositoryImpl
    ): LoanRepository

    @Binds
    @Singleton
    abstract fun bindAuthRepository(
        impl: AuthRepositoryImpl
    ): AuthRepository

    @Binds
    @Singleton
    abstract fun bindRegisterRepository(
        impl: RegisterRepositoryImpl
    ): RegisterRepository

    @Binds
    abstract fun bindCatalogRepository(
        impl: CatalogRepositoryImpl
    ): CatalogRepository

    @Binds
    @Singleton
    abstract fun bindMainRepository(
        impl: MainRepositoryImpl
    ): MainRepository

    @Binds
    abstract fun bindPointsRepository(
        impl: PointsRepositoryImpl
    ): PointsRepository

    @Binds
    @Singleton
    abstract fun bindPasswordRecoveryRepository(
        impl: PasswordRecoveryRepositoryImpl
    ): PasswordRecoveryRepository

    @Binds
    @Singleton
    abstract fun bindUserRepository(
        impl: UserRepositoryImpl
    ): UserRepository
}
