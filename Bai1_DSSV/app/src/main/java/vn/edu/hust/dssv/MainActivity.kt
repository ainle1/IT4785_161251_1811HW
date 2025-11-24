package vn.edu.hust.dssv

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var adapter: StudentAdapter
    private val students = mutableListOf<Student>()
    private var selectedStudent: Student? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val edtName: EditText = findViewById(R.id.edtName)
        val edtID: EditText = findViewById(R.id.edtID)
        val btnAdd: Button = findViewById(R.id.btnAdd)
        val btnUpdate: Button = findViewById(R.id.btnUpdate)
        val rcv: RecyclerView = findViewById(R.id.rcvStudents)

        adapter = StudentAdapter(
            students,
            onItemClick = { student ->
                selectedStudent = student
                edtName.setText(student.name)
                edtID.setText(student.id)
            },
            onDelete = { student ->
                students.remove(student)
                adapter.updateData(students) // <-- Sửa ở đây
            }
        )

        rcv.layoutManager = LinearLayoutManager(this)
        rcv.adapter = adapter

        btnAdd.setOnClickListener {
            val name = edtName.text.toString().trim()
            val id = edtID.text.toString().trim()
            if (name.isNotEmpty() && id.isNotEmpty()) {
                students.add(Student(name, id))
                adapter.updateData(students) // <-- Sửa ở đây
                edtName.text.clear()
                edtID.text.clear()
            }
        }

        btnUpdate.setOnClickListener {
            selectedStudent?.let { studentToUpdate ->
                val index = students.indexOf(studentToUpdate)
                if (index != -1) {
                    students[index].name = edtName.text.toString().trim()
                    students[index].id = edtID.text.toString().trim()
                    adapter.updateData(students) // <-- Sửa ở đây
                }
            }
        }
    }
}
