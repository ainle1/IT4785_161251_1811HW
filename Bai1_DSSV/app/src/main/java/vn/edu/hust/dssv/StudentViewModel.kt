package vn.edu.hust.dssv

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class StudentViewModel : ViewModel() {
    val students: MutableLiveData<MutableList<Student>> = MutableLiveData(mutableListOf())

    val newId = MutableLiveData("")
    val newName = MutableLiveData("")
    val newPhone = MutableLiveData("")
    val newAddress = MutableLiveData("")

    val editId = MutableLiveData("")
    val editName = MutableLiveData("")
    val editPhone = MutableLiveData("")
    val editAddress = MutableLiveData("")
    var editIndex: Int = -1

    fun addFromForm() {
        val id = newId.value?.trim().orEmpty()
        val name = newName.value?.trim().orEmpty()
        val phone = newPhone.value?.trim().orEmpty()
        val address = newAddress.value?.trim().orEmpty()
        if (id.isEmpty() || name.isEmpty()) return
        val list = students.value ?: mutableListOf()
        list.add(Student(id = id, name = name, phone = phone, address = address))
        students.value = list
        newId.value = ""
        newName.value = ""
        newPhone.value = ""
        newAddress.value = ""
    }

    fun startEdit(student: Student, index: Int) {
        editIndex = index
        editId.value = student.id
        editName.value = student.name
        editPhone.value = student.phone
        editAddress.value = student.address
    }

    fun applyEdit() {
        val index = editIndex
        if (index < 0) return
        val list = students.value ?: return
        if (index >= list.size) return
        val id = editId.value?.trim().orEmpty()
        val name = editName.value?.trim().orEmpty()
        val phone = editPhone.value?.trim().orEmpty()
        val address = editAddress.value?.trim().orEmpty()
        if (id.isEmpty() || name.isEmpty()) return
        list[index] = Student(id = id, name = name, phone = phone, address = address)
        students.value = list
    }

    fun delete(student: Student) {
        val list = students.value ?: return
        val idx = list.indexOf(student)
        if (idx >= 0) {
            list.removeAt(idx)
            students.value = list
        }
    }
}
