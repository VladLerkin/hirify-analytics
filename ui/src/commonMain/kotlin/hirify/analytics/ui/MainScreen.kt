package hirify.analytics.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cafe.adriel.voyager.navigator.currentOrThrow
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.OpenInBrowser
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.ui.platform.LocalUriHandler
import hirify.analytics.core.analytics.ChartPeriod
import hirify.analytics.ui.components.panels.LeftSidebar
import hirify.analytics.ui.render.ChartRenderer
import org.koin.compose.koinInject
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.ui.graphics.Color
import hirify.analytics.core.analytics.VacancyFilter
import hirify.analytics.ui.i18n.LocalAppStrings

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen() {
    val strings = LocalAppStrings.current
    val viewModel = koinInject<MainViewModel>()
    val state by viewModel.state.collectAsState()
    
    val voiceProcessor = viewModel.voiceInputProcessor
    val isRecording by voiceProcessor.isRecording.collectAsState()
    val isProcessing by voiceProcessor.isProcessing.collectAsState()

    val navigator = cafe.adriel.voyager.navigator.LocalNavigator.currentOrThrow

    var isSidebarVisible by remember { mutableStateOf(true) }
    var showMenu by remember { mutableStateOf(false) }
    var exitRequested by remember { mutableStateOf(false) }

    if (exitRequested) {
        ExitAppAction(onExit = { exitRequested = false })
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val isPortrait = maxHeight > maxWidth

        LaunchedEffect(isPortrait) {
            isSidebarVisible = !isPortrait
        }

        Scaffold(
            containerColor = MaterialTheme.colorScheme.background,
            topBar = {
                TopAppBar(
                    title = { Text(strings.appName, maxLines = 1, overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis, fontWeight = androidx.compose.ui.text.font.FontWeight.Bold) },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.background,
                        titleContentColor = MaterialTheme.colorScheme.onBackground
                    ),
                    navigationIcon = {
                        IconButton(onClick = { isSidebarVisible = !isSidebarVisible }) {
                            Icon(Icons.Filled.Menu, contentDescription = "Toggle Sidebar")
                        }
                    },
                    actions = {
                        AppUpdateChip()
                        if (isProcessing) {
                            CircularProgressIndicator(modifier = Modifier.size(24.dp))
                        } else {
                            Button(
                                onClick = { viewModel.toggleVoiceInput() },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = if (isRecording) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary,
                                    contentColor = if (isRecording) MaterialTheme.colorScheme.onError else MaterialTheme.colorScheme.onPrimary
                                )
                            ) {
                                val buttonText = if (isRecording) {
                                    if (isPortrait) strings.stop else strings.stopRecording
                                } else {
                                    if (isPortrait) strings.mic else strings.voiceDictation
                                }
                                Text(buttonText, fontWeight = androidx.compose.ui.text.font.FontWeight.Bold)
                            }
                        }
                        val uriHandler = LocalUriHandler.current

                        if (!isPortrait) {
                            IconButton(onClick = { uriHandler.openUri((state.seriesList.getOrNull(state.activeSeriesIndex)?.filter ?: VacancyFilter()).toHirifyWebUrl()) }) {
                                Icon(Icons.Filled.OpenInBrowser, contentDescription = strings.openInBrowser)
                            }
                            IconButton(onClick = { navigator.push(AboutScreen()) }) {
                                Icon(Icons.Filled.Info, contentDescription = strings.about)
                            }
                            IconButton(onClick = { navigator.push(AiSettingsScreen()) }) {
                                Icon(androidx.compose.material.icons.Icons.Filled.Settings, contentDescription = strings.settings)
                            }
                            IconButton(onClick = { exitRequested = true }) {
                                Icon(Icons.AutoMirrored.Filled.ExitToApp, contentDescription = strings.exit)
                            }
                        } else {
                            Box {
                                IconButton(onClick = { showMenu = true }) {
                                    Text("⋮", style = MaterialTheme.typography.titleLarge, fontWeight = androidx.compose.ui.text.font.FontWeight.Bold)
                                }
                                DropdownMenu(
                                    expanded = showMenu,
                                    onDismissRequest = { showMenu = false }
                                ) {
                                    DropdownMenuItem(
                                        text = { Text(strings.openInBrowser) },
                                        onClick = { 
                                            showMenu = false
                                            uriHandler.openUri((state.seriesList.getOrNull(state.activeSeriesIndex)?.filter ?: VacancyFilter()).toHirifyWebUrl()) 
                                        },
                                        leadingIcon = { Icon(Icons.Filled.OpenInBrowser, contentDescription = null) }
                                    )
                                    DropdownMenuItem(
                                        text = { Text(strings.about) },
                                        onClick = { 
                                            showMenu = false
                                            navigator.push(AboutScreen()) 
                                        },
                                        leadingIcon = { Icon(Icons.Filled.Info, contentDescription = null) }
                                    )
                                    DropdownMenuItem(
                                        text = { Text(strings.settings) },
                                        onClick = { 
                                            showMenu = false
                                            navigator.push(AiSettingsScreen()) 
                                        },
                                        leadingIcon = { Icon(androidx.compose.material.icons.Icons.Filled.Settings, contentDescription = null) }
                                    )
                                    DropdownMenuItem(
                                        text = { Text(strings.exit) },
                                        onClick = { 
                                            showMenu = false
                                            exitRequested = true 
                                        },
                                        leadingIcon = { Icon(Icons.AutoMirrored.Filled.ExitToApp, contentDescription = null) }
                                    )
                                }
                            }
                        }
                    }
                )
            }
        ) { paddingValues ->
        Row(
            modifier = Modifier.fillMaxSize().padding(paddingValues).padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            AnimatedVisibility(visible = isSidebarVisible) {
                Surface(
                    modifier = Modifier.fillMaxHeight().width(320.dp),
                    shape = MaterialTheme.shapes.large,
                    color = MaterialTheme.colorScheme.surface,
                    tonalElevation = 2.dp,
                    shadowElevation = 1.dp
                ) {
                    val activeSeries = state.seriesList.getOrNull(state.activeSeriesIndex)
                    if (activeSeries != null) {
                        androidx.compose.runtime.key(activeSeries.id) {
                            LeftSidebar(
                                filter = activeSeries.filter,
                                onFilterChanged = { viewModel.updateFilter(it) }
                            )
                        }
                    }
                }
            }

            Surface(
                modifier = Modifier.weight(1f).fillMaxHeight(),
                shape = MaterialTheme.shapes.large,
                color = MaterialTheme.colorScheme.surface,
                tonalElevation = 2.dp,
                shadowElevation = 1.dp
            ) {
                Column(modifier = Modifier.fillMaxSize()) {
                    // Series Tabs
                    PrimaryScrollableTabRow(
                        selectedTabIndex = state.activeSeriesIndex,
                        edgePadding = 8.dp,
                        containerColor = MaterialTheme.colorScheme.surface,
                        divider = {},
                        indicator = {}
                    ) {
                        state.seriesList.forEachIndexed { index, series ->
                            val color = hirify.analytics.ui.render.chartColors[index % hirify.analytics.ui.render.chartColors.size]
                            val isSelected = state.activeSeriesIndex == index
                            val tabHeight = if (PlatformEnv.isDesktop) 40.dp else 32.dp
                            
                            Surface(
                                shape = MaterialTheme.shapes.small,
                                color = if (isSelected) color.copy(alpha = 0.12f) else Color.Transparent,
                                border = androidx.compose.foundation.BorderStroke(if (isSelected) 1.5.dp else 1.dp, if (isSelected) color else MaterialTheme.colorScheme.outlineVariant),
                                modifier = Modifier.padding(4.dp).height(tabHeight)
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier.padding(horizontal = if (PlatformEnv.isDesktop) 14.dp else 12.dp).clickable {
                                        if (isSelected && isPortrait) {
                                            isSidebarVisible = true
                                        } else {
                                            viewModel.selectSeries(index)
                                        }
                                    }
                                ) {
                                    Box(modifier = Modifier.size(if (PlatformEnv.isDesktop) 10.dp else 8.dp).background(color, androidx.compose.foundation.shape.CircleShape))
                                    Spacer(modifier = Modifier.width(if (PlatformEnv.isDesktop) 10.dp else 8.dp))
                                    Text(
                                        text = series.filter.toShortLabel(strings),
                                        color = if (isSelected) color else MaterialTheme.colorScheme.onSurface,
                                        style = if (PlatformEnv.isDesktop) MaterialTheme.typography.titleSmall else MaterialTheme.typography.labelLarge
                                    )
                                    if (series.isLoading) {
                                        Spacer(modifier = Modifier.width(8.dp))
                                        CircularProgressIndicator(modifier = Modifier.size(if (PlatformEnv.isDesktop) 14.dp else 12.dp), color = color, strokeWidth = 2.dp)
                                    }
                                    if (state.seriesList.size > 1) {
                                        Spacer(modifier = Modifier.width(if (PlatformEnv.isDesktop) 6.dp else 4.dp))
                                        IconButton(
                                            onClick = { viewModel.removeSeries(index) }, 
                                            modifier = Modifier.size(if (PlatformEnv.isDesktop) 20.dp else 16.dp)
                                        ) {
                                            Icon(
                                                Icons.Default.Close, 
                                                contentDescription = "Remove", 
                                                tint = if (isSelected) color else MaterialTheme.colorScheme.onSurfaceVariant,
                                                modifier = Modifier.size(if (PlatformEnv.isDesktop) 14.dp else 12.dp)
                                            )
                                        }
                                    }
                                }
                            }
                        }
                        
                        if (state.seriesList.size < MainViewModel.MAX_SERIES) {
                            IconButton(
                                onClick = { viewModel.addSeries() }, 
                                modifier = Modifier.padding(4.dp).size(if (PlatformEnv.isDesktop) 40.dp else 32.dp)
                            ) {
                                Icon(
                                    Icons.Default.Add, 
                                    contentDescription = "Add Series",
                                    modifier = Modifier.size(if (PlatformEnv.isDesktop) 22.dp else 18.dp)
                                )
                            }
                        }
                    }
                    
                    // Chart Period Selector
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 6.dp),
                        horizontalArrangement = Arrangement.End,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "${strings.chartPeriod}:",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        ChartPeriod.entries.forEach { period ->
                            val isSelected = state.chartPeriod == period
                            val label = when (period) {
                                ChartPeriod.ALL -> strings.periodAll
                                ChartPeriod.LAST_2_MONTHS -> strings.period2Months
                                ChartPeriod.LAST_3_MONTHS -> strings.period3Months
                                ChartPeriod.LAST_6_MONTHS -> strings.period6Months
                                ChartPeriod.LAST_12_MONTHS -> strings.period1Year
                            }
                            Surface(
                                shape = MaterialTheme.shapes.small,
                                color = if (isSelected) MaterialTheme.colorScheme.primaryContainer else Color.Transparent,
                                contentColor = if (isSelected) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurfaceVariant,
                                border = if (isSelected) null else androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                                modifier = Modifier.padding(horizontal = 2.dp).height(28.dp)
                            ) {
                                Box(
                                    contentAlignment = Alignment.Center,
                                    modifier = Modifier
                                        .clickable { viewModel.setChartPeriod(period) }
                                        .padding(horizontal = 8.dp)
                                        .fillMaxHeight()
                                ) {
                                    Text(
                                        text = label,
                                        fontSize = 12.sp,
                                        fontWeight = if (isSelected) androidx.compose.ui.text.font.FontWeight.Bold else androidx.compose.ui.text.font.FontWeight.Normal
                                    )
                                }
                            }
                        }
                    }

                    Box(modifier = Modifier.weight(1f).fillMaxWidth()) {
                        val activeSeries = state.seriesList.getOrNull(state.activeSeriesIndex)
                        val activeNeedsFilters = activeSeries?.filter?.hasNarrowingCriteria == false
                        val anySeriesHasData = state.seriesList.any { it.data != null }
                        if (activeSeries?.error != null) {
                            Text(text = activeSeries.error, color = MaterialTheme.colorScheme.error, modifier = Modifier.align(Alignment.Center))
                        } else if (activeNeedsFilters && !anySeriesHasData) {
                            SelectFiltersHint(
                                text = strings.selectFiltersHint,
                                modifier = Modifier.align(Alignment.Center).padding(24.dp)
                            )
                        } else {
                            ChartRenderer(
                                seriesList = state.seriesList,
                                period = state.chartPeriod,
                                modifier = Modifier.fillMaxSize()
                            )
                            if (activeNeedsFilters) {
                                SelectFiltersHint(
                                    text = strings.selectFiltersHint,
                                    modifier = Modifier.align(Alignment.TopCenter).padding(top = 8.dp, start = 24.dp, end = 24.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
        }
    }
}

private fun String?.firstItemOrNull(): String? =
    if (isNullOrEmpty()) null else substringBefore(',').trim()

@Composable
private fun SelectFiltersHint(text: String, modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier,
        shape = MaterialTheme.shapes.medium,
        color = MaterialTheme.colorScheme.secondaryContainer,
        tonalElevation = 1.dp
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                Icons.Default.Info,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSecondaryContainer
            )
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                text = text,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSecondaryContainer
            )
        }
    }
}

fun VacancyFilter.toShortLabel(strings: hirify.analytics.ui.i18n.AppStrings): String {
    val parts = mutableListOf<String>()
    skills.firstItemOrNull()?.let(parts::add)
    specializations.firstItemOrNull()?.let(parts::add)
    grade.firstItemOrNull()?.let { gradeValue ->
        val mappedGrade = when (gradeValue) {
            "trainee" -> strings.trainee
            "junior" -> strings.junior
            "middle" -> strings.middle
            "senior" -> strings.senior
            "lead" -> strings.lead
            "head" -> strings.headGrade
            "director" -> strings.director
            "c_level" -> strings.cLevel
            else -> gradeValue
        }
        parts.add(mappedGrade)
    }
    
    if (parts.isEmpty()) return if (hasNarrowingCriteria) strings.allVacancies else strings.newSeries
    val fullLabel = parts.joinToString(", ")
    val maxLen = if (PlatformEnv.isDesktop) 30 else 20
    return if (fullLabel.length > maxLen) fullLabel.take(maxLen - 3) + "..." else fullLabel
}
