package com.android.whatsapp.features.home.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updatePadding
import com.android.whatsapp.features.home.impl.R
import com.android.whatsapp.features.home.impl.databinding.HomeUsersListingFragmentBinding
import kotlinx.coroutines.launch

class HomeUsersChatListingFragment : Fragment(), ItemClickListener {

    private var _binding: HomeUsersListingFragmentBinding? = null
    private val binding get() = _binding!!

    private lateinit var viewModel: HomeUsersChatListViewModel
    private val adapter by lazy {
        HomeUsersChatListAdapter().apply {
            setItemClickListener(this@HomeUsersChatListingFragment)
        }
    }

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
        setupInsets()
        binding.root.requestApplyInsets()
        observeUiState()
    }

    private fun setupInsets() {
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { _, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            binding.chatHeader.updatePadding(top = systemBars.top)
            binding.chatsRecyclerView.updatePadding(bottom = systemBars.bottom)
            insets
        }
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

    override fun onItemClick(userId: String) {
        val bundle = Bundle().apply {
            putString("userId", userId)
        }
        findNavController().navigate(R.id.action_chatsListingFragment_to_homeChatDetailFragment, bundle)
    }
}