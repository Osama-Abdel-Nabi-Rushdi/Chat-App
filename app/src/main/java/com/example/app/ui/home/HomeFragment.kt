package com.example.app.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import com.example.app.base.BaseFragment
import com.example.app.data.repository_impl.view_models.HomeViewModel
import com.example.app.databinding.FragmentHomeBinding
import com.example.app.domain.use_cases.UserSessionManager
import com.example.app.ui.home.HomeFragmentDirections.Companion.actionFragmentHomeToPersonChatFragment
import com.google.android.material.tabs.TabLayout
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class HomeFragment : BaseFragment<HomeViewModel, FragmentHomeBinding>() {
    val TAG = "HomeFragment"
    private val chatType = mapOf(0 to "Person Chat", 1 to "Group Chat", 2 to "All")
    private lateinit var adapter: PersonChatAdapter
    var userId: String? = null

    @Inject
    lateinit var useSessionManager: UserSessionManager
    override fun initViewModel(): HomeViewModel = ViewModelProvider(this)[HomeViewModel::class.java]
    override fun bindingInflater(
        inflater: LayoutInflater,
        container: ViewGroup?
    ): FragmentHomeBinding = FragmentHomeBinding.inflate(inflater, container, false)


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        try {
            userId = useSessionManager.getUser().id
        } catch (e: Throwable) {
            Toast.makeText(requireContext(), e.localizedMessage, Toast.LENGTH_SHORT).show()
        }
        initAdapter()
        userId?.let {
            viewModel.getAllChat(it)
        }
        setUpTabLayout()
        initListeners()
        observeViewModel()
    }

    private fun initAdapter() {
        adapter = PersonChatAdapter(
            itemOnClick = { chat ->
                val action =
                    actionFragmentHomeToPersonChatFragment(chat);findNavController().navigate(
                action
            )

            },
            editClick = { id, chat ->

                viewModel.editChat(id, chat)

            }) { chatId ->
            viewModel.deleteChat(chatId)
        }
        binding.chatRecyclerView.adapter = adapter
    }

    override fun initListeners() {

        binding.roomsTabLayout.addOnTabSelectedListener(object : TabLayout.OnTabSelectedListener {
            override fun onTabSelected(tab: TabLayout.Tab?) {
                if (tab!!.tag == 0) {
                    userId?.let {
                        viewModel.getAllChat(it)
                    }
                } else {

                }
            }

            override fun onTabUnselected(tab: TabLayout.Tab?) {}

            override fun onTabReselected(tab: TabLayout.Tab?) {
                if (tab!!.tag == 0) {
                    userId?.let {
                        viewModel.getAllChat(it)
                    }
                } else if (tab.tag == 0) {

                } else {
                }
            }
        })

        binding.addRoomBtn.setOnClickListener {
            val action = HomeFragmentDirections.actionFragmentHomeToAddPersonChatDialog()
            findNavController().navigate(action)

//            viewModel.createChat(
//                chat = Chat(
//                    chatName = "msdfsmcsv",
//                    receiverId = "Scd",
//                    senderId = "FS"
//                )
//            )

        }
    }

    private fun setUpTabLayout() {
        chatType.forEach { tab ->
            val newTab = binding.roomsTabLayout.newTab()
            newTab.text = tab.value
            newTab.tag = tab.key

            binding.roomsTabLayout.addTab(newTab)
        }
    }

    private fun updateTabBadge(position: Int, count: Int) {
        val tab = binding.roomsTabLayout.getTabAt(position)
        val badge = tab?.orCreateBadge
        badge?.number = count
        badge?.isVisible = count > 0
    }

    override fun observeViewModel() {
        viewModel.allChatAdapterList.observe(viewLifecycleOwner) {
            adapter.submitList(it)
        }
        viewModel.showLoading.observe(viewLifecycleOwner) {
            if (it) showLoading()
            else hideLoading()
        }
        viewModel.showDialog.observe(viewLifecycleOwner) {}
        viewModel.editChat.observe(viewLifecycleOwner) {

        }
        viewModel.deleteChat.observe(viewLifecycleOwner) {
            if (it) userId?.let { it ->
                viewModel.getAllChat(it)
            }
        }

    }
}