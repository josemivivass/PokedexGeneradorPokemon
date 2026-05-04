package ies.agora.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import ies.agora.R;
import ies.agora.model.Pokemon;

public class PokemonViewModel extends ViewModel {

    private final List<Pokemon> repository = new ArrayList<>();

    // LiveData para las listas
    private final MutableLiveData<List<Pokemon>> pokedexDisplayList = new MutableLiveData<>();
    private final MutableLiveData<List<Pokemon>> teamList = new MutableLiveData<>();

    // LiveData para el Generador
    private final MutableLiveData<Pokemon> generatedPokemon = new MutableLiveData<>();
    private final MutableLiveData<String> generatorMessage = new MutableLiveData<>();

    // LiveData para el Detalle
    private final MutableLiveData<Pokemon> selectedPokemon = new MutableLiveData<>();

    public PokemonViewModel() {
        loadData();
        filterPokedexByGeneration(1); //Pone la Gen 1 por defecto al abrir
        updateTeamList();
    }

    private void loadData() {
        //Kanto
        repository.add(new Pokemon(1, "Bulbasaur", R.drawable.bulbasaur, "Planta", "Veneno", "Lleva una semilla en el lomo desde que nace.", 1));
        repository.add(new Pokemon(2, "Ivysaur", R.drawable.ivysaur, "Planta", "Veneno", "La semilla del lomo ha crecido y se ha convertido en un capullo.", 1));
        repository.add(new Pokemon(3, "Venusaur", R.drawable.venusaur, "Planta", "Veneno", "La flor de su lomo libera un aroma que atrae a los Pokémon.", 1));
        repository.add(new Pokemon(4, "Charmander", R.drawable.charmander, "Fuego", null, "La llama de su cola indica su estado de salud y ánimo.", 1));
        repository.add(new Pokemon(5, "Charmeleon", R.drawable.charmeleon, "Fuego", null, "Es muy agresivo. Si se enfada, la llama de su cola se vuelve azulada.", 1));
        repository.add(new Pokemon(6, "Charizard", R.drawable.charizard, "Fuego", "Volador", "Escupe fuego capaz de derretir rocas. Causa incendios forestales.", 1));
        repository.add(new Pokemon(7, "Squirtle", R.drawable.squirtle, "Agua", null, "Su caparazón no solo le protege, también reduce la resistencia al agua.", 1));
        repository.add(new Pokemon(8, "Wartortle", R.drawable.wartortle, "Agua", null, "Mueve sus orejas y cola para mantener el equilibrio al nadar.", 1));
        repository.add(new Pokemon(9, "Blastoise", R.drawable.blastoise, "Agua", null, "Los cañones de su espalda disparan agua con fuerza para perforar acero.", 1));
        repository.add(new Pokemon(25, "Pikachu", R.drawable.pikachu, "Eléctrico", null, "Almacena electricidad en sus mejillas. Si se enfada, la descarga.", 1));
        repository.add(new Pokemon(74, "Geodude", R.drawable.geodude, "Roca", "Tierra", "Se confunde con una piedra. Usa sus fuertes brazos para escalar montañas.", 1));

        //Johto
        repository.add(new Pokemon(152, "Chikorita", R.drawable.chikorita, "Planta", null, "Al luchar, agita la hoja que tiene para mantener a raya al enemigo.", 2));
        repository.add(new Pokemon(155, "Cyndaquil", R.drawable.cyndaquil, "Fuego", null, "Es tímido, y siempre se enrosca como una pelota.", 2));
        repository.add(new Pokemon(158, "Totodile", R.drawable.totodile, "Agua", null, "A pesar de su pequeño cuerpo, sus mandíbulas son muy potentes.", 2));

        //Hoenn
        repository.add(new Pokemon(252, "Treecko", R.drawable.treecko, "Planta", null, "Tiene unos ganchos pequeños en las plantas de los pies para escalar.", 3));
        repository.add(new Pokemon(255, "Torchic", R.drawable.torchic, "Fuego", null, "Tiene una bolsa con fuego en su interior. Si lo abrazas, está caliente.", 3));
        repository.add(new Pokemon(258, "Mudkip", R.drawable.mudkip, "Agua", null, "La aleta que tiene en la cabeza actúa de radar.", 3));
    }

    //POKEDEX
    public LiveData<List<Pokemon>> getPokedexDisplayList() { return pokedexDisplayList; }

    public void filterPokedexByGeneration(int gen) {
        List<Pokemon> filtered = new ArrayList<>();
        for (Pokemon p : repository) {
            if (p.getGeneration() == gen) {
                filtered.add(p);
            }
        }
        pokedexDisplayList.setValue(filtered);
    }

    //EQUIPO
    public LiveData<List<Pokemon>> getTeamList() { return teamList; }

    public void removeFromTeam(Pokemon p) {
        p.setInTeam(false);
        updateTeamList();
    }

    private void updateTeamList() {
        List<Pokemon> team = new ArrayList<>();
        for (Pokemon p : repository) {
            if (p.isInTeam()) {
                team.add(p);
            }
        }
        teamList.setValue(team);
    }

    //GENERADOR
    public LiveData<Pokemon> getGeneratedPokemon() { return generatedPokemon; }
    public LiveData<String> getGeneratorMessage() { return generatorMessage; }

    public void generateRandomPokemon() {
        if (repository.isEmpty()) return;

        Random random = new Random();
        Pokemon p = repository.get(random.nextInt(repository.size()));

        generatedPokemon.setValue(p);

        if (p.isInTeam()) {
            generatorMessage.setValue("¡Ya tienes a " + p.getName() + " en tu equipo!");
        } else {
            p.setInTeam(true);
            updateTeamList();
            generatorMessage.setValue("¡" + p.getName() + " añadido a tu equipo!");
        }
    }

    //DETALLE
    public LiveData<Pokemon> getSelectedPokemon() {
        return selectedPokemon;
    }

    public void selectPokemon(Pokemon p) {
        selectedPokemon.setValue(p);
    }
}