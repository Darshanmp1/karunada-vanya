package com.darshanmp.karunadavanya.ui.alert

import android.text.format.DateUtils
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.darshanmp.karunadavanya.R
import com.darshanmp.karunadavanya.data.model.Alert
import com.darshanmp.karunadavanya.databinding.ItemAlertBinding

class AlertAdapter(
    private val currentUserUid: String,
    private val onFlagClick: (String) -> Unit
) : ListAdapter<Alert, AlertAdapter.AlertViewHolder>(DiffCallback) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AlertViewHolder {
        return AlertViewHolder(
            ItemAlertBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
        )
    }

    override fun onBindViewHolder(holder: AlertViewHolder, position: Int) {
        val alert = getItem(position)
        holder.bind(alert)
    }

    inner class AlertViewHolder(private val binding: ItemAlertBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(alert: Alert) {
            binding.apply {
                // Set animal name and emoji
                tvAnimalName.text = "${alert.animalType} (${alert.animalTypeKn})"
                tvAnimalEmoji.text = getAnimalEmoji(alert.animalType)
                
                // Set location
                tvLocation.text = "📍 ${alert.locationVillage}, ${alert.locationTaluk}"
                
                // Set description if available
                if (alert.description.isNotEmpty()) {
                    tvDescription.text = alert.description
                    tvDescription.visibility = View.VISIBLE
                } else {
                    tvDescription.visibility = View.GONE
                }
                
                // Set timestamp
                val relativeTime = DateUtils.getRelativeTimeSpanString(
                    alert.timestamp,
                    System.currentTimeMillis(),
                    DateUtils.MINUTE_IN_MILLIS
                )
                tvTimestamp.text = relativeTime

                // Show poster name if available
                if (alert.posterName.isNotEmpty()) {
                    tvPosterName.text = "• ${alert.posterName}"
                    tvPosterName.visibility = View.VISIBLE
                } else {
                    tvPosterName.visibility = View.GONE
                }

                // Set danger indicator color
                val dangerColor = when (alert.dangerLevel) {
                    3 -> R.color.danger_red
                    2 -> R.color.caution_orange
                    else -> R.color.safe_blue
                }
                viewDangerIndicator.setBackgroundColor(ContextCompat.getColor(root.context, dangerColor))

                // Gray out if flagged multiple times
                if (alert.flagCount >= 2) {
                    cardAlert.alpha = 0.6f
                } else {
                    cardAlert.alpha = 1.0f
                }

                // Prevent user from flagging their own alert
                val isOwnAlert = currentUserUid.isNotEmpty() && alert.posterUid == currentUserUid
                val alreadyFlagged = currentUserUid.isNotEmpty() && alert.flaggedByUids.contains(currentUserUid)

                if (isOwnAlert || alreadyFlagged) {
                    btnFlag.alpha = 0.3f
                    btnFlag.isEnabled = false
                } else {
                    btnFlag.alpha = 1.0f
                    btnFlag.isEnabled = true
                }

                btnFlag.setOnClickListener {
                    if (!isOwnAlert && !alreadyFlagged) {
                        onFlagClick(alert.alertId)
                    }
                }
            }
        }

        private fun getAnimalEmoji(type: String): String {
            return when (type.uppercase()) {
                "ELEPHANT" -> "🐘"
                "LEOPARD" -> "🐆"
                "TIGER" -> "🐯"
                "SNAKE" -> "🐍"
                "WILD_BOAR", "BOAR" -> "🐗"
                "BEAR", "SLOTH_BEAR" -> "🐻"
                else -> "🐾"
            }
        }
    }

    companion object DiffCallback : DiffUtil.ItemCallback<Alert>() {
        override fun areItemsTheSame(oldItem: Alert, newItem: Alert) = oldItem.alertId == newItem.alertId
        override fun areContentsTheSame(oldItem: Alert, newItem: Alert) = oldItem == newItem
    }
}
