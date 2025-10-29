import com.example.NYtimeprojectBooks.BuildConfig


sealed class AppConfig(apiKey: String) {
object api_key:AppConfig(BuildConfig.API_KEY)
    object base_url: AppConfig(BuildConfig.BASE_URL)
}