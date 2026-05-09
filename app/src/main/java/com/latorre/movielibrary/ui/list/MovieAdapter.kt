package com.latorre.movielibrary.ui.list

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.latorre.movielibrary.databinding.ItemMovieBinding
import com.latorre.movielibrary.model.Movie

class MovieAdapter(
    private val onMovieClick: (Movie) -> Unit
) : ListAdapter<Movie, MovieAdapter.MovieViewHolder>(DiffCallback()) {

    inner class MovieViewHolder(private val binding: ItemMovieBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(movie: Movie) {
            binding.tvTitle.text = movie.title
            binding.tvYear.text = "${movie.year} · ★ ${movie.rating}/10"
            binding.tvGenre.text = "${movie.category} · ${movie.genre}"

            when {
                movie.watched -> {
                    binding.tvWatched.text = "Vista"
                    binding.tvWatched.setTextColor(
                        android.graphics.Color.parseColor("#2E7D32"))
                }
                movie.inProgress -> {
                    binding.tvWatched.text = "En curso"
                    binding.tvWatched.setTextColor(
                        android.graphics.Color.parseColor("#1565C0"))
                }
                else -> {
                    binding.tvWatched.text = "Pendiente"
                    binding.tvWatched.setTextColor(
                        android.graphics.Color.parseColor("#E65100"))
                }
            }

            binding.root.setOnClickListener { onMovieClick(movie) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MovieViewHolder {
        val binding = ItemMovieBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return MovieViewHolder(binding)
    }

    override fun onBindViewHolder(holder: MovieViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class DiffCallback : DiffUtil.ItemCallback<Movie>() {
        override fun areItemsTheSame(oldItem: Movie, newItem: Movie) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Movie, newItem: Movie) = oldItem == newItem
    }
}