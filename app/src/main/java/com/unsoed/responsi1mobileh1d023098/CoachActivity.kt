package com.unsoed.responsi1mobileh1d023098

import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import com.unsoed.responsi1mobileh1d023098.databinding.ActivityCoachBinding
import com.unsoed.responsi1mobileh1d023098.databinding.ActivityMainBinding
import com.unsoed.responsi1mobileh1d023098.viewmodel.TeamViewModel

class CoachActivity : AppCompatActivity() {
    private lateinit var binding: ActivityCoachBinding
    private lateinit var viewModel: TeamViewModel
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCoachBinding.inflate(layoutInflater)
        setContentView(binding.root)

        viewModel = ViewModelProvider(this)[TeamViewModel::class.java]

        binding.layoutCoach.visibility = View.GONE

        val teamId = 107
        viewModel.loadTeam(107, "c82938d3fc7c4dce90efb23d71b8f092")

        viewModel.teamData.observe(this) { teamData ->
            if (teamData != null && teamData.coach != null) {
                val coach = teamData.coach
                binding.tvName.text = coach.name ?: "Unknown"
                binding.tvBirth.text = coach.dateOfBirth ?: "-"
                binding.tvNationality.text = coach.nationality ?: "-"
                binding.layoutCoach.visibility = View.VISIBLE
            } else {
                binding.tvName.text = "Data tidak tersedia"
                binding.tvBirth.text = "-"
                binding.tvNationality.text = "-"
                binding.layoutCoach.visibility = View.VISIBLE
            }
        }

        viewModel.error.observe(this) { errorMessage ->
            binding.tvName.text = errorMessage
        }
    }
}