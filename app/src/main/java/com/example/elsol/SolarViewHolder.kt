package com.example.elsol

import android.view.View
import android.widget.ImageView
import androidx.appcompat.widget.Toolbar
import androidx.recyclerview.widget.RecyclerView

class SolarViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
    val imageViewSolar: ImageView = itemView.findViewById(R.id.imageViewSolar)
    val toolbarSolar: Toolbar = itemView.findViewById(R.id.toolbarSolar)
}