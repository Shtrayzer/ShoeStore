package com.example.shoestore.ui.components


import android.service.autofill.OnClickAction
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.shoestore.ui.theme.CustomColors
import com.example.shoestore.ui.theme.TypographyApplication
import org.w3c.dom.Text

@Composable
fun SubTextButton(modifier: Modifier = Modifier, text: String, onClick: () -> Unit, enabled: Boolean = true) {
    Button(modifier = modifier, onClick = onClick, shape = RoundedCornerShape(14.dp), colors = ButtonDefaults.buttonColors(containerColor = CustomColors.subTextLight, disabledContainerColor = CustomColors.disable, disabledContentColor = CustomColors.text), enabled = enabled) {
        Text(text = text, style = TypographyApplication.bodyRegular14)
    }
}

@Preview
@Composable
private fun SubTextButtonPreview() {
    SubTextButton(text = "some Text", onClick = {})
}