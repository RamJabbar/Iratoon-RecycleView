package com.example.iratoon_rv.adapter

import android.content.Intent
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

class AnimeTerbaruAdapter (private val AnimeTerbaruList: List<AnimeDetail>) :  RecyclerView.Adapter<AnimeTerbaruAdapter.ViewHolder>()
{
    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val episode = itemView.findViewById<TextView>(R.id.tvEps)
        val title = itemView.findViewById<TextView>(R.id.tvTitle)
        val rating = itemView.findViewById<TextView>(R.id.tvRating)
        val image = itemView.findViewById<ImageView>(R.id.imgViewTerbaru)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.list_animeterbaru, parent, false)
        return ViewHolder(view)
    }
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val AnimeTerbaru = AnimeTerbaruList[position]
        holder.title.text = AnimeTerbaru.title
        holder.episode.text = AnimeTerbaru.eps
        holder.rating.text = AnimeTerbaru.rating

        Glide.with(holder.itemView.context).clear(holder.image)

        Glide.with(holder.itemView.context)
            .load(AnimeTerbaru.img)
            .into(holder.image)

        holder.itemView.setOnClickListener {
            val context = holder.itemView.context
            val intent = Intent(context, AnimeDetailActivity::class.java)

            intent.putExtra("title", AnimeTerbaru.title)
            intent.putExtra("img", AnimeTerbaru.img)
            intent.putExtra("genre", AnimeTerbaru.genre)
            intent.putExtra("rating", AnimeTerbaru.rating)
            intent.putExtra("sinopsis", AnimeTerbaru.sinopsis)

            context.startActivity(intent)
        }

    }
    override fun getItemCount(): Int {
        return AnimeTerbaruList.size
    }
}




