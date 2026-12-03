package com.dev.codesamples

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.dev.codesamples.samples.accordion.BasicAccordionSample
import com.dev.codesamples.samples.accordion.CustomPaddingAccordionSample
import com.dev.codesamples.samples.accordion.CustomTransitionsAccordionSample
import com.dev.codesamples.samples.appbar.AppbarBasicSample
import com.dev.codesamples.samples.appbar.AppbarCustomDimensionsSample
import com.dev.codesamples.samples.appbar.AppbarMultipleActionsSample
import com.dev.codesamples.samples.badge.ErrorBadgeSample
import com.dev.codesamples.samples.badge.OutlinedBadgeSample
import com.dev.codesamples.samples.badge.PrimaryBadgeCustomSample
import com.dev.codesamples.samples.badge.PrimaryBadgeSample
import com.dev.codesamples.samples.badge.PrimaryBadgeWithIconSample
import com.dev.codesamples.samples.badge.SecondaryBadgeSample
import com.dev.codesamples.samples.badge.SuccessBadgeSample
import com.dev.codesamples.samples.buttons.CounterButtonSample
import com.dev.codesamples.samples.buttons.GhostButtonSample
import com.dev.codesamples.samples.buttons.OutlinedButtonSample
import com.dev.codesamples.samples.buttons.PrimaryButtonSample
import com.dev.codesamples.samples.buttons.PrimaryButtonWithCustomPaddingAndColors
import com.dev.codesamples.samples.buttons.PrimaryButtonWithIcon
import com.dev.codesamples.samples.buttons.SecondaryButtonSample
import com.dev.codesamples.samples.card.BasicCardSample
import com.dev.codesamples.samples.card.CustomBorderCardSample
import com.dev.codesamples.samples.card.OutlinedCardSample
import com.dev.codesamples.samples.checkbox.CheckBoxBasicSample
import com.dev.codesamples.samples.checkbox.CheckBoxCustomShapeSample
import com.dev.codesamples.samples.checkbox.CheckBoxWithLabelSample
import com.dev.codesamples.samples.colorext.BlendSample
import com.dev.codesamples.samples.dialog.BasicDialogSample
import com.dev.codesamples.samples.dialog.CustomDialogSample
import com.dev.codesamples.samples.dropdown.DropdownBasicSample
import com.dev.codesamples.samples.dropdown.DropdownDestructiveSample
import com.dev.codesamples.samples.dropdown.DropdownWithIconsSample
import com.dev.codesamples.samples.iconbuttons.GhostIconButtonSample
import com.dev.codesamples.samples.iconbuttons.OutlinedIconButtonSample
import com.dev.codesamples.samples.iconbuttons.PrimaryIconButtonSample
import com.dev.codesamples.samples.iconbuttons.PrimaryIconButtonWithCustomShapeAndColors
import com.dev.codesamples.samples.iconbuttons.SecondaryIconButtonSample
import com.dev.codesamples.samples.listtile.BasicListTileSample
import com.dev.codesamples.samples.listtile.ComplexListTileSample
import com.dev.codesamples.samples.listtile.WithSwitchListTileSample
import com.dev.codesamples.samples.loadingindicator.CircularLoadingBasicSample
import com.dev.codesamples.samples.loadingindicator.CircularLoadingCustomSample
import com.dev.codesamples.samples.loadingindicator.LinearLoadingBasicSample
import com.dev.codesamples.samples.loadingindicator.LinearLoadingCustomSample
import com.dev.codesamples.samples.modifierext.BlueprintGridSample
import com.dev.codesamples.samples.modifierext.ClearFocusOnTapSample
import com.dev.codesamples.samples.modifierext.DashedBorderBrushSample
import com.dev.codesamples.samples.modifierext.DashedBorderSample
import com.dev.codesamples.samples.modifierext.DotBorderBrushSample
import com.dev.codesamples.samples.modifierext.DotBorderSample
import com.dev.codesamples.samples.modifierext.HorizontalFadingEdgesSample
import com.dev.codesamples.samples.modifierext.MagneticPullSample
import com.dev.codesamples.samples.modifierext.NoRippleClickableSample
import com.dev.codesamples.samples.modifierext.ScaleClickableSample
import com.dev.codesamples.samples.modifierext.ShimmerSample
import com.dev.codesamples.samples.modifierext.VerticalFadingEdgesSample
import com.dev.codesamples.samples.navbar.NavbarBasicSample
import com.dev.codesamples.samples.navbar.NavbarCustomSample
import com.dev.codesamples.samples.progressindicator.CircularProgressBasicSample
import com.dev.codesamples.samples.progressindicator.CircularProgressCustomSample
import com.dev.codesamples.samples.progressindicator.LinearProgressBasicSample
import com.dev.codesamples.samples.progressindicator.LinearProgressValueRangeSample
import com.dev.codesamples.samples.radiobutton.RadioButtonBasicSample
import com.dev.codesamples.samples.radiobutton.RadioButtonCustomSample
import com.dev.codesamples.samples.separator.HorizontalDashedSeparatorSample
import com.dev.codesamples.samples.separator.HorizontalDottedSeparatorSample
import com.dev.codesamples.samples.separator.HorizontalSeparatorSample
import com.dev.codesamples.samples.separator.SeparatorGradientDashedSample
import com.dev.codesamples.samples.separator.SeparatorGradientDottedSample
import com.dev.codesamples.samples.separator.SeparatorThickSample
import com.dev.codesamples.samples.separator.VerticalDashedSeparatorSample
import com.dev.codesamples.samples.separator.VerticalDottedSeparatorSample
import com.dev.codesamples.samples.separator.VerticalSeparatorSample
import com.dev.codesamples.samples.slider.SliderBasicSample
import com.dev.codesamples.samples.slider.SliderCustomRangeSample
import com.dev.codesamples.samples.slider.SliderCustomStyleSample
import com.dev.codesamples.samples.stack.StackCenteredFormSample
import com.dev.codesamples.samples.stack.StackHorizontalSample
import com.dev.codesamples.samples.stack.StackVerticalSample
import com.dev.codesamples.samples.stepper.BasicStepperSample
import com.dev.codesamples.samples.stepper.BorderedStepperSample
import com.dev.codesamples.samples.stepper.LargeNumbersStepperSample
import com.dev.codesamples.samples.switch.SwitchBasicSample
import com.dev.codesamples.samples.switch.SwitchCustomShapeSample
import com.dev.codesamples.samples.switch.SwitchThumbContentSample
import com.dev.codesamples.samples.textfield.TextFieldBasicSample
import com.dev.codesamples.samples.textfield.TextFieldMultilineSample
import com.dev.codesamples.samples.textfield.TextFieldPasswordSample
import com.dev.codesamples.samples.textstyleext.AlignCenterSample
import com.dev.codesamples.samples.textstyleext.AlignEndSample
import com.dev.codesamples.samples.textstyleext.BoldSample
import com.dev.codesamples.samples.textstyleext.ExtraBoldSample
import com.dev.codesamples.samples.textstyleext.ExtraLightSample
import com.dev.codesamples.samples.textstyleext.ItalicSample
import com.dev.codesamples.samples.textstyleext.LetterSpacingSample
import com.dev.codesamples.samples.textstyleext.LightSample
import com.dev.codesamples.samples.textstyleext.LineHeightSample
import com.dev.codesamples.samples.textstyleext.MediumSample
import com.dev.codesamples.samples.textstyleext.NormalSample
import com.dev.codesamples.samples.textstyleext.SemiBoldSample
import com.dev.codesamples.samples.textstyleext.SizeSample
import com.dev.codesamples.samples.textstyleext.StrikethroughSample
import com.dev.codesamples.samples.textstyleext.TextStyleColorSample
import com.dev.codesamples.samples.textstyleext.UnderlineSample

import com.dev.codesamples.samples.actionchip.ActionChipBasicSample
import com.dev.codesamples.samples.actionchip.ActionChipCustomSample
import com.dev.codesamples.samples.actionchip.ActionChipIconSample
import com.dev.codesamples.samples.avatar.AvatarBadgeSample
import com.dev.codesamples.samples.avatar.AvatarBasicSample
import com.dev.codesamples.samples.avatar.AvatarSizesSample
import com.dev.codesamples.samples.buttongroup.ButtonGroupActionSample
import com.dev.codesamples.samples.buttongroup.ButtonGroupCustomSample
import com.dev.codesamples.samples.buttongroup.ButtonGroupToggleSample
import com.dev.codesamples.samples.carousel.CarouselAutoplaySample
import com.dev.codesamples.samples.carousel.CarouselBasicSample
import com.dev.codesamples.samples.carousel.CarouselPeekingSample
import com.dev.codesamples.samples.fab.FabBasicSample
import com.dev.codesamples.samples.fab.FabCustomSample
import com.dev.codesamples.samples.fab.FabDisabledSample
import com.dev.codesamples.samples.filterchip.FilterChipBasicSample
import com.dev.codesamples.samples.filterchip.FilterChipIconSample
import com.dev.codesamples.samples.filterchip.FilterChipRemovableSample
import com.dev.codesamples.samples.indication.IndicationCustomSample
import com.dev.codesamples.samples.indication.IndicationScaleSample
import com.dev.codesamples.samples.linktext.LinkTextBasicSample
import com.dev.codesamples.samples.linktext.LinkTextSentenceSample
import com.dev.codesamples.samples.motion.MotionPresetSample
import com.dev.codesamples.samples.motion.MotionSpringSample
import com.dev.codesamples.samples.motion.MotionTransitionsSample
import com.dev.codesamples.samples.pageindicator.PageIndicatorBasicSample
import com.dev.codesamples.samples.pageindicator.PageIndicatorCustomSample
import com.dev.codesamples.samples.pageindicator.PageIndicatorVerticalSample
import com.dev.codesamples.samples.popover.PopoverBasicSample
import com.dev.codesamples.samples.popover.PopoverCustomSample
import com.dev.codesamples.samples.popover.PopoverOptionsSample
import com.dev.codesamples.samples.segmented.SegmentedCustomSample
import com.dev.codesamples.samples.segmented.SegmentedMultiSample
import com.dev.codesamples.samples.segmented.SegmentedSingleSample
import com.dev.codesamples.samples.select.SelectBasicSample
import com.dev.codesamples.samples.select.SelectDisabledSample
import com.dev.codesamples.samples.select.SelectErrorSample
import com.dev.codesamples.samples.select.SelectLeadingIconSample
import com.dev.codesamples.samples.shapes.ShapesBasicSample
import com.dev.codesamples.samples.shapes.ShapesSquircleSample
import com.dev.codesamples.samples.shimmer.ShimmerBasicSample
import com.dev.codesamples.samples.shimmer.ShimmerCustomSample
import com.dev.codesamples.samples.sizes.SizesBasicSample
import com.dev.codesamples.samples.sizes.SizesOverrideSample
import com.dev.codesamples.samples.skeleton.SkeletonBasicSample
import com.dev.codesamples.samples.skeleton.SkeletonLayoutSample
import com.dev.codesamples.samples.snackbar.SnackbarBasicSample
import com.dev.codesamples.samples.snackbar.SnackbarIndefiniteSample
import com.dev.codesamples.samples.snackbar.SnackbarTopSample
import com.dev.codesamples.samples.snackbar.SnackbarTypesSample
import com.dev.codesamples.samples.splitfab.SplitFabBasicSample
import com.dev.codesamples.samples.splitfab.SplitFabCustomSample
import com.dev.codesamples.samples.tooltip.TooltipBasicSample
import com.dev.codesamples.samples.tooltip.TooltipCustomSample
import com.dev.codesamples.samples.tooltip.TooltipPersistentSample
import com.dev.kore.themes.KoreDefaults.defaultDarkColorScheme
import com.dev.kore.themes.KoreDefaults.defaultLightColorScheme
import com.dev.kore.themes.KoreTheme

val accordionSamples: Map<String, @Composable () -> Unit> = mapOf(
    "accordion-basic" to { BasicAccordionSample() },
    "accordion-custom-padding" to { CustomPaddingAccordionSample() },
    "accordion-custom-transitions" to { CustomTransitionsAccordionSample() },
)

val appbarSamples: Map<String, @Composable () -> Unit> = mapOf(
    "appbar-basic" to { AppbarBasicSample() },
    "appbar-custom-dimensions" to { AppbarCustomDimensionsSample() },
    "appbar-multiple-actions" to { AppbarMultipleActionsSample() },
)

val badgeSamples: Map<String, @Composable () -> Unit> = mapOf(
    "badge-error" to { ErrorBadgeSample() },
    "badge-outlined" to { OutlinedBadgeSample() },
    "badge-primary" to { PrimaryBadgeSample() },
    "badge-primary-custom" to { PrimaryBadgeCustomSample() },
    "badge-primary-with-icon" to { PrimaryBadgeWithIconSample() },
    "badge-secondary" to { SecondaryBadgeSample() },
    "badge-success" to { SuccessBadgeSample() },
)

val buttonSamples: Map<String, @Composable () -> Unit> = mapOf(
    "counter" to { CounterButtonSample() },
    "ghost" to { GhostButtonSample() },
    "primary" to { PrimaryButtonSample() },
    "outlined" to { OutlinedButtonSample() },
    "secondary" to { SecondaryButtonSample() },
    "custom" to { PrimaryButtonWithCustomPaddingAndColors() },
    "icon" to { PrimaryButtonWithIcon() },
)

val cardSamples: Map<String, @Composable () -> Unit> = mapOf(
    "card-basic" to { BasicCardSample() },
    "card-custom-border" to { CustomBorderCardSample() },
    "card-outlined" to { OutlinedCardSample() },
)

val checkboxSamples: Map<String, @Composable () -> Unit> = mapOf(
    "checkbox-basic" to { CheckBoxBasicSample() },
    "checkbox-custom-shape" to { CheckBoxCustomShapeSample() },
    "checkbox-with-label" to { CheckBoxWithLabelSample() },
)

val colorextSamples: Map<String, @Composable () -> Unit> = mapOf(
    "colorext-blend" to { BlendSample() },
)

val dialogSamples: Map<String, @Composable () -> Unit> = mapOf(
    "dialog-basic" to { BasicDialogSample() },
    "dialog-custom" to { CustomDialogSample() },
)

val dropdownSamples: Map<String, @Composable () -> Unit> = mapOf(
    "dropdown-basic" to { DropdownBasicSample() },
    "dropdown-destructive" to { DropdownDestructiveSample() },
    "dropdown-with-icons" to { DropdownWithIconsSample() },
)

val iconButtonSamples: Map<String, @Composable () -> Unit> = mapOf(
    "iconbutton-custom" to { PrimaryIconButtonWithCustomShapeAndColors() },
    "iconbutton-ghost" to { GhostIconButtonSample() },
    "iconbutton-outlined" to { OutlinedIconButtonSample() },
    "iconbutton-primary" to { PrimaryIconButtonSample() },
    "iconbutton-secondary" to { SecondaryIconButtonSample() },
)

val listtileSamples: Map<String, @Composable () -> Unit> = mapOf(
    "listtile-basic" to { BasicListTileSample() },
    "listtile-complex" to { ComplexListTileSample() },
    "listtile-with-switch" to { WithSwitchListTileSample() },
)

val loadingindicatorSamples: Map<String, @Composable () -> Unit> = mapOf(
    "loading-circular-basic" to { CircularLoadingBasicSample() },
    "loading-circular-custom" to { CircularLoadingCustomSample() },
    "loading-linear-basic" to { LinearLoadingBasicSample() },
    "loading-linear-custom" to { LinearLoadingCustomSample() },
)

val modifierextSamples: Map<String, @Composable () -> Unit> = mapOf(
    "modifierext-blueprint-grid" to { BlueprintGridSample() },
    "modifierext-clear-focus-on-tap" to { ClearFocusOnTapSample() },
    "modifierext-dashed-border" to { DashedBorderSample() },
    "modifierext-dashed-border-brush" to { DashedBorderBrushSample() },
    "modifierext-dot-border" to { DotBorderSample() },
    "modifierext-dot-border-brush" to { DotBorderBrushSample() },
    "modifierext-horizontal-fading-edges" to { HorizontalFadingEdgesSample() },
    "modifierext-magnetic-pull" to { MagneticPullSample() },
    "modifierext-no-ripple-clickable" to { NoRippleClickableSample() },
    "modifierext-scale-clickable" to { ScaleClickableSample() },
    "modifierext-shimmer" to { ShimmerSample() },
    "modifierext-vertical-fading-edges" to { VerticalFadingEdgesSample() },
)

val navbarSamples: Map<String, @Composable () -> Unit> = mapOf(
    "navbar-basic" to { NavbarBasicSample() },
    "navbar-custom" to { NavbarCustomSample() },
)

val progressindicatorSamples: Map<String, @Composable () -> Unit> = mapOf(
    "progress-circular-basic" to { CircularProgressBasicSample() },
    "progress-circular-custom" to { CircularProgressCustomSample() },
    "progress-linear-basic" to { LinearProgressBasicSample() },
    "progress-linear-value-range" to { LinearProgressValueRangeSample() },
)

val radiobuttonSamples: Map<String, @Composable () -> Unit> = mapOf(
    "radiobutton-basic" to { RadioButtonBasicSample() },
    "radiobutton-custom" to { RadioButtonCustomSample() },
)

val separatorSamples: Map<String, @Composable () -> Unit> = mapOf(
    "separator-gradient-dashed" to { SeparatorGradientDashedSample() },
    "separator-gradient-dotted" to { SeparatorGradientDottedSample() },
    "separator-horizontal" to { HorizontalSeparatorSample() },
    "separator-horizontal-dashed" to { HorizontalDashedSeparatorSample() },
    "separator-horizontal-dotted" to { HorizontalDottedSeparatorSample() },
    "separator-thick" to { SeparatorThickSample() },
    "separator-vertical" to { VerticalSeparatorSample() },
    "separator-vertical-dashed" to { VerticalDashedSeparatorSample() },
    "separator-vertical-dotted" to { VerticalDottedSeparatorSample() },
)

val sliderSamples: Map<String, @Composable () -> Unit> = mapOf(
    "slider-basic" to { SliderBasicSample() },
    "slider-custom-range" to { SliderCustomRangeSample() },
    "slider-custom-style" to { SliderCustomStyleSample() },
)

val stackSamples: Map<String, @Composable () -> Unit> = mapOf(
    "stack-centered-form" to { StackCenteredFormSample() },
    "stack-horizontal" to { StackHorizontalSample() },
    "stack-vertical" to { StackVerticalSample() },
)

val stepperSamples: Map<String, @Composable () -> Unit> = mapOf(
    "stepper-basic" to { BasicStepperSample() },
    "stepper-bordered" to { BorderedStepperSample() },
    "stepper-large-numbers" to { LargeNumbersStepperSample() },
)

val switchSamples: Map<String, @Composable () -> Unit> = mapOf(
    "switch-basic" to { SwitchBasicSample() },
    "switch-custom-shape" to { SwitchCustomShapeSample() },
    "switch-thumb-content" to { SwitchThumbContentSample() },
)

val textfieldSamples: Map<String, @Composable () -> Unit> = mapOf(
    "textfield-basic" to { TextFieldBasicSample() },
    "textfield-multiline" to { TextFieldMultilineSample() },
    "textfield-password" to { TextFieldPasswordSample() },
)

val textstyleextSamples: Map<String, @Composable () -> Unit> = mapOf(
    "textstyleext-align-center" to { AlignCenterSample() },
    "textstyleext-align-end" to { AlignEndSample() },
    "textstyleext-bold" to { BoldSample() },
    "textstyleext-color" to { TextStyleColorSample() },
    "textstyleext-extra-bold" to { ExtraBoldSample() },
    "textstyleext-extra-light" to { ExtraLightSample() },
    "textstyleext-italic" to { ItalicSample() },
    "textstyleext-letter-spacing" to { LetterSpacingSample() },
    "textstyleext-light" to { LightSample() },
    "textstyleext-line-height" to { LineHeightSample() },
    "textstyleext-medium" to { MediumSample() },
    "textstyleext-normal" to { NormalSample() },
    "textstyleext-semi-bold" to { SemiBoldSample() },
    "textstyleext-size" to { SizeSample() },
    "textstyleext-strikethrough" to { StrikethroughSample() },
    "textstyleext-underline" to { UnderlineSample() },
)

val actionchipSamples: Map<String, @Composable () -> Unit> = mapOf(
    "actionchip-basic" to { ActionChipBasicSample() },
    "actionchip-custom" to { ActionChipCustomSample() },
    "actionchip-icon" to { ActionChipIconSample() },
)

val avatarSamples: Map<String, @Composable () -> Unit> = mapOf(
    "avatar-badge" to { AvatarBadgeSample() },
    "avatar-basic" to { AvatarBasicSample() },
    "avatar-sizes" to { AvatarSizesSample() },
)

val buttongroupSamples: Map<String, @Composable () -> Unit> = mapOf(
    "buttongroup-actions" to { ButtonGroupActionSample() },
    "buttongroup-custom" to { ButtonGroupCustomSample() },
    "buttongroup-toggle" to { ButtonGroupToggleSample() },
)

val carouselSamples: Map<String, @Composable () -> Unit> = mapOf(
    "carousel-autoplay" to { CarouselAutoplaySample() },
    "carousel-basic" to { CarouselBasicSample() },
    "carousel-peeking" to { CarouselPeekingSample() },
)

val fabSamples: Map<String, @Composable () -> Unit> = mapOf(
    "fab-basic" to { FabBasicSample() },
    "fab-custom" to { FabCustomSample() },
    "fab-disabled" to { FabDisabledSample() },
)

val filterchipSamples: Map<String, @Composable () -> Unit> = mapOf(
    "filterchip-basic" to { FilterChipBasicSample() },
    "filterchip-icon" to { FilterChipIconSample() },
    "filterchip-removable" to { FilterChipRemovableSample() },
)

val indicationSamples: Map<String, @Composable () -> Unit> = mapOf(
    "indication-custom" to { IndicationCustomSample() },
    "indication-scale" to { IndicationScaleSample() },
)

val linktextSamples: Map<String, @Composable () -> Unit> = mapOf(
    "linktext-basic" to { LinkTextBasicSample() },
    "linktext-sentence" to { LinkTextSentenceSample() },
)

val motionSamples: Map<String, @Composable () -> Unit> = mapOf(
    "motion-preset" to { MotionPresetSample() },
    "motion-spring" to { MotionSpringSample() },
    "motion-transitions" to { MotionTransitionsSample() },
)

val pageindicatorSamples: Map<String, @Composable () -> Unit> = mapOf(
    "pageindicator-basic" to { PageIndicatorBasicSample() },
    "pageindicator-custom" to { PageIndicatorCustomSample() },
    "pageindicator-vertical" to { PageIndicatorVerticalSample() },
)

val popoverSamples: Map<String, @Composable () -> Unit> = mapOf(
    "popover-basic" to { PopoverBasicSample() },
    "popover-custom" to { PopoverCustomSample() },
    "popover-options" to { PopoverOptionsSample() },
)

val segmentedSamples: Map<String, @Composable () -> Unit> = mapOf(
    "segmented-custom" to { SegmentedCustomSample() },
    "segmented-multi" to { SegmentedMultiSample() },
    "segmented-single" to { SegmentedSingleSample() },
)

val selectSamples: Map<String, @Composable () -> Unit> = mapOf(
    "select-basic" to { SelectBasicSample() },
    "select-disabled" to { SelectDisabledSample() },
    "select-error" to { SelectErrorSample() },
    "select-leading-icon" to { SelectLeadingIconSample() },
)

val shapesSamples: Map<String, @Composable () -> Unit> = mapOf(
    "shapes-basic" to { ShapesBasicSample() },
    "shapes-squircle" to { ShapesSquircleSample() },
)

val shimmerSamples: Map<String, @Composable () -> Unit> = mapOf(
    "shimmer-basic" to { ShimmerBasicSample() },
    "shimmer-custom" to { ShimmerCustomSample() },
)

val sizesSamples: Map<String, @Composable () -> Unit> = mapOf(
    "sizes-basic" to { SizesBasicSample() },
    "sizes-override" to { SizesOverrideSample() },
)

val skeletonSamples: Map<String, @Composable () -> Unit> = mapOf(
    "skeleton-basic" to { SkeletonBasicSample() },
    "skeleton-layout" to { SkeletonLayoutSample() },
)

val snackbarSamples: Map<String, @Composable () -> Unit> = mapOf(
    "snackbar-basic" to { SnackbarBasicSample() },
    "snackbar-indefinite" to { SnackbarIndefiniteSample() },
    "snackbar-top" to { SnackbarTopSample() },
    "snackbar-types" to { SnackbarTypesSample() },
)

val splitfabSamples: Map<String, @Composable () -> Unit> = mapOf(
    "splitfab-basic" to { SplitFabBasicSample() },
    "splitfab-custom" to { SplitFabCustomSample() },
)

val tooltipSamples: Map<String, @Composable () -> Unit> = mapOf(
    "tooltip-basic" to { TooltipBasicSample() },
    "tooltip-custom" to { TooltipCustomSample() },
    "tooltip-persistent" to { TooltipPersistentSample() },
)

val allSamples: Map<String, @Composable () -> Unit> =
    accordionSamples +
    appbarSamples +
    badgeSamples +
    buttonSamples +
    cardSamples +
    checkboxSamples +
    colorextSamples +
    dialogSamples +
    dropdownSamples +
    iconButtonSamples +
    listtileSamples +
    loadingindicatorSamples +
    modifierextSamples +
    navbarSamples +
    progressindicatorSamples +
    radiobuttonSamples +
    separatorSamples +
    sliderSamples +
    stackSamples +
    stepperSamples +
    switchSamples +
    textfieldSamples +
    textstyleextSamples +
    actionchipSamples +
    avatarSamples +
    buttongroupSamples +
    carouselSamples +
    fabSamples +
    filterchipSamples +
    indicationSamples +
    linktextSamples +
    motionSamples +
    pageindicatorSamples +
    popoverSamples +
    segmentedSamples +
    selectSamples +
    shapesSamples +
    shimmerSamples +
    sizesSamples +
    skeletonSamples +
    snackbarSamples +
    splitfabSamples +
    tooltipSamples

@Composable
fun SingleSampleApp(id: String, isDark: Boolean = false) {
    val colorScheme = if (isDark) defaultDarkColorScheme else defaultLightColorScheme
    KoreTheme(colorScheme = colorScheme) {
        Box(
            modifier = Modifier.fillMaxSize().background(colorScheme.surfaceBright).padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            allSamples[id]?.invoke()
        }
    }
}
