package vn.edu.hust.dssv

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.databinding.DataBindingUtil
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import vn.edu.hust.dssv.databinding.FragmentStudentDetailBinding

class StudentDetailFragment : Fragment() {
    private val viewModel: StudentViewModel by activityViewModels()
    private lateinit var binding: FragmentStudentDetailBinding

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = DataBindingUtil.inflate(inflater, R.layout.fragment_student_detail, container, false)
        binding.lifecycleOwner = viewLifecycleOwner
        binding.vm = viewModel

        binding.btnUpdate.setOnClickListener {
            viewModel.applyEdit()
            findNavController().navigateUp()
        }
        return binding.root
    }
}
