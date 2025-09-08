package rachman.forniandi.testfeandroid.repositories

import kotlinx.coroutines.flow.Flow
import rachman.forniandi.testfeandroid.domain.UserEntity
import rachman.forniandi.testfeandroid.models.DataUsers
import rachman.forniandi.testfeandroid.networkUtils.NetworkResponse

interface ListUserRepository {

    fun getDataUsers(): Flow<NetworkResponse<List<DataUsers?>?>>
}