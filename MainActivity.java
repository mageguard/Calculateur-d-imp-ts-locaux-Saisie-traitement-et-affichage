package com.example.lab2;

import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText surfaceInput, piecesInput;
    private CheckBox piscineCheckbox;
    private TextView resultView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialisation des composants
        surfaceInput = findViewById(R.id.input_surface);
        piecesInput = findViewById(R.id.input_pieces);
        piscineCheckbox = findViewById(R.id.checkbox_piscine);
        resultView = findViewById(R.id.result);
        Button btnCalcul = findViewById(R.id.button_calcul);

        // Action au clic
        btnCalcul.setOnClickListener(v -> calculer());
    }

    private void calculer() {
        String sStr = surfaceInput.getText().toString().trim();
        String pStr = piecesInput.getText().toString().trim();

        // 1. Vérification anti-crash (champs vides)
        if (sStr.isEmpty() || pStr.isEmpty()) {
            Toast.makeText(this, "Erreur : Veuillez remplir tous les champs", Toast.LENGTH_SHORT).show();
            resultView.setText("Champs incomplets");
            resultView.setTextColor(Color.parseColor("#CF6679")); // Rose/Rouge pastel pour l'erreur
            return;
        }

        try {
            // 2. Récupération des données
            double surface = Double.parseDouble(sStr);
            int pieces = Integer.parseInt(pStr);
            boolean aPiscine = piscineCheckbox.isChecked();

            // 3. Logique de calcul (Exemple)
            // 2 DH par m² + 50 DH par pièce + 100 DH si piscine
            double total = (surface * 2) + (pieces * 50) + (aPiscine ? 100 : 0);

            // 4. Affichage du résultat avec couleur Turquoise chic
            resultView.setTextColor(Color.parseColor("#03DAC5"));
            resultView.setText(String.format("Impôt total : %.2f DH", total));

        } catch (NumberFormatException e) {
            resultView.setText("Format invalide");
            resultView.setTextColor(Color.parseColor("#CF6679"));
        }
    }
}