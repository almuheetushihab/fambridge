package com.shihab.fambridge_companion.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes

val GlassCornerShape = RoundedCornerShape(Dimens.glassCornerRadius)
val GlassInnerShape = RoundedCornerShape(Dimens.cornerRadius)
val PillShape = RoundedCornerShape(percent = 50)

val FamBridgeShapes = Shapes(
    small = RoundedCornerShape(Dimens.paddingSmall),
    medium = RoundedCornerShape(Dimens.cornerRadius),
    large = RoundedCornerShape(Dimens.glassCornerRadius),
)
