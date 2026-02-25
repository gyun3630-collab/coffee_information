package org.techtown.project;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.squareup.picasso.Picasso;

import java.util.ArrayList;

public class Community_Adapter extends RecyclerView.Adapter<Community_Adapter.ViewHolder> {

    private static ArrayList<Community> mData;

    Community_Adapter(ArrayList<Community> mData){
        this.mData = mData;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        LayoutInflater inflater = LayoutInflater.from(parent.getContext());

        View itemView = inflater.inflate(R.layout.community_adapter, parent, false);


        return new ViewHolder(itemView);
    }

    @SuppressLint("RecyclerView")
    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Community Data = mData.get(position);
        holder.setItem(Data);

    }



    public void addItem(Community item){
        mData.add(item);
    }
    public Community getItem(int position) {
        return mData.get(position);
    }

    public void setItem(ArrayList<Community> mData) {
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

    static class ViewHolder extends RecyclerView.ViewHolder{
        TextView textView;
        TextView textView2;
        ImageView imageView;
        TextView textView3;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            textView = itemView.findViewById(R.id.text_com1);
            textView2 = itemView.findViewById(R.id.text_com2);
            textView3 = itemView.findViewById(R.id.text_com3);
            imageView = itemView.findViewById(R.id.community_image);
            itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    int position = getAdapterPosition();
                    if (position != RecyclerView.NO_POSITION) {

                        openItemActivity(view.getContext(), mData.get(position).name, mData.get(position).local,mData.get(position).url, mData.get(position).keyword, mData.get(position).ld, mData.get(position).rd);
                    }
                }
            });
        }

        private void openItemActivity(Context context, String name, String local, String url, String memo, String ld, String rd) {
            Intent intent = new Intent(context, community_sub_Activity.class);
            intent.putExtra("제목", name);
            intent.putExtra("주소", local);
            intent.putExtra("url", url);
            intent.putExtra("키워드", memo);
            intent.putExtra("경도", ld);
            intent.putExtra("위도", rd);
            context.startActivity(intent);
        }
        public void setItem(Community item){
            textView.setText(item.getName());
            textView2.setText(item.getLocal());
            textView3.setText(item.getKeyword());
            String imageUrl = item.getUrl();

            // Download and set the image using Picasso with circular transformation
            Picasso.get()
                    .load(imageUrl)
                    .into(imageView);

        }

    }
}

