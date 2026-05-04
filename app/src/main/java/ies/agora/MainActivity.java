package ies.agora;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;
import ies.agora.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setSupportActionBar(binding.toolbar);

        NavHostFragment navHostFragment = (NavHostFragment) getSupportFragmentManager()
                .findFragmentById(R.id.nav_host_fragment);

        if (navHostFragment != null) {
            NavController navController = navHostFragment.getNavController();

            //Definimos los destinos sin flecha de vuelta
            AppBarConfiguration appBarConfiguration = new AppBarConfiguration.Builder(
                    R.id.teamFragment,
                    R.id.pokedexFragment,
                    R.id.generatorFragment
            ).build();

            NavigationUI.setupActionBarWithNavController(this, navController, appBarConfiguration);
            //vincula el menú de abajo con el controlador para q se haga la navegación
            NavigationUI.setupWithNavController(binding.bottomNavigation, navController);
            //Quitamos el color gris por defecto de los botones
            binding.bottomNavigation.setItemIconTintList(null);
        }
    }

    @Override
    public boolean onSupportNavigateUp() {
        NavHostFragment navHostFragment = (NavHostFragment) getSupportFragmentManager().findFragmentById(R.id.nav_host_fragment);
        return navHostFragment.getNavController().navigateUp() || super.onSupportNavigateUp();
    }
}