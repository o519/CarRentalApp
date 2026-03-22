package com.example.financetracker.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.recyclerview.widget.RecyclerView;

import com.example.financetracker.AddDatabase;
import com.example.financetracker.TransactionsTable;
import com.example.financetracker.entities.TransactionsTable;
import com.example.financetracker.database.AddDatabase;
import com.example.financetracker.R;

import java.util.List;

public class TransactionAdapter extends RecyclerView.Adapter<TransactionAdapter.ViewHolder> {

    private List<TransactionsTable> transactions;
    private Context context;

    public TransactionAdapter(List<TransactionsTable> transactions, Context context) {
        this.transactions = transactions;
        this.context = context;
    }

    public void updateList(List<TransactionsTable> updated) {
        transactions = updated;
        notifyDataSetChanged();
    }

    @Override
    public TransactionAdapter.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_transaction, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(TransactionAdapter.ViewHolder holder, int position) {
        TransactionsTable t = transactions.get(position);
        holder.tvAmount.setText((t.type.equals("income") ? "+" : "-") + "$" + t.amount);
        holder.tvNote.setText(t.note != null ? t.note : "No note");
        holder.tvDate.setText(t.date);

        // Click listener
        holder.itemView.setOnClickListener(v -> Toast.makeText(context, "Clicked: " + t.note, Toast.LENGTH_SHORT).show());

        // Long click to delete
        holder.itemView.setOnLongClickListener(v -> {
            AddDatabase db = AddDatabase.getInstance(context);
            db.transactionDao().delete(t);
            transactions.remove(position);
            notifyItemRemoved(position);
            Toast.makeText(context, "Transaction deleted", Toast.LENGTH_SHORT).show();
            return true;
        });
    }

    @Override
    public int getItemCount() {
        return transactions.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvAmount, tvNote, tvDate;

        public ViewHolder(View itemView) {
            super(itemView);
            tvAmount = itemView.findViewById(R.id.tvItemAmount);
            tvNote = itemView.findViewById(R.id.tvItemNote);
            tvDate = itemView.findViewById(R.id.tvItemDate);
        }
    }
}