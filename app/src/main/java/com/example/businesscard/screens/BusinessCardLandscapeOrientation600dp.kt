package com.example.businesscard.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.businesscard.R
import com.example.businesscard.ui.theme.Background
import com.example.businesscard.ui.theme.TextPrimary
import com.example.businesscard.ui.theme.TextSecondary

@Composable
fun DateLandscape600dp()
{
    BusinessCardLandscape600dp(
        image = painterResource(R.drawable.photo_2025_11_27_21_25_03),
        fullName = stringResource(R.string.full_name),
        title = stringResource(R.string.group)
    )
}
@Composable
fun BusinessCardLandscape600dp(
    image: Painter,
    fullName: String,
    title: String)
{
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
            .padding(dimensionResource(R.dimen.padding_large_600dp))
    ) {
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(dimensionResource(R.dimen.padding_medium_600dp)),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Image(painter = image,
                contentDescription = null,
                modifier = Modifier
                    .size(dimensionResource(R.dimen.photo_size_600dp), dimensionResource(R.dimen.photo_size_600dp))
                    .padding(top = dimensionResource(R.dimen.padding_small_600dp))
            )
            Text(text = fullName,
                fontSize = dimensionResource(R.dimen.text_large_600dp).value.sp,
                fontWeight = FontWeight.Light,
                color = (TextSecondary),
                modifier = Modifier.padding(top = dimensionResource(R.dimen.padding_small_600dp))
            )
            Text(text = title,
                fontSize = dimensionResource(R.dimen.text_medium_600dp).value.sp,
                color = (TextPrimary),
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(top = dimensionResource(R.dimen.padding_small_600dp))
            )
        }
        Column(
            modifier = Modifier
                .weight(0.3f)
                .fillMaxWidth()
                .padding(dimensionResource(R.dimen.padding_medium_600dp)),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.Start
        )
        {
            TemplateLandscape600dp(
                icon = Icons.Default.Call,
                contact = stringResource(R.string.phone)
            )
            TemplateLandscape600dp(
                icon = Icons.Default.Share,
                contact = stringResource(R.string.telegram)
            )
            TemplateLandscape600dp(
                icon = Icons.Default.Email,
                contact = stringResource(R.string.email)
            )
        }
    }
}

@Composable
fun TemplateLandscape600dp(
    icon: ImageVector,
    contact: String
)
{
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(dimensionResource(R.dimen.padding_small_600dp)),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = (TextPrimary),
            modifier = Modifier.padding(start = dimensionResource(R.dimen.padding_medium_600dp), end = dimensionResource(R.dimen.padding_large_600dp))
        )
        Text(
            text = contact,
            color = (TextSecondary)
        )
    }
}
