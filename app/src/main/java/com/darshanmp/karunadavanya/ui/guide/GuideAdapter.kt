package com.darshanmp.karunadavanya.ui.guide

import android.content.res.ColorStateList
import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.darshanmp.karunadavanya.R
import com.darshanmp.karunadavanya.databinding.ItemGuideAnimalBinding

class GuideAdapter(
    private val animals: List<GuideAnimal>,
    private val onReportClick: (String) -> Unit,
    private val onCallClick: (String) -> Unit
) : RecyclerView.Adapter<GuideAdapter.GuideViewHolder>() {

    private val expandedStates = mutableSetOf<String>()

    inner class GuideViewHolder(
        val binding: ItemGuideAnimalBinding
    ) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): GuideViewHolder {
        val binding = ItemGuideAnimalBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return GuideViewHolder(binding)
    }

    override fun onBindViewHolder(holder: GuideViewHolder, position: Int) {
        val animal = animals[position]
        val isExpanded = expandedStates.contains(animal.id)

        with(holder.binding) {
            // Header info
            tvEmoji.text = animal.emoji
            tvNameEn.text = animal.nameEn
            tvNameKn.text = animal.nameKn

            // Chevron rotation
            ivChevron.rotation = if (isExpanded) 180f else 0f

            // Expanded section visibility
            dividerExpand.visibility = if (isExpanded) View.VISIBLE else View.GONE
            layoutExpanded.visibility = if (isExpanded) View.VISIBLE else View.GONE

            // Danger badge
            val (badgeText, badgeColor) = when (animal.dangerLevel) {
                3 -> root.context.getString(R.string.guide_danger_dangerous) to "#B71C1C"
                2 -> root.context.getString(R.string.guide_danger_caution) to "#E65100"
                else -> root.context.getString(R.string.guide_danger_safe) to "#558B2F"
            }
            chipDanger.text = badgeText
            chipDanger.chipBackgroundColor =
                ColorStateList.valueOf(Color.parseColor(badgeColor))
            chipDanger.setTextColor(Color.WHITE)

            // Populate what to do list
            layoutWhatToDo.removeAllViews()
            animal.whatToDo.forEach { point ->
                val row = LayoutInflater.from(root.context).inflate(
                    R.layout.item_guide_point, layoutWhatToDo, false
                )
                row.findViewById<TextView>(R.id.tvPoint).text = point
                row.findViewById<ImageView>(R.id.ivIcon)
                    .setImageResource(R.drawable.ic_check_green)
                layoutWhatToDo.addView(row)
            }

            // Populate what not to do list
            layoutWhatNotToDo.removeAllViews()
            animal.whatNotToDo.forEach { point ->
                val row = LayoutInflater.from(root.context).inflate(
                    R.layout.item_guide_point, layoutWhatNotToDo, false
                )
                row.findViewById<TextView>(R.id.tvPoint).text = point
                row.findViewById<ImageView>(R.id.ivIcon)
                    .setImageResource(R.drawable.ic_close_red)
                layoutWhatNotToDo.addView(row)
            }

            // Did you know
            tvDidYouKnow.text = animal.didYouKnow

            // Report sighting button
            btnReportSighting.setOnClickListener {
                onReportClick(animal.animalType)
            }

            // Expand/collapse toggle
            layoutHeader.setOnClickListener {
                if (isExpanded) expandedStates.remove(animal.id)
                else expandedStates.add(animal.id)

                // Animate chevron
                val targetRotation = if (isExpanded) 0f else 180f
                ivChevron.animate().rotation(targetRotation)
                    .setDuration(200).start()

                notifyItemChanged(holder.adapterPosition)
            }
        }
    }

    override fun getItemCount(): Int = animals.size
}
