package com.example.searchproject

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.os.PersistableBundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity2 : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.search_activity)

        val intent = Intent(this, MainActivity::class.java)
        val button = findViewById<Button>(R.id.button2)
        button.setOnClickListener { startActivity(intent) }

        val movieList = ArrayList<Movie>()

        var film1 = Movie()
        film1.setNamee("Казахи против\n" +
                "пришельцев")
        film1.setRatingg(8.9)
        film1.setDescrr("Фильм про казахов")

        Log.v("Name", film1.getNamee())
        Log.v("Rating", film1.getRatingg().toString())
        Log.v("Description", film1.getDescrr())

        var film2 = Movie()
        film2.setNamee("Initial D")
        film2.setRatingg(9.1)
        film2.setDescrr("Фильм про машинки")

        Log.v("Name", film2.getNamee())
        Log.v("Rating", film2.getRatingg().toString())
        Log.v("Description", film2.getDescrr())

        var film3 = Movie()
        film3.setNamee("Evangelion")
        film3.setRatingg(9.7)
        film3.setDescrr("Фильм про \n" +
                "больших роботов и \n" +
                "сотворение мира")

        Log.v("Name", film3.getNamee())
        Log.v("Rating", film3.getRatingg().toString())
        Log.v("Description", film3.getDescrr())

        movieList.add(film1)
        movieList.add(film2)
        movieList.add(film3)
        for (i in 0..2) {
            Log.v("MovieList", movieList.get(i).getNamee())
        }

        val movieArray = arrayOf(film1, film2, film3)
        for (i in 0..2) {
            Log.v("tag", movieArray.get(i).getNamee())
        }
            //вывод названий
        val textFilm1 = findViewById<TextView>(R.id.name1)
        textFilm1.setText(movieList.get(0).getNamee())

        val textFilm2 = findViewById<TextView>(R.id.name2)
        textFilm2.setText(movieList.get(1).getNamee())

        val textFilm3 = findViewById<TextView>(R.id.name3)
        textFilm3.setText(movieList.get(2).getNamee())
            //вывод рейтинга
        val rateFilm1 = findViewById<TextView>(R.id.rating1)
        rateFilm1.setText(movieList.get(0).getRatingg().toString()+"/10")

        val rateFilm2 = findViewById<TextView>(R.id.rating2)
        rateFilm2.setText(movieList.get(1).getRatingg().toString()+"/10")

        val rateFilm3 = findViewById<TextView>(R.id.rating3)
        rateFilm3.setText(movieList.get(2).getRatingg().toString()+"/10")
            //вывод описания
        val descrFilm1 = findViewById<TextView>(R.id.descr1)
        descrFilm1.setText(movieList.get(0).getDescrr())

        val descrFilm2 = findViewById<TextView>(R.id.descr2)
        descrFilm2.setText(movieList.get(1).getDescrr())

        val descrFilm3 = findViewById<TextView>(R.id.descr3)
        descrFilm3.setText(movieList.get(2).getDescrr())

        val searchText = findViewById<EditText>(R.id.searchLabel)
        val intentSearch = getIntent()
        searchText.setText(intentSearch.getStringExtra("Key"))
    }
}