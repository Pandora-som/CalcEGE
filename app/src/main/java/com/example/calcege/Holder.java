package com.example.calcege;

import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
public class Holder extends RecyclerView.ViewHolder{
    TextView directionName, mathScore, rusScore, itScore, chemistryScore, socialScore, physicsScore, foreignScore;
    public Holder(@NonNull View itemView) {
        super(itemView);

        directionName = itemView.findViewById(R.id.directionName);

        mathScore = itemView.findViewById(R.id.mathScore);
        rusScore = itemView.findViewById(R.id.rusScore);
        itScore = itemView.findViewById(R.id.itScore);
        chemistryScore = itemView.findViewById(R.id.chemistryScore);
        socialScore = itemView.findViewById(R.id.socialScore);
        physicsScore = itemView.findViewById(R.id.physicsScore);
        foreignScore = itemView.findViewById(R.id.foreignScore);
    }
}
