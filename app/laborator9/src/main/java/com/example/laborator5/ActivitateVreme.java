package com.example.laborator5;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import com.example.laborator5.BuildConfig;

public class ActivitateVreme extends AppCompatActivity {
    private final String API_key = BuildConfig.ACCUWEATHER_KEY;
    private String link_CitySearch = "https://dataservice.accuweather.com/locations/v1/cities/search";
    private String link_1Day = "https://dataservice.accuweather.com/forecasts/v1/daily/1day/";
    private Button bttn_iaCheieOras;
    private EditText et_completeazaOras;
    private TextView tv_codOras;
    private String cheieOras;
    private Button bttn_1DayVreme;
    private TextView tv_1DayVreme;
    private Double minimTemp;
    private Double maximTemp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_activitate_vreme);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        bttn_iaCheieOras = findViewById(R.id.bttn_iaCheieOras);
        et_completeazaOras = findViewById(R.id.et_completeazaOras);
        tv_codOras = findViewById(R.id.tv_codOras);
        bttn_1DayVreme = findViewById(R.id.bttn_1DayVreme);
        tv_1DayVreme = findViewById(R.id.tv_1DayVreme);

        Executor executor = Executors.newSingleThreadExecutor();
        Handler handler = new Handler(Looper.myLooper());

        bttn_iaCheieOras.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                executor.execute(new Runnable() {
                    @Override
                    public void run() {
                        HttpURLConnection conn = null;
                        try {
                            String linkComplet_CitySearch = link_CitySearch + "?apikey=" + API_key + "&q=" + et_completeazaOras.getText();
                            URL url = new URL(linkComplet_CitySearch);
                            conn = (HttpURLConnection) url.openConnection();
                            conn.setRequestMethod("GET");

                            InputStream is = conn.getInputStream();
                            BufferedReader reader = new BufferedReader(new InputStreamReader(is));
                            StringBuilder sb = new StringBuilder();
                            String linie = null;

                            while ((linie = reader.readLine()) != null) {
                                sb.append(linie);
                            }

                            JSONArray vector = new JSONArray(sb.toString());
                            JSONObject obiect = vector.getJSONObject(0);
                            cheieOras = obiect.getString("Key");

                            handler.post(new Runnable() {
                                @Override
                                public void run() {
                                    tv_codOras.setText(cheieOras);
                                }
                            });
                        } catch (IOException | JSONException e) {
                            e.printStackTrace();
                        } finally {
                            if(conn != null){
                                conn.disconnect();
                            }
                        }

                    }
                });
            }
        });

        bttn_1DayVreme.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                executor.execute(new Runnable() {
                    @Override
                    public void run() {
                        HttpURLConnection conn = null;
                       try{
                           String linkComplet_1Day = link_1Day + cheieOras + "?apikey=" + API_key + "&metric=true";
                           URL url = new URL(linkComplet_1Day);
                           conn = (HttpURLConnection) url.openConnection();
                           conn.setRequestMethod("GET");

                           InputStream is = conn.getInputStream();
                           BufferedReader reader = new BufferedReader(new InputStreamReader(is));
                           StringBuilder sb = new StringBuilder();
                           String linie = null;

                           while((linie = reader.readLine()) != null){
                               sb.append(linie);
                           }

                           JSONObject radacina = new JSONObject(sb.toString());
                           JSONArray zile = radacina.getJSONArray("DailyForecasts");
                           JSONObject azi = zile.getJSONObject(0);
                           JSONObject temperatura = azi.getJSONObject("Temperature");

                           minimTemp = temperatura.getJSONObject("Minimum").getDouble("Value");
                           maximTemp = temperatura.getJSONObject("Maximum").getDouble("Value");

                           handler.post(new Runnable() {
                               @Override
                               public void run() {
                                   StringBuilder sb = new StringBuilder("Temperatura (in celsius) minima este ");
                                   sb.append(minimTemp);
                                   sb.append(", iar temperatura maxima este ");
                                   sb.append(maximTemp);
                                   tv_1DayVreme.setText(sb);
                               }
                           });
                       } catch (IOException e){
                           e.printStackTrace();
                       } catch (JSONException e) {
                           throw new RuntimeException(e);
                       } finally {
                           if(conn != null){
                               conn.disconnect();
                           }
                       }
                    }
                });
            }
        });
    }
}