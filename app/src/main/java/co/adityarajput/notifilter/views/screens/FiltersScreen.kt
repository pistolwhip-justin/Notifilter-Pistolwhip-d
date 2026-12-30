package co.adityarajput.notifilter.views.screens

import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLinkStyles
import androidx.compose.ui.text.fromHtml
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import co.adityarajput.notifilter.R
import co.adityarajput.notifilter.data.models.Action
import co.adityarajput.notifilter.data.models.Any
import co.adityarajput.notifilter.services.NotificationListener
import co.adityarajput.notifilter.services.Preferences
import co.adityarajput.notifilter.utils.getFirst
import co.adityarajput.notifilter.utils.getToggleString
import co.adityarajput.notifilter.utils.isGranted
import co.adityarajput.notifilter.utils.permissionsRequired
import co.adityarajput.notifilter.viewmodels.FilterDialogState
import co.adityarajput.notifilter.viewmodels.FiltersViewModel
import co.adityarajput.notifilter.viewmodels.Provider
import co.adityarajput.notifilter.views.components.AppBar
import co.adityarajput.notifilter.views.components.ManageFilterDialog
import co.adityarajput.notifilter.views.components.MissingPermissionsDialog
import co.adityarajput.notifilter.views.components.Tile
import kotlinx.serialization.json.Json
import kotlin.time.Duration.Companion.seconds
import kotlinx.coroutines.delay

@Composable
fun FiltersScreen(
    goToUpsertFilterScreen: (String) -> Unit,
    goToNotificationsScreen: () -> Unit,
    goToSettingsScreen: () -> Unit,
    viewModel: FiltersViewModel = viewModel(factory = Provider.Factory),
) {
    val context = LocalContext.current
    val state = viewModel.state.collectAsState()
    var hasPermissions by remember(state.value.filters) {
        mutableStateOf(context.isGranted(permissionsRequired(state.value.filters ?: listOf())))
    }
    var showMissingPermissionsDialog by remember {
        mutableStateOf(Preferences.showMissingPermissionsDialog)
    }
    var isListenerServiceInitialized by remember {
        mutableStateOf(NotificationListener.isServiceInitialized)
    }
    var mainMenuExpanded by remember { mutableStateOf(false) }
    var isEditMode by remember { mutableStateOf(false) }
    var isReordering by remember { mutableStateOf(false) }
    var selectedFilterIds by remember { mutableStateOf(setOf<Int>()) }
    var showDeleteConfirmation by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        while (!isListenerServiceInitialized) {
            isListenerServiceInitialized = NotificationListener.isServiceInitialized
            delay(1.seconds)
        }
    }

    Scaffold(
        topBar = {
            AppBar(
                stringResource(R.string.app_name),
                false,
                actions = {
                    if (isEditMode) {
                        IconButton(
                            onClick = { showDeleteConfirmation = true },
                            enabled = selectedFilterIds.isNotEmpty(),
                        ) {
                            Icon(
                                painterResource(R.drawable.delete),
                                stringResource(R.string.delete),
                                tint = if (selectedFilterIds.isNotEmpty()) MaterialTheme.colorScheme.onSurface
                                else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.38f),
                            )
                        }
                    } else {
                        IconButton(goToNotificationsScreen) {
                            Icon(
                                painterResource(R.drawable.history),
                                stringResource(R.string.history),
                                tint = MaterialTheme.colorScheme.onSurface,
                            )
                        }
                    }
                    Box {
                        IconButton({ mainMenuExpanded = true }) {
                            Icon(
                                painterResource(R.drawable.more_vert),
                                stringResource(R.string.settings),
                                tint = MaterialTheme.colorScheme.onSurface,
                            )
                        }
                        DropdownMenu(
                            expanded = mainMenuExpanded,
                            onDismissRequest = { mainMenuExpanded = false },
                        ) {
                            DropdownMenuItem(
                                text = { Text(stringResource(R.string.settings)) },
                                onClick = {
                                    mainMenuExpanded = false
                                    goToSettingsScreen()
                                },
                                leadingIcon = {
                                    Icon(
                                        painterResource(R.drawable.settings),
                                        contentDescription = null,
                                    )
                                },
                            )
                            DropdownMenuItem(
                                text = {
                                    Text(
                                        stringResource(
                                            if (isEditMode) R.string.done
                                            else R.string.edit_filters,
                                        ),
                                    )
                                },
                                onClick = {
                                    mainMenuExpanded = false
                                    isEditMode = !isEditMode
                                    isReordering = false
                                    selectedFilterIds = emptySet()
                                },
                                leadingIcon = {
                                    Icon(
                                        painterResource(R.drawable.format_line_spacing),
                                        contentDescription = null,
                                    )
                                },
                            )
                        }
                    }
                },
                showNavigationIcon = false,
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                { goToUpsertFilterScreen("null") },
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
            ) { Icon(painterResource(R.drawable.add), stringResource(R.string.add_filter)) }
        },
    ) { paddingValues ->
        if (state.value.filters == null) {
            Box(Modifier.fillMaxSize(), Alignment.Center) { CircularProgressIndicator() }
        } else if (!isListenerServiceInitialized) {
            Box(Modifier.fillMaxSize(), Alignment.Center) {
                Text(
                    AnnotatedString.fromHtml(
                        stringResource(R.string.listener_uninitialized),
                        TextLinkStyles(
                            SpanStyle(
                                Color.White,
                                textDecoration = TextDecoration.Underline,
                            ),
                        ),
                    ),
                    textAlign = TextAlign.Center,
                    style = MaterialTheme.typography.bodyLarge,
                )
            }
        } else if (state.value.filters!!.isEmpty()) {
            Box(Modifier.fillMaxSize(), Alignment.Center) {
                Text(
                    stringResource(R.string.no_filters),
                    textAlign = TextAlign.Center,
                    style = MaterialTheme.typography.bodyLarge,
                )
            }
        } else {
            LazyColumn(
                Modifier
                    .padding(paddingValues)
                    .padding(dimensionResource(R.dimen.padding_small))
                    .fillMaxSize(),
            ) {
                items(state.value.filters!!, { it.id }) { filter ->
                    Tile(
                        title = filter.title,
                        content = filter.action.verb(),
                        leading = if (filter.app == Any) stringResource(R.string.any_app)
                        else filter.app.name.getFirst(30),
                        trailing = if (!filter.enabled) stringResource(R.string.filter_disabled)
                        else if (!filter.historyEnabled) stringResource(R.string.history_disabled)
                        else pluralStringResource(R.plurals.hit, filter.hits, filter.hits),
                        preContent = filter.schedule.description,
                        onClick = {
                            if (isEditMode) {
                                selectedFilterIds = if (selectedFilterIds.contains(filter.id)) {
                                    selectedFilterIds - filter.id
                                } else {
                                    selectedFilterIds + filter.id
                                }
                            } else {
                                goToUpsertFilterScreen(Json.encodeToString(filter))
                            }
                        },
                        enabled = filter.enabled,
                        onEnabledChange = { enabled ->
                            if (!isEditMode) viewModel.setFilterEnabled(filter, enabled)
                        },
                        showSwitch = !isEditMode,
                        leadingActions = {
                            if (isEditMode) {
                                IconButton(
                                    onClick = {
                                        selectedFilterIds = if (selectedFilterIds.contains(filter.id)) {
                                            selectedFilterIds - filter.id
                                        } else {
                                            selectedFilterIds + filter.id
                                        }
                                    },
                                ) {
                                    Icon(
                                        painterResource(
                                            if (selectedFilterIds.contains(filter.id)) R.drawable.check_circle
                                            else R.drawable.radio_button_unchecked,
                                        ),
                                        contentDescription = if (selectedFilterIds.contains(filter.id))
                                            stringResource(R.string.selected_for_deletion)
                                        else stringResource(R.string.select_for_deletion),
                                        tint = if (selectedFilterIds.contains(filter.id))
                                            MaterialTheme.colorScheme.primary
                                        else MaterialTheme.colorScheme.onSurfaceVariant,
                                    )
                                }
                            }
                        },
                        trailingActions = {
                            if (isEditMode) {
                                if (isReordering) {
                                    IconButton({ viewModel.updatePriority(filter, true) }) {
                                        Icon(painterResource(R.drawable.up), stringResource(R.string.move_up))
                                    }
                                    IconButton({ viewModel.updatePriority(filter, false) }) {
                                        Icon(painterResource(R.drawable.down), stringResource(R.string.move_down))
                                    }
                                } else {
                                    Box(
                                        Modifier
                                            .size(48.dp)
                                            .combinedClickable(
                                                onClick = {},
                                                onLongClick = { isReordering = true },
                                            ),
                                        contentAlignment = Alignment.Center,
                                    ) {
                                        Icon(
                                            painterResource(R.drawable.drag_handle),
                                            stringResource(R.string.hold_to_reorder),
                                            tint = MaterialTheme.colorScheme.onSurface,
                                        )
                                    }
                                }
                            }
                        },
                    )
                }
                item { Box(Modifier.height(100.dp)) {} }
            }
        }
        if (viewModel.selectedFilter != null && viewModel.dialogState != null) {
            ManageFilterDialog(viewModel)
        }
        if (showDeleteConfirmation) {
            AlertDialog(
                onDismissRequest = { showDeleteConfirmation = false },
                title = { Text(stringResource(R.string.delete_selected_filters)) },
                text = {
                    Text(stringResource(R.string.delete_selected_confirmation, selectedFilterIds.size))
                },
                confirmButton = {
                    TextButton(onClick = {
                        val selected = state.value.filters.orEmpty().filter { selectedFilterIds.contains(it.id) }
                        viewModel.deleteFilters(selected)
                        selectedFilterIds = emptySet()
                        showDeleteConfirmation = false
                        isEditMode = false
                        isReordering = false
                    }) { Text(stringResource(R.string.ok)) }
                },
                dismissButton = {
                    TextButton(onClick = { showDeleteConfirmation = false }) {
                        Text(stringResource(R.string.cancel))
                    }
                },
            )
        }
        if (!hasPermissions.all { it.value } && showMissingPermissionsDialog) {
            MissingPermissionsDialog(
                hasPermissions.filter { !it.value }.keys,
                { showMissingPermissionsDialog = false },
                {
                    Preferences.showMissingPermissionsDialog = false
                    showMissingPermissionsDialog = false
                },
            )
        }
    }
}
