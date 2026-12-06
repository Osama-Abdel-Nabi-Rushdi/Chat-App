package com.example.app

import android.content.SharedPreferences
import android.os.Build
import android.os.Bundle
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.appcompat.app.AppCompatActivity
import com.example.app.databinding.ActivityMainBinding
import com.example.app.domain.models.MyUser
import com.example.app.ui.Constants
import com.google.gson.Gson
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    lateinit var sharedPre: SharedPreferences

    @RequiresApi(Build.VERSION_CODES.TIRAMISU)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        val user: MyUser? = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent.getSerializableExtra(Constants.USER_INTENT, MyUser::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getSerializableExtra(Constants.USER_INTENT) as? MyUser
        }
        Log.d("kkk", "onCreate:$user ")
        val useGson = Gson().toJson(user)
        Log.d("kkk", "onCreate:${useGson} ")
        sharedPre = getSharedPreferences(
           Constants.SHARED_NAME_GET_USER , MODE_PRIVATE
        )
        sharedPre.edit()
            .putString(Constants.SHARED_KEY_GET_USER, useGson)
            .apply()
//        val navController =
//            findNavController(R.id.nav_host_fragment_activity_main) as NavHostController
    }
}