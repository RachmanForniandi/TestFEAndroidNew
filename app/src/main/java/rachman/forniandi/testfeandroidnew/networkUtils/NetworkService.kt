package rachman.forniandi.testfeandroidnew.networkUtils

import rachman.forniandi.testfeandroidnew.models.ResponseListData
import retrofit2.Response
import retrofit2.http.GET

interface NetworkService {

    @GET("users")
    suspend fun getListData(): Response<List<ResponseListData>>
}