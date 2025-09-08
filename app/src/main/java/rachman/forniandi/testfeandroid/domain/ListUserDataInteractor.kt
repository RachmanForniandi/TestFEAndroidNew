package rachman.forniandi.testfeandroid.domain

import rachman.forniandi.testfeandroid.domain.usecase.ListUserUseCase
import rachman.forniandi.testfeandroid.repositories.ListUserRepository
import javax.inject.Inject


class ListUserDataInteractor @Inject constructor(private val listUserRepository: ListUserRepository):
    ListUserUseCase{

    override fun getListDataUsers()= listUserRepository.getDataUsers()
}