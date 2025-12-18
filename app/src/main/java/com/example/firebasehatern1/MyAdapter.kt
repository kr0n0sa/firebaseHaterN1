package com.example.firebasehatern1

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class MyAdapter(private val TheList: ArrayList<ShaurmaBackEnd>) :
    RecyclerView.Adapter<MyAdapter.MyViewHolder>() {

    var onItemClick: ((String?) -> Unit)? = null  // Pass only the ID

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
        val itemView = LayoutInflater.from(parent.context)
            .inflate(R.layout.shaurma_order, parent, false)
        return MyViewHolder(itemView)
    }

    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
        val currentItem = TheList[position]
        holder.shaurmaName.text = currentItem.shaurmaName
        holder.shaurmaSize.text = currentItem.shaurmaSize.toString()
        holder.without.text = "Without: ${currentItem.without?.joinToString(", ") ?: "-"}"
        holder.extra.text = "Extra: ${currentItem.extra?.joinToString(", ") ?: "-"}"
        holder.address.text = "📍 ${currentItem.address ?: ""}"

        when (currentItem.shaurmaName?.lowercase()) {
            "shaurma" -> holder.icon.setImageResource(R.drawable.basic)
            "box shaurma" -> holder.icon.setImageResource(R.drawable.box)
            "fresh" -> holder.icon.setImageResource(R.drawable.fresh)
            else -> holder.icon.setImageResource(R.drawable.basic)
        }

        holder.itemView.setOnClickListener {
            onItemClick?.invoke(currentItem.id)
        }
    }

    override fun getItemCount(): Int = TheList.size

    class MyViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val shaurmaName: TextView = itemView.findViewById(R.id.tvname)
        val shaurmaSize: TextView = itemView.findViewById(R.id.tvshaurmaSize)
        val without: TextView = itemView.findViewById(R.id.tvwithout)
        val extra: TextView = itemView.findViewById(R.id.tvextra)
        val address: TextView = itemView.findViewById(R.id.tvaddress)
        val icon: ImageView = itemView.findViewById(R.id.ivIcon)
    }
}
