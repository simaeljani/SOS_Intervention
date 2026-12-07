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

    public ExpertAdapter(Context context, int resource, List<Expert> experts) {
        super(context, resource, experts);
        this.context = context;
        this.listeAffichee = experts;
        this.listeComplete = new ArrayList<>(experts); // On sauvegarde la liste entière
    }

    @Override
    public int getCount() { return listeAffichee.size(); }

    @Override
    public Expert getItem(int position) { return listeAffichee.get(position); }

    // Méthode pour le filtre
    public void filtrer(boolean seulementDisponibles) {
        listeAffichee.clear();
        if (seulementDisponibles) {
            for (Expert e : listeComplete) {
                if (e.isEstDisponible()) listeAffichee.add(e);
            }
        } else {
            listeAffichee.addAll(listeComplete);
        }
        notifyDataSetChanged(); // Rafraîchissement sans réinstanciation !
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_expert, parent, false);
        }

        Expert expert = listeAffichee.get(position);

        LinearLayout layoutLigne = convertView.findViewById(R.id.layoutLigne);
        ImageView imgIcone = convertView.findViewById(R.id.imgIcone);
        TextView txtNom = convertView.findViewById(R.id.txtNom);
        TextView txtSpecialite = convertView.findViewById(R.id.txtSpecialite);
        TextView txtTarif = convertView.findViewById(R.id.txtTarif);
        View pastille = convertView.findViewById(R.id.pastille);

        // Remplissage des données
        txtNom.setText(expert.getNom());
        txtSpecialite.setText(expert.getSpecialite());
        txtTarif.setText(expert.getTarifHoraire() + " DT/h");
        imgIcone.setImageResource(expert.getIconeResId());

        // Pastille (vert ou rouge)
        pastille.setBackgroundColor(expert.isEstDisponible() ? Color.GREEN : Color.RED);

        // Règle conditionnelle (Indisponible ET Tarif > 50)
        if (!expert.isEstDisponible() && expert.getTarifHoraire() > 50) {
            layoutLigne.setBackgroundColor(Color.parseColor("#EEEEEE")); // Gris clair
            txtTarif.setTextColor(Color.RED);
            txtTarif.setPaintFlags(txtTarif.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG); // Barré
        } else {
            layoutLigne.setBackgroundColor(Color.TRANSPARENT); // Par défaut
            txtTarif.setTextColor(Color.BLACK);
            txtTarif.setPaintFlags(txtTarif.getPaintFlags() & ~Paint.STRIKE_THRU_TEXT_FLAG); // Pas barré
        }

        return convertView;
    }
}