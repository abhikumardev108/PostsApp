package com.example.postsapp.view

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsHoveredAsState
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.postsapp.model.Post


@Composable
fun PostScreenItem(posts: Post) {


    val interactionSource = remember { MutableInteractionSource() }
    val isHovered by interactionSource.collectIsHoveredAsState()
    val isPressed by interactionSource.collectIsPressedAsState()
    val isActive = isHovered || isPressed


    val enterScale = remember { Animatable(0.9f) }
    val enterTranslationY = remember { Animatable(50f) }


    // Trigger the enter animation when this item is composed
    LaunchedEffect(key1 = true) {
        enterScale.animateTo(
            targetValue = 1f,
            animationSpec = spring(
                dampingRatio = Spring.DampingRatioMediumBouncy,
                stiffness = Spring.StiffnessLow
            )
        )
    }

    LaunchedEffect(key1 = true) {
        // Animate Y position (slide up)
        enterTranslationY.animateTo(
            targetValue = 0f,
            animationSpec = tween(durationMillis = 500)
        )
    }

    // Combined Scale: Multiplies the Enter scale by the Hover scale
    val hoverScale by animateFloatAsState(
        targetValue = if (isActive) 1.02f else 1f,
        label = "hoverScale"
    )

    val elevation by animateDpAsState(
        targetValue = if (isActive) 12.dp else 4.dp,
        label = "elevation"
    )

    val animatedColor by animateColorAsState(
        targetValue = if (isActive)
            MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.2f)
        else
            MaterialTheme.colorScheme.surface,
        label = "color"
    )

    //  Animate Border Color
    val borderColor by animateColorAsState(
        targetValue = if (isActive) {
            MaterialTheme.colorScheme.primary
        } else {
            Color.Cyan
        },
        label = "borderColor"
    )


    Card(
        modifier = Modifier
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .fillMaxWidth()
            .graphicsLayer {
                // Combine the Enter animation with the Hover animation
                scaleX = enterScale.value * hoverScale
                scaleY = enterScale.value * hoverScale

                // Apply the slide-up effect
                translationY = enterTranslationY.value

                // Fade in effect based on scale
                alpha = enterScale.value
            },
        elevation = CardDefaults.cardElevation(defaultElevation = elevation),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = animatedColor),
        border = BorderStroke(
            width = if (isActive) {
                2.dp
            } else {
                1.dp
            }, borderColor
        ),
        interactionSource = interactionSource,
        onClick = {
            // TODO: Handle click navigation here
        }
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Text(
                text = posts.title,
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = if (isActive) {
                        MaterialTheme.colorScheme.primary
                    } else {
                        MaterialTheme.colorScheme.onSurface
                    }
                )
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = posts.description,
                fontSize = 12.sp,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}