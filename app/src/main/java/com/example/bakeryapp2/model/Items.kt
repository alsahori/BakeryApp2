package com.example.bakeryapp2.model

import android.R
import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

class Items (
  val id :Int,
  @StringRes val stringResourceId: Int,
  @DrawableRes val imageResourceId: Int,
  val price: Double,
  val category: String,
  val description: String

)