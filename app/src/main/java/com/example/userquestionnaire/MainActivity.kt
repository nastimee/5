package com.example.userquestionnaire

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.CheckBox
import android.widget.RadioGroup
import android.widget.SeekBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.MaterialAutoCompleteTextView
import com.google.android.material.textfield.TextInputEditText

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etFio = findViewById<TextInputEditText>(R.id.etFio)
        val rgGender = findViewById<RadioGroup>(R.id.rgGender)
        val actvEducation =
            findViewById<MaterialAutoCompleteTextView>(R.id.actvEducation)

        val cbSport = findViewById<CheckBox>(R.id.cbSport)
        val cbReading = findViewById<CheckBox>(R.id.cbReading)
        val cbProgramming = findViewById<CheckBox>(R.id.cbProgramming)
        val cbMusic = findViewById<CheckBox>(R.id.cbMusic)

        val seekBarAge = findViewById<SeekBar>(R.id.seekBarAge)
        val tvAgeValue = findViewById<TextView>(R.id.tvAgeValue)
        val btnSubmit = findViewById<Button>(R.id.btnSubmit)

        val tvResultFio = findViewById<TextView>(R.id.tvResultFio)
        val tvResultGender = findViewById<TextView>(R.id.tvResultGender)
        val tvResultEducation = findViewById<TextView>(R.id.tvResultEducation)
        val tvResultHobbies = findViewById<TextView>(R.id.tvResultHobbies)
        val tvResultAge = findViewById<TextView>(R.id.tvResultAge)

        // Выпадающий список образования через ArrayAdapter и string-array.
        val educationAdapter = ArrayAdapter.createFromResource(
            this,
            R.array.education_levels,
            android.R.layout.simple_list_item_1
        )
        actvEducation.setAdapter(educationAdapter)

        // SeekBar хранит смещение: 0 соответствует возрасту 16, 84 — возрасту 100.
        seekBarAge.max = 84
        seekBarAge.progress = 9 // Начальное значение — 25 лет.
        tvAgeValue.text = (seekBarAge.progress + 16).toString()

        seekBarAge.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(
                seekBar: SeekBar?,
                progress: Int,
                fromUser: Boolean
            ) {
                tvAgeValue.text = (progress + 16).toString()
            }

            override fun onStartTrackingTouch(seekBar: SeekBar?) = Unit
            override fun onStopTrackingTouch(seekBar: SeekBar?) = Unit
        })

        btnSubmit.setOnClickListener {
            val fio = etFio.text?.toString()?.trim().orEmpty()
            val fioValue = if (fio.isBlank()) "Не указано" else fio
            tvResultFio.text = getString(R.string.result_fio, fioValue)

            val gender = when (rgGender.checkedRadioButtonId) {
                R.id.rbMale -> getString(R.string.gender_male)
                R.id.rbFemale -> getString(R.string.gender_female)
                R.id.rbNotSpecified -> getString(R.string.gender_not_specified)
                else -> getString(R.string.not_selected)
            }
            tvResultGender.text = getString(R.string.result_gender, gender)

            val education = actvEducation.text?.toString()?.trim().orEmpty()
                .ifBlank { getString(R.string.not_selected) }
            tvResultEducation.text = getString(R.string.result_education, education)

            val hobbies = mutableListOf<String>()
            if (cbSport.isChecked) hobbies.add(getString(R.string.hobby_sport))
            if (cbReading.isChecked) hobbies.add(getString(R.string.hobby_reading))
            if (cbProgramming.isChecked) hobbies.add(getString(R.string.hobby_programming))
            if (cbMusic.isChecked) hobbies.add(getString(R.string.hobby_music))
            val hobbiesText = hobbies.takeIf { it.isNotEmpty() }?.joinToString(", ")
                ?: getString(R.string.none)
            tvResultHobbies.text = getString(R.string.result_hobbies, hobbiesText)

            val age = seekBarAge.progress + 16
            tvResultAge.text = getString(R.string.result_age, age)
        }
    }
}
