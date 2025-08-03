package com.felfeit.githubuser.utils

import android.content.Context
import android.view.LayoutInflater
import androidx.appcompat.app.AlertDialog
import com.felfeit.githubuser.R

object LoadingDialog {
    private var dialog: AlertDialog? = null

    fun show(context: Context) {
        if (dialog?.isShowing == true) {
            return
        }

        val builder = AlertDialog.Builder(context)
        val view = LayoutInflater.from(context).inflate(R.layout.dialog_loading, null)
        builder.setView(view)
        dialog = builder.create()
        dialog?.setCancelable(false)
        dialog?.show()
    }

    fun hide() {
        if (dialog?.isShowing == true) {
            dialog?.dismiss()
            dialog = null
        }
    }
}