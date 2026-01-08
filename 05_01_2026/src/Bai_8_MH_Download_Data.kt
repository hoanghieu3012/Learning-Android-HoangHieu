enum class DownloadStatus(val message: String) {
    DOWNLOAD_SUCCESS("Data Download Successful"),
    DOWNLOAD_TIMEOUT("Data Download Time's Up"),
    DOWNLOAD_ERROR("Data Loading Error"),
    NETWORK_ERROR("Network Error"),
}

fun Download(statusCode: Int?) : DownloadStatus {
    if(statusCode == 200) {
        return DownloadStatus.DOWNLOAD_SUCCESS
    }
    if(statusCode == 408) {
        return DownloadStatus.DOWNLOAD_TIMEOUT
    }
    if(statusCode == 503) {
        return DownloadStatus.DOWNLOAD_ERROR
    }
    return DownloadStatus.NETWORK_ERROR
}

fun main(){
    println("nhập server 200,408,503 để tải dữ liệu: ")
    val statusCode: Int = readLine()?.trim()?.toIntOrNull() ?: 0

    val message = when(Download(statusCode)){
        DownloadStatus.DOWNLOAD_SUCCESS -> DownloadStatus.DOWNLOAD_SUCCESS.message
        DownloadStatus.DOWNLOAD_TIMEOUT -> DownloadStatus.DOWNLOAD_TIMEOUT.message
        DownloadStatus.DOWNLOAD_ERROR -> DownloadStatus.DOWNLOAD_ERROR.message
        DownloadStatus.NETWORK_ERROR -> DownloadStatus.NETWORK_ERROR.message
    }
    println(message)
}


