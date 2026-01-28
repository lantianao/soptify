package com.laioffer.spotify.player

import android.content.Context
import com.google.android.exoplayer2.ExoPlayer
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module//这个类是“提供依赖的地方”。
@InstallIn(SingletonComponent::class)//这个 Module 里的依赖，放到 整个app
object PlayerModule {

    @Provides   // 告诉 Hilt：这个方法“怎么创建对象”
    @Singleton // 告诉 Hilt：这个对象“全局只创建一个”
    fun providesPlayer(@ApplicationContext context: Context): ExoPlayer {
        return ExoPlayer.Builder(context).build()
    }
}
