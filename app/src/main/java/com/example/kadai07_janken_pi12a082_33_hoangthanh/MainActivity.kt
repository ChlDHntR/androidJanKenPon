package com.example.kadai07_janken_pi12a082_33_hoangthanh

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.kadai07_janken_pi12a082_33_hoangthanh.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        //setContentView(R.layout.activity_main)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        binding.btnReplay.setOnClickListener() {
            Toast.makeText(applicationContext, "くりっく！", Toast.LENGTH_SHORT).show()
        }

        val playerChoice:Array<ImageView> = arrayOf(binding.imgG, binding.imgC, binding.imgP)

        for (i in 0..2) {
            playerChoice[i].setOnClickListener() {
                //Toast.makeText(applicationContext, "画像くりっく！", Toast.LENGTH_SHORT).show()
                doGetId(playerChoice[i])
                for (j in 0..2){
                    if (playerChoice[j].id != playerChoice[i].id) {
                        playerChoice[j].visibility = View.INVISIBLE
                    }
                }
                letsJanken(playerChoice[i], i)
                for (j in 0..2){
                    playerChoice[i].setOnClickListener(null)
                }
            }
        }

        binding.btnReplay.setOnClickListener() {
            recreate()
        }
    }

    private fun letsJanken(v: View, playerVal: Int) {
        var com: Int = (Math.random()*3).toInt()
        var decider: Int = com - playerVal

        when (com) {
            0 -> binding.imgCPU.setImageResource(R.drawable.g_r)
            1 -> binding.imgCPU.setImageResource(R.drawable.c_r)
            2 -> binding.imgCPU.setImageResource(R.drawable.p_r)
        }

        when (decider) {
            0 -> binding.txtResult.setText("あいこです！")
            -1,2 -> binding.txtResult.setText("コンピューターの勝ち！")
            else -> binding.txtResult.setText("プレイヤーの勝ち！")
        }
    }

    private fun doGetId(v: View) {
        var piv: ImageView = v as ImageView
        var pid: Int = piv.id
        var msq: String = ""

        if (pid == R.id.imgG) {
            msq = "Guuuu"
        }else if(pid == R.id.imgC) {
            msq = "Chiii"
        }else if(pid == R.id.imgP) {
            msq = "Paaaa"
        }

        Toast.makeText(this, msq, Toast.LENGTH_SHORT).show()

    }

}