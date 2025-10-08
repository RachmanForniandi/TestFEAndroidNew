package rachman.forniandi.testfeandroidnew.domain

import rachman.forniandi.testfeandroidnew.domain.usecase.ListUserUseCase
import rachman.forniandi.testfeandroidnew.repositories.ListUserRepository
import javax.inject.Inject


class ListUserDataInteractor @Inject constructor(private val listUserRepository: ListUserRepository):
    ListUserUseCase{

    override fun getListDataUsers()= listUserRepository.getDataUsers()
}