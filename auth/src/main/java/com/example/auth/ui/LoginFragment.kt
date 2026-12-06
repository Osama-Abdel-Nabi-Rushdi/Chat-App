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
import com.example.auth.databinding.FragmentLoginBinding
import com.example.auth.ui.constants.Constants
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class LoginFragment : AuthBaseFragment<MyAuthViewModel, FragmentLoginBinding>() {

    override fun inflateBinding(
        inflater: LayoutInflater,
        container: ViewGroup
    ): FragmentLoginBinding = FragmentLoginBinding.inflate(inflater, container, false)

    override fun initViewModel(): MyAuthViewModel =
        ViewModelProvider(this).get(MyAuthViewModel::class)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        initListeners()
        observe()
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
                    viewModel.addUser(it.user)
                    parentFragmentManager.popBackStack()
                    Log.d("kkk", "observe: ${it.user}")
                    val intent = Intent(requireContext(), MainActivity::class.java)
                        .putExtra(Constants.USER_INTENT, it.user)
                    Intent.FLAG_ACTIVITY_CLEAR_TASK
                    startActivity(intent)
                }

                is MyAuthViewModel.StateShow.SuccessAdded -> {
                    Toast.makeText(requireContext(), "is added successfully", Toast.LENGTH_SHORT)
                        .show()
                }
            }
        }
    }

    private fun initListeners() {
        val email = binding.emailContainerTil.editText
        val password = binding.passwordContainerTil.editText
        resetErrorEditText(email = email, password = password)

        binding.loginBtn.setOnClickListener {
            if (!validEditText(email = email, password = password)) return@setOnClickListener
            viewModel.login(email!!.text.toString().trim(), password!!.text.toString().trim())
        }
        binding.navigateToRegisterBtn.setOnClickListener {
            parentFragmentManager.beginTransaction().replace(
                R.id.main, RegisterFragment()
            ).commit()
        }
    }
}