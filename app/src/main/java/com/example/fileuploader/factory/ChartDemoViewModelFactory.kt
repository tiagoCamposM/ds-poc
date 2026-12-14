package com.example.fileuploader.factory

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.feature.chart.presentation.viewmodel.ChartFeatureViewModel
import com.example.feature.chart.presentation.viewmodel.ChartStringProvider

class ChartDemoViewModelFactory(
    private val appContext: Context,
) : ViewModelProvider.Factory, ChartStringProvider {

    override fun getPresetSelectedMessage(presetId: String): String {
        return appContext.getString(com.example.feature.chart.R.string.chart_preset_selected_message, presetId)
    }

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (!modelClass.isAssignableFrom(ChartFeatureViewModel::class.java)) {
            error("Unknown ViewModel class: ${modelClass.name}")
        }
        @Suppress("UNCHECKED_CAST")
        return ChartFeatureViewModel(
            stringProvider = this,
        ) as T
    }
}
