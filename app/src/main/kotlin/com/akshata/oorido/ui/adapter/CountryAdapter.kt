package com.akshata.oorido.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.akshata.oorido.data.model.Country
import com.akshata.oorido.databinding.ItemCountryBinding

class CountryAdapter(
    private val onCountrySelected: (Country) -> Unit
) : ListAdapter<Country, CountryAdapter.CountryViewHolder>(CountryDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CountryViewHolder {
        return CountryViewHolder(
            ItemCountryBinding.inflate(LayoutInflater.from(parent.context), parent, false),
            onCountrySelected
        )
    }

    override fun onBindViewHolder(holder: CountryViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class CountryViewHolder(
        private val binding: ItemCountryBinding,
        private val onCountrySelected: (Country) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {
        fun bind(country: Country) {
            binding.textViewFlag.text = country.flagEmoji
            binding.textViewCountryName.text = country.name
            binding.root.setOnClickListener {
                onCountrySelected(country)
            }
        }
    }

    class CountryDiffCallback : DiffUtil.ItemCallback<Country>() {
        override fun areItemsTheSame(oldItem: Country, newItem: Country) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Country, newItem: Country) = oldItem == newItem
    }
}
