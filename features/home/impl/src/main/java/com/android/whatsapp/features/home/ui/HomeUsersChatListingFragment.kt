package com.android.whatsapp.features.home.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.android.whatsapp.features.home.impl.databinding.HomeUsersListingFragmentBinding
import kotlinx.coroutines.launch

class HomeUsersChatListingFragment : Fragment() {

    private var _binding: HomeUsersListingFragmentBinding? = null
    private val binding get() = _binding!!

    private lateinit var viewModel: HomeUsersChatListViewModel
    private val adapter = HomeUsersChatListAdapter()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = HomeUsersListingFragmentBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewModel = ViewModelProvider(this)[HomeUsersChatListViewModel::class.java]
        
        setupRecyclerView()
        observeUiState()
    }

    private fun setupRecyclerView() {
        binding.chatsRecyclerView.apply {
            layoutManager = LinearLayoutManager(context)
            adapter = this@HomeUsersChatListingFragment.adapter
        }
    }

    private fun observeUiState() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.uiState.collect { state ->
                    adapter.updateData(state.chatListItems)
                    // You can add visibility toggles for loading/error here
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}