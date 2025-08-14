package com.example.kalkulatorasli // Sesuai nama proyek barumu

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast

class MainActivity : AppCompatActivity() {

    private lateinit var etAngkaPertama: EditText
    private lateinit var etAngkaKedua: EditText
    private lateinit var btnTambah: Button
    private lateinit var btnKurang: Button
    private lateinit var btnKali: Button
    private lateinit var btnBagi: Button
    private lateinit var tvHasil: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etAngkaPertama = findViewById(R.id.etAngkaPertama)
        etAngkaKedua = findViewById(R.id.etAngkaKedua)
        btnTambah = findViewById(R.id.btnTambah)
        btnKurang = findViewById(R.id.btnKurang)
        btnKali = findViewById(R.id.btnKali)
        btnBagi = findViewById(R.id.btnBagi)
        tvHasil = findViewById(R.id.tvHasil)

        btnTambah.setOnClickListener { hitung('+') }
        btnKurang.setOnClickListener { hitung('-') }
        btnKali.setOnClickListener { hitung('×') }
        btnBagi.setOnClickListener { hitung('÷') }
    }

    private fun hitung(operator: Char) {
        val angka1Str = etAngkaPertama.text.toString()
        val angka2Str = etAngkaKedua.text.toString()

        if (angka1Str.isBlank() || angka2Str.isBlank()) {
            Toast.makeText(this, "Mohon isi kedua angka", Toast.LENGTH_SHORT).show()
            return
        }

        val angka1 = angka1Str.toDoubleOrNull()
        val angka2 = angka2Str.toDoubleOrNull()

        if (angka1 == null || angka2 == null) {
            Toast.makeText(this, "Format angka tidak valid", Toast.LENGTH_SHORT).show()
            return
        }

        if (operator == '÷' && angka2 == 0.0) {
            Toast.makeText(this, "Tidak bisa dibagi dengan nol!", Toast.LENGTH_SHORT).show()
            return
        }

        val hasil = when (operator) {
            '+' -> angka1 + angka2
            '-' -> angka1 - angka2
            '×' -> angka1 * angka2
            '÷' -> angka1 / angka2
            else -> 0.0
        }
        tvHasil.text = "Hasil: $hasil"
    }
}