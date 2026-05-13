package com.darshanmp.karunadavanya.ui.guide

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.darshanmp.karunadavanya.R
import com.darshanmp.karunadavanya.databinding.FragmentGuideBinding

class GuideFragment : Fragment() {

    private var _binding: FragmentGuideBinding? = null
    private val binding get() = _binding!!
    private lateinit var adapter: GuideAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentGuideBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupEmergencyContacts()
        setupAnimalList()
    }

    private fun setupEmergencyContacts() {
        binding.btnForestDept.setOnClickListener { dialNumber("1926") }
        binding.btnAmbulance.setOnClickListener { dialNumber("108") }
        binding.btnPolice.setOnClickListener { dialNumber("100") }
        binding.btnWildlifeSOS.setOnClickListener { dialNumber("18002009821") }
    }

    private fun dialNumber(number: String) {
        val intent = Intent(Intent.ACTION_DIAL).apply {
            data = Uri.parse("tel:$number")
        }
        startActivity(intent)
    }

    private fun setupAnimalList() {
        val animals = GuideDataSource.getAnimals()
        adapter = GuideAdapter(
            animals = animals,
            onReportClick = { animalType ->
                try {
                    val bundle = Bundle().apply {
                        putString("prefilledAnimal", animalType)
                    }
                    findNavController().navigate(
                        R.id.action_guideFragment_to_postAlertFragment,
                        bundle
                    )
                } catch (e: Exception) {
                    // Fallback: navigate without args
                    findNavController().navigate(R.id.postAlertFragment)
                }
            },
            onCallClick = { number -> dialNumber(number) }
        )
        binding.rvAnimals.adapter = adapter
        binding.rvAnimals.layoutManager = LinearLayoutManager(context)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
