package com.example.auth.base

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import androidx.appcompat.app.AlertDialog
import androidx.core.widget.addTextChangedListener
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModel
import androidx.viewbinding.ViewBinding
import com.example.app.R
import com.example.app.domain.models.DialogViewData

abstract class AuthBaseFragment<VM : ViewModel, VB : ViewBinding>() : Fragment() {
    lateinit var binding: VB
    lateinit var viewModel: VM
    private  var loading: AlertDialog?= null
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        viewModel = initViewModel()
        binding = inflateBinding(inflater, container!!)
        return binding.root
    }

    abstract fun inflateBinding(inflater: LayoutInflater, container: ViewGroup): VB
    abstract fun initViewModel(): VM
    fun showDialog(view: DialogViewData) {
        AlertDialog.Builder(requireContext()).apply {
            setTitle(view.title ?: "")
            setMessage(view.message ?: "")

            if (view.positiveName != null)
                setPositiveButton(view.positiveName) { dialog, _ ->
                    view.positiveFun?.invoke()
                    dialog.dismiss()
                }
            if (view.negativeName != null)
                setNegativeButton(view.negativeName) { dialog, _ ->
                    view.negativeFun?.invoke()
                    dialog.dismiss()
                }
        }.create().show()
    }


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


    fun validEditText(
        username: EditText? = null,
        email: EditText? ,
        password: EditText?
    ): Boolean {
        var isValid = true
        if (username!=null)
        if (username.text.isEmpty()) {
            username.error = "Username is required"
            isValid = false
        }

        if (email!!.text.isEmpty()) {
            email.error = "Email is required"
            isValid = false
        } else if (!email.text.contains("@") || !email.text.contains(".com")) {
            email.error = "Email should be valid like example@mail.com"
            isValid = false
        }

        if (password!!.text.isEmpty()) {
            password.error = "Password is required"
            isValid = false
        } else if (password.text.length < 8) {
            password.error = "Password should be at least 8 characters"
            isValid = false
        }

        return isValid
    }


    fun resetErrorEditText(
        username: EditText? = null,
        email: EditText? = null,
        password: EditText? = null
    ) {
        username?.addTextChangedListener {
            username.error = null
        }

        email?.addTextChangedListener {
            email.error = null
        }

        password?.addTextChangedListener {
            password.error = null
        }
    }
}