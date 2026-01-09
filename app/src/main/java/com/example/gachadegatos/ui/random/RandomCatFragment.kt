package com.example.gachadegatos.ui.random

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.gachadegatos.R
import androidx.fragment.app.viewModels
import android.widget.Button
import android.widget.ImageView
import androidx.lifecycle.lifecycleScope
import com.bumptech.glide.Glide
import kotlinx.coroutines.launch
import android.widget.Toast

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [RandomCatFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class RandomCatFragment : Fragment(R.layout.fragment_random_cat) {

    private val viewModel: RandomCatViewModel by viewModels()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val imgCat = view.findViewById<ImageView>(R.id.imgCat)
        val btnRoll = view.findViewById<Button>(R.id.btnRoll)
        val btnFavorite = view.findViewById<Button>(R.id.btnFavorite)

        btnRoll.setOnClickListener {
            viewModel.loadRandomCat()
        }

        btnFavorite.setOnClickListener {
            viewModel.favoriteCurrentCat()
            Toast.makeText(
                requireContext(),
                "Gato favoritado",
                Toast.LENGTH_SHORT
            ).show()
        }

        lifecycleScope.launch {
            viewModel.cat.collect { cat ->
                cat?.let {
                    Glide.with(requireContext())
                        .load(it.url)
                        .into(imgCat)
                }
            }
        }
    }
}