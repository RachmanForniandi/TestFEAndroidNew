package rachman.forniandi.testfeandroid.repositories

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import rachman.forniandi.testfeandroid.data.RemoteSourceData
import rachman.forniandi.testfeandroid.domain.UserEntity
import rachman.forniandi.testfeandroid.networkUtils.NetworkResponse
import javax.inject.Inject

class ListUserRepositoryImpl @Inject constructor(
    private val remoteSourceData: RemoteSourceData
): ListUserRepository  {

    override fun getDataUsers()= flow {
        emit(NetworkResponse.Loading())
        try {
            val response = remoteSourceData.getDataUsers()
            val result = response.body()?.responseListData
            emit(NetworkResponse.Success(result))
        }catch (e: Exception){
            emit(NetworkResponse.Error(e.message.toString()))
        }
    }

}