package com.example.elsol

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView

class SolarAdapter(
    private val solarList: MutableList<SolarItem>
) : RecyclerView.Adapter<SolarViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SolarViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_solar, parent, false)
        return SolarViewHolder(view)
    }

    override fun onBindViewHolder(holder: SolarViewHolder, position: Int) {
        val solarItem = solarList[position]

        holder.imageViewSolar.setImageResource(solarItem.imageResId)
        holder.imageViewSolar.contentDescription = solarItem.name
        holder.toolbarSolar.title = solarItem.name

        holder.toolbarSolar.menu.clear()
        holder.toolbarSolar.inflateMenu(R.menu.menu_solar_item)

        holder.toolbarSolar.setOnMenuItemClickListener { item ->
            when(item.itemId) {
                R.id.action_copy -> {
                    val copiedItem = SolarItem("${solarItem.name} (Copia)", solarItem.imageResId)
                    solarList.add(position + 1, copiedItem)
                    notifyItemInserted(position + 1)
                    true
                }
                R.id.action_delete -> {
                    solarList.removeAt(position)
                    notifyItemRemoved(position)
                    true
                }
                else -> false
            }
        }
    }

    override fun getItemCount(): Int = solarList.size
}