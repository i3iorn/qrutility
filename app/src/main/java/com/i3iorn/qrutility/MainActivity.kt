package com.i3iorn.qrutility

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.RecyclerView
import com.i3iorn.qrutility.databinding.ActionItemBinding
import com.i3iorn.qrutility.databinding.ActivityMainBinding

data class ActionItem(val title: String, val description: String, val key: String)

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var actions: List<ActionItem>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setSupportActionBar(binding.toolbar)

        actions = listOf(
            ActionItem(
                title = getString(R.string.action_generate),
                description = getString(R.string.action_generate_desc),
                key = "generate"
            )
        )

        binding.actionsList.adapter = object : RecyclerView.Adapter<ActionViewHolder>() {
            override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ActionViewHolder {
                val itemBinding = ActionItemBinding.inflate(
                    LayoutInflater.from(parent.context), parent, false
                )
                return ActionViewHolder(itemBinding)
            }

            override fun onBindViewHolder(holder: ActionViewHolder, position: Int) {
                holder.bind(actions[position])
            }

            override fun getItemCount(): Int = actions.size
        }
    }

    inner class ActionViewHolder(
        private val itemBinding: ActionItemBinding
    ) : RecyclerView.ViewHolder(itemBinding.root) {

        fun bind(item: ActionItem) {
            itemBinding.title.text = item.title
            itemBinding.description.text = item.description
            itemBinding.root.setOnClickListener {
                when (item.key) {
                    "generate" -> startActivity(
                        Intent(this@MainActivity, GenerateActivity::class.java)
                    )
                }
            }
        }
    }
}
