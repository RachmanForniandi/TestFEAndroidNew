package rachman.forniandi.testfeandroid.domain

import com.google.gson.annotations.SerializedName
import java.io.Serializable

data class UserEntity(
    val id: Int,
    val name: String,
    val email: String,

): Serializable


