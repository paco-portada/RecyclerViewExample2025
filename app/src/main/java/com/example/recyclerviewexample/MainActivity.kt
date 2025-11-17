package com.example.recyclerviewexample

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.DividerItemDecoration
import androidx.recyclerview.widget.ItemTouchHelper
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.recyclerviewexample.adapter.SuperHeroAdapter
import com.example.recyclerviewexample.databinding.ActivityMainBinding
import com.google.android.material.dialog.MaterialAlertDialogBuilder

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private var superHeroMutableList: MutableList<SuperHero> = SuperHeroProvider.superHeroList.toMutableList()
    private lateinit var adapter: SuperHeroAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        initRecyclerView()
    }

    private fun initRecyclerView() {
        val manager = LinearLayoutManager(this)
        val decoration = DividerItemDecoration(this, manager.orientation)
        binding.recyclerSuperHero.layoutManager = manager
        adapter =
            SuperHeroAdapter(superHeroMutableList,
                { superHero ->onItemSelected(superHero)}
            )
        binding.recyclerSuperHero.adapter = adapter
        binding.recyclerSuperHero.addItemDecoration(decoration)

        //right swipe on recyclerview
        val itemSwipe =  object : ItemTouchHelper.SimpleCallback(0, ItemTouchHelper.RIGHT) {
            override fun onMove(
                recyclerView: RecyclerView,
                viewHolder: RecyclerView.ViewHolder,
                target: RecyclerView.ViewHolder
            ): Boolean {
                //TODO("Not yet implemented")
                return false
            }
            override fun onSwiped(viewHolder: RecyclerView.ViewHolder, direction: Int) {
                showDialog(viewHolder)
            }
        }
        val swipe = ItemTouchHelper(itemSwipe)
        swipe.attachToRecyclerView(binding.recyclerSuperHero)
    }
/*
    private fun showDialog(viewHolder: RecyclerView.ViewHolder) {
        val builder = AlertDialog.Builder(this)
        builder.setTitle("Delete Item")
        builder.setMessage("Are you sure to delete the item?")
        builder.setPositiveButton("Confirm") {dialog, which ->
            // val position = viewHolder.adapterPosition
            val position = viewHolder.getBindingAdapterPosition()
            superHeroMutableList.removeAt(position)
            // adapter.notifyItemRemoved(position)
            adapter?.notifyDataSetChanged()
        }
        builder.setNegativeButton("Cancel") {dialog, which ->
            // val position = viewHolder.adapterPosition
            val position = viewHolder.getBindingAdapterPosition()
            adapter?.notifyItemChanged(position)
        }
        builder.show()
    }

 */
private fun showDialog(viewHolder: RecyclerView.ViewHolder) {
    // Use MaterialAlertDialogBuilder for Material 3 styling
    val builder = MaterialAlertDialogBuilder(this)
    builder.setTitle("Delete Item")
    builder.setMessage("Are you sure you want to delete this item?")
    builder.setPositiveButton("Confirm") { dialog, which ->
        val position = viewHolder.bindingAdapterPosition
        // Check if the position is valid before removing
        if (position != RecyclerView.NO_POSITION) {
            superHeroMutableList.removeAt(position)
            adapter.notifyItemRemoved(position)
        }
    }
    builder.setNegativeButton("Cancel") { dialog, which ->
        val position = viewHolder.bindingAdapterPosition
        // Check if the position is valid before notifying the adapter
        if (position != RecyclerView.NO_POSITION) {
            // Restore the item's appearance if the user cancels the swipe
            adapter.notifyItemChanged(position)
        }
    }
    // It's good practice to ensure the dialog is not cancelable by tapping outside
    // for this type of confirmation, to prevent accidental dismissal.
    builder.setCancelable(false)
    builder.show()
}
    fun onItemSelected(superHero: SuperHero) {
        Toast.makeText(this, superHero.superhero, Toast.LENGTH_SHORT).show()
    }

}