
import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.List;

public class ExpertAdapter extends ArrayAdapter<Expert> {

    private Context context;
    private List<Expert> listeAffichee;
    private List<Expert> listeComplete;

    // 1.Constructeur mta3 l'adapter
    public ExpertAdapter(Context context, int resource, List<Expert> experts) {
        super(context, resource, experts);

        this.context = context;
        this.listeAffichee = experts;

        // 2. N7afdhouna 3la liste kemla mta3 les experts
        this.listeComplete = new ArrayList<>(experts);
    }

    // 3. nraj3ou l experts li mwjoudin f liste
    @Override
    public int getCount() {
        return listeAffichee.size();
    }

    // 4. nrj3ou lexpert 7asb l position mt9*3ou
    @Override
    public Expert getItem(int position) {
        return listeAffichee.get(position);
    }

    // 5. naamlou filtrage 7asb dispo
    public void filtrer(boolean seulementDisponibles) {

        // Nfaragh el liste affichée 9bal ma n3awd n3abiha
        listeAffichee.clear();

        if (seulementDisponibles) {

            // N'affichiw ken les experts disponibles
            for (Expert e : listeComplete) {
                if (e.isEstDisponible()) {
                    listeAffichee.add(e);
                }
            }

        } else {

            // N'affichiw les experts lkol
            listeAffichee.addAll(listeComplete);
        }

        // 6. refresh lel listaa sans créer adapter jdid
        notifyDataSetChanged();
    }

    // 7. affichage lkol star
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        // nchouwf kn el ligne mawjouda
        if (convertView == null) {
            convertView = LayoutInflater.from(context)
                    .inflate(R.layout.item_expert, parent, false);
        }

        // 8. Njibouu l'expert eli 3andou position hedhi
        Expert expert = listeAffichee.get(position);

        // 9. Norb et el java bel xml
        LinearLayout layoutLigne = convertView.findViewById(R.id.layoutLigne);
        ImageView imgIcone = convertView.findViewById(R.id.imgIcone);
        TextView txtNom = convertView.findViewById(R.id.txtNom);
        TextView txtSpecialite = convertView.findViewById(R.id.txtSpecialite);
        TextView txtTarif = convertView.findViewById(R.id.txtTarif);
        View pastille = convertView.findViewById(R.id.pastille);

        // 10. N'affichiw les informations mta3 l'expert
        txtNom.setText(expert.getNom());
        txtSpecialite.setText(expert.getSpecialite());
        txtTarif.setText(expert.getTarifHoraire() + " DT/h");
        imgIcone.setImageResource(expert.getIconeResId());

        // 11. Couleur mta3 pastille selon disponibilité
        pastille.setBackgroundColor(
                expert.isEstDisponible() ? Color.GREEN : Color.RED
        );

        // 12. nchouf ken l'expert indisponible w tarifou akber men 50 DT
        if (!expert.isEstDisponible() && expert.getTarifHoraire() > 50) {

            // Fond gris clair w tarif rouge barré
            layoutLigne.setBackgroundColor(Color.parseColor("#EEEEEE"));
            txtTarif.setTextColor(Color.RED);

            txtTarif.setPaintFlags(
                    txtTarif.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG
            );

        } else {

            // 13. Nrj3ou lel star style norml
            layoutLigne.setBackgroundColor(Color.TRANSPARENT);
            txtTarif.setTextColor(Color.BLACK);

            // ena7iw el barré mel tarif
            txtTarif.setPaintFlags(
                    txtTarif.getPaintFlags() & ~Paint.STRIKE_THRU_TEXT_FLAG
            );
        }

        // 14. Nrajaa el star ba3d ma 3abbitou bil maaloumet
        return convertView;
    }
}
