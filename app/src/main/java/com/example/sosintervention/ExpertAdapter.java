
package com.example.sosintervention;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

// ١) إنشاء Adapter خاص بعرض الخبراء
public class ExpertAdapter extends ArrayAdapter<Expert> {

    private final List<Expert> tousLesExperts;
    private final LayoutInflater inflater;

    // ٢) Constructor
    public ExpertAdapter(Context context, List<Expert> experts) {
        super(context, 0, new ArrayList<>(experts));

        tousLesExperts = new ArrayList<>(experts);
        inflater = LayoutInflater.from(context);
    }

    // ٣) فلترة الخبراء دون إنشاء Adapter جديد
    public void setAfficherDisponiblesSeulement(boolean afficher) {

        clear();

        for (Expert expert : tousLesExperts) {

            if (!afficher || expert.isEstDisponible()) {
                add(expert);
            }
        }

        // ٤) تحديث القائمة الحالية
        notifyDataSetChanged();
    }

    // ٥) عرض كل خبير داخل سطر مخصص
    @Override
    public View getView(int position, View convertView,
                        ViewGroup parent) {

        View ligne = convertView;

        if (ligne == null) {
            ligne = inflater.inflate(
                    R.layout.item_expert,
                    parent,
                    false
            );
        }

        Expert expert = getItem(position);

        ImageView image = ligne.findViewById(R.id.imgSpecialite);
        TextView nom = ligne.findViewById(R.id.txtNom);
        TextView specialite = ligne.findViewById(R.id.txtSpecialite);
        TextView tarif = ligne.findViewById(R.id.txtTarif);
        View point = ligne.findViewById(R.id.pointDisponibilite);

        if (expert != null) {

            // ٦) عرض معلومات الخبير
            image.setImageResource(expert.getIconeResId());
            nom.setText(expert.getNom());
            specialite.setText(expert.getSpecialite());

            tarif.setText(String.format(
                    Locale.getDefault(),
                    "%.2f DT/h",
                    expert.getTarifHoraire()
            ));

            // ٧) تحديد لون نقطة التوفر
            GradientDrawable rond = new GradientDrawable();
            rond.setShape(GradientDrawable.OVAL);

            if (expert.isEstDisponible()) {
                rond.setColor(Color.GREEN);
            } else {
                rond.setColor(Color.RED);
            }

            point.setBackground(rond);

            // ٨) الشرط المطلوب في DS2
            if (!expert.isEstDisponible()
                    && expert.getTarifHoraire() > 50) {

                ligne.setBackgroundColor(Color.LTGRAY);

                tarif.setTextColor(Color.RED);

                tarif.setPaintFlags(
                        tarif.getPaintFlags()
                                | Paint.STRIKE_THRU_TEXT_FLAG
                );

            } else {

                // ٩) إرجاع التصميم العادي
                ligne.setBackgroundColor(Color.WHITE);

                tarif.setTextColor(Color.BLACK);

                tarif.setPaintFlags(
                        tarif.getPaintFlags()
                                & (~Paint.STRIKE_THRU_TEXT_FLAG)
                );
            }
        }

        return ligne;
    }
}
