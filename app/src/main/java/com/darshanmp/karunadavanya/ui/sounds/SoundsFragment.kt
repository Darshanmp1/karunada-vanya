package com.darshanmp.karunadavanya.ui.sounds

import android.media.MediaPlayer
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.darshanmp.karunadavanya.R
import com.darshanmp.karunadavanya.data.local.entity.SpeciesEntity
import com.darshanmp.karunadavanya.databinding.FragmentSoundsBinding
import com.darshanmp.karunadavanya.databinding.ItemSoundBinding
import com.darshanmp.karunadavanya.ui.wiki.WikiViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

@AndroidEntryPoint
class SoundsFragment : Fragment() {

    private var _binding: FragmentSoundsBinding? = null
    private val binding get() = _binding!!

    private val viewModel: WikiViewModel by viewModels()
    private var mediaPlayer: MediaPlayer? = null
    private var currentPlayingId = -1

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSoundsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val adapter = SoundAdapter { species ->
            toggleSound(species)
        }

        binding.rvSounds.layoutManager = LinearLayoutManager(requireContext())
        binding.rvSounds.adapter = adapter

        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.speciesList.collectLatest { list ->
                val soundList = list.filter { it.soundFile.isNotEmpty() }
                adapter.submitList(soundList)
            }
        }
    }

    private fun toggleSound(species: SpeciesEntity) {
        if (currentPlayingId == species.id && mediaPlayer?.isPlaying == true) {
            stopSound()
        } else {
            playSound(species)
        }
    }

    private fun playSound(species: SpeciesEntity) {
        stopSound()
        
        val resId = resources.getIdentifier(species.soundFile.removeSuffix(".mp3"), "raw", requireContext().packageName)
        if (resId == 0) return

        try {
            mediaPlayer = MediaPlayer.create(requireContext(), resId)
            mediaPlayer?.setOnCompletionListener { stopSound() }
            mediaPlayer?.start()
            currentPlayingId = species.id
            binding.rvSounds.adapter?.notifyDataSetChanged()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private fun stopSound() {
        mediaPlayer?.stop()
        mediaPlayer?.release()
        mediaPlayer = null
        currentPlayingId = -1
        binding.rvSounds.adapter?.notifyDataSetChanged()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        stopSound()
        _binding = null
    }

    inner class SoundAdapter(private val onPlayClick: (SpeciesEntity) -> Unit) :
        androidx.recyclerview.widget.ListAdapter<SpeciesEntity, SoundAdapter.SoundViewHolder>(com.darshanmp.karunadavanya.ui.wiki.SpeciesAdapter.DiffCallback) {

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SoundViewHolder {
            return SoundViewHolder(ItemSoundBinding.inflate(LayoutInflater.from(parent.context), parent, false))
        }

        override fun onBindViewHolder(holder: SoundViewHolder, position: Int) {
            val species = getItem(position)
            holder.binding.tvName.text = species.commonNameEn
            holder.binding.tvNameKn.text = species.commonNameKn
            
            val isPlaying = species.id == currentPlayingId
            holder.binding.btnPlay.setImageResource(if (isPlaying) R.drawable.ic_close_red else R.drawable.ic_sound)
            
            holder.binding.btnPlay.setOnClickListener { onPlayClick(species) }
        }

        inner class SoundViewHolder(val binding: ItemSoundBinding) :
            androidx.recyclerview.widget.RecyclerView.ViewHolder(binding.root)
    }
}
