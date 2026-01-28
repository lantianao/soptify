package com.laioffer.spotify.repository

import com.laioffer.spotify.datamodel.Section
import com.laioffer.spotify.network.NetworkApi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext
import retrofit2.Response
import javax.inject.Inject
//Model
class HomeRepository @Inject constructor(
    private val networkApi: NetworkApi
) {
//    suspend fun getHomeSection():List<Section>{
//        return withContext(Dispatchers.IO){
//            //main thread safe?
//            val response: Response<List<Section>> = networkApi.getHomeFeed().execute()
//            val sections: List<Section>? = response.body()
//            sections ?: listOf()
//        }
//
//    }
    suspend fun getHomeSections(): List<Section> = withContext(Dispatchers.IO) {
    //delay(3000)
    networkApi.getHomeFeed().execute().body()!!
    }
}