package com.example.portfolio.data

enum class PortfolioTab(val title: String) {
    PROJECTS("Loyihalar"),
    SKILLS("Ko'nikmalar"),
    CONTACT("Aloqa")
}

data class ProjectItem(
    val id: Int,
    val title: String,
    val subtitle: String,
    val description: String,
    val techStack: List<String>,
    val repoUrl: String,
    val year: String
)

data class SkillGroup(
    val category: String,
    val skills: List<String>
)

object SamplePortfolioData {
    val developerName = "Shahjahon Temurov"
    val roleTitle = "Android Developer (Kotlin & Jetpack Compose)"
    val bio = "Tezkor, toza arxitekturali va foydalanuvchiga qulay Android ilovalar yarataman."
    val email = "azizbek.dev@example.com"
    val github = "github.com/azizbek-android"
    val telegram = "@azizbek_dev"

    val projects = listOf(
        ProjectItem(
            id = 1,
            title = "FinTrack UZ",
            subtitle = "Shaxsiy byudjet va xarajatlar nazorati",
            description = "Kundalik kirim-chiqimlarni hisobga olish, kategoriyalar bo‘yicha statistika va offline rejimda ishlovchi Android ilova.",
            techStack = listOf("Kotlin", "Jetpack Compose", "Material 3", "Room"),
            repoUrl = "https://github.com/example/fintrack-uz",
            year = "2026"
        ),
        ProjectItem(
            id = 2,
            title = "TaskFlow Pro",
            subtitle = "Jamoaviy vazifalar va Kanban doska",
            description = "Vazifalarni ustuvorlik bo‘yicha saralash, eslatmalar va real vaqt holati yangilanishiga ega ish unumdorligi ilovasi.",
            techStack = listOf("Kotlin", "Coroutines", "Flow", "Hilt"),
            repoUrl = "https://github.com/example/taskflow-pro",
            year = "2025"
        ),
        ProjectItem(
            id = 3,
            title = "WeatherPulse",
            subtitle = "Ob-havo va havo sifati monitori",
            description = "Joylashuv bo‘yicha soatlik va haftalik prognoz hamda dinamik Material 3 kartalar bilan ishlaydigan ilova.",
            techStack = listOf("Compose", "Retrofit", "StateFlow"),
            repoUrl = "https://github.com/example/weather-pulse",
            year = "2025"
        )
    )

    val skillGroups = listOf(
        SkillGroup(
            category = "UI va Android Native",
            skills = listOf("Kotlin", "Jetpack Compose", "Material 3", "Custom Layouts", "Animations")
        ),
        SkillGroup(
            category = "Arxitektura va Asinxronlik",
            skills = listOf("MVVM / MVI", "Coroutines", "StateFlow", "Dependency Injection", "Clean Architecture")
        ),
        SkillGroup(
            category = "Ma'lumotlar va Vositalar",
            skills = listOf("Room DB", "REST API", "Git & GitHub", "Android Studio", "Unit UI Tests")
        )
    )
}