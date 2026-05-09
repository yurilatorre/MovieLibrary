package com.latorre.movielibrary.ui.edit

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.latorre.movielibrary.db.AppDatabase
import com.latorre.movielibrary.databinding.FragmentMovieEditBinding
import com.latorre.movielibrary.model.Movie
import com.latorre.movielibrary.repository.MovieRepository
import com.latorre.movielibrary.viewmodel.MovieViewModel
import com.latorre.movielibrary.viewmodel.MovieViewModelFactory

class MovieEditFragment : Fragment() {

    private var _binding: FragmentMovieEditBinding? = null
    private val binding get() = _binding!!

    private val viewModel: MovieViewModel by activityViewModels {
        val db = AppDatabase.getDatabase(requireContext())
        MovieViewModelFactory(MovieRepository(db.movieDao()))
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMovieEditBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val movieId = arguments?.getInt("movieId", -1) ?: -1

        if (movieId != -1) {
            viewModel.loadMovie(movieId)
            viewModel.selectedMovie.observe(viewLifecycleOwner) { movie ->
                movie ?: return@observe
                binding.etTitle.setText(movie.title)
                binding.etYear.setText(movie.year.toString())
                binding.etGenre.setText(movie.genre)
                binding.etRating.setText(movie.rating.toString())

                // Estado
                when {
                    movie.watched -> binding.radioWatched.isChecked = true
                    movie.inProgress -> binding.radioInProgress.isChecked = true
                    else -> binding.radioPending.isChecked = true
                }

                // Categoría
                if (movie.category == "Serie") {
                    binding.radioSeries.isChecked = true
                } else {
                    binding.radioMovie.isChecked = true
                }
            }
        }

        binding.btnSave.setOnClickListener {
            val title = binding.etTitle.text.toString().trim()
            val yearStr = binding.etYear.text.toString().trim()
            val genre = binding.etGenre.text.toString().trim()
            val ratingStr = binding.etRating.text.toString().trim()

            if (title.isEmpty() || yearStr.isEmpty() ||
                genre.isEmpty() || ratingStr.isEmpty()) {
                Toast.makeText(
                    requireContext(),
                    "Completa todos los campos",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            val watched = binding.radioWatched.isChecked
            val inProgress = binding.radioInProgress.isChecked
            val category = if (binding.radioSeries.isChecked) "Serie" else "Película"

            val movie = Movie(
                id = if (movieId == -1) 0 else movieId,
                title = title,
                year = yearStr.toInt(),
                genre = genre,
                rating = ratingStr.toFloat(),
                watched = watched,
                inProgress = inProgress,
                category = category
            )

            if (movieId == -1) {
                viewModel.insert(movie)
                Toast.makeText(requireContext(), "Agregada correctamente", Toast.LENGTH_SHORT).show()
            } else {
                viewModel.update(movie)
                Toast.makeText(requireContext(), "Actualizada correctamente", Toast.LENGTH_SHORT).show()
            }

            findNavController().popBackStack()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}