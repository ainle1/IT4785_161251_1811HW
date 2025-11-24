package com.example.bai2_gmail

import android.content.Context
import android.os.Bundle
import android.view.KeyEvent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.inputmethod.EditorInfo
import android.view.inputmethod.InputMethodManager
import android.widget.EditText
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton

data class Email(
    val senderInitial: String,
    val senderName: String,
    val subject: String,
    val snippet: String,
    val time: String,
    var isFavorite: Boolean = false
)

// Activity chính hiển thị danh sách email
class MainActivity : AppCompatActivity() {

    private lateinit var rvEmails: RecyclerView

    private lateinit var fabCompose: FloatingActionButton

    private lateinit var ivSearch: ImageView

    private lateinit var etSearch: EditText

    private val emailList = mutableListOf<Email>()
    private lateinit var adapter: EmailAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        rvEmails = findViewById(R.id.rvEmails)
        fabCompose = findViewById(R.id.fabCompose)
        ivSearch = findViewById(R.id.ivSearch)
        etSearch = findViewById(R.id.etSearch)

        populateEmailList()

        adapter = EmailAdapter(emailList)
        rvEmails.layoutManager = LinearLayoutManager(this)
        rvEmails.adapter = adapter

        fabCompose.setOnClickListener { handleComposeEmail() }
        ivSearch.setOnClickListener { handleSearchEmail() }

        etSearch.imeOptions = EditorInfo.IME_ACTION_SEARCH
    }

    private fun populateEmailList() {
        emailList.addAll(
            listOf(
                Email("A", "Amazon", "Your order has been shipped",
                    "Hi, your order #12345 has been shipped and is on the way.", "9:10 AM"),
                Email("N", "Netflix", "New movies for you",
                    "Check out the latest movies added to Netflix this week.", "8:45 AM"),
                Email("S", "Spotify", "Your playlist update",
                    "We've updated your Discover Weekly playlist with new tracks.", "Yesterday"),
                Email("G", "GitHub", "Pull request review request",
                    "You have a new pull request to review in your repository.", "Mon"),
                Email("L", "LinkedIn", "Job recommendations for you",
                    "We've found some new jobs that match your profile.", "Tue"),
                Email("F", "Facebook", "New friend suggestions",
                    "You have some new people you may know.", "Wed"),
                Email("I", "Instagram", "Stories from your friends",
                    "See what your friends are sharing today.", "Thu"),
                Email("T", "Twitter", "New followers alert",
                    "You have 3 new followers. Check them out!", "Fri"),
                Email("P", "Pinterest", "Ideas for your next project",
                    "Get inspired with these trending ideas.", "Sat"),
                Email("C", "Coursera", "Course enrollment confirmation",
                    "You have successfully enrolled in 'Android Development Basics'.", "Sun")
            )
        )
    }

    private fun handleComposeEmail() {
    }

    private fun handleSearchEmail() {
        etSearch.visibility = View.VISIBLE
        etSearch.requestFocus()

        val imm = getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
        imm.showSoftInput(etSearch, InputMethodManager.SHOW_IMPLICIT)

        etSearch.setOnEditorActionListener { _, actionId, event ->
            val isEnterKey = event?.keyCode == KeyEvent.KEYCODE_ENTER && event.action == KeyEvent.ACTION_DOWN
            if (actionId == EditorInfo.IME_ACTION_SEARCH || actionId == EditorInfo.IME_ACTION_DONE || isEnterKey) {
                val query = etSearch.text.toString().trim()
                searchEmailBySenderName(query)

                imm.hideSoftInputFromWindow(etSearch.windowToken, 0)
                etSearch.visibility = View.GONE
                etSearch.setText("")
                etSearch.clearFocus()
                true
            } else {
                false
            }
        }
    }

    private fun searchEmailBySenderName(searchText: String) {
        adapter.filter(searchText)
    }

    inner class EmailAdapter(private val fullList: List<Email>) :
        RecyclerView.Adapter<EmailAdapter.EmailViewHolder>() {

        // Danh sách hiển thị (sẽ thay đổi khi lọc)
        private val displayList = mutableListOf<Email>().apply {
            addAll(fullList)
        }

        // ViewHolder chứa references tới view trong item_email.xml
        inner class EmailViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
            val tvInitial: TextView = itemView.findViewById(R.id.tvInitial)
            val tvSenderName: TextView = itemView.findViewById(R.id.tvSenderName)
            val tvSubject: TextView = itemView.findViewById(R.id.tvSubject)
            val tvSnippet: TextView = itemView.findViewById(R.id.tvSnippet)
            val tvTime: TextView = itemView.findViewById(R.id.tvTime)
            val btnStar: ImageButton = itemView.findViewById(R.id.btnStar)
        }

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EmailViewHolder {
            val view = LayoutInflater.from(parent.context)
                .inflate(R.layout.item_email, parent, false)
            return EmailViewHolder(view)
        }

        override fun onBindViewHolder(holder: EmailViewHolder, position: Int) {
            val email = displayList[position]
            bindEmailData(holder, email)

            // Toggle favorite khi nhấn nút sao
            holder.btnStar.setOnClickListener {
                toggleEmailFavorite(email, holder)
            }
        }

        override fun getItemCount(): Int = displayList.size

        fun filter(text: String) {
            val query = text.trim()
            displayList.clear()

            if (query.isEmpty()) {
                displayList.addAll(fullList)
            } else {
                displayList.addAll(
                    fullList.filter { it.senderName.contains(query, ignoreCase = true) }
                )
            }

            notifyDataSetChanged()
        }

        private fun bindEmailData(holder: EmailViewHolder, email: Email) {
            holder.tvInitial.text = email.senderInitial
            holder.tvSenderName.text = email.senderName
            holder.tvSubject.text = email.subject
            holder.tvSnippet.text = email.snippet
            holder.tvTime.text = email.time

            holder.btnStar.setImageResource(
                if (email.isFavorite) R.drawable.ic_star_filled
                else R.drawable.ic_star_outline
            )
        }

        private fun toggleEmailFavorite(email: Email, holder: EmailViewHolder) {
            email.isFavorite = !email.isFavorite
            holder.btnStar.setImageResource(
                if (email.isFavorite) R.drawable.ic_star_filled
                else R.drawable.ic_star_outline
            )

            Toast.makeText(
                this@MainActivity,
                if (email.isFavorite) "Email đã được gắn dấu sao" else "Email đã bỏ gắn dấu sao",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}
