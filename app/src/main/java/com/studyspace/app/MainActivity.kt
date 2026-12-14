package com.studyspace.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Cloud
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.FolderOpen
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.UploadFile
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private data class StudyModule(
    val code: String,
    val name: String,
    val tint: Color,
    val materialCount: Int
)

private data class StudyMaterial(
    val title: String,
    val fileName: String,
    val module: String,
    val category: String,
    val size: String,
    val kind: String
)

private enum class AppTab(val label: String) {
    Home("Home"), Modules("Modules"), Library("Library"), Notes("Notes"), Planner("Planner")
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { StudySpaceRoot() }
    }
}

@Composable
private fun StudySpaceRoot() {
    var darkTheme by remember { mutableStateOf(true) }
    val scheme = if (darkTheme) darkColorScheme(
        primary = Color(0xFF83A9FF),
        onPrimary = Color(0xFF08214E),
        secondary = Color(0xFF63D7B0),
        background = Color(0xFF0B1120),
        surface = Color(0xFF111C30),
        surfaceVariant = Color(0xFF1A2942),
        onBackground = Color(0xFFEAF0FC),
        onSurface = Color(0xFFEAF0FC),
        onSurfaceVariant = Color(0xFFA7B4C9)
    ) else lightColorScheme(
        primary = Color(0xFF245DCE),
        secondary = Color(0xFF087E63),
        background = Color(0xFFF4F7FC),
        surface = Color(0xFFFFFFFF),
        surfaceVariant = Color(0xFFEAF0F8),
        onBackground = Color(0xFF152238),
        onSurface = Color(0xFF152238),
        onSurfaceVariant = Color(0xFF66758D)
    )

    MaterialTheme(colorScheme = scheme) {
        StudySpaceApp(
            darkTheme = darkTheme,
            onThemeChange = { darkTheme = it }
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun StudySpaceApp(
    darkTheme: Boolean,
    onThemeChange: (Boolean) -> Unit
) {
    var selectedTab by remember { mutableStateOf(AppTab.Home) }
    var search by remember { mutableStateOf("") }
    var showAddModule by remember { mutableStateOf(false) }
    var showUploadInfo by remember { mutableStateOf(false) }
    var newModuleCode by remember { mutableStateOf("") }
    var newModuleName by remember { mutableStateOf("") }

    val modules = remember {
        mutableStateListOf(
            StudyModule("AIML", "Artificial Intelligence & Machine Learning", Color(0xFF548BFF), 7),
            StudyModule("SE", "Software Engineering", Color(0xFF16A681), 5),
            StudyModule("DDD", "Data & Digital Design", Color(0xFF9B78F4), 4),
            StudyModule("PS", "Programming Skills", Color(0xFFE2A34B), 6)
        )
    }
    val materials = remember {
        mutableStateListOf(
            StudyMaterial("Introduction to AI & ML", "Introduction_to_AI_ML.pdf", "AIML", "Lecture Slides", "2.4 MB", "PDF"),
            StudyMaterial("Unsupervised Learning", "L2_Unsupervised_Learning.pdf", "AIML", "Lecture Slides", "1.8 MB", "PDF"),
            StudyMaterial("Software Process Models", "SE_Lecture_03.pdf", "SE", "Lecture Slides", "3.1 MB", "PDF"),
            StudyMaterial("Practical Worksheet 01", "PS_Lab_01.pdf", "PS", "Lab Materials", "740 KB", "PDF")
        )
    }
    val filteredMaterials = materials.filter {
        (it.title.contains(search, true) || it.fileName.contains(search, true) ||
            it.module.contains(search, true) || it.category.contains(search, true))
    }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("StudySpace", fontWeight = FontWeight.Bold, fontSize = 20.sp)
                        Text("YOUR UNIVERSITY WORKSPACE", fontSize = 9.sp, letterSpacing = 1.5.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                },
                actions = {
                    IconButton(onClick = { onThemeChange(!darkTheme) }) {
                        Icon(if (darkTheme) Icons.Default.LightMode else Icons.Default.DarkMode,
                            contentDescription = "Change appearance")
                    }
                    Spacer(Modifier.width(5.dp))
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                )
            )
        },
        bottomBar = {
            NavigationBar(containerColor = MaterialTheme.colorScheme.surface) {
                AppTab.values().forEach { tab ->
                    NavigationBarItem(
                        selected = selectedTab == tab,
                        onClick = { selectedTab = tab },
                        icon = {
                            Icon(
                                when (tab) {
                                    AppTab.Home -> Icons.Default.Home
                                    AppTab.Modules -> Icons.Default.Book
                                    AppTab.Library -> Icons.Default.FolderOpen
                                    AppTab.Notes -> Icons.Default.Description
                                    AppTab.Planner -> Icons.Default.CalendarMonth
                                },
                                contentDescription = tab.label
                            )
                        },
                        label = { Text(tab.label, fontSize = 10.sp) },
                        alwaysShowLabel = true
                    )
                }
            }
        }
    ) { padding ->
        Column(
            Modifier.fillMaxSize().padding(padding)
                .padding(horizontal = 18.dp)
        ) {
            when (selectedTab) {
                AppTab.Home -> HomeScreen(
                    modules = modules,
                    materials = materials,
                    onOpenModule = { selectedTab = AppTab.Library; search = it },
                    onUpload = { showUploadInfo = true }
                )
                AppTab.Modules -> ModulesScreen(
                    modules = modules,
                    onAdd = { showAddModule = true },
                    onOpen = { selectedTab = AppTab.Library; search = it }
                )
                AppTab.Library -> LibraryScreen(
                    materials = filteredMaterials,
                    search = search,
                    onSearch = { search = it },
                    onUpload = { showUploadInfo = true }
                )
                AppTab.Notes -> NotesScreen()
                AppTab.Planner -> PlannerScreen()
            }
        }
    }

    if (showAddModule) {
        AlertDialog(
            onDismissRequest = { showAddModule = false },
            title = { Text("Add a module") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedTextField(newModuleCode, { newModuleCode = it }, label = { Text("Module code") })
                    OutlinedTextField(newModuleName, { newModuleName = it }, label = { Text("Module name") })
                }
            },
            confirmButton = {
                TextButton(onClick = {
                    if (newModuleCode.isNotBlank() && newModuleName.isNotBlank()) {
                        modules.add(StudyModule(newModuleCode.trim().uppercase(), newModuleName.trim(), Color(0xFF548BFF), 0))
                    }
                    newModuleCode = ""; newModuleName = ""; showAddModule = false
                }) { Text("Add module") }
            },
            dismissButton = { TextButton(onClick = { showAddModule = false }) { Text("Cancel") } }
        )
    }
    if (showUploadInfo) {
        AlertDialog(
            onDismissRequest = { showUploadInfo = false },
            title = { Text("Cloud upload setup") },
            text = { Text("This Android starter currently shows sample study data. Ask your AI coding assistant to complete Supabase sign-in, cloud upload/download, file metadata and Row Level Security using ARENA_AI_PROMPT.md and supabase/schema.sql.") },
            confirmButton = { TextButton(onClick = { showUploadInfo = false }) { Text("Got it") } }
        )
    }
}

@Composable
private fun HomeScreen(
    modules: List<StudyModule>,
    materials: List<StudyMaterial>,
    onOpenModule: (String) -> Unit,
    onUpload: () -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(top = 12.dp, bottom = 22.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        item {
            Column(verticalArrangement = Arrangement.spacedBy(5.dp)) {
                Text("YEAR 2 · SEMESTER 1", color = MaterialTheme.colorScheme.primary,
                    fontSize = 10.sp, letterSpacing = 1.7.sp, fontWeight = FontWeight.Bold)
                Text("Everything in one place.", fontSize = 27.sp, fontWeight = FontWeight.Bold)
                Text("Your study materials, modules and notes — organized.",
                    color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 13.sp)
            }
        }
        item {
            Surface(
                color = Color(0xFF1B3768),
                shape = RoundedCornerShape(22.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    Modifier.padding(18.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(9.dp)) {
                        Text("YOUR STUDY HUB", color = Color(0xFFB7CEFF),
                            fontSize = 10.sp, letterSpacing = 1.5.sp, fontWeight = FontWeight.Bold)
                        Text("Stay focused.\nMake progress.", color = Color.White,
                            fontSize = 23.sp, lineHeight = 28.sp, fontWeight = FontWeight.Bold)
                        Text("Keep every resource within reach.", color = Color(0xFFD2DFFF), fontSize = 11.sp)
                        FilledTonalButton(onClick = onUpload) {
                            Icon(Icons.Default.UploadFile, null, Modifier.size(17.dp))
                            Spacer(Modifier.width(7.dp))
                            Text("Add materials")
                        }
                    }
                    Icon(Icons.Default.Book, null, tint = Color(0xFF9AB9FF),
                        modifier = Modifier.size(64.dp))
                }
            }
        }
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                StatCard("MODULES", modules.size.toString(), Icons.Default.Book, Modifier.weight(1f))
                StatCard("MATERIALS", materials.size.toString(), Icons.Default.Description, Modifier.weight(1f))
                StatCard("NOTES", "—", Icons.Default.Description, Modifier.weight(1f))
            }
        }
        item { SectionTitle("Your modules", "Y2S1") }
        items(modules) { module ->
            ModuleRow(module = module, onClick = { onOpenModule(module.code) })
        }
        item { SectionTitle("Recently added", "VIEW ALL") }
        items(materials.take(4)) { MaterialRow(it) }
        item {
            Surface(
                color = MaterialTheme.colorScheme.surfaceVariant,
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(Modifier.padding(15.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Cloud, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                    Spacer(Modifier.width(10.dp))
                    Column {
                        Text("Cloud sync comes next", fontWeight = FontWeight.SemiBold, fontSize = 13.sp)
                        Text("Connect Supabase to access your files across devices.",
                            color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 11.sp)
                    }
                }
            }
        }
    }
}

@Composable
private fun ModulesScreen(
    modules: List<StudyModule>,
    onAdd: () -> Unit,
    onOpen: (String) -> Unit
) {
    Column(Modifier.fillMaxSize(), verticalArrangement = Arrangement.spacedBy(13.dp)) {
        Spacer(Modifier.height(8.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text("Your modules", fontSize = 25.sp, fontWeight = FontWeight.Bold)
                Text("Organize resources by subject.", color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 12.sp)
            }
            FilledTonalButton(onClick = onAdd) {
                Icon(Icons.Default.Add, null, Modifier.size(17.dp)); Text("Add")
            }
        }
        LazyColumn(verticalArrangement = Arrangement.spacedBy(11.dp), contentPadding = PaddingValues(bottom = 20.dp)) {
            items(modules) { module ->
                ModuleRow(module, onClick = { onOpen(module.code) })
            }
        }
    }
}

@Composable
private fun LibraryScreen(
    materials: List<StudyMaterial>,
    search: String,
    onSearch: (String) -> Unit,
    onUpload: () -> Unit
) {
    Column(Modifier.fillMaxSize(), verticalArrangement = Arrangement.spacedBy(13.dp)) {
        Spacer(Modifier.height(8.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text("Study library", fontSize = 25.sp, fontWeight = FontWeight.Bold)
                Text("Find your lecture slides and documents.", color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 12.sp)
            }
            FilledTonalButton(onClick = onUpload) {
                Icon(Icons.Default.UploadFile, null, Modifier.size(16.dp))
            }
        }
        OutlinedTextField(
            value = search, onValueChange = onSearch,
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text("Search materials…") },
            leadingIcon = { Icon(Icons.Default.Search, null) },
            singleLine = true,
            shape = RoundedCornerShape(14.dp)
        )
        LazyColumn(verticalArrangement = Arrangement.spacedBy(9.dp), contentPadding = PaddingValues(bottom = 20.dp)) {
            if (materials.isEmpty()) {
                item {
                    EmptyState(
                        title = "No matching materials",
                        subtitle = "Try a different search or add your first study file."
                    )
                }
            } else {
                items(materials) { MaterialRow(it) }
            }
        }
    }
}

@Composable
private fun NotesScreen() {
    var title by remember { mutableStateOf("") }
    var body by remember { mutableStateOf("") }
    Column(Modifier.fillMaxSize(), verticalArrangement = Arrangement.spacedBy(13.dp)) {
        Spacer(Modifier.height(8.dp))
        Text("My notes", fontSize = 25.sp, fontWeight = FontWeight.Bold)
        Text("Capture explanations and revision notes.", color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 12.sp)
        OutlinedTextField(title, { title = it }, label = { Text("Note title") }, modifier = Modifier.fillMaxWidth(), singleLine = true)
        OutlinedTextField(body, { body = it }, label = { Text("Start writing…") },
            modifier = Modifier.fillMaxWidth().weight(1f), minLines = 8)
        Button(onClick = { title = ""; body = "" }, modifier = Modifier.fillMaxWidth(), enabled = title.isNotBlank() || body.isNotBlank()) {
            Text("Clear draft")
        }
        Text("Note persistence and rich-text editing are part of the next build milestone.",
            color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 11.sp)
    }
}

@Composable
private fun PlannerScreen() {
    Column(Modifier.fillMaxSize(), verticalArrangement = Arrangement.spacedBy(13.dp)) {
        Spacer(Modifier.height(8.dp))
        Text("Study planner", fontSize = 25.sp, fontWeight = FontWeight.Bold)
        Text("Keep track of assignments, exams and study sessions.",
            color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 12.sp)
        EmptyState("Your planner is ready", "Ask the AI build assistant to add deadlines, reminders and a calendar with cloud sync.")
    }
}

@Composable
private fun StatCard(label: String, value: String, icon: androidx.compose.ui.graphics.vector.ImageVector, modifier: Modifier = Modifier) {
    Surface(modifier, color = MaterialTheme.colorScheme.surface, shape = RoundedCornerShape(16.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)) {
        Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(7.dp)) {
            Icon(icon, null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(18.dp))
            Text(value, fontSize = 22.sp, fontWeight = FontWeight.Bold)
            Text(label, fontSize = 9.sp, letterSpacing = 1.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 1)
        }
    }
}

@Composable
private fun SectionTitle(title: String, action: String) {
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
        Text(title, fontSize = 18.sp, fontWeight = FontWeight.Bold)
        Text(action, fontSize = 9.sp, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
    }
}

@Composable
private fun ModuleRow(module: StudyModule, onClick: () -> Unit) {
    Surface(
        modifier = Modifier.fillMaxWidth().clickable(onClick = onClick),
        color = MaterialTheme.colorScheme.surface,
        shape = RoundedCornerShape(16.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Row(Modifier.padding(15.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(
                Modifier.size(43.dp).background(module.tint.copy(alpha = 0.15f), RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.Book, null, tint = module.tint)
            }
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                Text(module.code, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                Text(module.name, color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontSize = 11.sp, maxLines = 2, overflow = TextOverflow.Ellipsis)
                Text("${module.materialCount} sample materials", color = MaterialTheme.colorScheme.primary, fontSize = 10.sp)
            }
            Text("›", fontSize = 26.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
private fun MaterialRow(material: StudyMaterial) {
    Surface(
        color = MaterialTheme.colorScheme.surface,
        shape = RoundedCornerShape(14.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(
                Modifier.size(42.dp).background(MaterialTheme.colorScheme.primary.copy(alpha = 0.12f), RoundedCornerShape(11.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.Description, null, tint = MaterialTheme.colorScheme.primary)
            }
            Spacer(Modifier.width(11.dp))
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                Text(material.title, fontWeight = FontWeight.SemiBold, fontSize = 12.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
                Text("${material.module} · ${material.category}", color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 10.sp)
                Text("${material.fileName}  •  ${material.size}", color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 9.sp)
            }
            Text(material.kind, color = MaterialTheme.colorScheme.primary, fontSize = 9.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
private fun EmptyState(title: String, subtitle: String) {
    Column(
        Modifier.fillMaxWidth().padding(vertical = 48.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(9.dp)
    ) {
        Icon(Icons.Default.FolderOpen, null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(38.dp))
        Text(title, fontWeight = FontWeight.Bold)
        Text(subtitle, color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 11.sp)
    }
}

