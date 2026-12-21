
package com.example.androidversions;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import android.graphics.Color;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class AndroidVersionAdapter extends RecyclerView.Adapter<AndroidVersionAdapter.VersionViewHolder> {

    private List<AndroidVersion> versionList;

    public AndroidVersionAdapter(List<AndroidVersion> versionList) {
        this.versionList = versionList;
    }

    @NonNull
    @Override
    public VersionViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_android_version, parent, false);

        return new VersionViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull VersionViewHolder holder, int position) {

        AndroidVersion version = versionList.get(position);

        holder.image.setImageResource(version.getImageResId());
        holder.name.setText(version.getCodeName());
        holder.number.setText(version.getVersion());

        CardView card = (CardView) holder.itemView;

        if (position % 2 == 0) {
            card.setCardBackgroundColor(Color.WHITE);
        } else {
            card.setCardBackgroundColor(Color.rgb(232, 240, 245));
        }

        holder.itemView.setOnClickListener(v -> {
            String message = "You selected: "
                    + version.getCodeName()
                    + " (" + version.getVersion() + ")";

            Toast.makeText(v.getContext(), message, Toast.LENGTH_SHORT).show();
        });
    }

    @Override
    public int getItemCount() {
        return versionList.size();
    }

    static class VersionViewHolder extends RecyclerView.ViewHolder {

        ImageView image;
        TextView name;
        TextView number;

        public VersionViewHolder(@NonNull View itemView) {
            super(itemView);

            image = itemView.findViewById(R.id.versionImage);
            name = itemView.findViewById(R.id.codeName);
            number = itemView.findViewById(R.id.versionNumber);
        }
    }
}

