package com.example.fastfoodorderapp;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.drawerlayout.widget.DrawerLayout;

import com.google.android.material.navigation.NavigationView;

public class MainActivity extends AppCompatActivity {

    int hamburguesa = 0, papas = 0, refresco = 0, helado = 0;

    TextView tvHamburguesa, tvPapas, tvRefresco, tvHelado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        DrawerLayout drawerLayout = findViewById(R.id.drawerLayout);
        NavigationView navView = findViewById(R.id.navView);

        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                this, drawerLayout, toolbar,
                R.string.open, R.string.close
        );
        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();

        //Drawer LOGS
        navView.setNavigationItemSelectedListener(item -> {
            int id = item.getItemId();

            if (id == R.id.nav_inicio) {
                Log.d("DRAWER", "Click en Inicio");
            } else if (id == R.id.nav_mis_pedidos) {
                Log.d("DRAWER", "Click en Mis pedidos");
            } else if (id == R.id.nav_ayuda) {
                Log.d("DRAWER", "Click en Ayuda");
            }

            drawerLayout.closeDrawers();
            return true;
        });

        //Referencias
        tvHamburguesa = findViewById(R.id.tvHamburguesa);
        tvPapas = findViewById(R.id.tvPapas);
        tvRefresco = findViewById(R.id.tvRefresco);
        tvHelado = findViewById(R.id.tvHelado);

        //RECIBIR RESET DESDE RESUMEN
        boolean reset = getIntent().getBooleanExtra("reset", false);

        if (reset) {
            hamburguesa = papas = refresco = helado = 0;

            tvHamburguesa.setText("0");
            tvPapas.setText("0");
            tvRefresco.setText("0");
            tvHelado.setText("0");

            Log.d("MAIN", "Pedido reseteado");
        }

        // 🔹 Botones
        findViewById(R.id.btnMasHamburguesa).setOnClickListener(v -> {
            hamburguesa++;
            tvHamburguesa.setText(String.valueOf(hamburguesa));
        });

        findViewById(R.id.btnMenosHamburguesa).setOnClickListener(v -> {
            if (hamburguesa > 0) hamburguesa--;
            tvHamburguesa.setText(String.valueOf(hamburguesa));
        });

        findViewById(R.id.btnMasPapas).setOnClickListener(v -> {
            papas++;
            tvPapas.setText(String.valueOf(papas));
        });

        findViewById(R.id.btnMenosPapas).setOnClickListener(v -> {
            if (papas > 0) papas--;
            tvPapas.setText(String.valueOf(papas));
        });

        findViewById(R.id.btnMasRefresco).setOnClickListener(v -> {
            refresco++;
            tvRefresco.setText(String.valueOf(refresco));
        });

        findViewById(R.id.btnMenosRefresco).setOnClickListener(v -> {
            if (refresco > 0) refresco--;
            tvRefresco.setText(String.valueOf(refresco));
        });

        findViewById(R.id.btnMasHelado).setOnClickListener(v -> {
            helado++;
            tvHelado.setText(String.valueOf(helado));
        });

        findViewById(R.id.btnMenosHelado).setOnClickListener(v -> {
            if (helado > 0) helado--;
            tvHelado.setText(String.valueOf(helado));
        });

        // 🔹 Carrito
        findViewById(R.id.fabCarrito).setOnClickListener(v -> {

            Log.d("CARRITO", "Click en carrito");

            if (hamburguesa == 0 && papas == 0 && refresco == 0 && helado == 0) {
                Toast.makeText(this, "Agrega algo al pedido", Toast.LENGTH_SHORT).show();
                return;
            }

            String pedido = "Tu pedido:\n\n";

            if (hamburguesa > 0) pedido += "🍔 Hamburguesa x" + hamburguesa + "\n";
            if (papas > 0) pedido += "🍟 Papas x" + papas + "\n";
            if (refresco > 0) pedido += "🥤 Refresco x" + refresco + "\n";
            if (helado > 0) pedido += "🍦 Helado x" + helado + "\n";

            Intent intent = new Intent(this, ResumenPedidoActivity.class);
            intent.putExtra("pedido_resumen", pedido);
            startActivity(intent);
        });
    }

    //MENÚ SUPERIOR
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.action_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        int id = item.getItemId();

        if (id == R.id.action_buscar) {
            Log.d("MENU", "Click en Buscar");
            return true;
        }

        else if (id == R.id.action_configuración) {
            Log.d("MENU", "Click en Configuración");
            return true;
        }

        if (id == R.id.action_cancelar) {
            Log.d("MENU", "Click en Cancelar pedido");
            return true;

        } else if (id == R.id.action_reenviar) {
            Log.d("MENU", "Click en Reenviar pedido");
            return true;

        } else if (id == R.id.action_modificar) {
            Log.d("MENU", "Click en Modificar pedido");
            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}