package com.dev.themebuilder.ui.models

import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.CornerSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Density
import com.dev.kore.motions.MotionPreset
import com.dev.kore.themes.IndicationType
import com.dev.kore.themes.KoreColorScheme
import com.dev.kore.themes.KoreShapes
import com.dev.kore.themes.KoreSizes
import com.dev.kore.themes.colors.RadixColors
import com.dev.kore.themes.colors.RadixScale
import com.dev.kore.themes.colors.TailwindSwatch
import com.dev.kore.themes.colors.toHexString
import com.dev.kore.themes.shapes.AbsoluteSmoothCornerShape

object ExportUtils {
    fun exportTheme(
        darkColorScheme: KoreColorScheme,
        lightColorScheme: KoreColorScheme,
        colorSource: PrimaryColorSource,
        currentSizes: KoreSizes,
        currentShapes: KoreShapes,
        motionPreset: MotionPreset,
        indicationType: IndicationType,
    ): String {
        val shapeImports = listOf(
            currentShapes.xl,
            currentShapes.lg,
            currentShapes.md,
            currentShapes.sm,
            currentShapes.xs,
        ).map(::provideShapeImport)
            .filter { it.isNotBlank() }
            .distinct()
            .joinToString("\n        ")

        val isTailwind = colorSource == PrimaryColorSource.Tailwind

        fun primaryColor(color: Color): String =
            if (isTailwind) color.toTailwindString() else color.toRadixString()

        fun darkPrimaryColor(color: Color): String =
            if (isTailwind) color.toTailwindString() else color.toBlendedRadixString()

        return $$"""
        import androidx.compose.foundation.isSystemInDarkTheme
        import androidx.compose.runtime.Composable
        import androidx.compose.ui.graphics.Color
        import androidx.compose.ui.unit.dp
        import com.dev.kore.motions.MotionPreset
        import com.dev.kore.themes.IndicationType
        import com.dev.kore.themes.KoreColorScheme
        import com.dev.kore.themes.KoreShapes
        import com.dev.kore.themes.KoreSizes
        import com.dev.kore.themes.KoreTheme
        import com.dev.kore.themes.colors.RadixColors
        import com.dev.kore.themes.colors.TailwindColors
        $$shapeImports

        val lightColorScheme = KoreColorScheme(
            background = $${lightColorScheme.background.toRadixString()},
            onBackGround = $${lightColorScheme.onBackGround.toRadixString()},
            backGroundVariant = $${lightColorScheme.backGroundVariant.toRadixString()},
            onBackGroundVariant = $${lightColorScheme.onBackGroundVariant.toRadixString()},
            surface = $${lightColorScheme.surface.toRadixString()},
            onSurface = $${lightColorScheme.onSurface.toRadixString()},
            surfaceBright = $${lightColorScheme.surfaceBright.toRadixString()},
            onSurfaceBright = $${lightColorScheme.onSurfaceBright.toRadixString()},
            primary = $${primaryColor(lightColorScheme.primary)},
            onPrimary = $${primaryColor(lightColorScheme.onPrimary)},
            primaryContainer = $${primaryColor(lightColorScheme.primaryContainer)},
            onPrimaryContainer = $${primaryColor(lightColorScheme.onPrimaryContainer)},
            complementary = $${primaryColor(lightColorScheme.complementary)},
            onComplementary = $${primaryColor(lightColorScheme.onComplementary)},
            complementaryContainer = $${primaryColor(lightColorScheme.complementaryContainer)},
            onComplementaryContainer = $${primaryColor(lightColorScheme.onComplementaryContainer)},
            success = $${primaryColor(lightColorScheme.success)},
            onSuccess = $${primaryColor(lightColorScheme.onSuccess)},
            error = $${primaryColor(lightColorScheme.error)},
            onError = $${primaryColor(lightColorScheme.onError)},
            disabled = $${lightColorScheme.disabled.toRadixString()},
            onDisabled = $${lightColorScheme.onDisabled.toRadixString()},
            transparent = Color.Transparent,
        )

        val darkColorScheme = KoreColorScheme(
            background = $${darkColorScheme.background.toRadixString()},
            onBackGround = $${darkColorScheme.onBackGround.toRadixString()},
            backGroundVariant = $${darkColorScheme.backGroundVariant.toRadixString()},
            onBackGroundVariant = $${darkColorScheme.onBackGroundVariant.toRadixString()},
            surface = $${darkColorScheme.surface.toRadixString()},
            onSurface = $${darkColorScheme.onSurface.toRadixString()},
            surfaceBright = $${darkColorScheme.surfaceBright.toRadixString()},
            onSurfaceBright = $${darkColorScheme.onSurfaceBright.toRadixString()},
            primary = $${primaryColor(darkColorScheme.primary)},
            onPrimary = $${darkPrimaryColor(darkColorScheme.onPrimary)},
            primaryContainer = $${primaryColor(darkColorScheme.primaryContainer)},
            onPrimaryContainer = $${primaryColor(darkColorScheme.onPrimaryContainer)},
            complementary = $${primaryColor(darkColorScheme.complementary)},
            onComplementary = $${primaryColor(darkColorScheme.onComplementary)},
            complementaryContainer = $${primaryColor(darkColorScheme.complementaryContainer)},
            onComplementaryContainer = $${primaryColor(darkColorScheme.onComplementaryContainer)},
            success = $${primaryColor(darkColorScheme.success)},
            onSuccess = $${primaryColor(darkColorScheme.onSuccess)},
            error = $${primaryColor(darkColorScheme.error)},
            onError = $${primaryColor(darkColorScheme.onError)},
            disabled = $${darkColorScheme.disabled.toRadixString()},
            onDisabled = $${darkColorScheme.onDisabled.toRadixString()},
            transparent = Color.Transparent,
        )

        val sizes = KoreSizes(
            xl = $${currentSizes.xl},
            lg = $${currentSizes.lg},
            md = $${currentSizes.md},
            sm = $${currentSizes.sm},
            xs = $${currentSizes.xs},
            xxs = $${currentSizes.xxs},
        )

        val shapes = KoreShapes(
            xl = $${currentShapes.xl.toShapeString()},
            lg = $${currentShapes.lg.toShapeString()},
            md = $${currentShapes.md.toShapeString()},
            sm = $${currentShapes.sm.toShapeString()},
            xs = $${currentShapes.xs.toShapeString()},
        )

        @Composable
        fun AppTheme(
            darkTheme: Boolean = isSystemInDarkTheme(),
            shape: KoreShapes = shapes,
            size: KoreSizes = sizes,
            motion: MotionPreset = MotionPreset.$${motionPreset.name},
            indication: IndicationType = IndicationType.$${indicationType.name},
            content: @Composable () -> Unit,
        ) {
            val colorScheme = if (darkTheme) darkColorScheme else lightColorScheme

            KoreTheme(
                shapes = shape,
                sizes = size,
                colorScheme = colorScheme,
                motion = motion.toConfig(),
                indicationType = indication,
            ) {
                content()
            }
        }
        """.trimIndent()
    }




}




 internal  val radixScaleMap: Map<String, RadixScale> = mapOf(
    "White.scale" to RadixColors.White.scale,
    "Black.scale" to RadixColors.Black.scale,

    "Gray.light" to RadixColors.Gray.light,
    "Gray.dark" to RadixColors.Gray.dark,

    "Mauve.light" to RadixColors.Mauve.light,
    "Mauve.dark" to RadixColors.Mauve.dark,

    "Slate.light" to RadixColors.Slate.light,
    "Slate.dark" to RadixColors.Slate.dark,

    "Sage.light" to RadixColors.Sage.light,
    "Sage.dark" to RadixColors.Sage.dark,

    "Olive.light" to RadixColors.Olive.light,
    "Olive.dark" to RadixColors.Olive.dark,

    "Sand.light" to RadixColors.Sand.light,
    "Sand.dark" to RadixColors.Sand.dark,

    "Gold.light" to RadixColors.Gold.light,
    "Gold.dark" to RadixColors.Gold.dark,

    "Bronze.light" to RadixColors.Bronze.light,
    "Bronze.dark" to RadixColors.Bronze.dark,

    "Brown.light" to RadixColors.Brown.light,
    "Brown.dark" to RadixColors.Brown.dark,

    "Yellow.light" to RadixColors.Yellow.light,
    "Yellow.dark" to RadixColors.Yellow.dark,

    "Amber.light" to RadixColors.Amber.light,
    "Amber.dark" to RadixColors.Amber.dark,

    "Orange.light" to RadixColors.Orange.light,
    "Orange.dark" to RadixColors.Orange.dark,

    "Tomato.light" to RadixColors.Tomato.light,
    "Tomato.dark" to RadixColors.Tomato.dark,

    "Red.light" to RadixColors.Red.light,
    "Red.dark" to RadixColors.Red.dark,

    "Ruby.light" to RadixColors.Ruby.light,
    "Ruby.dark" to RadixColors.Ruby.dark,

    "Crimson.light" to RadixColors.Crimson.light,
    "Crimson.dark" to RadixColors.Crimson.dark,

    "Pink.light" to RadixColors.Pink.light,
    "Pink.dark" to RadixColors.Pink.dark,

    "Plum.light" to RadixColors.Plum.light,
    "Plum.dark" to RadixColors.Plum.dark,

    "Purple.light" to RadixColors.Purple.light,
    "Purple.dark" to RadixColors.Purple.dark,

    "Violet.light" to RadixColors.Violet.light,
    "Violet.dark" to RadixColors.Violet.dark,

    "Iris.light" to RadixColors.Iris.light,
    "Iris.dark" to RadixColors.Iris.dark,

    "Indigo.light" to RadixColors.Indigo.light,
    "Indigo.dark" to RadixColors.Indigo.dark,

    "Blue.light" to RadixColors.Blue.light,
    "Blue.dark" to RadixColors.Blue.dark,

    "Cyan.light" to RadixColors.Cyan.light,
    "Cyan.dark" to RadixColors.Cyan.dark,

    "Teal.light" to RadixColors.Teal.light,
    "Teal.dark" to RadixColors.Teal.dark,

    "Jade.light" to RadixColors.Jade.light,
    "Jade.dark" to RadixColors.Jade.dark,

    "Green.light" to RadixColors.Green.light,
    "Green.dark" to RadixColors.Green.dark,

    "Grass.light" to RadixColors.Grass.light,
    "Grass.dark" to RadixColors.Grass.dark,

    "Lime.light" to RadixColors.Lime.light,
    "Lime.dark" to RadixColors.Lime.dark,

    "Mint.light" to RadixColors.Mint.light,
    "Mint.dark" to RadixColors.Mint.dark,

    "Sky.light" to RadixColors.Sky.light,
    "Sky.dark" to RadixColors.Sky.dark
)





internal val tailwindSwatchMap: Map<String, TailwindSwatch> =
   tailwindColorsList.associate {
      it.name to it.colorScale
   }


private val shadeNames = listOf(
   "swatch50",
   "swatch100",
   "swatch200",
   "swatch300",
   "swatch400",
   "swatch500",
   "swatch600",
   "swatch700",
   "swatch800",
   "swatch900",
   "swatch950"
)

internal fun Color.toTailwindString(): String =
   tailwindSwatchMap.entries.firstNotNullOfOrNull { (name, swatch) ->
      val index = swatch.swatches.indexOf(this)
      if (index >= 0) {
         "TailwindColors.$name.${shadeNames[index]}"
      } else {
         null
      }
   } ?: "Color(${toHexString()})"


internal fun Color.toRadixString(): String {
   for ((name, scales) in radixScaleMap) {
      val index = scales.steps.indexOf(this)
      if (index >= 0) {
         return "RadixColors.$name.step${index + 1}"
      }

   }

   return "Color(${toHexString()})"
}

internal fun Color.toBlendedRadixString(): String = toRadixString()
internal fun Shape.toShapeString(): String {
   fun CornerSize.toDp(): String {
      val px = toPx(Size(1000f, 1000f), Density(1f))
      return if (px == px.toInt().toFloat()) "${px.toInt()}.dp" else "${px}.dp"
   }

   return when (this) {
      CircleShape -> "CircleShape"
      RectangleShape -> "RectangleShape"

      is RoundedCornerShape -> {
         val ts = topStart.toDp()
         "RoundedCornerShape($ts)"
      }

      is AbsoluteSmoothCornerShape -> {
         val ts = topStart.toDp()
         "AbsoluteSmoothCornerShape($ts)"
      }

      else -> this.toString()
   }
}


internal fun provideShapeImport(shape: Shape): String {
   return when (shape) {
      is RoundedCornerShape -> "import androidx.compose.foundation.shape.RoundedCornerShape"

      is AbsoluteSmoothCornerShape -> "import com.dev.kore.themes.shapes.AbsoluteSmoothCornerShape"

      CircleShape -> "import androidx.compose.foundation.shape.CircleShape"
      RectangleShape -> "import androidx.compose.ui.graphics.RectangleShape"


      else -> ""
   }
}