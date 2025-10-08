package rachman.forniandi.testfeandroidnew.domain

import rachman.forniandi.testfeandroidnew.models.ResponseListData

object DataMapper {
    fun mapResponseToDomain(input: List<ResponseListData>): List<UserEntity> {
        return input.map {
            UserEntity(
                id = it.id,
                name = it.name,
                username = it.username,
                email = it.email,
                phone = it.phone,
                website = it.website
            )
        }
    }
}
