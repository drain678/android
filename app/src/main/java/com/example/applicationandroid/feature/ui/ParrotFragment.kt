package com.example.applicationandroid.feature.ui

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.applicationandroid.R
import com.example.applicationandroid.databinding.FragmentParrotBinding
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class ParrotFragment : Fragment(R.layout.fragment_parrot) {

    private var binding: FragmentParrotBinding? = null
    private val viewModel: ParrotViewModel by viewModels()
    private lateinit var adapter: ParrotAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val b = FragmentParrotBinding.bind(view)
        binding = b

        adapter = ParrotAdapter()
        b.recycler.layoutManager = LinearLayoutManager(requireContext())
        b.recycler.adapter = adapter

        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.uiState.collectLatest {
                adapter.submitList(it.parrots)
                b.progress.visibility = if (it.isLoading) View.VISIBLE else View.GONE
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        binding = null
    }
}
