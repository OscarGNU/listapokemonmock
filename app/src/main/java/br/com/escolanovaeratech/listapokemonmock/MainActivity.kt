package br.com.escolanovaeratech.listapokemonmock

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updatePadding
import androidx.recyclerview.widget.RecyclerView
import br.com.escolanovaeratech.listapokemonmock.adapter.PokemonAdapter
import br.com.escolanovaeratech.listapokemonmock.data.PokemonMock

class MainActivity : AppCompatActivity() {


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)


        val rvPokemon = findViewById<RecyclerView>(R.id.rvPokemon)
        val header = findViewById<ConstraintLayout>(R.id.header)

        applayWindowInsets(header, rvPokemon)

        val adapter = PokemonAdapter { clickPokemon ->
            val intent = DetailActivity.createIntent(this, clickPokemon.id)
            startActivity(intent)
        }

        rvPokemon.adapter = adapter

        val pokemons = PokemonMock.pokemon

        adapter.submitList(pokemons)

    }

       private  fun applayWindowInsets(header: ConstraintLayout, recyclerView: RecyclerView) {
           ViewCompat.setOnApplyWindowInsetsListener(header) { view, insets ->
               val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
               val headerPadding = header.paddingTop
               val recyclerViewPadding = recyclerView.paddingBottom
               view.updatePadding(
                   top = headerPadding + recyclerView.paddingTop + bars.top,
                   bottom = recyclerViewPadding + recyclerView.paddingBottom + bars.bottom
               )

               insets
            }
       }
    }
