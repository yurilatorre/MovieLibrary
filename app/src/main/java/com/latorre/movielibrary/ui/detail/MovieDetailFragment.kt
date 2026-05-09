package com.latorre.movielibrary.ui.detail

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.latorre.movielibrary.R
import com.latorre.movielibrary.db.AppDatabase
import com.latorre.movielibrary.databinding.FragmentMovieDetailBinding
import com.latorre.movielibrary.repository.MovieRepository
import com.latorre.movielibrary.viewmodel.MovieViewModel
import com.latorre.movielibrary.viewmodel.MovieViewModelFactory

class MovieDetailFragment : Fragment() {

    private var _binding: FragmentMovieDetailBinding? = null
    private val binding get() = _binding!!

    private val viewModel: MovieViewModel by activityViewModels {
        val db = AppDatabase.getDatabase(requireContext())
        MovieViewModelFactory(MovieRepository(db.movieDao()))
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMovieDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Bundle manual (primera implementación)
        val movieId = arguments?.getInt("movieId", -1) ?: -1

        if (movieId != -1) {
            viewModel.loadMovie(movieId)
        }

        viewModel.selectedMovie.observe(viewLifecycleOwner) { movie ->
            movie ?: return@observe
            binding.tvTitle.text = movie.title
            binding.tvYear.text = "Año: ${movie.year}"
            binding.tvGenre.text = "Género: ${movie.genre}"
            binding.tvRating.text = "Rating: ${movie.rating}/10"
            binding.checkWatched.isChecked = movie.watched

            binding.checkWatched.setOnCheckedChangeListener { _, isChecked ->
                viewModel.update(movie.copy(watched = isChecked))
            }

            binding.btnEdit.setOnClickListener {
                val bundle = Bundle().apply { putInt("movieId", movie.id) }
                findNavController().navigate(R.id.action_detail_to_edit, bundle)
            }

            binding.btnDelete.setOnClickListener {
                viewModel.delete(movie)
                findNavController().popBackStack()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}