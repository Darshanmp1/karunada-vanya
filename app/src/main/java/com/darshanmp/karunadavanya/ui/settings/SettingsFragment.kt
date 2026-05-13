package com.darshanmp.karunadavanya.ui.settings

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.darshanmp.karunadavanya.R
import com.darshanmp.karunadavanya.data.local.PreferenceManager
import com.darshanmp.karunadavanya.databinding.FragmentSettingsBinding
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class SettingsFragment : Fragment() {

    private var _binding: FragmentSettingsBinding? = null
    private val binding get() = _binding!!

    @Inject
    lateinit var preferenceManager: PreferenceManager

    companion object {
        val KARNATAKA_TALUKS = listOf(
            "Ankola", "Bandipur", "Belgaum", "Bidar",
            "Chamarajanagar", "Chikkaballapur", "Dandeli",
            "Gundlupet", "HD Kote", "Hosanagar", "Hunsur",
            "Joida", "Karwar", "Kodagu", "Kolar",
            "Kollegal", "Kumta", "Kushalnagar", "Madikeri",
            "Mysuru", "Nagarhole", "Nanjangud", "Periyapatna",
            "Piriyapatna", "Ramanagara", "Sagar", "Shivamogga",
            "Siddapur", "Sirsi", "Somwarpet", "Thirthahalli",
            "Virajpet", "Yelandur", "Yellapur", "Other"
        ).sorted()
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSettingsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Load current settings
        lifecycleScope.launch {
            val currentLang = preferenceManager.appLanguage.first()
            if (currentLang == "kn") {
                binding.rbKn.isChecked = true
            } else {
                binding.rbEn.isChecked = true
            }

            // Load saved taluk
            val savedTaluk = preferenceManager.userTaluk.first()
            if (savedTaluk.isNotEmpty()) {
                binding.tvCurrentTaluk.text = savedTaluk
            } else {
                binding.tvCurrentTaluk.text = getString(R.string.settings_taluk_not_set)
            }
        }

        // Taluk picker
        binding.cardTaluk.setOnClickListener { showTalukPicker() }
        binding.btnChangeTaluk.setOnClickListener { showTalukPicker() }

        // Language change listener
        binding.rgLanguage.setOnCheckedChangeListener { _, checkedId ->
            val newLang = if (checkedId == binding.rbKn.id) "kn" else "en"
            lifecycleScope.launch {
                preferenceManager.setLanguage(newLang)
                Toast.makeText(context, "Language changed. Refreshing...", Toast.LENGTH_SHORT).show()
                activity?.recreate()
            }
        }
    }

    private fun showTalukPicker() {
        val talukArray = KARNATAKA_TALUKS.toTypedArray()
        AlertDialog.Builder(requireContext())
            .setTitle(getString(R.string.settings_select_taluk))
            .setItems(talukArray) { dialog, which ->
                val selectedTaluk = talukArray[which]
                lifecycleScope.launch {
                    preferenceManager.setUserTaluk(selectedTaluk)
                }
                binding.tvCurrentTaluk.text = selectedTaluk
                Toast.makeText(
                    context,
                    "Taluk set to $selectedTaluk",
                    Toast.LENGTH_SHORT
                ).show()
                dialog.dismiss()
            }
            .setNegativeButton(getString(R.string.cancel), null)
            .show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
