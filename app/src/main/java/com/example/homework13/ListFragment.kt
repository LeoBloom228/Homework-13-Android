package com.example.homework13

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.homework13.databinding.FragmentListBinding

class ListFragment : Fragment() {
    private var _binding: FragmentListBinding? = null
    private val binding get() = _binding!!

    private var counter = 1

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val items = mutableListOf(
            ListItem.Header("My collection"),
            ListItem.Photo("Gallery", android.R.drawable.ic_menu_gallery),
            ListItem.Note("Idea", "Learn RecyclerView and CardView"),
            ListItem.Photo("Camera", android.R.drawable.ic_menu_camera),
            ListItem.Note("Reminder", "Tap the star to like an item"),
            ListItem.Photo("Compass", android.R.drawable.ic_menu_compass)
        )
        val adapter = ItemsAdapter(items)
        binding.recycler.layoutManager = LinearLayoutManager(requireContext())
        binding.recycler.adapter = adapter

        // The FAB alternates between adding a photo card and a note card
        binding.fab.setOnClickListener {
            val newItem = if (counter % 2 == 1) {
                ListItem.Photo("New photo #$counter", android.R.drawable.ic_menu_slideshow)
            } else {
                ListItem.Note("New note #$counter", "Added with the FAB")
            }
            counter++
            adapter.addBelowHeader(newItem)
            binding.recycler.scrollToPosition(0)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}