package com.varivoda.igor.autokola_testovi2019.ui.test.util

import android.app.AlertDialog
import android.content.Context
import android.content.res.ColorStateList
import android.graphics.Color
import android.view.View
import androidx.databinding.DataBindingUtil
import androidx.fragment.app.FragmentActivity
import com.varivoda.igor.autokola_testovi2019.R
import com.varivoda.igor.autokola_testovi2019.databinding.CancelExamPopupBinding
import com.varivoda.igor.autokola_testovi2019.ui.shared.layoutInflater
import com.varivoda.igor.autokola_testovi2019.ui.shared.setFullSizeDialog
import com.varivoda.igor.autokola_testovi2019.ui.shared.setWindowAttributes

class CancelExamPopup {

    companion object {

        fun getPopup(
            fragmentActivity: FragmentActivity,
            context: Context,
            isTimeExpired: Boolean,
            isQuiz: Boolean = false,
            isPractice: Boolean = false,
            onConfirm: () -> Unit
        ): AlertDialog {

            val builder = AlertDialog.Builder(
                context,
                R.style.fullScreenDialog
            )

            val binding = DataBindingUtil.inflate<CancelExamPopupBinding>(
                context.layoutInflater,
                R.layout.cancel_exam_popup,
                null,
                false
            )

            builder.setView(binding.root)

            val dialog = builder.create()

            fragmentActivity.setFullSizeDialog(binding.root)
            dialog.setWindowAttributes()

            binding.title.setTextColor(
                Color.parseColor("#0C2345")
            )

            binding.confirm.backgroundTintList =
                ColorStateList.valueOf(
                    Color.parseColor("#FDE047")
                )

            binding.confirm.setTextColor(
                Color.parseColor("#0C2345")
            )

            binding.cancel.backgroundTintList =
                ColorStateList.valueOf(
                    Color.parseColor("#FEE2E2")
                )

            binding.cancel.setTextColor(
                Color.parseColor("#DC2626")
            )

            if (isPractice) {
                binding.title.text = "Želiš li prekinuti vježbanje?"
                binding.cancel.text = "Prekini vježbanje"
                binding.confirm.text = "Nastavi vježbanje"
            } else if (isQuiz) {

                binding.title.text = "Želiš li prekinuti kviz?"
                binding.cancel.text = "Prekini kviz"
                binding.confirm.text = "Nastavi kviz"


            }

            if (isTimeExpired) {

                binding.title.text =
                    "Isteklo vam je vrijeme! Niste položili ispit!"

                binding.cancel.visibility = View.GONE
                binding.confirm.text = "Završi ispit"

                binding.confirm.setOnClickListener {
                    dialog.dismiss()
                    onConfirm.invoke()
                }

            } else {

                binding.cancel.setOnClickListener {
                    dialog.dismiss()
                    onConfirm.invoke()
                }

                binding.confirm.setOnClickListener {
                    dialog.dismiss()
                }
            }

            return dialog
        }
    }
}