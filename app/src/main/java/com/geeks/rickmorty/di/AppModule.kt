import com.geeks.rickmorty.data.datasource.RickAndMortyApi
import com.geeks.rickmorty.data.datasource.createHttpLoggingInterceptor
import com.geeks.rickmorty.data.datasource.createOkHttpClient
import com.geeks.rickmorty.data.datasource.createRetrofit
import org.koin.dsl.module
import retrofit2.Retrofit

val networkModule = module {

    single { createHttpLoggingInterceptor() }

    single { createOkHttpClient(get()) }

    single { createRetrofit(get()) }

    single<RickAndMortyApi> {
        get<Retrofit>().create(RickAndMortyApi::class.java)
    }
}
