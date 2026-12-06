package com.example.app.ui.chat

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.ViewModelProvider
import com.example.app.base.BaseFragment
import com.example.app.data.repository_impl.view_models.GroupChatViewModel
import com.example.app.databinding.FragmentGroupChatBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class GroupChatFragment() : BaseFragment<GroupChatViewModel, FragmentGroupChatBinding>() {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

    }
    override fun initViewModel(): GroupChatViewModel =
        ViewModelProvider(this)[GroupChatViewModel::class.java]

    override fun bindingInflater(
        inflater: LayoutInflater,
        container: ViewGroup?
    ): FragmentGroupChatBinding = FragmentGroupChatBinding.inflate(inflater, container, false)

    override fun observeViewModel() {
        viewModel.showLoading.observe(viewLifecycleOwner) {
            if (it) showLoading()
            else hideLoading()
        }
        viewModel.showDialog.observe(viewLifecycleOwner) {

        }    }

    override fun initListeners() {
        TODO("Not yet implemented")
    }
}