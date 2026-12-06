package com.example.app.ui.chat

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.navArgs
import com.example.app.databinding.FragmentPersonChatBinding
import com.example.app.base.BaseFragment
import com.example.app.data.repository_impl.view_models.PersonChatViewModel
import com.example.app.domain.models.Chat
import com.example.app.domain.models.Message
import com.example.app.domain.use_cases.UserSessionManager
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class PersonChatFragment() : BaseFragment<PersonChatViewModel, FragmentPersonChatBinding>() {
    var chat: Chat? = null
    private lateinit var adapter: MessagesPersonChatAdapter

    @Inject
    lateinit var sessionManager: UserSessionManager
    override fun initViewModel(): PersonChatViewModel =
        ViewModelProvider(this)[PersonChatViewModel::class.java]

    override fun bindingInflater(
        inflater: LayoutInflater,
        container: ViewGroup?
    ): FragmentPersonChatBinding = FragmentPersonChatBinding.inflate(inflater, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        getChat()
        initAdapter()

        Log.d("kkk", "onViewCreated:${chat!!.id} ")
        viewModel.getAllMessages(chat!!.id)
        initListeners()
        observeViewModel()
    }

    private fun initAdapter() {
        adapter = MessagesPersonChatAdapter(
            userId = sessionManager.getUser().id
        ) {

        }
        binding.messagesRv.adapter = adapter
    }

    override fun observeViewModel() {
        viewModel.personMassagesChatAdapterList.observe(viewLifecycleOwner) {
            Log.d("kkk", "observeViewModel: ${it}")
            adapter.submitList(it)
        }
        viewModel.showLoading.observe(viewLifecycleOwner) {
            if (it) showLoading()
            else hideLoading()
        }
    }

    override fun initListeners() {

        binding.sendMessageBtn.setOnClickListener {
            viewModel.addMessage(
                Message(
                    text = binding.messageEd.text.toString(),
                    sender = sessionManager.getUser(),
                    receiver = chat!!.receiverId
                ),
                chatId = chat!!.id,
            )
            viewModel.getAllMessages(chat!!.id)
            binding.messageEd.setText("")
        }

    }

    private fun getChat() {
        val safeArgs: PersonChatFragmentArgs by navArgs()
        chat = safeArgs.chat
    }
}