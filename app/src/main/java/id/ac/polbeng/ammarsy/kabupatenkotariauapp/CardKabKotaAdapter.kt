package id.ac.polbeng.ammarsy.kabupatenkotariauapp

import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import id.ac.polbeng.ammarsy.kabupatenkotariauapp.databinding.ItemCardKabkotaBinding

// Asumsi: Anda memiliki kelas data 'KabKota' yang benar
// Asumsi: Semua import sudah benar
class CardKabKotaAdapter(private val listKabKota: ArrayList<KabKota>):
    RecyclerView.Adapter<CardKabKotaAdapter.CardViewHolder>() {

    private lateinit var onItemClickCallback: OnItemClickCallback

    fun setOnItemClickCallback(onItemClickCallback: OnItemClickCallback) {
        this.onItemClickCallback = onItemClickCallback
    }

    interface OnItemClickCallback {
        fun onItemClicked(data: KabKota)
    }

    // 1. onCreateViewHolder (Sudah Benar)
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CardViewHolder {
        val binding = ItemCardKabkotaBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return CardViewHolder(binding)
    }

    // 2. onBindViewHolder (Diperbaiki)
    override fun onBindViewHolder(holder: CardViewHolder, position: Int) {
        val kabKota = listKabKota[position]

        Glide.with(holder.itemView.context)
            .load(kabKota.gambar)
            .into(holder.binding.imgItemPhoto)

        holder.binding.tvItemName.text = kabKota.kabupaten_kota
        holder.binding.tvItemDetail.text = "Pusat Pemerintahan : \n" + kabKota.pusat_pemerintahan

        // PERBAIKAN: String Toast dijadikan satu baris
        holder.binding.btnSetShare.setOnClickListener {
            Toast.makeText(holder.itemView.context,
                "Share Data " + kabKota.kabupaten_kota,
                Toast.LENGTH_SHORT).show()
        }
        holder.itemView.setOnClickListener {
            onItemClickCallback.onItemClicked(listKabKota[holder.adapterPosition]) }
    } // <-- Kurung kurawal fungsi onBindViewHolder

    // 3. getItemCount (Sudah Benar)
    override fun getItemCount(): Int = listKabKota.size

    // 4. CardViewHolder (Sudah Benar, dipindahkan ke akhir)
    inner class CardViewHolder (val binding: ItemCardKabkotaBinding):
        RecyclerView.ViewHolder(binding.root)
} // <-- Kurung kurawal penutup kelas CardKabKotaAdapter