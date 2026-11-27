package com.stats.pes6

import android.content.res.ColorStateList
import android.os.Bundle
import android.text.InputType
import android.view.Gravity
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat

class MainActivity : AppCompatActivity() {

    private val scale1To8 = (1..8).map { it.toString() }
    private val styles1To4 = (1..4).map { it.toString() }

    private val generalSelectFields = mapOf(
        "Foot / Side" to listOf("L foot / R side", "R foot / L side", "L foot / L side", "R foot / R side"),
        "Weak Foot Accuracy" to scale1To8,
        "Weak Foot Frequency" to scale1To8,
        "Consistency" to scale1To8,
        "Condition" to scale1To8,
        "Injury Tolerancy" to listOf("A", "B", "C"),
        "Dribble Style" to styles1To4,
        "Free Kick Style" to styles1To4,
        "Penalty Style" to styles1To4,
        "Drop Kick Style" to styles1To4
    )

    private val positions = listOf(
        "GK", "CWP", "CBT", "SB", "DM", "WB", "CM", "SM", "AM", "WG", "SS", "CF"
    )

    private val abilityStats = listOf(
        "Attack", "Defence", "Balance", "Stamina", "Speed", "Acceleration",
        "Response", "Agility", "Dribble Accuracy", "Dribble Speed",
        "Short Pass Accuracy", "Short Pass Speed", "Long Pass Accuracy",
        "Long Pass Speed", "Shot Accuracy", "Shot Power", "Shot Technique",
        "Free Kick Accuracy", "Swerve", "Heading", "Jump", "Technique",
        "Aggression", "Mentality", "GK Skills", "Team Work"
    )

    private val specialAbilities = listOf(
        "Dribbling", "Tactical dribble", "Positioning", "Reaction", "Playmaking",
        "Passing", "Scoring", "1-1 Scoring", "Post player", "Lines",
        "Middle shooting", "Side", "Centre", "Penalties", "1-Touch pass",
        "Outside", "Marking", "Sliding", "Covering", "D-Line control",
        "Penalty stopper", "1-On-1 stopper", "Long throw"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val inkColor = ContextCompat.getColor(this, R.color.yellow_ink)
        val deepColor = ContextCompat.getColor(this, R.color.yellow_deep)
        val checkTint = ColorStateList.valueOf(deepColor)

        val etNationality = findViewById<EditText>(R.id.etNationality)
        val etAge = findViewById<EditText>(R.id.etAge)
        val etHeight = findViewById<EditText>(R.id.etHeight)
        val etWeight = findViewById<EditText>(R.id.etWeight)
        val spinnersContainer = findViewById<LinearLayout>(R.id.generalSpinnersContainer)
        val positionsContainer = findViewById<LinearLayout>(R.id.positionsContainer)
        val spRegisteredPosition = findViewById<Spinner>(R.id.spRegisteredPosition)
        val abilitiesContainer = findViewById<LinearLayout>(R.id.abilitiesContainer)
        val specialsContainer = findViewById<LinearLayout>(R.id.specialAbilitiesContainer)
        val btnClearAll = findViewById<Button>(R.id.btnClearAll)

        generalSelectFields.forEach { (label, options) ->
            val tv = TextView(this).apply {
                text = label
                setTextColor(inkColor)
                textSize = 13f
                setPadding(2, 10, 2, 4)
            }
            val sp = Spinner(this).apply {
                adapter = ArrayAdapter(
                    this@MainActivity,
                    android.R.layout.simple_spinner_dropdown_item,
                    options
                )
                background = ContextCompat.getDrawable(this@MainActivity, R.drawable.bg_yellow_input)
                minimumHeight = 120
                setPadding(24, 8, 24, 8)
            }
            spinnersContainer.addView(tv)
            spinnersContainer.addView(sp)
        }

        val positionChecks = mutableListOf<CheckBox>()
        positions.forEach { pos ->
            val cb = CheckBox(this).apply {
                text = pos
                setTextColor(inkColor)
                buttonTintList = checkTint
            }
            positionsContainer.addView(cb)
            positionChecks.add(cb)
        }

        spRegisteredPosition.adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            positions
        )

        val abilityInputs = mutableListOf<EditText>()
        abilityStats.forEach { statName ->
            val row = LinearLayout(this).apply {
                orientation = LinearLayout.HORIZONTAL
                gravity = Gravity.CENTER_VERTICAL
                setPadding(0, 5, 0, 5)
            }
            val tv = TextView(this).apply {
                text = statName
                setTextColor(inkColor)
                textSize = 14f
                layoutParams = LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f)
            }
            val et = EditText(this).apply {
                hint = ""
                inputType = InputType.TYPE_CLASS_NUMBER
                gravity = Gravity.CENTER
                setTextColor(inkColor)
                background = ContextCompat.getDrawable(this@MainActivity, R.drawable.bg_yellow_input)
                layoutParams = LinearLayout.LayoutParams(180, 110)
            }
            row.addView(tv)
            row.addView(et)
            abilitiesContainer.addView(row)
            abilityInputs.add(et)
        }

        val specialChecks = mutableListOf<CheckBox>()
        specialAbilities.forEach { ability ->
            val cb = CheckBox(this).apply {
                text = ability
                setTextColor(inkColor)
                buttonTintList = checkTint
            }
            specialsContainer.addView(cb)
            specialChecks.add(cb)
        }

        btnClearAll.setOnClickListener {
            etNationality.text.clear()
            etAge.text.clear()
            etHeight.text.clear()
            etWeight.text.clear()
            abilityInputs.forEach { it.text.clear() }
            positionChecks.forEach { it.isChecked = false }
            specialChecks.forEach { it.isChecked = false }
        }
    }
}
