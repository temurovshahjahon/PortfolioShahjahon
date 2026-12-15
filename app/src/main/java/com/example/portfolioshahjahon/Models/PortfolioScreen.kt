package com.example.portfolio.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.portfolio.data.PortfolioTab
import com.example.portfolio.data.ProjectItem
import com.example.portfolio.data.SamplePortfolioData
import com.example.portfolio.data.SkillGroup

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PortfolioScreen() {
    var selectedTab by remember { mutableStateOf(PortfolioTab.PROJECTS) }
    var selectedProject by remember { mutableStateOf<ProjectItem?>(null) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = SamplePortfolioData.developerName,
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = SamplePortfolioData.roleTitle,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            )
        },
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = selectedTab == PortfolioTab.PROJECTS,
                    onClick = { selectedTab = PortfolioTab.PROJECTS },
                    icon = {
                        Icon(
                            imageVector = if (selectedTab == PortfolioTab.PROJECTS) Icons.Rounded.Work else Icons.Outlined.WorkOutline,
                            contentDescription = "Loyihalar"
                        )
                    },
                    label = { Text("Loyihalar") }
                )
                NavigationBarItem(
                    selected = selectedTab == PortfolioTab.SKILLS,
                    onClick = { selectedTab = PortfolioTab.SKILLS },
                    icon = {
                        Icon(
                            imageVector = if (selectedTab == PortfolioTab.SKILLS) Icons.Rounded.Code else Icons.Outlined.Code,
                            contentDescription = "Ko'nikmalar"
                        )
                    },
                    label = { Text("Ko'nikmalar") }
                )
                NavigationBarItem(
                    selected = selectedTab == PortfolioTab.CONTACT,
                    onClick = { selectedTab = PortfolioTab.CONTACT },
                    icon = {
                        Icon(
                            imageVector = if (selectedTab == PortfolioTab.CONTACT) Icons.Rounded.Person else Icons.Outlined.PersonOutline,
                            contentDescription = "Aloqa"
                        )
                    },
                    label = { Text("Aloqa") }
                )
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when (selectedTab) {
                PortfolioTab.PROJECTS -> ProjectsTabContent(
                    projects = SamplePortfolioData.projects,
                    onProjectClick = { selectedProject = it }
                )
                PortfolioTab.SKILLS -> SkillsTabContent(
                    skillGroups = SamplePortfolioData.skillGroups
                )
                PortfolioTab.CONTACT -> ContactTabContent()
            }
        }

        selectedProject?.let { project ->
            ProjectDetailSheet(
                project = project,
                onDismiss = { selectedProject = null }
            )
        }
    }
}

@Composable
private fun ProjectsTabContent(
    projects: List<ProjectItem>,
    onProjectClick: (ProjectItem) -> Unit
) {
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            HeroIntroCard()
        }
        item {
            Text(
                text = "Tanlangan loyihalar",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.padding(top = 4.dp)
            )
        }
        items(projects, key = { it.id }) { project ->
            ProjectCard(
                project = project,
                onClick = { onProjectClick(project) }
            )
        }
    }
}

@Composable
private fun HeroIntroCard() {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        ),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(
                    imageVector = Icons.Rounded.Android,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onPrimaryContainer
                )
                Text(
                    text = "Android Portfolio",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }
            Text(
                text = SamplePortfolioData.bio,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
        }
    }
}

@Composable
private fun ProjectCard(
    project: ProjectItem,
    onClick: () -> Unit
) {
    ElevatedCard(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = project.title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                AssistChip(
                    onClick = onClick,
                    label = { Text(project.year) }
                )
            }
            Text(
                text = project.subtitle,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(project.techStack) { tech ->
                    SuggestionChip(
                        onClick = onClick,
                        label = { Text(tech) }
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ProjectDetailSheet(
    project: ProjectItem,
    onDismiss: () -> Unit
) {
    ModalBottomSheet(onDismissRequest = onDismiss) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = project.title,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = project.subtitle,
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = project.description,
                style = MaterialTheme.typography.bodyMedium
            )
            Text(
                text = "Texnologiyalar: ${project.techStack.joinToString(", ")}",
                style = MaterialTheme.typography.labelLarge
            )
            Text(
                text = "Repository: ${project.repoUrl}",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Button(
                onClick = onDismiss,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 4.dp, bottom = 20.dp)
            ) {
                Text("Yopish")
            }
        }
    }
}

@Composable
private fun SkillsTabContent(skillGroups: List<SkillGroup>) {
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(skillGroups) { group ->
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = group.category,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(group.skills) { skill ->
                            FilterChip(
                                selected = true,
                                onClick = {},
                                label = { Text(skill) }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ContactTabContent() {
    val clipboardManager = LocalClipboardManager.current
    var copiedLabel by remember { mutableStateOf<String?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Bog‘lanish uchun",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold
        )
        ContactRowCard(
            title = "Email",
            value = SamplePortfolioData.email,
            onCopy = {
                clipboardManager.setText(AnnotatedString(SamplePortfolioData.email))
                copiedLabel = "Email nusxalandi"
            }
        )
        ContactRowCard(
            title = "GitHub",
            value = SamplePortfolioData.github,
            onCopy = {
                clipboardManager.setText(AnnotatedString(SamplePortfolioData.github))
                copiedLabel = "GitHub nusxalandi"
            }
        )
        ContactRowCard(
            title = "Telegram",
            value = SamplePortfolioData.telegram,
            onCopy = {
                clipboardManager.setText(AnnotatedString(SamplePortfolioData.telegram))
                copiedLabel = "Telegram nusxalandi"
            }
        )

        copiedLabel?.let { message ->
            AssistChip(
                onClick = { copiedLabel = null },
                label = { Text(message) },
                leadingIcon = {
                    Icon(Icons.Rounded.Check, contentDescription = null)
                }
            )
        }
    }
}

@Composable
private fun ContactRowCard(
    title: String,
    value: String,
    onCopy: () -> Unit
) {
    OutlinedCard(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = value,
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Medium
                )
            }
            FilledTonalIconButton(onClick = onCopy) {
                Icon(
                    imageVector = Icons.Rounded.ContentCopy,
                    contentDescription = "$title nusxalash"
                )
            }
        }
    }
}