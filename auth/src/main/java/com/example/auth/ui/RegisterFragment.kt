package com.example.auth.ui

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.lifecycle.ViewModelProvider
import com.example.app.MainActivity
import com.example.app.domain.models.DialogViewData
import com.example.auth.R
import com.example.auth.base.AuthBaseFragment
import com.example.auth.data.repo.view_model.MyAuthViewModel
import com.example.auth.databinding.FragmentRegisterBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class RegisterFragment : AuthBaseFragment<MyAuthViewModel, FragmentRegisterBinding>() {

    override fun inflateBinding(
        inflater: LayoutInflater,
        container: ViewGroup
    ): FragmentRegisterBinding = FragmentRegisterBinding.inflate(inflater, container, false)

    override fun initViewModel(): MyAuthViewModel =
        ViewModelProvider(this).get(MyAuthViewModel::class)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        initListeners()
        observe()
    }


    private fun initListeners() {
        val username = binding.usernameContainerTil.editText
        val email = binding.emailContainerTil.editText
        val password = binding.passwordContainerTil.editText
        resetErrorEditText(username, email, password)
        binding.signUpBtn.setOnClickListener {
            if (!validEditText(username, email, password)) return@setOnClickListener
            viewModel.signUp(
                username?.text.toString().trim(),
                email?.text.toString().trim(),
                password?.text.toString().trim()
            )
            Log.d("kkk", "initListeners:${email?.text.toString().trim()} ")
        }
        binding.iHaveAccountTV.setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.main, LoginFragment()).commit()
        }
    }


    private fun observe() {
        viewModel.stateShow.observe(viewLifecycleOwner) {
            when (it) {
                is MyAuthViewModel.StateShow.Error -> {
                    hideLoading()
                    showDialog(DialogViewData(message = it.message))
                }


                MyAuthViewModel.StateShow.Loading -> {
                    showLoading()
                }

                is MyAuthViewModel.StateShow.Success -> {
                    hideLoading()
                    val intent = Intent(requireContext(), MainActivity::class.java)
                    intent.putExtra("user", it.user)
                    Intent.FLAG_ACTIVITY_CLEAR_TASK
                    startActivity(intent)
                }

                is MyAuthViewModel.StateShow.SuccessAdded -> {}
            }
        }
    }
}