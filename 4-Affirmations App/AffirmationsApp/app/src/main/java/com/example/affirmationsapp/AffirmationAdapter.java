package com.example.affirmationsapp;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class AffirmationAdapter extends RecyclerView.Adapter<AffirmationAdapter.AffirmationViewHolder> {

    private final Context context;
    private final List<Affirmation> dataset;

    public AffirmationAdapter(Context context, List<Affirmation> dataset) {
        this.context = context;
        this.dataset = dataset;
    }

    @NonNull
    @Override
    public AffirmationViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View adapterLayout = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_affirmation, parent, false);
        return new AffirmationViewHolder(adapterLayout);
    }

    @Override
    public void onBindViewHolder(@NonNull AffirmationViewHolder holder, int position) {
        Affirmation item = dataset.get(position);
        holder.textView.setText(context.getString(item.getStringResourceId()));
        holder.imageView.setImageResource(item.getImageResourceId());
    }

    @Override
    public int getItemCount() {
        return dataset.size();
    }

    public static class AffirmationViewHolder extends RecyclerView.ViewHolder {
        public final ImageView imageView;
        public final TextView textView;

        public AffirmationViewHolder(@NonNull View itemView) {
            super(itemView);
            imageView = itemView.findViewById(R.id.affirmationImage);
            textView = itemView.findViewById(R.id.affirmationText);
        }
    }
}