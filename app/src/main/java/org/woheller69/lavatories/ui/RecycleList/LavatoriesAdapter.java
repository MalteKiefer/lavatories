package org.woheller69.lavatories.ui.RecycleList;

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.core.content.res.ResourcesCompat;
import androidx.preference.PreferenceManager;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;

import android.content.SharedPreferences;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import org.woheller69.lavatories.R;
import org.woheller69.lavatories.database.Lavatory;

//**
// * Adapter for the lavatories list. Uses ListAdapter/DiffUtil so item changes are diffed
// * instead of triggering a full rebind.
// */
public class LavatoriesAdapter extends ListAdapter<Lavatory, LavatoriesAdapter.LavatoryViewHolder> {

    private final Context context;
    private int selected = -1;

    private static final DiffUtil.ItemCallback<Lavatory> DIFF = new DiffUtil.ItemCallback<Lavatory>() {
        @Override
        public boolean areItemsTheSame(@NonNull Lavatory a, @NonNull Lavatory b) {
            return a.getUuid().equals(b.getUuid());
        }

        @Override
        public boolean areContentsTheSame(@NonNull Lavatory a, @NonNull Lavatory b) {
            return a.getDistance() == b.getDistance()
                    && a.isWheelchair() == b.isWheelchair()
                    && a.isBabyChanging() == b.isBabyChanging()
                    && a.isPaid() == b.isPaid()
                    && a.getOperator().equals(b.getOperator())
                    && a.getOpeningHours().equals(b.getOpeningHours())
                    && a.getAddress1().equals(b.getAddress1());
        }
    };

    LavatoriesAdapter(Context context) {
        super(DIFF);
        this.context = context;
    }

    @NonNull
    @Override
    public LavatoryViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.list_item_lavatory, parent, false);
        return new LavatoryViewHolder(view);
    }

    @Override
    public void onBindViewHolder(LavatoryViewHolder holder, int position) {
        Lavatory lavatory = getItem(position);

        holder.dist.setText(lavatory.getDistance() + " km");
        SharedPreferences prefManager = PreferenceManager.getDefaultSharedPreferences(context);
        if (prefManager.getBoolean("pref_Debug", false)) {
            holder.address.setText(lavatory.getAddress1().toUpperCase() + "\nOSM_ID: " + lavatory.getUuid() + "\n" + (position + 1) + "/" + getItemCount());
        } else {
            holder.address.setText(lavatory.getAddress1().toUpperCase());
        }
        if (position == selected)
            holder.itemView.setBackground(ResourcesCompat.getDrawable(context.getResources(), R.drawable.rounded_highlight, context.getTheme()));
        else
            holder.itemView.setBackground(ResourcesCompat.getDrawable(context.getResources(), R.drawable.rounded_transparent, context.getTheme()));

        if (!lavatory.getOperator().trim().equals("")) {
            holder.operator.setText(lavatory.getOperator().toUpperCase());
            holder.operator.setVisibility(View.VISIBLE);
        } else holder.operator.setVisibility(View.GONE);

        if (!lavatory.getOpeningHours().trim().equals("")) {
            holder.openingHours.setText(lavatory.getOpeningHours());
            holder.openingHours.setVisibility(View.VISIBLE);
        } else holder.openingHours.setVisibility(View.GONE);

        if (!lavatory.isPaid()) holder.paid.setImageIcon(null);
        else holder.paid.setImageResource(R.drawable.ic_paid_black_24dp);
        if (!lavatory.isWheelchair()) holder.wheelchair.setImageIcon(null);
        else holder.wheelchair.setImageResource(R.drawable.ic_accessible_black_24dp);
        if (!lavatory.isBabyChanging()) holder.babyChanging.setImageIcon(null);
        else holder.babyChanging.setImageResource(R.drawable.ic_baby_changing_station_black_24dp);
    }

    public void setSelected(int position) {
        int oldSelected = selected;
        selected = position;
        notifyItemChanged(oldSelected);
        notifyItemChanged(selected);
    }

    public int getPosUUID(String id) {
        for (int i = 0; i < getItemCount(); i++) {
            if (getItem(i).getUuid().equals(id)) return i;
        }
        return 0;
    }

    class LavatoryViewHolder extends RecyclerView.ViewHolder {

        TextView operator;
        TextView openingHours;
        TextView dist;
        TextView address;
        ImageView wheelchair;
        ImageView babyChanging;
        ImageView paid;

        LavatoryViewHolder(View itemView) {
            super(itemView);

            openingHours = itemView.findViewById(R.id.lavatory_hours);
            operator = itemView.findViewById(R.id.lavatory_operator);
            dist = itemView.findViewById(R.id.lavatory_dist);
            address = itemView.findViewById(R.id.lavatory_address);
            wheelchair = itemView.findViewById(R.id.lavatory_wheelchair);
            babyChanging = itemView.findViewById(R.id.lavatory_baby_changing);
            paid = itemView.findViewById(R.id.lavatory_paid);
        }
    }
}
