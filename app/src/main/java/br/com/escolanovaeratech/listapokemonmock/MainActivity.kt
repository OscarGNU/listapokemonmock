package br.com.escolanovaeratech.listapokemonmock

import android.os.Bundle
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updatePadding
import androidx.core.widget.doOnTextChanged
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

        applyWindowInsets(header)

        val adapter = PokemonAdapter { clickPokemon ->
            val intent = DetailActivity.createIntent(this, clickPokemon.id)
            startActivity(intent)
        }

        rvPokemon.adapter = adapter

        val pokemons = PokemonMock.pokemon

        adapter.submitList(pokemons)

        val editInputSearch = findViewById<EditText>(R.id.inputSearch)
        editInputSearch.doOnTextChanged { text, _, _, _ ->
                val filteredPokemon = if (text.isNullOrBlank() ){
                    PokemonMock.pokemon
                }else{
                    PokemonMock.pokemon.filter { pokemon ->
                        pokemon.name.contains(text, ignoreCase = true)
                }
        }
            adapter.submitList(filteredPokemon)

    }



    }

    private fun applyWindowInsets(header: ConstraintLayout) {
        val main = findViewById<ConstraintLayout>(R.id.main)
        ViewCompat.setOnApplyWindowInsetsListener(main) { view, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            val headerPadding = header.paddingTop

            view.updatePadding(
                top = headerPadding +  bars.top,
            )
            insets
        }
    }

}