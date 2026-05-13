package com.darshanmp.karunadavanya.ui

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import android.view.animation.OvershootInterpolator
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.lifecycle.asLiveData
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupWithNavController
import com.darshanmp.karunadavanya.R
import com.darshanmp.karunadavanya.data.local.PreferenceManager
import com.darshanmp.karunadavanya.databinding.ActivityMainBinding
import com.darshanmp.karunadavanya.util.AlertNotificationManager
import com.darshanmp.karunadavanya.util.NetworkMonitor
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    @Inject
    lateinit var networkMonitor: NetworkMonitor

    @Inject
    lateinit var preferenceManager: PreferenceManager

    @Inject
    lateinit var alertNotificationManager: AlertNotificationManager

    private val fabHandler = Handler(Looper.getMainLooper())
    private var fabRunnable: Runnable? = null

    private val requestPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted: Boolean ->
        if (isGranted) {
            Timber.tag("MainActivity").d("Notification permission granted")
        } else {
            Timber.tag("MainActivity").w("Notification permission denied")
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Load preference and apply locale
        lifecycleScope.launch {
            val lang = preferenceManager.appLanguage.first()
            applyLocale(lang)
        }

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        askNotificationPermission()
        alertNotificationManager.startListening()

        val navHostFragment = supportFragmentManager
            .findFragmentById(R.id.nav_host_fragment) as? NavHostFragment
        val navController = navHostFragment?.navController ?: return

        // Note: Onboarding skip is now handled by SplashFragment.
        // Keeping this for backward compat if user somehow lands on onboarding while logged in.
        lifecycleScope.launch {
            val completed = preferenceManager.isOnboardingCompleted.first()
            if (completed && navController.currentDestination?.id == R.id.onboardingFragment) {
                navController.navigate(R.id.homeFragment)
            }
        }

        binding.bottomNav.setupWithNavController(navController)

        // Floating Chat Button
        binding.fabChat.setOnClickListener {
            navController.navigate(R.id.chatFragment)
        }

        // Observe network status
        networkMonitor.isOnline.asLiveData().observe(this) { isOnline ->
            binding.offlineBanner.visibility = if (isOnline) View.GONE else View.VISIBLE
        }

        // Destination change listener — hide/show bottom nav & FAB
        navController.addOnDestinationChangedListener { _, destination, _ ->
            when (destination.id) {
                R.id.onboardingFragment,
                R.id.splashFragment -> {
                    binding.bottomNav.visibility = View.GONE
                    binding.fabChat.visibility = View.GONE
                }
                R.id.chatFragment, R.id.settingsFragment,
                R.id.postAlertFragment, R.id.speciesDetailFragment -> {
                    binding.bottomNav.visibility = View.GONE
                    binding.fabChat.visibility = View.GONE
                }
                else -> {
                    binding.bottomNav.visibility = View.VISIBLE
                    binding.fabChat.visibility = View.VISIBLE
                    // Extend FAB when entering a new screen
                    binding.fabChat.extend()
                    collapseFabAfterDelay()
                }
            }
        }
    }

    override fun onStart() {
        super.onStart()
        // FAB entrance animation — slide up with spring
        binding.fabChat.translationY = 200f
        binding.fabChat.animate()
            .translationY(0f)
            .setDuration(400)
            .setInterpolator(OvershootInterpolator())
            .start()
    }

    private fun collapseFabAfterDelay() {
        fabRunnable?.let { fabHandler.removeCallbacks(it) }
        fabRunnable = Runnable { binding.fabChat.shrink() }
        fabHandler.postDelayed(fabRunnable!!, 3000)
    }

    private fun applyLocale(lang: String) {
        val locale = java.util.Locale(lang)
        java.util.Locale.setDefault(locale)
        val config = resources.configuration
        config.setLocale(locale)
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.JELLY_BEAN_MR1) {
            val resources = resources
            resources.updateConfiguration(config, resources.displayMetrics)
        }
    }

    private fun askNotificationPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS) !=
                PackageManager.PERMISSION_GRANTED
            ) {
                requestPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
            }
        }
    }
}
