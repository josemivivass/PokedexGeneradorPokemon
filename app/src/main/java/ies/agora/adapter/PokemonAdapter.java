package ies.agora.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import ies.agora.databinding.ItemPokemonBinding;
import ies.agora.model.Pokemon;

public class PokemonAdapter extends RecyclerView.Adapter<PokemonAdapter.PokemonViewHolder> {

    private List<Pokemon> pokemonList;
    private final OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(Pokemon pokemon);
    }

    public PokemonAdapter(List<Pokemon> pokemonList, OnItemClickListener listener) {
        this.pokemonList = pokemonList;
        this.listener = listener;
    }

    public void updateData(List<Pokemon> newList) {
        this.pokemonList = newList;
        notifyDataSetChanged();
    }

    public Pokemon getPokemonAt(int position) {
        return pokemonList.get(position);
    }

    @NonNull
    @Override
    public PokemonViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemPokemonBinding binding = ItemPokemonBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        return new PokemonViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull PokemonViewHolder holder, int position) {
        holder.bind(pokemonList.get(position), listener);
    }

    @Override
    public int getItemCount() {
        return pokemonList != null ? pokemonList.size() : 0;
    }

    static class PokemonViewHolder extends RecyclerView.ViewHolder {
        private final ItemPokemonBinding binding;

        public PokemonViewHolder(ItemPokemonBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        public void bind(Pokemon pokemon, OnItemClickListener listener) {
            binding.tvPokemonName.setText(pokemon.getName());
            binding.tvPokemonNumber.setText("Nº " + pokemon.getId());
            binding.ivPokemonImage.setImageResource(pokemon.getImageRes());

            itemView.setOnClickListener(v -> listener.onItemClick(pokemon));
        }
    }
}