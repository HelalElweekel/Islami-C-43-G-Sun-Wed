package com.route.islamic43gsunwed.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.route.islamic43gsunwed.databinding.FragmentHadethBinding
import com.route.islamic43gsunwed.databinding.FragmentQuranBinding
import com.route.islamic43gsunwed.databinding.FragmentTasbeehBinding
import java.sql.Array
import kotlin.properties.Delegates

class TasbeehFragment : Fragment() {
    private lateinit var binding: FragmentTasbeehBinding

     var counter = 0
    var azkarIndex = 0
    private var azkarList: List<String> = listOf<String>("الله أكبر" , "الحمد لله" , "سبحان الله" , "لا اله الا الله وحده لا شريك")
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View? {
        binding = FragmentTasbeehBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.bodySebha.setOnClickListener {
            binding.bodySebha.animate().rotationBy(360f)
            CheckCounter()
            binding.tasbeeh.text = azkarList[azkarIndex]

        }
    }

    private fun CheckCounter() {
        counter++
        binding.numberOfTasbeeh.text = counter.toString()
        if (azkarIndex == 3) {
            azkarIndex = 0
            counter = 0
            binding.tasbeeh.text = azkarList[azkarIndex]
        }
        else if (counter %33 == 0){
            counter = 0
            azkarIndex ++
            binding.tasbeeh.text = azkarList[azkarIndex]

        }

}
}
