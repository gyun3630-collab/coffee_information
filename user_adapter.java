package org.techtown.project;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import com.squareup.picasso.Picasso;

import java.util.ArrayList;

public class user_adapter extends RecyclerView.Adapter<user_adapter.ViewHolder>{

    private static ArrayList<user> mData;

    user_adapter(ArrayList<user> mData){
            this.mData=mData;
        }

@NonNull
@Override
    public user_adapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent,int viewType){

        LayoutInflater inflater=LayoutInflater.from(parent.getContext());

        View itemView=inflater.inflate(R.layout.activity_user_adapter,parent,false);


        return new user_adapter.ViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        user Data=mData.get(position);
        holder.setItem(Data);
    }




    public void addItem(user item){
            mData.add(item);
            }
    public user getItem(int position){
            return mData.get(position);
            }

    public void setItem(ArrayList<user> mData){
            this.mData=mData;
            }

    @Override
    public int getItemCount(){
            return mData.size();
            }

    @Override
    public int getItemViewType(int position){
            return position;
            }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView textView;
        TextView textView2;
        TextView textView3;
        ImageView imageView;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            textView3 = itemView.findViewById(R.id.date);
            textView = itemView.findViewById(R.id.userid);
            textView2 = itemView.findViewById(R.id.memo);
            imageView = itemView.findViewById(R.id.userimg);


        }


        public void setItem(user item) {
            textView.setText(item.getuserID());
            textView2.setText(item.getMemo());
            textView3.setText(item.getDate());
            String imageUrl = item.getUrl();

            // Download and set the image using Picasso with circular transformation
            Picasso.get()
                    .load(imageUrl)
                    .transform(new circle())
                    .into(imageView);

        }

    }
}


