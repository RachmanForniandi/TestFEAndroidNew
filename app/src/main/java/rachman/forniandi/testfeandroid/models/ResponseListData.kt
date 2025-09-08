package rachman.forniandi.testfeandroid.models

import com.google.gson.annotations.SerializedName

data class ResponseListData(

	@field:SerializedName("ResponseListData")
	val responseListData: List<DataUsers?>? = null
)


data class DataUsers(

	@field:SerializedName("name")
	val name: String? = null,

	@field:SerializedName("id")
	val id: Int? = null,

	@field:SerializedName("email")
	val email: String? = null,

)
