package com.example.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Accessible
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ClosedCaption
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.RadioButtonUnchecked
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material.icons.outlined.DarkMode
import androidx.compose.material.icons.outlined.LightMode
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.content.AppStrings
import com.example.data.content.PrivacyPolicyContent
import com.example.data.local.AccessibilityCategory
import com.example.data.local.SukoonPreferences
import com.example.data.local.SurfaceMode
import com.example.ui.theme.LocalSukoonTokens
import com.example.ui.theme.SukoonCard
import com.example.ui.theme.SukoonPrimaryButton
import com.example.ui.theme.SukoonRaisedButton
import com.example.ui.theme.SukoonWell
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun PrivacyConsentScreen(
  strings: AppStrings,
  prefs: SukoonPreferences,
  onToggleLanguage: () -> Unit,
  onToggleThemeMode: () -> Unit,
  onAcceptAndContinue: () -> Unit,
) {
  val tokens = LocalSukoonTokens.current
  val isUrdu = prefs.isUrdu
  val isLightMode = prefs.surfaceMode == SurfaceMode.TACTILE_LIGHT
  var agreed by remember { mutableStateOf(false) }

  Column(
    modifier =
      Modifier
        .fillMaxSize()
        .statusBarsPadding()
        .navigationBarsPadding(),
  ) {
    // Clean Top Bar for Onboarding
    Row(
      modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 12.dp),
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically,
    ) {
      Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.weight(1f),
      ) {
        Image(
          painter = painterResource(id = R.drawable.img_sukoon_logo_1796648302744),
          contentDescription = strings.privacyTitle,
          contentScale = ContentScale.Crop,
          modifier =
            Modifier
              .size(44.dp)
              .clip(RoundedCornerShape(12.dp))
              .border(1.dp, tokens.cardBorder, RoundedCornerShape(12.dp)),
        )
        Column {
          Text(
            text = strings.privacyTitle,
            style = MaterialTheme.typography.titleMedium,
            color = tokens.ink,
          )
          Text(
            text = strings.companionTagline,
            style = MaterialTheme.typography.labelSmall,
            color = tokens.inkMuted,
          )
        }
      }
      Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
        SukoonRaisedButton(
          onClick = onToggleThemeMode,
          testTagName = "onboarding_theme_toggle",
        ) {
          Icon(
            imageVector = if (isLightMode) Icons.Outlined.DarkMode else Icons.Outlined.LightMode,
            contentDescription = if (isLightMode) strings.darkMode else strings.lightMode,
            tint = tokens.accentText,
            modifier = Modifier.size(18.dp),
          )
        }
        SukoonRaisedButton(
          onClick = onToggleLanguage,
          testTagName = "onboarding_language_toggle",
        ) {
          Text(
            text = if (isUrdu) "EN" else "اردو",
            style = MaterialTheme.typography.labelLarge,
            color = tokens.ink,
          )
        }
      }
    }

    LazyColumn(
      modifier = Modifier.weight(1f).fillMaxWidth(),
      contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
      verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
      item {
        SukoonCard {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
          ) {
            Icon(
              imageVector = Icons.Filled.Security,
              contentDescription = null,
              tint = tokens.accentText,
              modifier = Modifier.size(22.dp),
            )
            Text(
              text = strings.privacySubtitle,
              style = MaterialTheme.typography.titleMedium,
              color = tokens.ink,
            )
          }
        }
      }

      items(PrivacyPolicyContent.sections) { section ->
        SukoonCard(contentPadding = PaddingValues(14.dp)) {
          Text(
            text = if (isUrdu) section.titleUr else section.titleEn,
            style = MaterialTheme.typography.titleMedium,
            color = tokens.accentText,
          )
          Text(
            text = if (isUrdu) section.bodyUr else section.bodyEn,
            style = MaterialTheme.typography.bodyMedium,
            color = tokens.ink,
          )
        }
      }
    }

    // Mandatory Consent Checkbox + Continue CTA pinned cleanly at bottom
    SukoonCard(
      modifier = Modifier.padding(16.dp),
      cornerRadius = 20.dp,
      contentPadding = PaddingValues(14.dp),
    ) {
      val consentText =
        if (isUrdu) PrivacyPolicyContent.CONSENT_CHECKBOX_UR
        else PrivacyPolicyContent.CONSENT_CHECKBOX_EN
      Row(
        modifier =
          Modifier
            .fillMaxWidth()
            .testTag("privacy_consent_checkbox_row")
            .defaultMinSize(minHeight = 48.dp)
            .clip(RoundedCornerShape(14.dp))
            .clickable(role = Role.Checkbox) { agreed = !agreed }
            .padding(vertical = 4.dp, horizontal = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp),
      ) {
        Checkbox(
          checked = agreed,
          onCheckedChange = { agreed = it },
          colors =
            CheckboxDefaults.colors(
              checkedColor = tokens.accent.base,
              uncheckedColor = tokens.inkMuted,
              checkmarkColor = tokens.onPrimary,
            ),
          modifier = Modifier.testTag("privacy_consent_checkbox"),
        )
        Text(
          text = consentText,
          style = MaterialTheme.typography.bodyMedium,
          color = tokens.ink,
          modifier = Modifier.weight(1f),
        )
      }

      SukoonPrimaryButton(
        onClick = onAcceptAndContinue,
        enabled = agreed,
        testTagName = "privacy_agree_continue_button",
        modifier = Modifier.fillMaxWidth(),
      ) {
        Text(
          text = strings.agreeAndContinue,
          style = MaterialTheme.typography.labelLarge,
          color = if (agreed) tokens.onPrimary else tokens.inkMuted,
        )
      }
    }
  }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileSetupScreen(
  strings: AppStrings,
  prefs: SukoonPreferences,
  onToggleLanguage: () -> Unit,
  onToggleThemeMode: () -> Unit,
  onSaveProfile: (name: String, dob: String, healthNote: String, category: AccessibilityCategory) -> Unit,
) {
  val tokens = LocalSukoonTokens.current
  val isUrdu = prefs.isUrdu
  val isLightMode = prefs.surfaceMode == SurfaceMode.TACTILE_LIGHT

  var fullName by remember { mutableStateOf(prefs.userName) }
  var dob by remember { mutableStateOf(prefs.userDob) }
  var healthNote by remember { mutableStateOf(prefs.healthConditionNote) }
  var selectedCategory by remember { mutableStateOf<AccessibilityCategory?>(null) }
  var showDatePicker by remember { mutableStateOf(false) }

  val canProceed = fullName.trim().isNotEmpty() && dob.trim().isNotEmpty() && selectedCategory != null

  Column(
    modifier =
      Modifier
        .fillMaxSize()
        .statusBarsPadding()
        .navigationBarsPadding()
        .imePadding(),
  ) {
    Row(
      modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 12.dp),
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically,
    ) {
      Column(modifier = Modifier.weight(1f).padding(end = 8.dp)) {
        Text(
          text = strings.profileSetupTitle,
          style = MaterialTheme.typography.headlineMedium,
          color = tokens.ink,
        )
        Text(
          text = strings.profileSetupSubtitle,
          style = MaterialTheme.typography.labelSmall,
          color = tokens.inkMuted,
        )
      }
      Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
        SukoonRaisedButton(
          onClick = onToggleThemeMode,
          testTagName = "profile_setup_theme_toggle",
        ) {
          Icon(
            imageVector = if (isLightMode) Icons.Outlined.DarkMode else Icons.Outlined.LightMode,
            contentDescription = if (isLightMode) strings.darkMode else strings.lightMode,
            tint = tokens.accentText,
            modifier = Modifier.size(18.dp),
          )
        }
        SukoonRaisedButton(
          onClick = onToggleLanguage,
          testTagName = "profile_setup_lang_toggle",
        ) {
          Text(
            text = if (isUrdu) "EN" else "اردو",
            style = MaterialTheme.typography.labelLarge,
            color = tokens.ink,
          )
        }
      }
    }

    LazyColumn(
      modifier = Modifier.weight(1f).fillMaxWidth(),
      contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
      verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
      item {
        SukoonCard {
          Text(
            text = strings.fullNameLabel,
            style = MaterialTheme.typography.labelLarge,
            color = tokens.ink,
          )
          OutlinedTextField(
            value = fullName,
            onValueChange = { fullName = it },
            placeholder = { Text(strings.fullNameHint) },
            singleLine = true,
            modifier = Modifier.fillMaxWidth().testTag("profile_name_input"),
          )

          Text(
            text = strings.dobLabel,
            style = MaterialTheme.typography.labelLarge,
            color = tokens.ink,
          )
          SukoonRaisedButton(
            onClick = { showDatePicker = true },
            selected = dob.isNotBlank(),
            testTagName = "profile_dob_picker_button",
            modifier = Modifier.fillMaxWidth(),
          ) {
            Icon(
              imageVector = Icons.Filled.CalendarMonth,
              contentDescription = strings.dobLabel,
              tint = tokens.accentText,
              modifier = Modifier.size(20.dp),
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
              text = dob.ifBlank { strings.dobSelectHint },
              style = MaterialTheme.typography.bodyMedium,
              color = if (dob.isNotBlank()) tokens.ink else tokens.inkMuted,
            )
          }

          Text(
            text = strings.healthConditionLabel,
            style = MaterialTheme.typography.labelLarge,
            color = tokens.ink,
          )
          OutlinedTextField(
            value = healthNote,
            onValueChange = { healthNote = it },
            placeholder = { Text(strings.healthConditionHint) },
            minLines = 2,
            maxLines = 3,
            modifier = Modifier.fillMaxWidth().testTag("profile_health_note_input"),
          )
        }
      }

      item {
        SukoonCard {
          Text(
            text = strings.categoryHeading,
            style = MaterialTheme.typography.titleMedium,
            color = tokens.ink,
          )
          Text(
            text = strings.categoryRequiredHint,
            style = MaterialTheme.typography.labelSmall,
            color = tokens.inkMuted,
          )

          AccessibilityCategorySelector(
            strings = strings,
            selected = selectedCategory,
            onSelect = { selectedCategory = it },
          )
        }
      }

      item {
        SukoonPrimaryButton(
          onClick = {
            val cat = selectedCategory ?: return@SukoonPrimaryButton
            onSaveProfile(fullName, dob, healthNote, cat)
          },
          enabled = canProceed,
          testTagName = "profile_save_continue_button",
          modifier = Modifier.fillMaxWidth(),
        ) {
          Text(
            text = strings.saveAndStart,
            style = MaterialTheme.typography.labelLarge,
            color = if (canProceed) tokens.onPrimary else tokens.inkMuted,
          )
        }
        Spacer(modifier = Modifier.height(16.dp))
      }
    }
  }

  if (showDatePicker) {
    val datePickerState = rememberDatePickerState()
    DatePickerDialog(
      onDismissRequest = { showDatePicker = false },
      confirmButton = {
        TextButton(
          onClick = {
            datePickerState.selectedDateMillis?.let { millis ->
              val fmt = SimpleDateFormat("dd MMM yyyy", Locale.US)
              dob = fmt.format(Date(millis))
            }
            showDatePicker = false
          }
        ) {
          Text(strings.save)
        }
      },
      dismissButton = {
        TextButton(onClick = { showDatePicker = false }) { Text(strings.cancel) }
      },
    ) {
      DatePicker(state = datePickerState)
    }
  }
}

@Composable
fun AccessibilityCategorySelector(
  strings: AppStrings,
  selected: AccessibilityCategory?,
  onSelect: (AccessibilityCategory) -> Unit,
) {
  val items =
    listOf(
      Triple(
        AccessibilityCategory.BLIND_LOW_VISION,
        Triple(strings.catBlindTitle, strings.catBlindDesc, Icons.Filled.VisibilityOff),
        "category_blind_low_vision",
      ),
      Triple(
        AccessibilityCategory.DEAF_HARD_OF_HEARING,
        Triple(strings.catDeafTitle, strings.catDeafDesc, Icons.Filled.ClosedCaption),
        "category_deaf_hard_of_hearing",
      ),
      Triple(
        AccessibilityCategory.PHYSICAL_WHEELCHAIR,
        Triple(strings.catWheelchairTitle, strings.catWheelchairDesc, Icons.AutoMirrored.Filled.Accessible),
        "category_physical_wheelchair",
      ),
      Triple(
        AccessibilityCategory.GENERAL,
        Triple(strings.catGeneralTitle, strings.catGeneralDesc, Icons.Filled.Person),
        "category_general",
      ),
    )

  Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
    items.forEach { (category, details, tag) ->
      CategoryOptionCard(
        title = details.first,
        description = details.second,
        icon = details.third,
        isSelected = selected == category,
        testTag = tag,
        onClick = { onSelect(category) },
      )
    }
  }
}

@Composable
private fun CategoryOptionCard(
  title: String,
  description: String,
  icon: ImageVector,
  isSelected: Boolean,
  testTag: String,
  onClick: () -> Unit,
) {
  val tokens = LocalSukoonTokens.current
  val shape = RoundedCornerShape(16.dp)
  val bg =
    if (isSelected) listOf(tokens.wellTop, tokens.wellBottom)
    else listOf(tokens.raisedTop, tokens.raisedBottom)
  val border = if (isSelected) tokens.accentText else tokens.raisedBorder

  Row(
    modifier =
      Modifier
        .fillMaxWidth()
        .testTag(testTag)
        .defaultMinSize(minHeight = 60.dp)
        .clip(shape)
        .background(Brush.verticalGradient(bg), shape)
        .border(if (isSelected) 2.dp else 1.dp, border, shape)
        .clickable(role = Role.RadioButton, onClick = onClick)
        .semantics { contentDescription = "$title. $description" }
        .padding(horizontal = 14.dp, vertical = 12.dp),
    verticalAlignment = Alignment.CenterVertically,
    horizontalArrangement = Arrangement.spacedBy(12.dp),
  ) {
    SukoonWell(cornerRadius = 12.dp, contentPadding = PaddingValues(10.dp)) {
      Icon(
        imageVector = icon,
        contentDescription = null,
        tint = if (isSelected) tokens.accentText else tokens.inkMuted,
        modifier = Modifier.size(22.dp),
      )
    }
    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
      Text(
        text = title,
        style = MaterialTheme.typography.titleMedium,
        color = tokens.ink,
      )
      Text(
        text = description,
        style = MaterialTheme.typography.labelSmall,
        color = tokens.inkMuted,
      )
    }
    Icon(
      imageVector = if (isSelected) Icons.Filled.CheckCircle else Icons.Filled.RadioButtonUnchecked,
      contentDescription = null,
      tint = if (isSelected) tokens.accentText else tokens.inkMuted,
      modifier = Modifier.size(22.dp),
    )
  }
}
