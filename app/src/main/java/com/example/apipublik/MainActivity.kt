package com.example.apipublik
/*
    * Nama     : Fiqri Sepdian Hermawan Putra
    * NIM      : 10122909
    * Kelas    : IF-13k
    * */
import android.os.Bundle
import android.util.Log
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.apipublik.model.SuperHero
import com.example.apipublik.network.RetrofitClient
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class MainActivity : AppCompatActivity() {

    private val ACCESS_TOKEN = "845452a29eec6568e94dbf45e828e7f4"
    private val HERO_ID = 30

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val tvName = findViewById<TextView>(R.id.tvName)
        val tvIntelligence = findViewById<TextView>(R.id.tvIntelligence)
        val tvStrength = findViewById<TextView>(R.id.tvStrength)

        RetrofitClient.instance.getHeroById(ACCESS_TOKEN, HERO_ID)
            .enqueue(object : Callback<SuperHero> {
                override fun onResponse(call: Call<SuperHero>, response: Response<SuperHero>) {
                    if (response.isSuccessful) {
                        val hero = response.body()
                        hero?.let {
                            tvName.text = "Nama: ${it.name}"
                            tvIntelligence.text = "Intelligence: ${it.powerstats.intelligence}"
                            tvStrength.text = "Strength: ${it.powerstats.strength}"

                            Log.d("SuperHero", "Nama: ${it.name}")
                            Log.d("SuperHero", "Intelligence: ${it.powerstats.intelligence}")
                            Log.d("SuperHero", "Strength: ${it.powerstats.strength}")
                        }
                    } else {
                        Log.e("SuperHero", "Gagal: ${response.code()}")
                    }
                }

                override fun onFailure(call: Call<SuperHero>, t: Throwable) {
                    Log.e("SuperHero", "Error: ${t.message}")
                }
            })
    }
}
