package com.example.sosintervention;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.widget.CheckBox;
import android.widget.ListView;

import java.util.ArrayList;

public class MainActivity extends Activity {

    private ListView listExperts;
    private CheckBox checkDisponibles;

    private ArrayList<Expert> tousLesExperts;
    private ArrayList<Expert> expertsAffiches;

    private ExpertAdapter adapter;

    // bch naba3thou les info mte3 les expert bawel zouz 7rouf men essemina


    public static final String EXTRA_NOM = "RF_EXPERT_NOM";
    public static final String EXTRA_SPECIALITE = "RF_EXPERT_SPECIALITE";
    public static final String EXTRA_TARIF = "RF_EXPERT_TARIF";
    public static final String EXTRA_TELEPHONE = "RF_EXPERT_TELEPHONE";
    public static final String EXTRA_EMAIL = "OM_EXPERT_EMAIL";
    public static final String EXTRA_LATITUDE = "OM_EXPERT_LATITUDE";
    public static final String EXTRA_LONGITUDE = "OM_EXPERT_LONGITUDE";
    public static final String EXTRA_DISPONIBLE = "KH_EXPERT_DISPONIBLE";
    public static final String EXTRA_ICONE = "KH_EXPERT_ICONE";
    public static final String EXTRA_POSITION = "KH_EXPERT_POSITION";
    public static final String EXTRA_TOTAL = "KH_EXPERT_TOTAL";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        // bch norbtou les elements mte3 xml
        listExperts = findViewById(R.id.listExperts);
        checkDisponibles = findViewById(R.id.checkDisponibles);

        // bch na3mlou load l liste mte3 les experts
        tousLesExperts = ExpertData.getExperts();

        expertsAffiches = new ArrayList<>(tousLesExperts);

        // creation te3 l addapter
        adapter = new ExpertAdapter(this, expertsAffiches);

        listExperts.setAdapter(adapter);

        //
        checkDisponibles.setOnCheckedChangeListener(
                (buttonView, isChecked) -> {

                    expertsAffiches.clear();

                    if (isChecked) {

                        // bch na3mlou load l liste mte3 les experts dispo
                        for (Expert expert : tousLesExperts) {

                            if (expert.isEstDisponible()) {
                                expertsAffiches.add(expert);
                            }
                        }

                    } else {

                        // bch na3mlou load l liste mte3 les experts
                        expertsAffiches.addAll(tousLesExperts);
                    }

                    // bch na3mlou update l adapter
                    adapter.updateExperts(expertsAffiches);
                }
        );

        // bch na3mlou load l liste mte3 les experts
        listExperts.setOnItemClickListener(
                (parent, view, position, id) -> {

                    Expert expert = adapter.getItem(position);
                    if (expert == null) {
                        return;
                    }


                    // bch na3mlou intent thezna l detail activity
                    Intent intent = new Intent(
                            MainActivity.this,
                            DetailActivity.class
                    );

                    // bch naba3thou tous les info mte3 les expert
                    intent.putExtra(EXTRA_NOM, expert.getNom());

                    intent.putExtra(
                            EXTRA_SPECIALITE,
                            expert.getSpecialite()
                    );

                    intent.putExtra(
                            EXTRA_TARIF,
                            expert.getTarifHoraire()
                    );

                    intent.putExtra(
                            EXTRA_TELEPHONE,
                            expert.getTelephone()
                    );

                    intent.putExtra(
                            EXTRA_EMAIL,
                            expert.getEmail()
                    );

                    intent.putExtra(
                            EXTRA_LATITUDE,
                            expert.getLatitude()
                    );

                    intent.putExtra(
                            EXTRA_LONGITUDE,
                            expert.getLongitude()
                    );

                    intent.putExtra(
                            EXTRA_DISPONIBLE,
                            expert.isEstDisponible()
                    );

                    intent.putExtra(
                            EXTRA_ICONE,
                            expert.getIconeResId()
                    );

                    // bch naba3thou tartib mte3 l'expert fil lista
                    intent.putExtra(
                            EXTRA_POSITION,
                            position + 1
                    );

                    // bch naba3thou nombre total d'expert
                    intent.putExtra(
                            EXTRA_TOTAL,
                            adapter.getCount()
                    );

                    startActivity(intent);
                }
        );
    }
}