package rachman.forniandi.testfeandroidnew.domain.usecase

import kotlinx.coroutines.flow.Flow
import rachman.forniandi.testfeandroidnew.domain.UserEntity
import rachman.forniandi.testfeandroidnew.networkUtils.NetworkResponse

interface ListUserUseCase {

    fun getListDataUsers(): Flow<NetworkResponse<List<UserEntity>>>

}