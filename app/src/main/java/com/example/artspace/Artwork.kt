package com.example.artspace

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class Artwork(
    @DrawableRes val imageRes: Int,
    @StringRes val titleRes: Int,
    @StringRes val artistRes: Int,
    @StringRes val yearRes: Int,
    @StringRes val descriptionRes: Int,
)

val artworks: List<Artwork> = listOf(
    Artwork(
        imageRes = R.drawable.art_1,
        titleRes = R.string.art_1_title,
        artistRes = R.string.art_1_artist,
        yearRes = R.string.art_1_year,
        descriptionRes = R.string.art_1_desc,
    ),
    Artwork(
        imageRes = R.drawable.art_2,
        titleRes = R.string.art_2_title,
        artistRes = R.string.art_2_artist,
        yearRes = R.string.art_2_year,
        descriptionRes = R.string.art_2_desc,
    ),
    Artwork(
        imageRes = R.drawable.art_3,
        titleRes = R.string.art_3_title,
        artistRes = R.string.art_3_artist,
        yearRes = R.string.art_3_year,
        descriptionRes = R.string.art_3_desc,
    ),
    Artwork(
        imageRes = R.drawable.art_4,
        titleRes = R.string.art_4_title,
        artistRes = R.string.art_4_artist,
        yearRes = R.string.art_4_year,
        descriptionRes = R.string.art_4_desc,
    ),
    Artwork(
        imageRes = R.drawable.art_5,
        titleRes = R.string.art_5_title,
        artistRes = R.string.art_5_artist,
        yearRes = R.string.art_5_year,
        descriptionRes = R.string.art_5_desc,
    ),
)