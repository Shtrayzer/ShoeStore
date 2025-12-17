package com.example.shoestore.ui.components

import android.widget.Space
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.fromColorLong
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.graphics.toColor
import com.example.shoestore.R
import com.example.shoestore.ui.theme.CustomColors
import com.example.shoestore.ui.theme.TypographyApplication

@Composable
fun ProductCard(modifier: Modifier = Modifier,
                title: String = "Nike Air Max",
                price: Float = 752.00f,
                isBestSeller: Boolean = false,
                isFavourite: Boolean = false,
                isAtCart: Boolean = false,
                onCheckedChange: (Boolean) -> Unit,
                onAddToCart: (Bgioolean) -> Unit) {
    val priceFormatted = String.format("%.2f", price)
     Column(modifier = modifier
        .width(162.dp)
        .height(215.dp)
        .padding(9.dp)
        .clip(RoundedCornerShape(10.dp))
        .background(CustomColors.block, RoundedCornerShape(10.dp))) {
        Box(modifier = Modifier.fillMaxWidth().padding(10.dp)) {
            Box(
                modifier = modifier
                    .size(24.dp)
                    .background(
                        color = CustomColors.background,
                        shape = CircleShape,
                    )
                    .clickable { onCheckedChange(!isFavourite) },
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = if (isFavourite) painterResource(R.drawable.heart_colored) else painterResource(R.drawable.favorite),
                    contentDescription = null,
                    modifier = Modifier.size(16.dp),
                    alpha = 1f,
                )
            }
        }
        Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
            Image(
                painter = painterResource(R.drawable.sneakers_product_image),
                contentDescription = null,
                modifier = Modifier.size(117.dp, 70.dp)
            )
        }
        Spacer(modifier = Modifier.height(12.dp))
        Text(text = if(isBestSeller) "BEST SELLER" else "", style = TypographyApplication.bodyRegular12, color = CustomColors.accent, modifier = Modifier.padding(horizontal = 10.dp))
        Spacer(modifier = Modifier.height(8.dp))
        Text(text = title, style = TypographyApplication.bodyRegular16, color = CustomColors.hint, modifier = Modifier.padding(horizontal = 10.dp))
        Spacer(modifier = Modifier.weight(1f))
        Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            Text(text = "₽$priceFormatted", style = TypographyApplication.bodyRegular14, color = CustomColors.text, modifier = Modifier.padding(horizontal = 10.dp))
            Spacer(modifier = Modifier.weight(1f))
            Box(
                modifier = modifier
                    .size(30.dp)
                    .background(
                        color = CustomColors.accent,
                        shape = RoundedCornerShape(topStart = 10.dp, bottomEnd = 10.dp)
                    )
                    .clickable { onAddToCart(!isAtCart)},
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = if(isAtCart) painterResource(R.drawable.cart_white) else painterResource(R.drawable.add_white),
                    contentDescription = null,
                    modifier = Modifier.size(16.dp),
                    alpha = 1f,
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun ProductCardPreview() {
    ProductCard(onCheckedChange = {}, onAddToCart = {})
}