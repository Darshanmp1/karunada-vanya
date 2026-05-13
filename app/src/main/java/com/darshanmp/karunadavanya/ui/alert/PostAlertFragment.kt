package com.darshanmp.karunadavanya.ui.alert

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.darshanmp.karunadavanya.data.local.PreferenceManager
import com.darshanmp.karunadavanya.data.model.Alert
import com.darshanmp.karunadavanya.data.model.AnimalType
import com.darshanmp.karunadavanya.databinding.FragmentPostAlertBinding
import com.darshanmp.karunadavanya.util.Constants
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import java.util.*
import javax.inject.Inject

@AndroidEntryPoint
class PostAlertFragment : Fragment() {

    private var _binding: FragmentPostAlertBinding? = null
    private val binding get() = _binding!!

    private val viewModel: AlertViewModel by viewModels()

    @Inject
    lateinit var preferenceManager: PreferenceManager

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentPostAlertBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Setup Animal Type Spinner
        val animalTypes = AnimalType.values().map { "${it.en} (${it.kn})" }
        val animalAdapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_item, animalTypes)
        animalAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerAnimal.adapter = animalAdapter

        // Setup Taluk Spinner
        val taluks = Constants.KARNATAKA_FOREST_TALUKS
        val talukAdapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_item, taluks)
        talukAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerTaluk.adapter = talukAdapter

        // Handle prefilled animal from Guide screen
        val prefilledAnimal = arguments?.getString("prefilledAnimal") ?: ""
        if (prefilledAnimal.isNotEmpty()) {
            val index = AnimalType.values().indexOfFirst { it.name == prefilledAnimal }
            if (index >= 0) {
                binding.spinnerAnimal.setSelection(index)
            }
        }

        binding.btnSubmit.setOnClickListener {
            val village = binding.etVillage.text.toString()
            if (village.isEmpty()) {
                Toast.makeText(context, "Please enter village name", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val animalType = AnimalType.values()[binding.spinnerAnimal.selectedItemPosition]
            val taluk = taluks[binding.spinnerTaluk.selectedItemPosition]
            val desc = binding.etDesc.text.toString()

            // Attach current user info to alert
            viewLifecycleOwner.lifecycleScope.launch {
                val uid = preferenceManager.userUid.first()
                val displayName = preferenceManager.userDisplayName.first()

                val alert = Alert(
                    animalType = animalType.name,
                    animalTypeKn = animalType.kn,
                    locationVillage = village,
                    locationTaluk = taluk,
                    description = desc,
                    deviceId = UUID.randomUUID().toString(),
                    dangerLevel = if (animalType.name == "TIGER" || animalType.name == "LEOPARD" || animalType.name == "ELEPHANT") 3 else 2,
                    posterUid = uid,
                    posterName = displayName
                )

                viewModel.postAlert(alert)
                Toast.makeText(context, "Alert posted successfully", Toast.LENGTH_SHORT).show()
                findNavController().popBackStack()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
