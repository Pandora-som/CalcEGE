package com.example.calcege;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;
public class Adapter extends RecyclerView.Adapter<Holder> {
    Context context;
    List<DirectionItem> items;

    public Adapter(Context context, List<DirectionItem> items) {
        this.context = context;
        this.items = items;
    }

    @NonNull
    @Override
    public Holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new Holder(LayoutInflater.from(context).inflate(R.layout.items_activity, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull Holder holder, int position) {
        holder.directionName.setText(items.get(position).getDirection_name());

        holder.mathScore.setText(String.valueOf(items.get(position).getMath_score()));
        holder.rusScore.setText(String.valueOf(items.get(position).getRus_score()));
        holder.itScore.setText(String.valueOf(items.get(position).getIt_score()));
        holder.chemistryScore.setText(String.valueOf(items.get(position).getChemistry_score()));
        holder.socialScore.setText(String.valueOf(items.get(position).getSocial_score()));
        holder.physicsScore.setText(String.valueOf(items.get(position).getPhysics_score()));
        holder.foreignScore.setText(String.valueOf(items.get(position).getForeign_score()));
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

}
