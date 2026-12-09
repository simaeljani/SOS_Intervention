
package com.example.sosintervention;

import android.content.Intent;
import android.os.Bundle;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private ArrayList<Expert> listeExperts = new ArrayList<>();
    private ExpertAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // nchargiw liste fiha 12 expert
        chargerExperts();

        // norebtouu bin listeview wel adapter
        ListView listView = findViewById(R.id.maListView);

        adapter = new ExpertAdapter(this, R.layout.item_expert, listeExperts);
        listView.setAdapter(adapter);

        // les experts li metwafrin
        CheckBox checkBox = findViewById(R.id.checkBoxDispo);

        checkBox.setOnCheckedChangeListener(
                new CompoundButton.OnCheckedChangeListener() {
                    @Override
                    public void onCheckedChanged(
                            CompoundButton buttonView, boolean isChecked) {

                        // تحديث القائمة باستعمال نفس Adapter
                        adapter.filtrer(isChecked);
                    }
                }
        );

        // wa9et naamel click aala expert net3adew activity2
        listView.setOnItemClickListener((parent, view, position, id) -> {

            Expert expertClique = adapter.getItem(position);

            Intent intent = new Intent(MainActivity.this, DetailActivity.class);

            // nabaathou les infos mtaa el expert bel id SE
            intent.putExtra("SE_EXPERT_NOM", expertClique.getNom());
            intent.putExtra("SE_EXPERT_SPECIALITE", expertClique.getSpecialite());
            intent.putExtra("SE_EXPERT_TARIF", expertClique.getTarifHoraire());
            intent.putExtra("SE_EXPERT_TELEPHONE", expertClique.getTelephone());
            intent.putExtra("SE_EXPERT_EMAIL", expertClique.getEmail());
            intent.putExtra("SE_EXPERT_LAT", expertClique.getLatitude());
            intent.putExtra("SE_EXPERT_LNG", expertClique.getLongitude());
            intent.putExtra("SE_EXPERT_DISPONIBLE", expertClique.isEstDisponible());
            intent.putExtra("SE_EXPERT_ICONE", expertClique.getIconeResId());

            // nabaathou el position mtaa l'expert fel lista
            intent.putExtra("SE_POSITION", position + 1);
            intent.putExtra("SE_TOTAL", adapter.getCount());

            // tet7al activity2
            startActivity(intent);
        });
    }

    // 7adharna el lista li fiha 12 expert
    private void chargerExperts() {

        //
        int iconeBase = android.R.drawable.ic_menu_myplaces;

        listeExperts.add(new Expert("Ali Ben Salah", "Plombier", 45.0, "21612345678", "ali@mail.com", 36.8, 10.1, true, iconeBase));

        listeExperts.add(new Expert("Sami Trabelsi", "Serrurier", 60.0, "21698765432", "sami@mail.com", 36.8, 10.1, false, iconeBase));

        listeExperts.add(new Expert("Maha Hamdi", "Electricienne", 55.0, "21655555555", "maha@mail.com", 36.8, 10.1, true, iconeBase));

        listeExperts.add(new Expert("Karim Jaziri", "Telecom", 70.0, "21611111111", "karim@mail.com", 36.8, 10.1, false, iconeBase));

        listeExperts.add(new Expert("Nadia Ben Ali", "Reparation Cafe", 30.0, "21622222222", "nadia@mail.com", 36.8, 10.1, true, iconeBase));

        listeExperts.add(new Expert("Youssef K.", "Plombier", 40.0, "21633333333", "youssef@mail.com", 36.8, 10.1, false, iconeBase));

        listeExperts.add(new Expert("Amine B.", "Serrurier", 50.0, "21644444444", "amine@mail.com", 36.8, 10.1, true, iconeBase));

        listeExperts.add(new Expert("Leila M.", "Electricienne", 80.0, "21666666666", "leila@mail.com", 36.8, 10.1, false, iconeBase));

        listeExperts.add(new Expert("Hatem S.", "Telecom", 35.0, "21677777777", "hatem@mail.com", 36.8, 10.1, true, iconeBase));

        listeExperts.add(new Expert("Rania T.", "Reparation Cafe", 25.0, "21688888888", "rania@mail.com", 36.8, 10.1, true, iconeBase));

        listeExperts.add(new Expert("Fares L.", "Plombier", 48.0, "21699999999", "fares@mail.com", 36.8, 10.1, true, iconeBase));

        listeExperts.add(new Expert("Ines K.", "Serrurier", 52.0, "21600000000", "ines@mail.com", 36.8, 10.1, false, iconeBase));
    }
}
