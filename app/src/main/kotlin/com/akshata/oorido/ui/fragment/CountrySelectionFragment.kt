package com.akshata.oorido.ui.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.widget.addTextChangedListener
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import kotlinx.coroutines.launch
import com.akshata.oorido.R
import com.akshata.oorido.databinding.FragmentCountrySelectionBinding
import com.akshata.oorido.ui.adapter.CountryAdapter
import com.akshata.oorido.ui.viewmodel.CountryViewModel
import com.akshata.oorido.data.repository.CountryRepository

class CountrySelectionFragment : Fragment() {
    private lateinit var binding: FragmentCountrySelectionBinding
    private lateinit var viewModel: CountryViewModel
    private lateinit var adapter: CountryAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentCountrySelectionBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        viewModel = CountryViewModel(CountryRepository())
        setupAdapter()
        setupSearchListener()
        observeViewModel()
        setupBackButton()
    }

    private fun setupAdapter() {
        adapter = CountryAdapter { country ->
            val bundle = Bundle().apply {
                putString("selectedCountry", country.name)
            }
            findNavController().navigate(R.id.action_countrySelectionFragment_to_statusFragment, bundle)
        }
        binding.recyclerViewCountries.adapter = adapter
        binding.recyclerViewCountries.layoutManager = LinearLayoutManager(requireContext())
    }

    private fun setupSearchListener() {
        binding.editTextSearch.addTextChangedListener { text ->
            val query = text.toString()
            if (query.isEmpty()) {
                viewModel.clearSearch()
            } else {
                viewModel.searchCountries(query)
            }
        }
    }

    private fun observeViewModel() {
        lifecycleScope.launch {
            viewModel.countries.collect { countries ->
                adapter.submitList(countries)
            }
        }
    }

    private fun setupBackButton() {
        binding.buttonBack.setOnClickListener {
            findNavController().popBackStack()
        }
    }
}
