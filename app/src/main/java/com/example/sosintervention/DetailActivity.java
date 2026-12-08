
package com.example.sosintervention;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import java.util.Locale;

// ١) النشاط الثاني المسؤول عن عرض تفاصيل الخبير
public class DetailActivity extends Activity {

    private String nom;
    private String specialite;
    private String telephone;
    private String email;

    private double tarif;
    private double latitude;
    private double longitude;

    private boolean disponible;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // ٢) ربط النشاط بواجهة XML
        setContentView(R.layout.activity_detail);

        // ٣) استقبال البيانات المرسلة من MainActivity
        Intent source = getIntent();

        nom = source.getStringExtra("MC_EXPERT_NOM");
        specialite = source.getStringExtra("MC_EXPERT_SPECIALITE");
        tarif = source.getDoubleExtra("MC_EXPERT_TARIF", 0);
        telephone = source.getStringExtra("MC_EXPERT_TELEPHONE");
        email = source.getStringExtra("MC_EXPERT_EMAIL");

        latitude = source.getDoubleExtra("MC_EXPERT_LATITUDE", 0);
        longitude = source.getDoubleExtra("MC_EXPERT_LONGITUDE", 0);

        disponible = source.getBooleanExtra(
                "MC_EXPERT_DISPONIBLE", false
        );

        int icone = source.getIntExtra("MC_EXPERT_ICONE", 0);

        int position = source.getIntExtra(
                "MC_EXPERT_POSITION", 1
        );

        int total = source.getIntExtra(
                "MC_EXPERT_TOTAL", 1
        );

        // ٤) ربط عناصر الواجهة
        ImageView image = findViewById(R.id.detailIcone);
        TextView nomView = findViewById(R.id.detailNom);
        TextView rangView = findViewById(R.id.detailRang);
        TextView infosView = findViewById(R.id.detailInfos);

        // ٥) عرض صورة واسم الخبير
        if (icone != 0) {
            image.setImageResource(icone);
        }

        nomView.setText(nom != null ? nom : "Expert inconnu");

        // ٦) عرض رتبة الخبير في القائمة المعروضة
        rangView.setText(
                "Intervenant n°" + position + " sur " + total
        );

        // ٧) تجميع معلومات الخبير
        String infos =
                "Spécialité : " + specialite
                        + "\nTarif horaire : "
                        + String.format(Locale.getDefault(), "%.2f DT/h", tarif)
                        + "\nTéléphone : " + telephone
                        + "\nEmail : " + email
                        + "\nLatitude : " + latitude
                        + "\nLongitude : " + longitude
                        + "\nDisponibilité : "
                        + (disponible ? "Disponible" : "Indisponible");

        infosView.setText(infos);

        // ٨) ربط الأزرار
        Button appeler = findViewById(R.id.btnAppeler);
        Button localiser = findViewById(R.id.btnLocaliser);
        Button devis = findViewById(R.id.btnDevis);

        // ٩) زر الاتصال بالخبير
        appeler.setOnClickListener(v -> {

            if (telephone == null || telephone.trim().isEmpty()) {
                Toast.makeText(
                        this,
                        "Numéro de téléphone indisponible",
                        Toast.LENGTH_LONG
                ).show();
                return;
            }

            Intent intent = new Intent(
                    Intent.ACTION_DIAL,
                    Uri.parse("tel:" + telephone)
            );

            lancerIntent(
                    intent,
                    "Impossible d'ouvrir l'application téléphonique"
            );
        });

        // ١٠) زر تحديد موقع الخبير
        localiser.setOnClickListener(v -> {

            Uri geo = Uri.parse(
                    "geo:" + latitude + "," + longitude
                            + "?q=" + latitude + "," + longitude
                            + "(" + Uri.encode(nom != null ? nom : "Expert") + ")"
            );

            Intent intent = new Intent(
                    Intent.ACTION_VIEW,
                    geo
            );

            lancerIntent(
                    intent,
                    "Impossible d'ouvrir une application de cartographie"
            );
        });

        // ١١) زر طلب عرض ,السعر
        devis.setOnClickListener(v -> {

            if (email == null || email.trim().isEmpty()) {
                Toast.makeText(
                        this,
                        "Adresse Email indisponible",
                        Toast.LENGTH_LONG
                ).show();
                return;
            }

            String sujet = "Demande de devis - SOS Intervention";

            String corps =
                    "Bonjour " + nom + ",\n\n"
                            + "Je souhaite demander un devis pour votre spécialité : "
                            + specialite + ".\n"
                            + "Merci de me communiquer vos disponibilités "
                            + "et votre tarif.\n\n"
                            + "Cordialement,\n"
                            + "Maha Chebbi";

            Uri mailto = Uri.parse(
                    "mailto:" + email
                            + "?subject=" + Uri.encode(sujet)
                            + "&body=" + Uri.encode(corps)
            );

            Intent intent = new Intent(
                    Intent.ACTION_SENDTO,
                    mailto
            );

            lancerIntent(
                    intent,
                    "Impossible d'ouvrir une application de messagerie"
            );
        });
    }

    // ١٢) التثبت من وجود تطبيق مناسب قبل تشغيل Intent ضمني
    private void lancerIntent(Intent intent, String messageErreur) {

        if (intent.resolveActivity(getPackageManager()) != null) {

            startActivity(intent);

        } else {

            Toast.makeText(
                    this,
                    messageErreur,
                    Toast.LENGTH_LONG
            ).show();
        }
    }
}
