package com.example.persona.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.persona.R;
import com.example.persona.models.LearningModule;
import com.google.android.material.button.MaterialButton;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class LearningAdapter extends RecyclerView.Adapter<LearningAdapter.ViewHolder> {

    public interface OnModuleActionListener {
        void onToggleComplete(LearningModule module);
    }

    private final List<LearningModule> items = new ArrayList<>();
    private final Set<String> completedIds = new HashSet<>();
    private final OnModuleActionListener listener;

    public LearningAdapter(OnModuleActionListener listener) {
        this.listener = listener;
    }

    public void submitData(List<LearningModule> newItems, Set<String> newCompletedIds) {
        items.clear();
        items.addAll(newItems);
        completedIds.clear();
        completedIds.addAll(newCompletedIds);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_learning, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        LearningModule module = items.get(position);
        boolean isDone = completedIds.contains(module.getId());

        holder.ivIcon.setImageResource(module.getIconRes());
        holder.tvTitle.setText(module.getTitle());
        holder.tvMeta.setText(holder.itemView.getContext().getString(
                R.string.format_role_era, module.getEra(), module.getDuration()
        ));
        holder.tvDesc.setText(module.getDescription());
        holder.btnToggle.setText(isDone ? R.string.action_completed : R.string.action_mark_complete);
        holder.btnToggle.setAlpha(isDone ? 0.72f : 1.0f);
        holder.btnToggle.setOnClickListener(v -> listener.onToggleComplete(module));
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        final ImageView ivIcon;
        final TextView tvTitle;
        final TextView tvMeta;
        final TextView tvDesc;
        final MaterialButton btnToggle;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            ivIcon = itemView.findViewById(R.id.iv_module_icon);
            tvTitle = itemView.findViewById(R.id.tv_module_title);
            tvMeta = itemView.findViewById(R.id.tv_module_meta);
            tvDesc = itemView.findViewById(R.id.tv_module_desc);
            btnToggle = itemView.findViewById(R.id.btn_toggle_complete);
        }
    }
}
