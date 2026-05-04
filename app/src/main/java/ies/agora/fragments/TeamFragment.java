package ies.agora.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import ies.agora.R;
import ies.agora.adapter.PokemonAdapter;
import ies.agora.databinding.FragmentTeamBinding;
import ies.agora.viewmodel.PokemonViewModel;

public class TeamFragment extends Fragment {

    private FragmentTeamBinding binding;
    private PokemonViewModel viewModel;
    private PokemonAdapter adapter;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentTeamBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        viewModel = new ViewModelProvider(requireActivity()).get(PokemonViewModel.class);
        binding.recyclerViewTeam.setLayoutManager(new GridLayoutManager(getContext(), 2));

        adapter = new PokemonAdapter(null, pokemon -> {
            viewModel.selectPokemon(pokemon);
            Navigation.findNavController(view).navigate(R.id.action_global_detailsFragment);
        });
        binding.recyclerViewTeam.setAdapter(adapter);

        viewModel.getTeamList().observe(getViewLifecycleOwner(), pokemons -> {
            //Si la lista está vacía muestra "No tienes equipo"
            if (pokemons.isEmpty()) {
                binding.tvEmpty.setVisibility(View.VISIBLE);
                binding.recyclerViewTeam.setVisibility(View.GONE);
            } else {
                //Si hay datos, quito el aviso y pongo los q si están
                binding.tvEmpty.setVisibility(View.GONE);
                binding.recyclerViewTeam.setVisibility(View.VISIBLE);
                adapter.updateData(pokemons);
            }
        });

        //Arrastra para borrar del equipo
        new ItemTouchHelper(new ItemTouchHelper.SimpleCallback(0, ItemTouchHelper.LEFT | ItemTouchHelper.RIGHT) {
            @Override
            public boolean onMove(@NonNull RecyclerView r, @NonNull RecyclerView.ViewHolder v, @NonNull RecyclerView.ViewHolder t) { return false; }

            @Override
            public void onSwiped(@NonNull RecyclerView.ViewHolder viewHolder, int direction) {
                int position = viewHolder.getAdapterPosition();
                viewModel.removeFromTeam(adapter.getPokemonAt(position));
            }
        }).attachToRecyclerView(binding.recyclerViewTeam);
    }
}