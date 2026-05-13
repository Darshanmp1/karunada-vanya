package com.darshanmp.karunadavanya.ui.splash

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.AlphaAnimation
import android.view.animation.AnimationSet
import android.view.animation.ScaleAnimation
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.darshanmp.karunadavanya.R
import com.darshanmp.karunadavanya.data.local.PreferenceManager
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class SplashFragment : Fragment() {

    @Inject
    lateinit var preferenceManager: PreferenceManager

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_splash, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Animate logo entrance
        val logoView = view.findViewById<View>(R.id.iv_splash_logo)
        val fadeIn = AlphaAnimation(0f, 1f).apply { duration = 800 }
        val scaleUp = ScaleAnimation(
            0.5f, 1f, 0.5f, 1f,
            ScaleAnimation.RELATIVE_TO_SELF, 0.5f,
            ScaleAnimation.RELATIVE_TO_SELF, 0.5f
        ).apply { duration = 800 }
        val animSet = AnimationSet(true).apply {
            addAnimation(fadeIn)
            addAnimation(scaleUp)
        }
        logoView.startAnimation(animSet)

        // Navigate after 2 seconds
        Handler(Looper.getMainLooper()).postDelayed({
            if (!isAdded) return@postDelayed
            navigateFromSplash()
        }, 2000)
    }

    private fun navigateFromSplash() {
        lifecycleScope.launch {
            // Check if onboarding was completed
            val onboardingDone = preferenceManager.isOnboardingCompleted.first()
            if (!onboardingDone) {
                findNavController().navigate(
                    R.id.action_splashFragment_to_onboardingFragment
                )
            } else {
                findNavController().navigate(
                    R.id.action_splashFragment_to_homeFragment
                )
            }
        }
    }
}
