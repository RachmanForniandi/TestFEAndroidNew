package rachman.forniandi.testfeandroidnew.repositories

import kotlinx.coroutines.flow.Flow
import rachman.forniandi.testfeandroidnew.domain.UserEntity
import rachman.forniandi.testfeandroidnew.networkUtils.NetworkResponse

interface ListUserRepository {

    fun getDataUsers(): Flow<NetworkResponse<List<UserEntity>>>
}