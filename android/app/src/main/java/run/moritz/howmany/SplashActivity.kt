package run.moritz.howmany

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper

/**
 * 「邦点数」启动页：显示 1.2 秒的「邦 / 点数」启动图后进入主界面。
 * 放到 android/app/src/main/java/run/moritz/howmany/SplashActivity.kt
 */
class SplashActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)
        Handler(Looper.getMainLooper()).postDelayed({
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }, 1200L)
    }
}
