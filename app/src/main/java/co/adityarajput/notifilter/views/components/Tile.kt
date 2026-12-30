package co.adityarajput.notifilter.views.components

import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import co.adityarajput.notifilter.R

@Composable
fun Tile(
    title: String,
    content: String,
    leading: String,
    trailing: String? = null,
    preContent: String? = null,
    onClick: () -> Unit = {},
    onLongClick: (() -> Unit)? = null,
    buttons: @Composable RowScope.() -> Unit = {},
    expanded: Boolean = false,
    dividerBetweenTitleAndContent: Boolean = false,
    enabled: Boolean? = null,
    onEnabledChange: ((Boolean) -> Unit)? = null,
    trailingActions: @Composable RowScope.() -> Unit = {},
    leadingActions: @Composable RowScope.() -> Unit = {},
    showSwitch: Boolean = true,
) {
    val filterSwitchRow = enabled != null && onEnabledChange != null
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(dimensionResource(R.dimen.padding_small))
            .animateContentSize(
                tween(
                    durationMillis = 300,
                    easing = LinearOutSlowInEasing,
                ),
            )
            .combinedClickable(
                onClick = onClick,
                onLongClick = onLongClick ?: onClick,
            ),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
        ),
    ) {
        Column(
            Modifier
                .fillMaxWidth()
                .padding(
                    start = dimensionResource(R.dimen.padding_large),
                    top = dimensionResource(R.dimen.padding_large),
                    bottom = dimensionResource(R.dimen.padding_large),
                    end = if (filterSwitchRow) dimensionResource(R.dimen.padding_large) / 2
                    else dimensionResource(R.dimen.padding_large),
                ),
            Arrangement.spacedBy(dimensionResource(R.dimen.padding_small)),
        ) {
            if (filterSwitchRow) {
                Row(
                    Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    leadingActions()
                    Column(
                        Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.padding_small)),
                    ) {
                        Text(
                            leading,
                            style = MaterialTheme.typography.bodySmall.copy(
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            ),
                        )
                        Text(title, style = MaterialTheme.typography.titleMedium)
                        Text(content, style = MaterialTheme.typography.bodySmall)
                        if (!trailing.isNullOrEmpty()) {
                            Text(
                                trailing,
                                style = MaterialTheme.typography.bodySmall.copy(
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                ),
                            )
                        }
                        if (!preContent.isNullOrEmpty()) {
                            Text(preContent, style = MaterialTheme.typography.bodySmall)
                        }
                    }
                    if (showSwitch) {
                        Spacer(Modifier.width(8.dp))
                        VerticalDivider(
                            Modifier.height(32.dp),
                            thickness = 1.dp,
                            color = MaterialTheme.colorScheme.outline,
                        )
                        Spacer(Modifier.width(10.dp))
                        Switch(
                            checked = enabled == true,
                            onCheckedChange = { onEnabledChange?.invoke(it) },
                        )
                    }
                    trailingActions()
                }
            } else {
                Row(
                    Modifier.fillMaxWidth(),
                    Arrangement.SpaceBetween,
                    Alignment.CenterVertically,
                ) {
                    Text(
                        leading,
                        style = MaterialTheme.typography.bodySmall.copy(
                            MaterialTheme.colorScheme.onSurfaceVariant,
                            11.sp,
                        ),
                    )
                    if (trailing != null) {
                        Text(
                            trailing,
                            style = MaterialTheme.typography.bodySmall.copy(
                                MaterialTheme.colorScheme.onSurfaceVariant,
                                8.sp,
                            ),
                        )
                    }
                }
                Text(title, style = MaterialTheme.typography.titleMedium)
                if (dividerBetweenTitleAndContent) {
                    HorizontalDivider(
                        thickness = 1.dp,
                        color = MaterialTheme.colorScheme.outline,
                    )
                }
                if (!preContent.isNullOrEmpty()) {
                    Text(
                        preContent,
                        style = MaterialTheme.typography.bodySmall,
                        fontSize = 11.sp,
                    )
                }
                Text(content, style = MaterialTheme.typography.bodySmall)
                if (expanded) {
                    Row(
                        Modifier.fillMaxWidth(),
                        Arrangement.End,
                        Alignment.CenterVertically,
                    ) { buttons() }
                }
            }
        }
    }
}
