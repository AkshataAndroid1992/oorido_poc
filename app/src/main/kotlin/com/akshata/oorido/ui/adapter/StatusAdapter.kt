package com.akshata.oorido.ui.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.akshata.oorido.R
import com.akshata.oorido.data.model.Stage
import com.akshata.oorido.data.model.StageStatus
import com.akshata.oorido.databinding.ItemStageBinding
import java.time.format.DateTimeFormatter

class StatusAdapter(
    private val onActionClick: (Stage) -> Unit
) : ListAdapter<Stage, StatusAdapter.StageViewHolder>(StageDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): StageViewHolder {
        return StageViewHolder(
            ItemStageBinding.inflate(LayoutInflater.from(parent.context), parent, false),
            onActionClick
        )
    }

    override fun onBindViewHolder(holder: StageViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class StageViewHolder(
        private val binding: ItemStageBinding,
        private val onActionClick: (Stage) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {
        fun bind(stage: Stage) {
            binding.textViewStageName.text = stage.name
            
            val formatter = DateTimeFormatter.ofPattern("dd MMM, hh:mm a")
            binding.textViewTimestamp.text = stage.timestamp.format(formatter)

            binding.textViewDescription.text = stage.description
            binding.textViewDescription.visibility = if (stage.description != null) View.VISIBLE else View.GONE

            binding.textViewSubtext.text = stage.subtext
            binding.textViewSubtext.visibility = if (stage.subtext != null) View.VISIBLE else View.GONE

            // Set indicator color based on status
            val indicatorColor = when (stage.status) {
                StageStatus.COMPLETED -> R.color.primary_blue
                StageStatus.CURRENT -> R.color.gold
                StageStatus.PENDING -> R.color.light_secondary_gray
                StageStatus.SUBMITTED -> R.color.primary_blue
            }
            binding.viewIndicator.setBackgroundColor(itemView.context.getColor(indicatorColor))

            // Handle action button
            if (stage.isActionable && stage.actionText != null) {
                binding.buttonAction.visibility = View.VISIBLE
                binding.buttonAction.text = stage.actionText
                binding.buttonAction.setOnClickListener {
                    onActionClick(stage)
                }
            } else if (stage.actionText != null) {
                binding.buttonAction.visibility = View.VISIBLE
                binding.buttonAction.text = stage.actionText
                binding.buttonAction.isEnabled = false
            } else {
                binding.buttonAction.visibility = View.GONE
            }
        }
    }

    class StageDiffCallback : DiffUtil.ItemCallback<Stage>() {
        override fun areItemsTheSame(oldItem: Stage, newItem: Stage) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Stage, newItem: Stage) = oldItem == newItem
    }
}
