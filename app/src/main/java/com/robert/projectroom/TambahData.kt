package com.robert.projectroom

import android.os.Bundle
import android.view.View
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

    var iID: Int = 0
    var iAddEdit: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityTambahDataBinding.inflate(layoutInflater)
        setContentView(binding.root)

        iID = intent.getIntExtra("noteId", 0)
        iAddEdit = intent.getIntExtra("addEdit", 0)

        if (iAddEdit == 0) {
            binding.btnTambah.visibility = View.VISIBLE
            binding.btnUpdate.visibility = View.GONE
            binding.etJudul.isEnabled = true
        } else {
            binding.btnTambah.visibility = View.GONE
            binding.btnUpdate.visibility = View.VISIBLE
            binding.etJudul.isEnabled = false

            CoroutineScope(Dispatchers.IO).async {
                val noteItem: Note = DB.noteDao().getNote(iID)
                withContext(Dispatchers.Main) {
                    binding.etJudul.setText(noteItem.judul)
                    binding.etDeskripsi.setText(noteItem.deskripsi)
                }
            }
        }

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

        binding.btnUpdate.setOnClickListener {
            CoroutineScope(context = Dispatchers.IO).async {
                DB.noteDao().update(
                    id = iID,
                    isi_judul = binding.etJudul.text.toString(),
                    isi_deskripsi = binding.etDeskripsi.text.toString(),
                    isi_tanggal = tanggal
                )
                withContext(Dispatchers.Main) {
                    finish()
                }
            }
        }
    }
}
