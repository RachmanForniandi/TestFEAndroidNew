package rachman.forniandi.testfeandroid.networkUtils

import rachman.forniandi.testfeandroid.models.ResponseListData
import retrofit2.Response
import retrofit2.http.GET

interface NetworkService {

    @GET("users")
    suspend fun getListData(): Response<ResponseListData>
}