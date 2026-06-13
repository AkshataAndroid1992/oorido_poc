package com.akshata.oorido.ui.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.google.android.material.snackbar.Snackbar
import kotlinx.coroutines.launch
import com.akshata.oorido.R
import com.akshata.oorido.databinding.FragmentStatusBinding
import com.akshata.oorido.ui.adapter.StatusAdapter
import com.akshata.oorido.ui.viewmodel.StatusViewModel
import com.akshata.oorido.data.repository.StatusRepository

class StatusFragment : Fragment() {
    private lateinit var binding: FragmentStatusBinding
    private lateinit var viewModel: StatusViewModel
    private lateinit var adapter: StatusAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentStatusBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        viewModel = StatusViewModel(StatusRepository())
        setupAdapter()
        observeViewModel()
        setupButtons()
    }

    private fun setupAdapter() {
        adapter = StatusAdapter { stage ->
            if (stage.isActionable) {
                viewModel.submitAdditionalInformation()
            }
        }
        binding.recyclerViewStatus.adapter = adapter
    }

    private fun observeViewModel() {
        lifecycleScope.launch {
            viewModel.transferStatus.collect { status ->
                if (status != null) {
                    adapter.submitList(status.stages)
                }
            }
        }

        lifecycleScope.launch {
            viewModel.showSnackbar.collect { message ->
                if (message != null) {
                    Snackbar.make(binding.root, message, Snackbar.LENGTH_LONG).show()
                    viewModel.clearSnackbar()
                }
            }
        }
    }

    private fun setupButtons() {
        binding.buttonToggleDetails.setOnClickListener {
            viewModel.toggleDetails()
        }

        binding.buttonNormalScenario.setOnClickListener {
            viewModel.loadNormalTransferStatus()
        }

        binding.buttonOnHoldScenario.setOnClickListener {
            viewModel.loadOnHoldTransferStatus()
        }
    }
}
