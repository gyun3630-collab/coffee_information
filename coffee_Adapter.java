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
public class coffee_Adapter extends RecyclerView.Adapter<coffee_Adapter.ViewHolder> {

    private static ArrayList<coffee> mData;

    coffee_Adapter(ArrayList<coffee> mData) {
        this.mData = mData;
    }


    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(parent.getContext());
        View itemView = inflater.inflate(R.layout.coffee_adapter_layout, parent, false);
        return new ViewHolder(itemView);
    }

    @SuppressLint("RecyclerView")
    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        coffee Data = mData.get(position);
        holder.setItem(Data);

    }

    public void addItem(coffee item) {
        mData.add(item);
    }

    public coffee getItem(int position) {
        return mData.get(position);
    }

    public void setItem(ArrayList<coffee> mData) {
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
        TextView textView1;
        TextView textView2;
        ImageView imageView;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            textView = itemView.findViewById(R.id.text);
            textView1 = itemView.findViewById(R.id.text1);
            textView2 = itemView.findViewById(R.id.text2);
            imageView = itemView.findViewById(R.id.imagess);

            itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    int position = getAdapterPosition();
                    if (position != RecyclerView.NO_POSITION) {

                        openItemActivity(view.getContext(), mData.get(position).coffeename,
                                mData.get(position).engname,
                                mData.get(position).url,
                                mData.get(position).explanation,
                                mData.get(position).exmemo,
                                mData.get(position).youtube,
                                mData.get(position).re);
                    }
                }
            });
        }

        private void openItemActivity(Context context, String name, String country, String url, String memo, String exmemo, String youtube, String re) {
            Intent intent = new Intent(context, coffee_sub_activity.class);
            intent.putExtra("커피", name);
            intent.putExtra("영어 커피", country);
            intent.putExtra("url", url);
            intent.putExtra("간략 설명", memo);
            intent.putExtra("설명", exmemo);
            intent.putExtra("유튜브", youtube);
            intent.putExtra("레시피", re);
            context.startActivity(intent);
        }
        public void setItem(coffee item) {
            textView.setText(item.getCoffeename());
            textView1.setText(item.getEngname());
            textView2.setText(item.getExplanation());
            String imageUrl = item.getUrl();
            int targetWidth = 300;
            int targetHeight = 300;
            Picasso.get()
                    .load(imageUrl)
                    .resize(targetWidth, targetHeight)
                    .centerCrop()
                    .into(imageView);
        }
    }
}