package rachman.forniandi.testfeandroid.domain.usecase

import kotlinx.coroutines.flow.Flow
import rachman.forniandi.testfeandroid.models.DataUsers
import rachman.forniandi.testfeandroid.networkUtils.NetworkResponse

interface ListUserUseCase {

    fun getListDataUsers(): Flow<NetworkResponse<List<DataUsers?>?>>

}