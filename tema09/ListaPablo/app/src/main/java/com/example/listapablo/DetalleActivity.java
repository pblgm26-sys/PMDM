package com.example.listapablo;

import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.bumptech.glide.Glide;
import com.google.android.material.appbar.MaterialToolbar;

import org.json.JSONException;

public class DetalleActivity extends AppCompatActivity {

    public static final String EXTRA_ID = "id";
    private static final String URL_VER = "http://10.0.2.2/api/ver.php";

    private TextView txtTitulo, txtPlataforma, txtMensaje;
    private ImageView imgDetalle;
    private RequestQueue cola;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detalle);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.raiz), (v, insets) -> {
            Insets barras = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(barras.left, barras.top, barras.right, barras.bottom);
            return insets;
        });

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        txtTitulo = findViewById(R.id.txtTitulo);
        txtPlataforma = findViewById(R.id.txtPlataforma);
        txtMensaje = findViewById(R.id.txtMensaje);
        imgDetalle = findViewById(R.id.imgDetalle);

        cola = Volley.newRequestQueue(this);
        cargarDetalle();
    }

    private void cargarDetalle() {
        int id = getIntent().getIntExtra(EXTRA_ID, -1);
        String url = Uri.parse(URL_VER).buildUpon()
                .appendQueryParameter("id", String.valueOf(id))
                .build().toString();

        JsonObjectRequest peticion = new JsonObjectRequest(
                Request.Method.GET, url, null,
                respuesta -> {
                    try {
                        String titulo = respuesta.getString("titulo");
                        String plataforma = respuesta.getString("plataforma");
                        String imagen = respuesta.getString("imagen");

                        txtTitulo.setText(titulo);
                        txtPlataforma.setText(plataforma);
                        Glide.with(this).load(imagen).into(imgDetalle);
                        getSupportActionBar().setTitle(titulo);
                    } catch (JSONException e) {
                        Log.e("DetalleActivity", "JSON mal formado", e);
                    }
                },
                error -> {
                    Log.e("DetalleActivity", "Error al pedir el detalle", error);
                    txtMensaje.setVisibility(View.VISIBLE);
                    if (error.networkResponse != null && error.networkResponse.statusCode == 404) {
                        txtMensaje.setText("Este videojuego ya no está en el servidor");
                    } else {
                        txtMensaje.setText("No se ha podido conectar con el servidor");
                    }
                });
        cola.add(peticion);
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}