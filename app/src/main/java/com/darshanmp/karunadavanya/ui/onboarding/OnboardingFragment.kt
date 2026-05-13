package com.darshanmp.karunadavanya.ui.onboarding

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.viewpager2.widget.ViewPager2
import com.darshanmp.karunadavanya.R
import com.darshanmp.karunadavanya.data.local.PreferenceManager
import com.darshanmp.karunadavanya.databinding.FragmentOnboardingBinding
import com.darshanmp.karunadavanya.databinding.ItemOnboardingBinding
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class OnboardingFragment : Fragment() {

    private var _binding: FragmentOnboardingBinding? = null
    private val binding get() = _binding!!

    @Inject
    lateinit var preferenceManager: PreferenceManager

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentOnboardingBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val items = listOf(
            OnboardingItem(R.drawable.ic_guide, getString(R.string.onboarding_1_title), getString(R.string.onboarding_1_desc)),
            OnboardingItem(R.drawable.ic_wiki, getString(R.string.onboarding_2_title), getString(R.string.onboarding_2_desc)),
            OnboardingItem(R.drawable.ic_alert, getString(R.string.onboarding_3_title), getString(R.string.onboarding_3_desc))
        )

        val adapter = OnboardingAdapter(items)
        binding.viewPager.adapter = adapter
        setupDots(items.size)

        binding.viewPager.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                super.onPageSelected(position)
                updateDots(position)
                if (position == items.size - 1) {
                    binding.btnGetStarted.visibility = View.VISIBLE
                } else {
                    binding.btnGetStarted.visibility = View.INVISIBLE
                }
            }
        })

        binding.btnGetStarted.setOnClickListener {
            completeOnboarding()
        }

        binding.btnSkip.setOnClickListener {
            completeOnboarding()
        }
    }

    private fun setupDots(size: Int) {
        val dots = arrayOfNulls<ImageView>(size)
        val layoutParams = LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.WRAP_CONTENT,
            ViewGroup.LayoutParams.WRAP_CONTENT
        ).apply {
            setMargins(8, 0, 8, 0)
        }

        for (i in dots.indices) {
            dots[i] = ImageView(requireContext())
            dots[i]?.setImageDrawable(ContextCompat.getDrawable(requireContext(), R.drawable.dot_inactive))
            binding.dotsIndicator.addView(dots[i], layoutParams)
        }
    }

    private fun updateDots(position: Int) {
        for (i in 0 until binding.dotsIndicator.childCount) {
            val imageView = binding.dotsIndicator.getChildAt(i) as ImageView
            if (i == position) {
                imageView.setImageDrawable(ContextCompat.getDrawable(requireContext(), R.drawable.dot_active))
            } else {
                imageView.setImageDrawable(ContextCompat.getDrawable(requireContext(), R.drawable.dot_inactive))
            }
        }
    }

    private fun completeOnboarding() {
        lifecycleScope.launch {
            preferenceManager.setOnboardingCompleted(true)
            findNavController().navigate(R.id.action_onboardingFragment_to_homeFragment)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    data class OnboardingItem(val imageRes: Int, val title: String, val desc: String)

    inner class OnboardingAdapter(private val items: List<OnboardingItem>) :
        androidx.recyclerview.widget.RecyclerView.Adapter<OnboardingAdapter.OnboardingViewHolder>() {

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OnboardingViewHolder {
            return OnboardingViewHolder(ItemOnboardingBinding.inflate(LayoutInflater.from(parent.context), parent, false))
        }

        override fun onBindViewHolder(holder: OnboardingViewHolder, position: Int) {
            val item = items[position]
            holder.binding.ivOnboarding.setImageResource(item.imageRes)
            holder.binding.tvTitle.text = item.title
            holder.binding.tvDescription.text = item.desc
        }

        override fun getItemCount() = items.size

        inner class OnboardingViewHolder(val binding: ItemOnboardingBinding) :
            androidx.recyclerview.widget.RecyclerView.ViewHolder(binding.root)
    }
}
