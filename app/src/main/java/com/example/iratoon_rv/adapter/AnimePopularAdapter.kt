package com.example.iratoon_rv.adapter

import android.content.Intent
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.iratoon_rv.AnimeDetailActivity
import com.example.iratoon_rv.R
import com.example.iratoon_rv.model.AnimeDetail

class AnimePopularAdapter (private val AnimePopularList: List<AnimeDetail>): RecyclerView.Adapter<AnimePopularAdapter.ViewHolder>()
{

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

        val title = itemView.findViewById<TextView>(R.id.tvTitle)
        val img = itemView.findViewById<ImageView>(R.id.imgViewPopular)
    }
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.list_animepopular, parent, false)
        return ViewHolder(view)
    }
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val AnimePopular = AnimePopularList[position]
            holder.title.text = AnimePopular.title

        Glide.with(holder.itemView.context).clear(holder.img)

            Glide.with(holder.itemView.context)
                .load(AnimePopular .img)
                .into(holder.img)
        holder.itemView.setOnClickListener {
            val context = holder.itemView.context
            val intent = Intent(context, AnimeDetailActivity::class.java)

            intent.putExtra("title", AnimePopular.title)
            intent.putExtra("img", AnimePopular.img)
            intent.putExtra("genre", AnimePopular.genre)
            intent.putExtra("rating", AnimePopular.rating)
            intent.putExtra("sinopsis", AnimePopular.sinopsis)

            context.startActivity(intent)

        }

        }

        override fun getItemCount(): Int {
            return AnimePopularList.size
        }
    }
