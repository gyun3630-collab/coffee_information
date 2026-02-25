package org.techtown.project;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.YouTubePlayer;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.AbstractYouTubePlayerListener;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView;

import java.util.ArrayList;

public class youtube_adapter extends RecyclerView.Adapter<youtube_adapter.ViewHolder> {
    private ArrayList<youtube> mData;

    youtube_adapter(ArrayList<youtube> mData) {
        this.mData = mData;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        LayoutInflater inflater = LayoutInflater.from(parent.getContext());

        View itemView = inflater.inflate(R.layout.activity_youtube_adapter, parent, false);


        return new youtube_adapter.ViewHolder(itemView);
    }

    @SuppressLint("RecyclerView")
    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        youtube Data = mData.get(position);
        holder.setItem(Data);

    }


    public void addItem(youtube item) {
        mData.add(item);
    }

    public youtube getItem(int position) {
        return mData.get(position);
    }

    public void setItem(ArrayList<youtube> mData) {
        this.mData = mData;
    }

    @Override
    public int getItemCount() {
        return mData.size();
    }

    @Override
    public int getItemViewType(int position) {
        return position;
    }
    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView textView;
        YouTubePlayerView youTubePlayerView;
        String url;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            textView = itemView.findViewById(R.id.textView2);
            youTubePlayerView = itemView.findViewById(R.id.youtube_player);
            youTubePlayerView.addYouTubePlayerListener(new AbstractYouTubePlayerListener() {
                @Override
                public void onReady(@NonNull YouTubePlayer youTubePlayer) {
                    youTubePlayer.loadVideo(url, 0);
                }
            });
        }

        public void setItem(youtube item) {
            textView.setText(item.getName());
            url = item.getUrl();
            // You may want to update the video ID based on the item
        }
    }
}