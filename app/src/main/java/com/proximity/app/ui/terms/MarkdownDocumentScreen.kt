package com.proximity.app.ui.terms

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.proximity.app.R
import com.proximity.app.theme.ColorTokens
import com.proximity.app.theme.LocalAppVisuals
import com.proximity.app.ui.components.AnimatedBackground

@Composable
fun MarkdownDocumentView(
    @StringRes titleRes: Int,
    lines: List<String>,
    onBackClick: () -> Unit
) {
    val visuals = LocalAppVisuals.current

    Box(modifier = Modifier.fillMaxSize()) {
        AnimatedBackground(modifier = Modifier.fillMaxSize())

        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onBackClick) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_back_arrow),
                        contentDescription = stringResource(id = R.string.cd_back),
                        tint = visuals.textPrimary
                    )
                }
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = stringResource(id = titleRes),
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    fontFamily = FontFamily.Serif,
                    color = visuals.textPrimary
                )
            }

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 20.dp),
                contentPadding = PaddingValues(bottom = 32.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(lines.size) { idx ->
                    val line = lines[idx]
                    if (line.isBlank()) {
                        Spacer(modifier = Modifier.height(4.dp))
                    } else {
                        MarkdownRow(line = line)
                    }
                }
            }
        }
    }
}

@Composable
internal fun MarkdownRow(line: String) {
    val visuals = LocalAppVisuals.current
    var text = line
    var isH1 = false
    var isH2 = false

    when {
        text.startsWith("# ") -> {
            isH1 = true
            text = text.removePrefix("# ")
        }
        text.startsWith("## ") -> {
            isH2 = true
            text = text.removePrefix("## ")
        }
        text.startsWith("* ") -> {
            text = "\u2022 " + text.removePrefix("* ")
        }
    }

    if (text == "---") {
        HorizontalDivider(
            color = visuals.outline.copy(alpha = 0.25f),
            modifier = Modifier.padding(vertical = 8.dp)
        )
        return
    }

    val baseStyle = SpanStyle(
        color = if (isH1 || isH2) visuals.textPrimary else visuals.textSecondary,
        fontSize = when {
            isH1 -> 24.sp
            isH2 -> 18.sp
            else -> 14.sp
        },
        fontWeight = if (isH1 || isH2) FontWeight.Bold else FontWeight.Normal,
        fontFamily = if (isH1 || isH2) FontFamily.Serif else FontFamily.SansSerif
    )

    val boldStyle = SpanStyle(
        fontWeight = FontWeight.Bold,
        color = visuals.textPrimary
    )

    val codeStyle = SpanStyle(
        background = ColorTokens.BrandTeal.copy(alpha = 0.16f),
        color = visuals.adaptiveTealLabel,
        fontFamily = FontFamily.Monospace,
        fontWeight = FontWeight.SemiBold
    )

    val annotated = remember(text, visuals.textPrimary, visuals.textSecondary, visuals.adaptiveTealLabel) {
        buildAnnotatedString {
            withStyle(baseStyle) {
                val boldParts = text.split("**")
                for (i in boldParts.indices) {
                    if (i % 2 == 1) {
                        withStyle(boldStyle) { append(boldParts[i]) }
                    } else {
                        val codeParts = boldParts[i].split("`")
                        for (j in codeParts.indices) {
                            if (j % 2 == 1) {
                                withStyle(codeStyle) { append(" ${codeParts[j]} ") }
                            } else {
                                append(codeParts[j])
                            }
                        }
                    }
                }
            }
        }
    }

    Text(
        text = annotated,
        lineHeight = if (isH1 || isH2) 28.sp else 21.sp,
        modifier = if (isH1 || isH2) {
            Modifier
                .padding(top = 12.dp, bottom = 2.dp)
                .semantics { heading() }
        } else {
            Modifier
        }
    )
}
