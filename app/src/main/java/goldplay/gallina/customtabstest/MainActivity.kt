package goldplay.gallina.customtabstest

import android.net.Uri
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.browser.customtabs.CustomTabColorSchemeParams
import androidx.browser.customtabs.CustomTabsIntent
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    private val URL = "https://www.google.com/"
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val defaultChromeIntent = CustomTabsIntent.Builder().build()

        findViewById<Button>(R.id.chromeTabBtn).setOnClickListener {
            defaultChromeIntent.launchUrl(this, Uri.parse(URL))
        }

        val customTabChromeIntent = CustomTabsIntent.Builder()
            // set toolbar color
            .setDefaultColorSchemeParams(
                CustomTabColorSchemeParams.Builder().setToolbarColor(
                    ContextCompat.getColor(this, R.color.tab_light_color))
                    .build()
            )
            // set dark theme
            .setColorSchemeParams(
                CustomTabsIntent.COLOR_SCHEME_DARK, CustomTabColorSchemeParams.Builder()
                    .setToolbarColor(
                        ContextCompat.getColor(this, R.color.tab_dark_color))
                    .build()
            )
            // auto hide app bar
            .setUrlBarHidingEnabled(true)
            // show title
            .setShowTitle(true)

            .build()

        findViewById<Button>(R.id.customChromeTabBtn).setOnClickListener {
            customTabChromeIntent.launchUrl(this, Uri.parse(URL))
        }
    }
}