package org.freedu.recyclerviewclick

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import org.freedu.recyclerviewclick.databinding.ItemListBinding

class FlagAdapter(private val countryList: ArrayList<CountryModel>): RecyclerView.Adapter<FlagAdapter.ViewHolder>() {
    class ViewHolder( val binding : ItemListBinding):RecyclerView.ViewHolder(binding.root) {

    }


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemListBinding.inflate(LayoutInflater.from(parent.context),parent,false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int
    ) {
       val country = countryList[position]
        holder.binding.textCountry.text = country.name
        holder.binding.textCapital.text = country.capital
        holder.binding.imageFlag.setImageResource(country.flag)

    }

    override fun getItemCount(): Int {
        return countryList.size
    }


}