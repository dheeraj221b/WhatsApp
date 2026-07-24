package com.android.whatsapp.features.home.ui.detail

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updatePadding
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.android.whatsapp.features.home.impl.databinding.FragmentHomeChatDetailBinding
import kotlinx.coroutines.launch

class HomeChatDetailFragment : Fragment() {

    private var _binding: FragmentHomeChatDetailBinding? = null
    private val binding get() = _binding!!

    private val viewModel: HomeChatDetailViewModel by viewModels()
    private val adapter by lazy { ChatMessageAdapter() }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeChatDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        setupHeader()
        setupInput()
        setupInsets()
        binding.root.requestApplyInsets()
        observeUiState()

        val userId = arguments?.getString("userId") ?: return
        viewModel.onEvent(HomeChatDetailEvent.OnFetchChatDetailEvent(userId))
    }

    private fun setupInsets() {
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { _, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            val imeInsets = insets.getInsets(WindowInsetsCompat.Type.ime())
            
            binding.chatHeader.updatePadding(top = systemBars.top)
            binding.inputContainer.updatePadding(bottom = maxOf(systemBars.bottom, imeInsets.bottom))
            insets
        }
    }

    private fun setupInput() {
        binding.btnSend.setOnClickListener {
            val message = binding.etMessage.text.toString()
            if (message.isNotBlank()) {
                viewModel.onEvent(HomeChatDetailEvent.OnSendMessage(message))
                binding.etMessage.text.clear()
            }
        }
    }

    private fun setupHeader() {
        binding.chatHeader.apply {
            showBackButton = true
            onBackClickListener = {
                findNavController().popBackStack()
            }
        }
    }

    private fun setupRecyclerView() {
        binding.messagesRecyclerView.apply {
            layoutManager = LinearLayoutManager(context).apply {
                stackFromEnd = true
            }
            adapter = this@HomeChatDetailFragment.adapter
        }
    }

    private fun observeUiState() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.uiState.collect { state ->
                    state.chatInfo?.let {
                        binding.chatHeader.titleString = it.userName
                    }
                    adapter.updateMessages(state.messages)
                    if (state.messages.isNotEmpty()) {
                        binding.messagesRecyclerView.scrollToPosition(state.messages.size - 1)
                    }
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}