package com.example.baserepo.ui.screen.techno_screen

import android.content.Intent
import android.net.Uri
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.baserepo.R
import com.example.baserepo.ui.components.ui_constant.Dimens
import com.example.baserepo.ui.components.ui_constant.TextSize
import com.example.baserepo.ui.screen.techno_screen.viewmodel.PhoneColorOption
import com.example.baserepo.ui.theme.MineShaft_5
import com.example.baserepo.ui.theme.hotSinnamon

@Composable
fun PreBookingCard(
    preBookingCode : String = ""
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(12.dp)
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFFE67E22)
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
        ) {
            Spacer(modifier = Modifier.height(70.dp))
        }

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 4.dp)
                .height(IntrinsicSize.Min)
                .shadow(8.dp, RoundedCornerShape(16.dp)),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(0.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 8.dp, vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Box(
                    modifier = Modifier
                        .padding(horizontal = 2.dp)
                        .height(70.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(Color(0xFFFAFAFA))
                        .padding(4.dp)
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.bg_phones),
                        contentDescription = "TECNO phones showcase",
                        modifier = Modifier.height(100.dp),
                        contentScale = ContentScale.Fit
                    )
                }

                Column(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight(),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.Start
                ) {
                    Text(
                        text = "Your Pre Booking Code",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF242424),
                        lineHeight = 18.sp,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = preBookingCode,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFD26A1B)
                    )
                }
            }
        }
    }
}

//video preview card
@Composable
fun VideoPreviewCard(
    title: String,
    subtitle: String,
    imageRes: List<Int>,
    url: String,
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current

    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(1.0.dp),
        onClick = {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
            context.startActivity(intent)
        }
    ) {
        Column(
            modifier = Modifier.padding(top =16.dp, start = 16.dp,end = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                color = MineShaft_5,
                text = title,
                style = MaterialTheme.typography.displayMedium,
                fontSize = TextSize.title
            )

            Spacer(modifier = Modifier.height(Dimens.paddingSmall))

            Text(
                text = subtitle,
                style = MaterialTheme.typography.displaySmall,
                fontSize = TextSize.body,
                color = hotSinnamon
            )

            Spacer(modifier = Modifier.height(Dimens.paddingMedium))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp)
                    .clip(RoundedCornerShape(4.dp))
            ) {LazyRow(
                modifier = Modifier.fillMaxSize(),
                horizontalArrangement = Arrangement.spacedBy(2.dp),
                contentPadding = PaddingValues(horizontal = 1.dp)
            ) {
                items(imageRes.size) { index ->
                    val imageRes = imageRes[index]

                    Image(
                        painter = painterResource(id = imageRes),
                        contentDescription = "Preview image ${index + 1}",
                        modifier = Modifier
//                            .fillMaxHeight()
                            .aspectRatio(12f / 10f),
                        contentScale = ContentScale.FillHeight
                    )
                }
            }
            }
        }
    }
}

//color selection card
@Composable
fun ColorSelectionCard(
    colors: List<PhoneColorOption>,
    selectedIndex: Int,
    onColorSelected: (Int) -> Unit,
    isLoading: Boolean = false,
    enabled: Boolean = true,
    modifier: Modifier = Modifier,
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(all = 16.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 14.dp, start = 14.dp, end = 14.dp, bottom = 6.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "Select Color",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color(0xFF242424)
                )

                if (isLoading) {
//                     CircularProgressIndicator(modifier = Modifier.size(20.dp))
//                    Text("Loading...", fontSize = 13.sp, color = Color.Gray)
                } else {
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        itemsIndexed(colors) { index, option ->
                            val isSelected = index == selectedIndex

                            val animatedWidth by animateDpAsState(
                                targetValue = if (isSelected) 44.dp else 42.dp,
                                label = "widthAnim"
                            )

                            val animatedHeight by animateDpAsState(
                                targetValue = if (isSelected) 32.dp else 30.dp,
                                label = "heightAnim"
                            )

                            Box(
                                modifier = Modifier
                                    .size(width = animatedWidth, height = animatedHeight)
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(option.color)
                                    .border(
                                        width = if (isSelected) 4.dp else 0.dp,
                                        color = if (isSelected) option.color else Color.Transparent,
                                        shape = RoundedCornerShape(6.dp)
                                    )
                                    .clickable(enabled = enabled && !isLoading,) {
                                        onColorSelected(index)
                                    }

                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(4.dp))

            Box(
                modifier = Modifier
                    .padding(top = 4.dp)
                    .fillMaxWidth()
                    .height(124.dp)
                    .padding(bottom = 8.dp)
                    .clip(   RoundedCornerShape(
                        topStart = 4.dp,
                        topEnd = 4.dp,
                        bottomStart = 12.dp,
                        bottomEnd = 12.dp
                    )
                    )
                    .background(
                        brush = if (isLoading || colors.isEmpty() || selectedIndex !in colors.indices)
                            Brush.verticalGradient(listOf(Color.LightGray, Color(0xFFE0E0E0)))
                        else
                            cardGradientFromColor(colors[selectedIndex].color)
                    )
                    .padding(top = 12.dp),
                contentAlignment = Alignment.Center
            ) {
                when {
                    isLoading -> {
                        // CircularProgressIndicator()
                        Text("Loading colors...", color = Color.Gray)
                    }

                    colors.isEmpty() -> {
                        Text("No colors available", color = Color.Gray)
                    }

                    selectedIndex !in colors.indices -> {
                        Text("Select a color", color = Color.Gray)
                    }

                    else -> {
                        Image(
                            painter = painterResource(id = colors[selectedIndex].imageRes),
                            contentDescription = "Selected ${colors[selectedIndex].name}",
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Fit
                        )
                    }
                }
            }
        }
    }
}
//card gradient color
fun cardGradientFromColor(color: Color): Brush {
    return Brush.verticalGradient(
        colors = listOf(
            color.copy(alpha = 0.001f),
            color.copy(alpha = 0.4f)
        )
    )
}