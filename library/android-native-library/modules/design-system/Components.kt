package anl.designsystem

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun NativePrimaryButton(
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true
) {
    val tokens = NativeDesign.tokens
    Button(
        onClick = onClick,
        modifier = modifier.heightIn(min = tokens.primaryMinHeight),
        enabled = enabled,
        shape = RoundedCornerShape(percent = 50)
    ) { Text(label) }
}

@Composable
fun NativeCard(
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit
) {
    val tokens = NativeDesign.tokens
    Surface(modifier = modifier, shape = RoundedCornerShape(tokens.cardRadius),
        color = MaterialTheme.colorScheme.surface) {
        Column(Modifier.padding(tokens.medium), verticalArrangement = Arrangement.spacedBy(tokens.related), content = content)
    }
}

@Composable
fun NativeHero(
    modifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit
) {
    val tokens = NativeDesign.tokens
    Surface(modifier = modifier, shape = RoundedCornerShape(tokens.heroRadius),
        color = MaterialTheme.colorScheme.surface) {
        Box(content = content)
    }
}

@Composable
fun NativeTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    isError: Boolean = false,
    supportingText: (@Composable () -> Unit)? = null
) {
    val tokens = NativeDesign.tokens
    OutlinedTextField(value = value, onValueChange = onValueChange,
        label = { Text(label) }, modifier = modifier.heightIn(min = tokens.minimumTouchTarget),
        shape = RoundedCornerShape(tokens.controlRadius), enabled = enabled,
        isError = isError, supportingText = supportingText)
}

@Composable
fun NativeSection(
    title: String,
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit
) {
    val tokens = NativeDesign.tokens
    Column(modifier, verticalArrangement = Arrangement.spacedBy(tokens.related)) {
        Text(title, style = MaterialTheme.typography.titleLarge)
        content()
    }
}
