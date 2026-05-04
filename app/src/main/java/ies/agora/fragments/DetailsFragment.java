package ies.agora.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import ies.agora.databinding.FragmentDetailBinding;
import ies.agora.viewmodel.PokemonViewModel;

public class DetailsFragment extends Fragment {

    private FragmentDetailBinding binding;
    private PokemonViewModel viewModel;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentDetailBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        //Obtenemos el ViewModel
        viewModel = new ViewModelProvider(requireActivity()).get(PokemonViewModel.class);

        //Miramos cuál es el Pokémon seleccionado
        viewModel.getGeneratedPokemon().observe(getViewLifecycleOwner(), pokemon -> {
        });

        viewModel.getSelectedPokemon().observe(getViewLifecycleOwner(), pokemon -> {
            if (pokemon != null) {
                //Pintamos la imagen
                binding.ivDetailImage.setImageResource(pokemon.getImageRes());

                //Pintamos textos
                binding.tvDetailNumber.setText("Nº " + pokemon.getId());
                binding.tvDetailName.setText(pokemon.getName());
                binding.tvDescription.setText(pokemon.getDescription());

                //Pintamos los tipos
                binding.tvType1.setText(pokemon.getType1());

                //El tipo 2 solo sale si no es NULL, no todos los bichos tienen dos tipos
                if (pokemon.getType2() != null && !pokemon.getType2().isEmpty()) {
                    binding.tvType2.setText(pokemon.getType2());
                    binding.tvType2.setVisibility(View.VISIBLE);
                } else {
                    binding.tvType2.setVisibility(View.GONE);
                }
            }
        });
    }
}