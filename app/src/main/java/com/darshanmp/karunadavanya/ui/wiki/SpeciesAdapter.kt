package com.darshanmp.karunadavanya.ui.wiki

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.darshanmp.karunadavanya.R
import com.darshanmp.karunadavanya.data.local.entity.SpeciesEntity
import com.darshanmp.karunadavanya.databinding.ItemSpeciesBinding

class SpeciesAdapter(
    private val onItemClick: (SpeciesEntity) -> Unit
) : ListAdapter<SpeciesEntity, SpeciesAdapter.SpeciesViewHolder>(DiffCallback) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SpeciesViewHolder {
        return SpeciesViewHolder(
            ItemSpeciesBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
        )
    }

    override fun onBindViewHolder(holder: SpeciesViewHolder, position: Int) {
        val species = getItem(position)
        holder.bind(species)
    }

    inner class SpeciesViewHolder(private val binding: ItemSpeciesBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(species: SpeciesEntity) {
            binding.apply {
                tvNameEn.text = species.commonNameEn
                tvNameKn.text = species.commonNameKn
                chipStatus.text = species.conservationStatus
                
                // Color coding for status
                val statusColor = when (species.conservationStatus) {
                    "Critically Endangered" -> "#B71C1C"
                    "Endangered" -> "#E65100"
                    "Vulnerable" -> "#F57F17"
                    "Near Threatened" -> "#558B2F"
                    else -> "#1B5E20"
                }
                chipStatus.setChipBackgroundColorResource(android.R.color.transparent)
                chipStatus.chipBackgroundColor = android.content.res.ColorStateList.valueOf(android.graphics.Color.parseColor(statusColor))
                chipStatus.setTextColor(android.graphics.Color.WHITE)

                // Danger level indicator color
                val dangerColor = when (species.dangerLevel) {
                    3 -> R.color.danger_red
                    2 -> R.color.caution_orange
                    else -> R.color.safe_blue
                }
                ivDanger.setColorFilter(ContextCompat.getColor(root.context, dangerColor))

                // Glide for images (Handles both local resources and web URLs)
                val imageRequest = if (species.imageUrl.startsWith("http")) {
                    species.imageUrl
                } else {
                    root.context.resources.getIdentifier(species.imageUrl, "drawable", root.context.packageName)
                }

                Glide.with(root.context)
                    .load(imageRequest)
                    .placeholder(R.drawable.ic_wiki)
                    .error(R.drawable.ic_wiki)
                    .centerCrop()
                    .into(ivSpecies)

                root.setOnClickListener { onItemClick(species) }
            }
        }
    }

    companion object DiffCallback : DiffUtil.ItemCallback<SpeciesEntity>() {
        override fun areItemsTheSame(oldItem: SpeciesEntity, newItem: SpeciesEntity) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: SpeciesEntity, newItem: SpeciesEntity) = oldItem == newItem
    }
}
