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
import com.google.android.material.tabs.TabLayout;
import ies.agora.R;
import ies.agora.adapter.PokemonAdapter;
import ies.agora.databinding.FragmentPokedexBinding;
import ies.agora.viewmodel.PokemonViewModel;

public class PokedexFragment extends Fragment {

    private FragmentPokedexBinding binding;
    private PokemonViewModel viewModel;
    private PokemonAdapter adapter;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentPokedexBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        viewModel = new ViewModelProvider(requireActivity()).get(PokemonViewModel.class);
        binding.recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 2));

        adapter = new PokemonAdapter(null, pokemon -> {
            viewModel.selectPokemon(pokemon);
            Navigation.findNavController(view).navigate(R.id.action_global_detailsFragment);
        });
        binding.recyclerView.setAdapter(adapter);

        //Observamos la lista filtrada
        viewModel.getPokedexDisplayList().observe(getViewLifecycleOwner(), pokemons -> {
            adapter.updateData(pokemons);
        });

        //Listener de las pestañas
        binding.tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                //Gen 1 es index 0, por eso suma 1
                viewModel.filterPokedexByGeneration(tab.getPosition() + 1);
            }
            @Override public void onTabUnselected(TabLayout.Tab tab) {}
            @Override public void onTabReselected(TabLayout.Tab tab) {}
        });
    }
}