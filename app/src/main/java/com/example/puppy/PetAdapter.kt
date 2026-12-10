package com.example.puppy

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class PetAdapter(
    private val pets: MutableList<Pet>,
    private val onLikeChanged: ((Pet) -> Unit)? = null
) : RecyclerView.Adapter<PetAdapter.PetViewHolder>() {

    class PetViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val emoji: TextView = view.findViewById(R.id.petEmoji)
        val name: TextView = view.findViewById(R.id.petName)
        val description: TextView = view.findViewById(R.id.petDescription)
        val ratingContainer: LinearLayout = view.findViewById(R.id.ratingContainer)
        val likeBone: ImageView = view.findViewById(R.id.likeBone)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PetViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_pet, parent, false)
        return PetViewHolder(view)
    }

    override fun onBindViewHolder(holder: PetViewHolder, position: Int) {
        val pet = pets[position]
        holder.emoji.text = pet.emoji
        holder.name.text = pet.name
        holder.description.text = pet.description
        holder.likeBone.setColorFilter(if (pet.liked) Color.rgb(239, 83, 68) else Color.WHITE)
        holder.likeBone.alpha = if (pet.liked) 1f else 0.75f
        holder.likeBone.contentDescription = if (pet.liked) "Quitar me gusta" else "Me gusta"
        holder.likeBone.setOnClickListener {
            pet.liked = !pet.liked
            holder.likeBone.setColorFilter(if (pet.liked) Color.rgb(239, 83, 68) else Color.WHITE)
            holder.likeBone.alpha = if (pet.liked) 1f else 0.75f
            onLikeChanged?.invoke(pet)
        }

        holder.ratingContainer.removeAllViews()
        for (boneIndex in 1..5) {
            val bone = ImageView(holder.itemView.context).apply {
                setImageResource(R.drawable.ic_bone)
                setColorFilter(if (boneIndex <= pet.rating) Color.rgb(255, 193, 7) else Color.WHITE)
                alpha = if (boneIndex <= pet.rating) 1f else 0.95f
                layoutParams = LinearLayout.LayoutParams(25, 25)
                contentDescription = "Calificar con $boneIndex huesos"
                setOnClickListener {
                    pet.rating = boneIndex
                    notifyItemChanged(holder.bindingAdapterPosition)
                }
            }
            holder.ratingContainer.addView(bone)
        }
    }

    override fun getItemCount(): Int = pets.size
}
