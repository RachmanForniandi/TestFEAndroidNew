package rachman.forniandi.testfeandroidnew.data

import rachman.forniandi.testfeandroidnew.models.ResponseListData
import rachman.forniandi.testfeandroidnew.networkUtils.NetworkService
import retrofit2.Response
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class RemoteSourceData @Inject constructor(
    private val networkService: NetworkService
){
    suspend fun getDataUsers(): Response<List<ResponseListData>> {
        return networkService.getListData()
    }
}