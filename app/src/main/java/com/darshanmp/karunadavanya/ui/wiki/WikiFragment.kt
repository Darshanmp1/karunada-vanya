package com.darshanmp.karunadavanya.ui.wiki

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.widget.SearchView
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.darshanmp.karunadavanya.R
import com.darshanmp.karunadavanya.databinding.FragmentWikiBinding
import com.google.android.material.chip.Chip
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

@AndroidEntryPoint
class WikiFragment : Fragment() {

    private var _binding: FragmentWikiBinding? = null
    private val binding get() = _binding!!

    private val viewModel: WikiViewModel by viewModels()
    private lateinit var adapter: SpeciesAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentWikiBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = SpeciesAdapter { species ->
            val bundle = Bundle().apply {
                putInt("speciesId", species.id)
            }
            findNavController().navigate(R.id.speciesDetailFragment, bundle)
        }

        binding.rvSpecies.layoutManager = LinearLayoutManager(requireContext())
        binding.rvSpecies.adapter = adapter

        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.speciesList.collectLatest { list ->
                adapter.submitList(list)
            }
        }

        // Handle search from Home screen
        arguments?.getString("searchQuery")?.let { query ->
            binding.searchView.setQuery(query, true)
            viewModel.setSearchQuery(query)
        }

        binding.searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean = true
            override fun onQueryTextChange(newText: String?): Boolean {
                viewModel.setSearchQuery(newText ?: "")
                return true
            }
        })

        binding.chipGroup.setOnCheckedStateChangeListener { group, checkedIds ->
            if (checkedIds.isNotEmpty()) {
                val chip = group.findViewById<Chip>(checkedIds.first())
                viewModel.setCategory(chip.text.toString())
            } else {
                viewModel.setCategory("All")
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
