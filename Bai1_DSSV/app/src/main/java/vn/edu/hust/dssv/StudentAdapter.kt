package vn.edu.hust.dssv

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class StudentAdapter(
    private var students: MutableList<Student>,
    private val onItemClick: (Student) -> Unit,
    private val onDelete: (Student) -> Unit
) : RecyclerView.Adapter<StudentAdapter.StudentViewHolder>() {


    // Thêm phương thức này
    fun updateData(newStudents: MutableList<Student>) {
        students = newStudents
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): StudentViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_student, parent, false)
        return StudentViewHolder(view)
    }

    override fun onBindViewHolder(holder: StudentViewHolder, position: Int) {
        val student = students[position]
        holder.bind(student)
    }

    override fun getItemCount(): Int = students.size

    inner class StudentViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val nameTextView: TextView = itemView.findViewById(R.id.tvName)
        private val idTextView: TextView = itemView.findViewById(R.id.tvId)
        private val deleteButton: Button = itemView.findViewById(R.id.btnDelete)

        fun bind(student: Student) {
            nameTextView.text = student.name
            idTextView.text = student.id

            itemView.setOnClickListener {
                onItemClick(student)
            }

            deleteButton.setOnClickListener {
                onDelete(student)
            }
        }
    }
}
