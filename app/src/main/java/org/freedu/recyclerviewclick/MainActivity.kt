package org.freedu.recyclerviewclick

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import org.freedu.recyclerviewclick.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private val countryList = ArrayList<CountryModel>()
    private val adapter = FlagAdapter(countryList)
    @SuppressLint("NotifyDataSetChanged")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.recyclerView.adapter = adapter
        binding.recyclerView.layoutManager = LinearLayoutManager(this)

        countryList.add(CountryModel("America", "Washington DC", R.drawable.america))
        countryList.add(CountryModel("Argentina", "buence aires", R.drawable.argentina))
        countryList.add(CountryModel("Bangladesh", "Dhaka", R.drawable.bd))
        countryList.add(CountryModel("Japan", "Tokyo", R.drawable.turkey))
        countryList.add(CountryModel("Russia", "Moscow", R.drawable.uk))
        countryList.add(CountryModel("America", "Washington DC", R.drawable.america))
        countryList.add(CountryModel("Canada", "Ottawa", R.drawable.argentina))
        countryList.add(CountryModel("Bangladesh", "Dhaka", R.drawable.bd))
        countryList.add(CountryModel("Japan", "Tokyo", R.drawable.turkey))
        countryList.add(CountryModel("Russia", "Moscow", R.drawable.uk))
        countryList.add(CountryModel("America", "Washington DC", R.drawable.america))
        countryList.add(CountryModel("Argentina", "buence aires", R.drawable.argentina))
        countryList.add(CountryModel("Bangladesh", "Dhaka", R.drawable.bd))
        countryList.add(CountryModel("Japan", "Tokyo", R.drawable.turkey))
        countryList.add(CountryModel("Russia", "Moscow", R.drawable.uk))
        adapter.notifyDataSetChanged()
    }
}