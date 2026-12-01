package com.yys.blurdemo

import android.net.Uri
import android.os.Bundle
import android.widget.ImageView
import android.widget.RelativeLayout
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.yys.blurdemo.gles.BlurView
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class GlesActivity : AppCompatActivity() {
    
    
    lateinit var imageView: ImageView
    
    lateinit var blurCard: BlurView

    val pickImageLauncher = registerForActivityResult(ActivityResultContracts.PickVisualMedia()) { uri: Uri? ->
        lifecycleScope.launch {
            imageView.setImageURI(uri)
            delay(1000)
            blurCard.refresh()
        }
    }
    
    
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
//        enableEdgeToEdge()
        setContentView(R.layout.activity_gles)
        
        val background = findViewById<RelativeLayout>(R.id.mybackground_layout)
        imageView = findViewById<ImageView>(R.id.back_iv)
        blurCard = findViewById<BlurView>(R.id.blurcard) 

        blurCard.setBlur(background)

        background.setOnClickListener {
            pickImageLauncher.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
        }
        
    }
}