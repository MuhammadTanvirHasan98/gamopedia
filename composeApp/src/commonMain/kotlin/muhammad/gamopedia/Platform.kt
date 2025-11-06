package muhammad.gamopedia

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform