package com.mahaba.anuncioslock

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import com.google.android.gms.location.*
import com.mahaba.anuncioslock.model.Local
import com.mahaba.anuncioslock.network.RetrofitClient
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class AdicionarLocais : AppCompatActivity() {

    // =========================
    // GPS CLIENT
    // =========================
    private val fusedLocationClient by lazy {
        LocationServices.getFusedLocationProviderClient(this)
    }

    // =========================
    // VARIÁVEIS REAIS (CORRETO)
    // =========================
    private var latitude: Double = 0.0
    private var longitude: Double = 0.0

    // =========================
    // PERMISSÃO
    // =========================
    private val requestPermission = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) startGPS()
        else Toast.makeText(this, "Permissão negada", Toast.LENGTH_SHORT).show()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_adicionar_locais)

        // =========================
        // UI
        // =========================
        val nome = findViewById<EditText>(R.id.inputNomeLocal)
        val wifi = findViewById<EditText>(R.id.inputWifi)
        val raio = findViewById<EditText>(R.id.inputRaio)

        val txtLatitude = findViewById<TextView>(R.id.txtLatitude)
        val txtLongitude = findViewById<TextView>(R.id.txtLongitude)

        val groupTipo = findViewById<RadioGroup>(R.id.groupTipoLocal)
        val btnSalvar = findViewById<Button>(R.id.btnSalvarLocal)

        // =========================
        // SWITCH TIPO LOCAL
        // =========================
        groupTipo.setOnCheckedChangeListener { _, checkedId ->

            when (checkedId) {

                R.id.rbGps -> {
                    wifi.visibility = View.GONE
                    txtLatitude.visibility = View.VISIBLE
                    txtLongitude.visibility = View.VISIBLE

                    checkPermission()
                }

                R.id.rbWifi -> {
                    wifi.visibility = View.VISIBLE
                    txtLatitude.visibility = View.GONE
                    txtLongitude.visibility = View.GONE
                }
            }
        }

        // =========================
        // SALVAR LOCAL
        // =========================
        btnSalvar.setOnClickListener {

            val nomeLocal = nome.text.toString()
            val raioLocal = raio.text.toString().toDoubleOrNull()

            val tipo = if (groupTipo.checkedRadioButtonId == R.id.rbGps) "GPS" else "WIFI"

            if (nomeLocal.isEmpty() || raioLocal == null) {
                Toast.makeText(this, "Preenche dados", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val local = Local(
                nome = nomeLocal,
                latitude = latitude,
                longitude = longitude,
                raio = raioLocal,
                tipo = tipo
            )

            RetrofitClient.api.criarLocal(local)
                .enqueue(object : Callback<Local> {

                    override fun onResponse(call: Call<Local>, response: Response<Local>) {

                        if (response.isSuccessful) {
                            Toast.makeText(this@AdicionarLocais, "Local criado", Toast.LENGTH_SHORT).show()
                            finish()
                        } else {
                            Toast.makeText(this@AdicionarLocais, "Erro ao criar", Toast.LENGTH_SHORT).show()
                        }
                    }

                    override fun onFailure(call: Call<Local>, t: Throwable) {
                        Toast.makeText(this@AdicionarLocais, t.message, Toast.LENGTH_LONG).show()
                    }
                })
        }
    }

    // =========================
    // CHECK PERMISSION
    // =========================
    private fun checkPermission() {

        if (ActivityCompat.checkSelfPermission(
                this,
                Manifest.permission.ACCESS_FINE_LOCATION
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            requestPermission.launch(Manifest.permission.ACCESS_FINE_LOCATION)
        } else {
            startGPS()
        }
    }

    // =========================
    // GPS REAL (ATUALIZADO)
    // =========================
    private fun startGPS() {

        if (ActivityCompat.checkSelfPermission(
                this,
                Manifest.permission.ACCESS_FINE_LOCATION
            ) != PackageManager.PERMISSION_GRANTED
        ) return

        val request = LocationRequest.Builder(
            Priority.PRIORITY_HIGH_ACCURACY,
            2000
        ).build()

        val callback = object : LocationCallback() {

            override fun onLocationResult(result: LocationResult) {

                val location = result.lastLocation ?: return

                latitude = location.latitude
                longitude = location.longitude

                findViewById<TextView>(R.id.txtLatitude).text =
                    "Latitude: $latitude"

                findViewById<TextView>(R.id.txtLongitude).text =
                    "Longitude: $longitude"

                fusedLocationClient.removeLocationUpdates(this)
            }
        }

        fusedLocationClient.requestLocationUpdates(
            request,
            callback,
            mainLooper
        )
    }
}