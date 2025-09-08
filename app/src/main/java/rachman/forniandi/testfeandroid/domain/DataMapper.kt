package rachman.forniandi.testfeandroid.domain

fun List<UserEntity>.toDataEntity()= map {
    UserEntity(
        id = it.id,
        name = it.name,
        email = it.email,
    )
}