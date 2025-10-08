package rachman.forniandi.testfeandroidnew.repositories

import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flow
import rachman.forniandi.testfeandroidnew.data.RemoteSourceData
import rachman.forniandi.testfeandroidnew.domain.DataMapper
import rachman.forniandi.testfeandroidnew.domain.UserEntity
import rachman.forniandi.testfeandroidnew.networkUtils.NetworkResponse
import javax.inject.Inject

class ListUserRepositoryImpl @Inject constructor(
    private val remoteSourceData: RemoteSourceData
) : ListUserRepository {

    override fun getDataUsers() = flow {
        emit(NetworkResponse.Loading())

        val response = remoteSourceData.getDataUsers()
        val body = response.body()

        if (body != null) {
            val mappedData: List<UserEntity> = DataMapper.mapResponseToDomain(body)
            emit(NetworkResponse.Success(mappedData))
        } else {
            emit(NetworkResponse.Error("Response body is null"))
        }
    }.catch { e ->
        emit(NetworkResponse.Error(e.message ?: "Unknown error"))
    }
}