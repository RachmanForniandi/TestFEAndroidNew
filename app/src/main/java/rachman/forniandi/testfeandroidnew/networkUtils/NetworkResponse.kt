package rachman.forniandi.testfeandroidnew.networkUtils

sealed class NetworkResponse<out R>{
    data class Loading<out T>(val data: T? = null):NetworkResponse<T>()

    data class Success<out T>(val data: T): NetworkResponse<T>()

    data class Error(val errorMessage: String): NetworkResponse<Nothing>()

}