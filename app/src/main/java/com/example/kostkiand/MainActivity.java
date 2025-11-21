package com.example.kostkiand;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.Random;

public class MainActivity extends AppCompatActivity {
    private ArrayList<Integer> listaBezP = new ArrayList<>();

    Random random = new Random();
    int r;
    String ky;
    private ArrayList<Kostki> lista = new ArrayList<>();
    private Button Rzuc_kos;
    private TextView WynikTegoLos;
    private TextView WynikGry;
    private Button Resetuj;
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
        ImageView imageView[]= new  ImageView[]{
                findViewById(R.id.imageView),
                findViewById(R.id.imageView2),
                findViewById(R.id.imageView3),
                findViewById(R.id.imageView4),
                findViewById(R.id.imageView5),
        };
        int idObrazkow[] = new int[]{
                R.drawable.k1,
                R.drawable.k2,
                R.drawable.k3,
                R.drawable.k4,
                R.drawable.k5,
                R.drawable.k6,
        };
        Rzuc_kos = findViewById(R.id.Rzuc_kos);
        WynikTegoLos = findViewById(R.id.wynikTegoLos);
        WynikGry = findViewById(R.id.WynikGry);
        Resetuj = findViewById(R.id.resetuj);
        Rzuc_kos.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        lista.clear();
                        for(int i = 0 ; i < 5 ; i++){
                            r = random.nextInt(6)+1;
                            imageView[i].setImageResource(idObrazkow[r-1]);
                            lista.add(
                                    new Kostki(r)
                            );
                        }
                        WynikTegoLos.setText("Wynik tego losowania: "+liczPunkty());
                        WynikGry.setText("Wynik gry: "+(liczWynikGry()+liczPunkty()));
                    }
                }
        );
        Resetuj.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        WynikTegoLos.setText("Wynik tego losowania: "+0);
                        WynikGry.setText("Wynik gry: "+0);
                        for(int i = 0 ; i < 5 ; i++){
                            imageView[i].setImageResource(R.drawable.question);
                        }
                    }
                }
        );

    }
    public int liczPunkty(){
        listaBezP.clear();
        for(Kostki x :lista){
            if(!listaBezP.contains(x.getWartosc())){
                listaBezP.add(x.getWartosc());
            }
        }
        int wynik = 0;
        for(int x :listaBezP){
            int liczba = 0;
            for(Kostki y :lista){
                if(y.getWartosc() == x){
                    liczba++;
                }
            }
            if(liczba > 1) {
                wynik += liczba * x;
            }
        }
        return wynik;
    }
    public int liczWynikGry(){
        int wynikGry = 0;
        for(Kostki y :lista){
            wynikGry += y.getWartosc();
        }
        return wynikGry;
    }

}