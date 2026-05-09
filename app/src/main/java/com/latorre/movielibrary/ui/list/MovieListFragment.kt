package com.latorre.movielibrary.ui.list

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.latorre.movielibrary.R
import com.latorre.movielibrary.db.AppDatabase
import com.latorre.movielibrary.databinding.FragmentMovieListBinding
import com.latorre.movielibrary.repository.MovieRepository
import com.latorre.movielibrary.viewmodel.MovieViewModel
import com.latorre.movielibrary.viewmodel.MovieViewModelFactory

class MovieListFragment : Fragment() {

    private var _binding: FragmentMovieListBinding? = null
    private val binding get() = _binding!!

    private val viewModel: MovieViewModel by activityViewModels {
        val db = AppDatabase.getDatabase(requireContext())
        MovieViewModelFactory(MovieRepository(db.movieDao()))
    }

    private lateinit var adapter: MovieAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMovieListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = MovieAdapter { movie ->
            val bundle = Bundle().apply { putInt("movieId", movie.id) }
            findNavController().navigate(R.id.action_list_to_detail, bundle)
        }

        binding.recyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerView.adapter = adapter

        viewModel.movies.observe(viewLifecycleOwner) { movies ->
            adapter.submitList(movies)
            binding.tvEmpty.visibility =
                if (movies.isEmpty()) View.VISIBLE else View.GONE
        }

        binding.fab.setOnClickListener {
            val bundle = Bundle().apply { putInt("movieId", -1) }
            findNavController().navigate(R.id.action_list_to_edit, bundle)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}