package com.darshanmp.karunadavanya.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.darshanmp.karunadavanya.R
import com.darshanmp.karunadavanya.databinding.FragmentHomeBinding
import com.darshanmp.karunadavanya.util.NetworkMonitor
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    private val viewModel: HomeViewModel by viewModels()

    @Inject
    lateinit var networkMonitor: NetworkMonitor

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupDailyInsight()
        setupFeatureTiles()
        setupSpeciesChips()
        setupSettingsGear()
    }

    private fun setupDailyInsight() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.dailyInsight.collectLatest { insight ->
                binding.tvInsightText.text = insight
            }
        }

        viewLifecycleOwner.lifecycleScope.launch {
            networkMonitor.isOnline.collectLatest { isOnline ->
                if (isOnline) {
                    binding.chipCached.visibility = View.GONE
                    viewModel.refreshInsight()
                } else {
                    binding.chipCached.visibility = View.VISIBLE
                }
            }
        }
    }

    private fun setupFeatureTiles() {
        binding.tileWiki.setOnClickListener {
            findNavController().navigate(R.id.wikiFragment)
        }
        binding.tileAlerts.setOnClickListener {
            findNavController().navigate(R.id.alertFeedFragment)
        }
        binding.tileGuide.setOnClickListener {
            findNavController().navigate(R.id.guideFragment)
        }
        binding.tileSounds.setOnClickListener {
            findNavController().navigate(R.id.soundsFragment)
        }
    }

    private fun setupSpeciesChips() {
        val speciesChipMap = mapOf(
            binding.chipTiger to "Tiger",
            binding.chipElephant to "Elephant",
            binding.chipLeopard to "Leopard",
            binding.chipSlothBear to "Sloth Bear",
            binding.chipKingCobra to "King Cobra",
            binding.chipWildBoar to "Wild Boar"
        )

        speciesChipMap.forEach { (chip, speciesName) ->
            chip.setOnClickListener {
                // Navigate to Wiki — the search will be handled by WikiFragment
                val bundle = Bundle().apply {
                    putString("searchQuery", speciesName)
                }
                findNavController().navigate(R.id.wikiFragment, bundle)
            }
        }
    }

    private fun setupSettingsGear() {
        binding.ivSettings.setOnClickListener {
            findNavController().navigate(R.id.settingsFragment)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
