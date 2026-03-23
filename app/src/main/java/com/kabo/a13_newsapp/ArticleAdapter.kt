package com.kabo.a13_newsapp

import android.app.Activity
import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.app.ShareCompat
import androidx.core.net.toUri
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions
import com.kabo.a13_newsapp.databinding.ListItemBinding

class ArticleAdapter(val activity: Activity, val articles: ArrayList<NewsArticletModel>) :
    RecyclerView.Adapter<ArticleAdapter.MVH>() {
    class MVH(val binding: ListItemBinding) : RecyclerView.ViewHolder(binding.root)


    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ArticleAdapter.MVH {

        val b = ListItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return MVH(b)
    }

    override fun onBindViewHolder(holder: ArticleAdapter.MVH, position: Int) {
        Glide.with(holder.binding.iv.context)
            .load(articles[position].urlToImage)
            .placeholder(R.drawable.elementorpng)
            .error(R.drawable.download)
            .transition(DrawableTransitionOptions.withCrossFade(1000))
            .into(holder.binding.iv)

        holder.binding.articleText.text = articles[position].title

        val url = articles[position].url
        holder.binding.articleContainer.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW, url.toUri())
            activity.startActivity(intent)
        }

        holder.binding.shareFab.setOnClickListener {
            ShareCompat
                .IntentBuilder(activity)
                .setType("text/plain")
                .setChooserTitle("Share article with")
                .setText(url)
                .startChooser()

        }

        holder.binding.articlePublisher.text = articles[position].source.name
    }

    override fun getItemCount() = articles.size
}

/*
Glide
            .with(this@MainActivity)
            .load(dog?.imageURL)
            .placeholder(R.drawable.ic_launcher_background)
            .error(Color.BLUE.toDrawable())
            .into(findViewById(R.id.dog_iv))*/