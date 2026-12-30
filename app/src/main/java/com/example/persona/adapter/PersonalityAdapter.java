package com.example.persona.adapter;

import android.content.res.ColorStateList;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.example.persona.R;
import com.example.persona.models.Personality;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class PersonalityAdapter extends RecyclerView.Adapter<PersonalityAdapter.ViewHolder> {

    public interface OnPersonalityActionListener {
        void onFavoriteClicked(Personality personality);
        void onCardClicked(Personality personality);
    }

    private final List<Personality> items = new ArrayList<>();
    private final Set<String> favoriteIds = new HashSet<>();
    private final OnPersonalityActionListener listener;

    public PersonalityAdapter(OnPersonalityActionListener listener) {
        this.listener = listener;
    }

    public void submitData(List<Personality> newItems, Set<String> newFavoriteIds) {
        items.clear();
        items.addAll(newItems);
        favoriteIds.clear();
        favoriteIds.addAll(newFavoriteIds);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_personality, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Personality item = items.get(position);
        boolean isFav = favoriteIds.contains(item.getId());

        holder.tvInitials.setText(item.getInitials());
        int tintColor = ContextCompat.getColor(holder.itemView.getContext(), item.getBadgeColorRes());
        holder.tvInitials.setBackgroundTintList(ColorStateList.valueOf(tintColor));

        holder.tvName.setText(item.getName());
        holder.tvRoleEra.setText(holder.itemView.getContext().getString(
                R.string.format_role_era, item.getRole(), item.getEra()
        ));
        holder.tvSummary.setText(item.getSummary());
        holder.tvCategoryTag.setText(item.getCategory());

        holder.btnFavorite.setImageResource(
                isFav ? R.drawable.ic_favorite_filled : R.drawable.ic_favorite_outline
        );
        holder.btnFavorite.setOnClickListener(v -> listener.onFavoriteClicked(item));
        holder.itemView.setOnClickListener(v -> listener.onCardClicked(item));
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        final TextView tvInitials;
        final TextView tvName;
        final TextView tvRoleEra;
        final TextView tvSummary;
        final TextView tvCategoryTag;
        final ImageButton btnFavorite;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvInitials = itemView.findViewById(R.id.tv_initials);
            tvName = itemView.findViewById(R.id.tv_name);
            tvRoleEra = itemView.findViewById(R.id.tv_role_era);
            tvSummary = itemView.findViewById(R.id.tv_summary);
            tvCategoryTag = itemView.findViewById(R.id.tv_category_tag);
            btnFavorite = itemView.findViewById(R.id.btn_favorite);
        }
    }
}
