package com.darshanmp.karunadavanya.ui.wiki

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.darshanmp.karunadavanya.data.local.entity.SpeciesEntity
import com.darshanmp.karunadavanya.data.repository.SpeciesRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class WikiViewModel @Inject constructor(
    private val repository: SpeciesRepository
) : ViewModel() {

    init {
        viewModelScope.launch {
            repository.checkAndSeedDatabase()
        }
    }

    private val _searchQuery = MutableStateFlow("")
    private val _selectedCategory = MutableStateFlow("All")

    @OptIn(kotlinx.coroutines.ExperimentalCoroutinesApi::class)
    val speciesList: StateFlow<List<SpeciesEntity>> = combine(
        _searchQuery,
        _selectedCategory
    ) { query, category ->
        Pair(query, category)
    }.flatMapLatest { (query, category) ->
        if (query.isNotEmpty()) {
            repository.searchSpecies(query)
        } else {
            repository.getSpeciesByCategory(category)
        }
    }.stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    fun setSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun setCategory(category: String) {
        _selectedCategory.value = category
    }
}
