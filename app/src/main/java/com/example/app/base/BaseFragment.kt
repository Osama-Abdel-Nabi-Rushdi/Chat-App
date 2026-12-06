package com.example.app.base

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModel
import androidx.viewbinding.ViewBinding
import com.example.app.R

abstract class BaseFragment<VM : ViewModel, VB : ViewBinding>() : Fragment() {
    lateinit var binding: VB
    lateinit var viewModel: VM
    private var loading: AlertDialog? = null
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        viewModel = initViewModel()
        binding = bindingInflater(inflater, container)
        return binding.root
    }

    abstract fun initViewModel(): VM
    abstract fun bindingInflater(inflater: LayoutInflater, container: ViewGroup?): VB

    fun showLoading() {
        if (loading?.isShowing == true) return

        loading = AlertDialog.Builder(requireContext()).apply {
            setView(R.layout.loading_view)
            setCancelable(false)
        }.create()

        loading?.show()
    }
    fun hideLoading() {
        loading?.dismiss()
        loading = null
    }

abstract fun observeViewModel()
    abstract fun initListeners()
}
