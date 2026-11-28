package com.example.lab_widgets.widget

import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.GlanceAppWidgetReceiver

class PetMinWidget : GlanceAppWidgetReceiver() {
    override val glanceAppWidget: GlanceAppWidget = PetMinWidgetContent()
}
