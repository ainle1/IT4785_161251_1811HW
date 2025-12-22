package vn.edu.hust.dssv

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.databinding.DataBindingUtil
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import vn.edu.hust.dssv.databinding.FragmentAddStudentBinding

class AddStudentFragment : Fragment() {
    private val viewModel: StudentViewModel by activityViewModels()
    private lateinit var binding: FragmentAddStudentBinding

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = DataBindingUtil.inflate(inflater, R.layout.fragment_add_student, container, false)
        binding.lifecycleOwner = viewLifecycleOwner
        binding.vm = viewModel

        binding.btnSave.setOnClickListener {
            viewModel.addFromForm()
            findNavController().navigateUp()
        }
        return binding.root
    }
}
