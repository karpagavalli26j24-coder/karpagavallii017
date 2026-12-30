package com.example.persona.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.persona.R;
import com.example.persona.models.TimelineEvent;

import java.util.ArrayList;
import java.util.List;

public class TimelineAdapter extends RecyclerView.Adapter<TimelineAdapter.ViewHolder> {

    private final List<TimelineEvent> events = new ArrayList<>();

    public void submitData(List<TimelineEvent> newEvents) {
        events.clear();
        events.addAll(newEvents);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_timeline_event, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        TimelineEvent event = events.get(position);
        holder.tvYear.setText(event.getYear());
        holder.tvTitle.setText(event.getTitle());
        holder.tvDesc.setText(event.getDescription());

        holder.lineTop.setVisibility(position == 0 ? View.INVISIBLE : View.VISIBLE);
        holder.lineBottom.setVisibility(position == events.size() - 1 ? View.INVISIBLE : View.VISIBLE);
    }

    @Override
    public int getItemCount() {
        return events.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        final View lineTop;
        final View lineBottom;
        final TextView tvYear;
        final TextView tvTitle;
        final TextView tvDesc;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            lineTop = itemView.findViewById(R.id.view_line_top);
            lineBottom = itemView.findViewById(R.id.view_line_bottom);
            tvYear = itemView.findViewById(R.id.tv_event_year);
            tvTitle = itemView.findViewById(R.id.tv_event_title);
            tvDesc = itemView.findViewById(R.id.tv_event_desc);
        }
    }
}
