package com.unsoed.responsi1mobileh1d023098

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.unsoed.responsi1mobileh1d023098.data.ui.adapter.TeamAdapter
import com.unsoed.responsi1mobileh1d023098.data.ui.fragment.TeamFragment
import com.unsoed.responsi1mobileh1d023098.databinding.ActivityTeamBinding
import com.unsoed.responsi1mobileh1d023098.viewmodel.TeamViewModel

class TeamActivity : AppCompatActivity() {
    private lateinit var binding: ActivityTeamBinding
    private lateinit var viewModel: TeamViewModel
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityTeamBinding.inflate(layoutInflater)
        setContentView(binding.root)

        viewModel = ViewModelProvider(this)[TeamViewModel::class.java]

        val teamId = 107
        viewModel.loadTeam(teamId, "c82938d3fc7c4dce90efb23d71b8f092")

        binding.rvSquad.layoutManager = LinearLayoutManager(this)

        viewModel.teamData.observe(this) { team ->
            val adapter = TeamAdapter(team.squad) { player ->
                TeamFragment(
                    player.name,
                    player.dateOfBirth ?: "-",
                    player.nationality,
                    player.position ?: "-"
                ).show(
                    supportFragmentManager,
                    TeamFragment::class.java.simpleName
                )
            }
            binding.rvSquad.adapter = adapter
        }

        viewModel.error.observe(this) { error ->
            Toast.makeText(this, error, Toast.LENGTH_SHORT).show()
        }
    }
}