package ies.agora.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import ies.agora.databinding.FragmentGeneratorBinding;
import ies.agora.viewmodel.PokemonViewModel;

public class GeneratorFragment extends Fragment {

    private FragmentGeneratorBinding binding;
    private PokemonViewModel viewModel;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentGeneratorBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        viewModel = new ViewModelProvider(requireActivity()).get(PokemonViewModel.class);

        //Cuando pulso el botón, le pido al ViewModel que elija uno al azar
        binding.btnGenerate.setOnClickListener(v -> viewModel.generateRandomPokemon());

        //Si es distino al q está lo pongo
        viewModel.getGeneratedPokemon().observe(getViewLifecycleOwner(), pokemon -> {
            if (pokemon != null) {
                //Pongo la foto y los datos del bicho en la pantalla
                binding.ivGenImage.setImageResource(pokemon.getImageRes());
                binding.tvGenName.setText(pokemon.getName());
                binding.tvGenNumber.setText("Nº " + pokemon.getId());
            }
        });

        //Mostrar mensaje de que se añadío al equipo
        viewModel.getGeneratorMessage().observe(getViewLifecycleOwner(), msg -> {
            binding.tvMessage.setText(msg);
        });
    }
}