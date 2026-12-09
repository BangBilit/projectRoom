package com.robert.projectroom

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.robert.projectroom.database.Note
import com.robert.projectroom.database.NoteRoomDatabase
import com.robert.projectroom.databinding.ActivityTambahDataBinding
import com.robert.projectroom.helper.DataHelper
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.withContext

class TambahData : AppCompatActivity() {

    private lateinit var binding: ActivityTambahDataBinding

    val DB = NoteRoomDatabase.getDatabase(this)
    var tanggal: String = DataHelper.gerCurrentDate()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityTambahDataBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnTambah.setOnClickListener {
            CoroutineScope(Dispatchers.IO).async {
                DB.noteDao().insert(
                    Note(
                        id = 0,
                        judul = binding.etJudul.text.toString(),
                        deskripsi = binding.etDeskripsi.text.toString(),
                        tanggal = tanggal
                    )
                )
                withContext(Dispatchers.Main) {
                    finish()
                }
            }
        }
    }
}
