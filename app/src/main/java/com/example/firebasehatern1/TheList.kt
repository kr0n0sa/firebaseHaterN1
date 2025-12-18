package com.example.firebasehatern1

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.database.*

class TheList : AppCompatActivity() {

    private lateinit var dbref: DatabaseReference
    private lateinit var shaurmaRecyclerView: RecyclerView
    private lateinit var shaurmaArrayList: ArrayList<ShaurmaBackEnd>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_the_list)

        shaurmaRecyclerView = findViewById(R.id.WarmingUpToFirebase)
        shaurmaRecyclerView.layoutManager = LinearLayoutManager(this)
        shaurmaRecyclerView.setHasFixedSize(true)

        shaurmaArrayList = arrayListOf()
        getUserData()
    }

    private fun getUserData() {
        dbref = FirebaseDatabase.getInstance().getReference("Shaurmas")

        dbref.addValueEventListener(object : ValueEventListener {

            override fun onDataChange(snapshot: DataSnapshot) {
                Log.d("Firebase", "Snapshot exists = ${snapshot.exists()}")
                Log.d("Firebase", "Children count = ${snapshot.childrenCount}")

                shaurmaArrayList.clear()

                if (snapshot.exists()) {
                    for (shaurmaSnapshot in snapshot.children) {
                        val shaurma = shaurmaSnapshot.getValue(ShaurmaBackEnd::class.java)
                        if (shaurma != null) {
                            shaurmaArrayList.add(shaurma)
                        }
                    }

                    val adapter = MyAdapter(shaurmaArrayList)

                    adapter.onItemClick = { id ->
                        Toast.makeText(this@TheList, "ID: $id", Toast.LENGTH_SHORT).show()
                    }

                    shaurmaRecyclerView.adapter = adapter
                }
            }

            override fun onCancelled(error: DatabaseError) {
                Log.e("FirebaseError", error.message)
            }
        })
    }
}
