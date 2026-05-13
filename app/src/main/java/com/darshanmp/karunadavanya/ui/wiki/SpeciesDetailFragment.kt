package com.darshanmp.karunadavanya.ui.wiki

import android.media.MediaPlayer
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import com.bumptech.glide.Glide
import com.darshanmp.karunadavanya.R
import com.darshanmp.karunadavanya.data.local.entity.SpeciesEntity
import com.darshanmp.karunadavanya.databinding.FragmentSpeciesDetailBinding
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

@AndroidEntryPoint
class SpeciesDetailFragment : Fragment() {

    private var _binding: FragmentSpeciesDetailBinding? = null
    private val binding get() = _binding!!

    private val viewModel: WikiViewModel by viewModels()
    private var mediaPlayer: MediaPlayer? = null
    private var speciesId: Int = -1

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSpeciesDetailBinding.inflate(inflater, container, false)
        speciesId = arguments?.getInt("speciesId") ?: -1
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.speciesList.collectLatest { list ->
                val species = list.find { it.id == speciesId }
                species?.let { bindSpecies(it) }
            }
        }
    }

    private fun bindSpecies(species: SpeciesEntity) {
        binding.apply {
            tvNameEn.text = species.commonNameEn
            tvNameKn.text = species.commonNameKn
            tvScientific.text = species.scientificName
            tvDescription.text = species.description
            tvFunFact.text = species.funFact
            chipStatus.text = species.conservationStatus
            
            val statusColor = when (species.conservationStatus) {
                "Critically Endangered" -> "#B71C1C"
                "Endangered" -> "#E65100"
                "Vulnerable" -> "#F57F17"
                "Near Threatened" -> "#558B2F"
                else -> "#1B5E20"
            }
            chipStatus.setChipBackgroundColorResource(android.R.color.transparent)
            chipStatus.chipBackgroundColor = android.content.res.ColorStateList.valueOf(android.graphics.Color.parseColor(statusColor))
            chipStatus.setTextColor(android.graphics.Color.WHITE)

            val imageRequest = if (species.imageUrl.startsWith("http")) {
                species.imageUrl
            } else {
                requireContext().resources.getIdentifier(species.imageUrl, "drawable", requireContext().packageName)
            }

            Glide.with(requireContext())
                .load(imageRequest)
                .placeholder(R.drawable.ic_wiki)
                .error(R.drawable.ic_wiki)
                .centerCrop()
                .into(ivHero)

            btnPlaySound.setOnClickListener {
                playSound(species.soundFile)
            }
        }
    }

    private fun playSound(file: String) {
        if (file.isEmpty()) {
            Toast.makeText(context, getString(R.string.no_sound), Toast.LENGTH_SHORT).show()
            return
        }

        val resId = resources.getIdentifier(file.removeSuffix(".mp3"), "raw", requireContext().packageName)
        
        if (resId == 0) {
            Toast.makeText(context, "Sound file not found: $file", Toast.LENGTH_SHORT).show()
            return
        }

        try {
            mediaPlayer?.release()
            mediaPlayer = MediaPlayer.create(requireContext(), resId)
            mediaPlayer?.start()
            Toast.makeText(context, "Playing call...", Toast.LENGTH_SHORT).show()
        } catch (e: Exception) {
            Toast.makeText(context, "Error playing sound", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        mediaPlayer?.release()
        mediaPlayer = null
        _binding = null
    }
}
