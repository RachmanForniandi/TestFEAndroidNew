package rachman.forniandi.testfeandroid.data

import rachman.forniandi.testfeandroid.networkUtils.NetworkService
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class RemoteSourceData @Inject constructor(
    private val networkService: NetworkService
){
    suspend fun getDataUsers() = networkService.getListData()
}