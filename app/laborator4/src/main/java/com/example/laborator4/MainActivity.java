package com.example.laborator4;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.room.Room;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private List<StoianTudor> listaTastaturi = new ArrayList<>();
    private Button bttn_adaugareTastatura;
    private ActivityResultLauncher<Intent> lansareAdaugareTastatura;
    private TextView tv_afisareInformatii;
    private Button bttn_deschideImaginiTastaturi;
    private static StoianTudorDatabase database;
    private TextView tv_afiseazaDatabase;
    private Button bttn_afiseazaDupaMecanicaTrue;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        tv_afiseazaDatabase = findViewById(R.id.tv_afiseazaDatabase);
        bttn_afiseazaDupaMecanicaTrue = findViewById(R.id.bttn_afiseazaDupaMecanicaTrue);

        database = Room.databaseBuilder(this, StoianTudorDatabase.class, "StoianTudorDatabase")
                .allowMainThreadQueries().build();

        selectMethod();

        tv_afisareInformatii = findViewById(R.id.afisareInformatii_TV);

        lansareAdaugareTastatura = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result-> {
                    if(result.getResultCode() == Activity.RESULT_OK && result.getData() != null){
                        Intent data = result.getData();

                        String brand = data.getStringExtra("brand");
                        String nume = data.getStringExtra("nume");
                        Boolean TK = data.getBooleanExtra("TK", false);
                        Boolean mecanica = data.getBooleanExtra("mecanica", false);
                        String culoare_led = data.getStringExtra("culoare_led");
                        String culoare_switch = data.getStringExtra("culoare_switch");

                        StoianTudor tastatura = new StoianTudor(brand, nume, TK, mecanica, culoare_led, culoare_switch);
                        listaTastaturi.add(tastatura);
                        insertMethod(tastatura);
                        tv_afisareInformatii.setText(tastatura.toString());
                    }
                });

        bttn_adaugareTastatura = findViewById(R.id.bttn_adaugareTastatura);
        bttn_adaugareTastatura.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent it = new Intent(getApplicationContext(), CompletareDateTastatura.class);
                lansareAdaugareTastatura.launch(it);
            }
        });

        Button buton_activitate_lista = findViewById(R.id.bttn_deschideActivitateLista);
        buton_activitate_lista.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent it = new Intent(getApplicationContext(), AfisareListaObiecte.class);
                it.putExtra("lista_tastaturi", (ArrayList<StoianTudor>)listaTastaturi);
                startActivity(it);
            }
        });

        bttn_deschideImaginiTastaturi = findViewById(R.id.bttn_deschideImaginiTastaturi);
        bttn_deschideImaginiTastaturi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
//                Intent it = new Intent(getApplicationContext(), ImaginiTastaturi.class);
//                startActivity(it);
            }
        });

        bttn_afiseazaDupaMecanicaTrue.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                selectByMecanica();
            }
        });
    }

    public void culegeDate(View view) {
        EditText et = findViewById(R.id.nume_ET);
        CheckBox cb = findViewById(R.id.eStudent_CB);

        String nume = et.getText().toString();
        Boolean eStudent = cb.isChecked();
    }

    public void selectMethod(){
        listaTastaturi = database.stoianTudorDAO().getAllStoianTudor();
        StringBuilder sb = new StringBuilder();
        for(StoianTudor tastatura : listaTastaturi){
            sb.append(tastatura.toString());
            sb.append("\n");
        }
        tv_afiseazaDatabase.setText(sb);
    }

    public void insertMethod(StoianTudor tastatura){
        database.stoianTudorDAO().insertTastatura(tastatura);
    }

    public void selectByMecanica(){
        List<StoianTudor> listaSelectie = database.stoianTudorDAO().getStoianTudorByMecanica();
        StringBuilder sb = new StringBuilder();
        for(StoianTudor tastatura : listaSelectie){
            sb.append(tastatura.toString());
            sb.append("\n");
        }
        tv_afiseazaDatabase.setText(sb);
    }

    public void deleteAll(){

    }
}