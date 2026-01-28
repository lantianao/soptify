package com.laioffer.spotify.network

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

//object 是 Kotlin 的关键字，用来直接定义一个“单例对象（Singleton）”。
////object = 不用 new、全局唯一、只会有一个实例的类,类似于static
@Module//告诉 Hilt：这是一个“提供依赖”的类;没有 @Module，Hilt 不会处理这个类。
//这个 Module 提供的对象，安装在“应用级别,生命周期 = 整个 App
@InstallIn(SingletonComponent::class)
object NetworkModule {
    private const val BASE_URL = "http://10.0.2.2:8080/"

    @Provides//告诉 Hilt：下面这个函数“返回的对象”可以被注入
    @Singleton//整个 App 只创建一个 Retrofit 实例
    fun provideRetrofit(): Retrofit {//当你需要 Retrofit 时，就调用这个函数
        return Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())//JSON 转换器
            .client(OkHttpClient())// HTTP 客户端
            .build()//构建Retrofit，Retrofit 是 Android/Java 里最常用的网络请求库之一

//
//                Retrofit 底层用的是 OkHttp
//        这里使用的是默认配置的 OkHttpClient
    }
    @Provides
    @Singleton
    //Hilt 自动把 provideRetrofit()的Retrofit 传进来
    fun provideApi(retrofit: Retrofit): NetworkApi {
        return retrofit.create(NetworkApi::class.java)
    }

}