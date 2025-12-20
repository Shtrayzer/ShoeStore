package com.example.shoestore.ui.screens
import HomeWithBottomNavigation
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.shoestore.R
import com.example.shoestore.ui.components.CustomCheckbox
import com.example.shoestore.ui.components.CustomTextSearchField
import com.example.shoestore.ui.components.ProductCard
import com.example.shoestore.ui.theme.CustomColors
import com.example.shoestore.ui.theme.TypographyApplication

@Composable
fun Home(modifier: Modifier = Modifier, onProfile: () -> Unit = {}, onHome: () -> Unit = {}, onFavorite: () -> Unit = {}, onNotification: () -> Unit = {}, onCart: () -> Unit = {}) {
    var search by remember { mutableStateOf(value = "") }
    var categories =
        listOf<String>(stringResource(R.string.see_all), "Outdoor", "Tennis", "Running")
    var selectedCategory by remember { mutableStateOf(0) }
    Column(
        modifier = Modifier.fillMaxSize().padding(10.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(25.dp))
        Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            Spacer(modifier = Modifier.width(20.dp))
            Image(
                painter = painterResource(R.drawable.clock_1),
                contentDescription = null,
                modifier = Modifier.size(25.dp),
                alpha = 1f
            )
            Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.Center) {
                Text(
                    text = stringResource(R.string.explore),
                    style = TypographyApplication.headingRegular32
                )
            }
            Box(
                modifier = modifier
                    .size(36.dp)
                    .background(
                        color = CustomColors.block,
                        shape = CircleShape
                    )
                    .clickable {},
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(R.drawable.bag),
                    contentDescription = null,
                    modifier = Modifier.size(24.dp),
                    alpha = 1f
                )
            }
            Spacer(modifier = Modifier.width(20.dp))
        }
        Spacer(modifier = Modifier.height(21.dp))
        Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            Spacer(modifier = Modifier.weight(1f))
            CustomTextSearchField(
                value = search,
                onValueChange = { search = it },
                placeholderText = stringResource(R.string.looking_for_shoes)
            )
            Spacer(modifier = Modifier.width(14.dp))
            Box(
                modifier = modifier
                    .size(45.dp)
                    .background(
                        color = CustomColors.accent,
                        shape = CircleShape
                    )
                    .clickable {},
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(R.drawable.sliders),
                    contentDescription = null,
                    modifier = Modifier.size(24.dp),
                    alpha = 1f,
                )
            }
            Spacer(modifier = Modifier.weight(1f))
        }
        Spacer(modifier = Modifier.height(24.dp))
        Row(modifier = Modifier.fillMaxWidth()) {
            Spacer(modifier = Modifier.width(20.dp))
            Text(
                text = stringResource(R.string.select_category),
                style = TypographyApplication.bodyMedium16
            )
            Spacer(modifier = Modifier.weight(1f))
            Text(
                text = stringResource(R.string.see_all),
                style = TypographyApplication.bodyRegular12,
                color = CustomColors.accent
            )
            Spacer(modifier = Modifier.width(20.dp))
        }
        Spacer(modifier = Modifier.height(23.dp))
        LazyRow(
            modifier = Modifier.fillMaxWidth(),
            contentPadding = PaddingValues(horizontal = 20.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(categories.size) { index ->
                val category = categories[index]
                val isSelected = selectedCategory == index

                Box(
                    modifier = Modifier
                        .clickable { selectedCategory = index }
                        .background(
                            color = if (isSelected) CustomColors.accent else CustomColors.block,
                            shape = RoundedCornerShape(8.dp)
                        )
                        .height(40.dp)
                        .width(108.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = category,
                        style = TypographyApplication.bodyRegular12.copy(
                            color = if (isSelected) Color.White else Color.Black
                        ),
                        textAlign = TextAlign.Center
                    )
                }
            }
        }
        Spacer(modifier = Modifier.height(23.dp))
        Row(modifier = Modifier.fillMaxWidth()) {
            Spacer(modifier = Modifier.width(20.dp))
            Text(
                text = stringResource(R.string.popular_shoes),
                style = TypographyApplication.bodyMedium16
            )
        }
        Spacer(modifier = Modifier.height(34.dp))
        LazyRow(
            modifier = Modifier.fillMaxWidth(),
            contentPadding = PaddingValues(horizontal = 20.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(7) {
                var favouriteClicked by remember { mutableStateOf(value = false) }
                var addClicked by remember { mutableStateOf(value = false) }
                ProductCard(isFavourite = favouriteClicked, onCheckedChange = { favouriteClicked = it }, onAddToCart = { addClicked = it }, isAtCart = addClicked)
            }
        }
        Spacer(modifier = Modifier.height(21.dp))
        Row(modifier = Modifier.fillMaxWidth()) {
            Spacer(modifier = Modifier.width(20.dp))
            Text(
                text = stringResource(R.string.new_arrivals),
                style = TypographyApplication.bodyMedium16
            )
            Spacer(modifier = Modifier.weight(1f))
            Text(
                text = stringResource(R.string.see_all),
                style = TypographyApplication.bodyRegular12,
                color = CustomColors.accent
            )
            Spacer(modifier = Modifier.width(20.dp))
        }
        Spacer(modifier = Modifier.height(20.dp))
        Box(modifier = Modifier.fillMaxWidth().height(91.dp)) {
            Spacer(modifier = Modifier.width(20.dp))
            Image(
                painter = painterResource(R.drawable.arrivals_poster),
                contentDescription = null,
                modifier = Modifier.fillMaxSize()
            )
            Spacer(modifier = Modifier.width(20.dp))
        }
        Spacer(modifier = Modifier.weight(1f))
        HomeWithBottomNavigation(0, onProfile = onProfile, onNotification = onNotification, onFavorite = onFavorite, onCart = onCart)
    }
}

@Preview(showBackground = true)
@Composable
fun HomePreview() {
    Home(onProfile = {})
}