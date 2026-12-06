package com.example.app.ui.chat

import android.R
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.fragment.app.DialogFragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.example.app.data.repository_impl.view_models.ChatViewModel
import com.example.app.databinding.DialogAddPersonChatBinding
import com.example.app.domain.models.Chat
import com.example.app.domain.models.MyUser
import com.example.app.domain.use_cases.UserSessionManager
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class AddPersonChatDialog : DialogFragment() {
    lateinit var binding: DialogAddPersonChatBinding
    private val viewModel: ChatViewModel by viewModels()

    @Inject
    lateinit var sessionManager: UserSessionManager
    private var users = emptyList<MyUser>()
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = DialogAddPersonChatBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewModel.getAllUsers()
        initListeners()
        observeViewModel()
    }

    override fun onStart() {
        super.onStart()
        dialog?.window?.setLayout(
            (resources.displayMetrics.widthPixels * 0.9).toInt(),
            ViewGroup.LayoutParams.WRAP_CONTENT
        )
    }

    private fun initListeners() {

        binding.addChatButton.setOnClickListener {

            val receiver = getReceiver() ?: return@setOnClickListener
            val chat = Chat(
                chatName = sessionManager.getUser().username.toString(),
                senderId = sessionManager.getUser().id,
                receiverId = receiver.id
            )
            viewModel.createChat(chat)
            val action =
                AddPersonChatDialogDirections.actionAddPersonChatDialogToPersonChatFragment(chat)
            findNavController().navigate(action)
        }
    }

    private fun getReceiver(): MyUser? {
        val selectedUser = binding.enterEmailAutoComplete.text.toString().trim()
        if (selectedUser.isEmpty()) return null

        val receiverList = users.filter { it.email?.trim() == selectedUser }
        Log.d("kkk", "getReceiver:receiverList :$receiverList ")

        if (receiverList.isEmpty()) {
            Toast.makeText(requireContext(), "User not found", Toast.LENGTH_SHORT).show()
            return null
        }

        val receiver = receiverList.last()
        Log.d("kkk", "initListeners:user is $receiver")
        return receiver
    }

    private fun observeViewModel() {
        viewModel.stateShow.observe(viewLifecycleOwner) {
            when (it) {
                is ChatViewModel.StateShow.Error -> {
                    Toast.makeText(requireContext(), it.message, Toast.LENGTH_SHORT).show()
                }

                ChatViewModel.StateShow.Loading -> {
                    Toast.makeText(requireContext(), "loading...", Toast.LENGTH_SHORT).show()
                }

                is ChatViewModel.StateShow.SuccessGet -> {
                   val usersList=it.users
                    val adapter = ArrayAdapter(
                        requireContext(),
                        R.layout.simple_list_item_1,
                        usersList.map { item -> item.email }
                    )
                    binding.enterEmailAutoComplete.setAdapter(adapter)
                    users=usersList
                }

                is ChatViewModel.StateShow.SuccessChatCreated -> {
                    val action =
                        AddPersonChatDialogDirections
                            .actionAddPersonChatDialogToPersonChatFragment(it.chat)
                    findNavController().navigate(action)
                    dismiss()
                }

            }
        }
    }
}