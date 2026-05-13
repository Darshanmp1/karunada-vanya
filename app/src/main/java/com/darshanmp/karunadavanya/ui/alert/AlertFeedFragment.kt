package com.darshanmp.karunadavanya.ui.alert

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.darshanmp.karunadavanya.R
import com.darshanmp.karunadavanya.data.local.PreferenceManager
import com.darshanmp.karunadavanya.databinding.FragmentAlertFeedBinding
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class AlertFeedFragment : Fragment() {

    private var _binding: FragmentAlertFeedBinding? = null
    private val binding get() = _binding!!

    private val viewModel: AlertViewModel by viewModels()

    @Inject
    lateinit var preferenceManager: PreferenceManager

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAlertFeedBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewLifecycleOwner.lifecycleScope.launch {
            val currentUid = preferenceManager.userUid.first()

            val adapter = AlertAdapter(currentUid) { alertId ->
                viewModel.flagAlert(alertId, currentUid)
            }

            binding.rvAlerts.layoutManager = LinearLayoutManager(requireContext())
            binding.rvAlerts.adapter = adapter

            // Observe alerts
            launch {
                viewModel.alerts.collectLatest { list ->
                    adapter.submitList(list)
                    binding.tvEmptyState.visibility = if (list.isEmpty()) View.VISIBLE else View.GONE
                    binding.rvAlerts.visibility = if (list.isEmpty()) View.GONE else View.VISIBLE
                }
            }

            // Update "My Taluk" chip text with saved taluk
            launch {
                viewModel.userTaluk.collectLatest { taluk ->
                    if (taluk.isNotEmpty()) {
                        binding.chipTaluk.text = "📍 $taluk"
                    } else {
                        binding.chipTaluk.text = "📍 Set Taluk"
                    }
                }
            }
        }

        // Filter chip listeners
        binding.chipGroupFilters.setOnCheckedStateChangeListener { group, checkedIds ->
            if (checkedIds.isEmpty()) {
                // Nothing checked — default to All
                viewModel.clearFilters()
                return@setOnCheckedStateChangeListener
            }

            val checkedId = checkedIds.first()
            when (checkedId) {
                R.id.chip_all -> {
                    viewModel.clearFilters()
                }
                R.id.chip_elephant -> viewModel.setAnimalFilter("ELEPHANT")
                R.id.chip_leopard -> viewModel.setAnimalFilter("LEOPARD")
                R.id.chip_tiger -> viewModel.setAnimalFilter("TIGER")
                R.id.chip_boar -> viewModel.setAnimalFilter("WILD_BOAR")
                R.id.chip_snake -> viewModel.setAnimalFilter("SNAKE")
                R.id.chip_bear -> viewModel.setAnimalFilter("BEAR")
                R.id.chip_taluk -> {
                    val taluk = viewModel.userTaluk.value
                    if (taluk.isEmpty()) {
                        findNavController().navigate(R.id.settingsFragment)
                        Toast.makeText(
                            context,
                            getString(R.string.alert_set_taluk_first),
                            Toast.LENGTH_LONG
                        ).show()
                        // Reset to All chip
                        binding.chipAll.isChecked = true
                    } else {
                        viewModel.setAnimalFilter("ALL")
                        viewModel.setTalukFilter(taluk)
                    }
                }
            }
        }

        binding.fabPost.setOnClickListener {
            findNavController().navigate(R.id.action_alertFeedFragment_to_postAlertFragment)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
