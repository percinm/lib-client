package org.example.project

import io.ktor.client.HttpClient
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.cookies.HttpCookies
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.client.plugins.logging.SIMPLE
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import org.example.project.data.repositoryImpls.BookRepoImpl
import org.example.project.data.repositoryImpls.GenreRepoImpl
import org.example.project.data.repositoryImpls.LogRepoImpl
import org.example.project.data.repositoryImpls.ReservationRepoImpl
import org.example.project.data.repositoryImpls.UserRepoImpl
import org.example.project.data.services.BookService
import org.example.project.data.services.GenreService
import org.example.project.data.services.LogService
import org.example.project.data.services.ReservationService
import org.example.project.data.services.UserService
import org.example.project.domain.repositories.BookRepository
import org.example.project.domain.repositories.GenreRepository
import org.example.project.domain.repositories.LogRepository
import org.example.project.domain.repositories.ReservationRepository
import org.example.project.domain.repositories.UserRepository
import org.example.project.domain.usecases.bookusecases.AddBook
import org.example.project.domain.usecases.bookusecases.GetBookDetails
import org.example.project.domain.usecases.bookusecases.GetBooks
import org.example.project.domain.usecases.bookusecases.GetBooksByAuthor
import org.example.project.domain.usecases.bookusecases.UpdateBook
import org.example.project.domain.usecases.genreusecases.AddGenre
import org.example.project.domain.usecases.genreusecases.DeleteGenre
import org.example.project.domain.usecases.genreusecases.GetGenres
import org.example.project.domain.usecases.genreusecases.UpdateGenre
import org.example.project.domain.usecases.logusecase.GetLogs
import org.example.project.domain.usecases.reservationusecases.AddReservation
import org.example.project.domain.usecases.reservationusecases.DeleteReservation
import org.example.project.domain.usecases.reservationusecases.GetReservation
import org.example.project.domain.usecases.reservationusecases.GetReservationsByKNo
import org.example.project.domain.usecases.reservationusecases.UpdateReservation
import org.example.project.domain.usecases.reservationusecases.UpdateWithAuthReservation
import org.example.project.domain.usecases.userusecases.AuthUpdateUser
import org.example.project.domain.usecases.userusecases.GetUserDetails
import org.example.project.domain.usecases.userusecases.GetUsers
import org.example.project.domain.usecases.userusecases.Login
import org.example.project.domain.usecases.userusecases.Logout
import org.example.project.domain.usecases.userusecases.RegisterUser
import org.example.project.domain.usecases.userusecases.UpdateUser
import org.example.project.presentation.viewmodels.AuthVM
import org.example.project.presentation.viewmodels.BookVM
import org.example.project.presentation.viewmodels.LogVM
import org.example.project.presentation.viewmodels.ReservationVM
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

private val networkModule = module {
    single {
        HttpClient {

            install(Logging) {
                logger = Logger.SIMPLE
                level = LogLevel.ALL
            }

            install(ContentNegotiation) {
                json(Json {
                    ignoreUnknownKeys = true
                    useAlternativeNames = false
                    isLenient = true
                })
            }
            install(HttpCookies)
//            credentials = "include" fetch engine client için
        }
    }
}

private val dataModule = module {
    single { UserService(get()) }
    single { BookService(get()) }
    single { GenreService(get()) }
    single { ReservationService(get()) }
    single { LogService(get()) }
}

private val domainModule = module {
    factory { AddBook(get()) }
    factory { GetBooksByAuthor(get()) }
    factory { GetBookDetails(get()) }
    factory { GetBooks(get()) }
    factory { UpdateBook(get()) }

    factory { GetLogs(get()) }

    factory { AddGenre(get()) }
    factory { DeleteGenre(get()) }
    factory { GetGenres(get()) }
    factory { UpdateGenre(get()) }

    factory { AddReservation(get()) }
    factory { GetReservation(get()) }
    factory { GetReservationsByKNo(get()) }
    factory { UpdateReservation(get()) }
    factory { DeleteReservation(get()) }
    factory { UpdateWithAuthReservation(get()) }

    factory { GetUsers(get()) }
    factory { GetUserDetails(get()) }
    factory { RegisterUser(get()) }
    factory { UpdateUser(get()) }
    factory { AuthUpdateUser(get()) }
    factory { Logout(get()) }
    factory { Login(get()) }
}

private val vmModule = module {
    factory<BookRepository> { BookRepoImpl(get()) }
    factory<UserRepository> { UserRepoImpl(get()) }
    factory<GenreRepository> { GenreRepoImpl(get()) }
    factory<ReservationRepository> { ReservationRepoImpl(get()) }
    factory<LogRepository> { LogRepoImpl(get()) }

    viewModelOf(::AuthVM)
    viewModelOf(::BookVM)
    viewModelOf(::ReservationVM)
    viewModelOf(::LogVM)
}

private var sharedModules = listOf(vmModule, domainModule, dataModule, networkModule)

fun getSharedModules() = sharedModules
