package com.example.mypratice_startactivityforresult

import android.app.ComponentCaller
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.mypratice_startactivityforresult.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private val binding by lazy {
        ActivityMainBinding.inflate(layoutInflater)
    }
    // 設計一個請求碼
    private var myRequestCode = 123
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)

        binding.btnJump.setOnClickListener {
            jumpToActivity2()
        }
    }
    fun jumpToActivity2(){
        // 設計一個跳轉道Activity2的Intent
        val myIntent = Intent(this, Activity2::class.java)
        // 使用startActivityForResult()來跳轉到Activity2
        startActivityForResult(myIntent, myRequestCode)
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?, caller: ComponentCaller) {
        super.onActivityResult(requestCode, resultCode, data, caller)
        // 先確定回傳回的requestCode和我們發出去的requestCode相同
        if(requestCode == myRequestCode){
            // 根據不同的結果碼來進行操作
            when(resultCode){
                RESULT_OK -> {  // 處理成功
                    if(data != null){    // 處理成功且有夾帶資料的回乎結果
                        binding.tvResultCallBackValue.text = resultCode.toString()
                        Toast.makeText(this, "ResultCode: ${resultCode}", Toast.LENGTH_SHORT).show()
                    }else{    // 處理成功且沒有夾帶資料的回乎結果
                        binding.tvResultCallBackValue.text = resultCode.toString()
                        Toast.makeText(this, "ResultCode: ${resultCode}", Toast.LENGTH_SHORT).show()
                    }
                }
                RESULT_CANCELED -> {    // 處理失敗
                    binding.tvResultCallBackValue.text = resultCode.toString()
                    Toast.makeText(this, "ResultCode: ${resultCode}", Toast.LENGTH_SHORT).show() }
                else -> {    // 處理其他狀況
                    binding.tvResultCallBackValue.text = resultCode.toString()
                    Toast.makeText(this, "ResultCode: ${resultCode}", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
}