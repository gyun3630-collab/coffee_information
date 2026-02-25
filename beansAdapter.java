    package org.techtown.project;


    import android.annotation.SuppressLint;
    import android.content.Context;
    import android.content.Intent;
    import android.util.SparseBooleanArray;
    import android.view.LayoutInflater;
    import android.view.View;
    import android.view.ViewGroup;
    import android.widget.ImageView;
    import android.widget.TextView;

    import androidx.annotation.NonNull;
    import androidx.recyclerview.widget.RecyclerView;

    import com.squareup.picasso.Picasso;

    import java.util.ArrayList;

    public class beansAdapter extends RecyclerView.Adapter<beansAdapter.ViewHolder> {


        private static ArrayList<beans> mData;

        beansAdapter(ArrayList<beans> mData){
            this.mData = mData;
        }

        @NonNull
        @Override
        public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

            LayoutInflater inflater = LayoutInflater.from(parent.getContext());

            View itemView = inflater.inflate(R.layout.coffee_beans_layout, parent, false);


            return new ViewHolder(itemView);
        }

        @SuppressLint("RecyclerView")
        @Override
        public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
            beans Data = mData.get(position);
            holder.setItem(Data);

        }



        public void addItem(beans item){
            mData.add(item);
        }
        public beans getItem(int position) {
            return mData.get(position);
        }

        public void setItem(ArrayList<beans> mData) {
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

            public ViewHolder(@NonNull View itemView)  {
                super(itemView);

                textView = itemView.findViewById(R.id.text2);
                textView2 = itemView.findViewById(R.id.text);
                imageView = itemView.findViewById(R.id.imagess);
                itemView.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        int position = getAdapterPosition();
                        if (position != RecyclerView.NO_POSITION) {

                            openItemActivity(view.getContext(), mData.get(position).name, mData.get(position).country,mData.get(position).url, mData.get(position).momo);
                        }
                    }
                });
            }

            private void openItemActivity(Context context, String name, String country, String url, String memo) {
                Intent intent = new Intent(context, MainActivity2.class);
                intent.putExtra("원두명", name);
                intent.putExtra("나라", country);
                intent.putExtra("url", url);
                intent.putExtra("설명", memo);
                context.startActivity(intent);
            }

            public void setItem(beans item){
                textView.setText(item.getCountry());
                textView2.setText(item.getName());
                String imageUrl = item.getUrl();

                // Download and set the image using Picasso with circular transformation
                Picasso.get()
                        .load(imageUrl)
                        .transform(new circle())
                        .into(imageView);

            }

        }
    }
