package com.example.calendereventcompose

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.calendereventcompose.ui.theme.CalenderEventComposeTheme
import com.himanshoe.kalendar.Kalendar
import com.himanshoe.kalendar.KalendarEvent
import com.himanshoe.kalendar.KalendarEvents
import com.himanshoe.kalendar.KalendarType
import com.himanshoe.kalendar.ui.firey.DaySelectionMode
import kotlinx.datetime.Clock
import kotlinx.datetime.DateTimeUnit
import kotlinx.datetime.TimeZone
import kotlinx.datetime.plus
import kotlinx.datetime.todayIn

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CalenderEventComposeTheme {
                CalendarEvent()
            }
        }
    }
}
@Composable
fun CalendarEvent(){
    Column {
        val events = (0..5).map {
            KalendarEvent(
                date = Clock.System.todayIn(
                    TimeZone.currentSystemDefault()
                ).plus(it,DateTimeUnit.DAY),
                eventName = it.toString(),
            )
        }
        val events1 = (0..5).map {
            KalendarEvent(
                date = Clock.System.todayIn(
                    TimeZone.currentSystemDefault()
                ).plus(it,DateTimeUnit.DAY),
                eventName = it.toString(),
            )
        }
        Kalendar(
            currentDay = Clock.System.todayIn(
                TimeZone.currentSystemDefault()
            ) ,
            kalendarType = KalendarType.Oceanic,
            events = KalendarEvents(events1 + events1 + events1)
        )
        Spacer(modifier = Modifier.padding(vertical = 8.dp))
        Kalendar(
            currentDay = Clock.System.todayIn(
                TimeZone.currentSystemDefault()
            ),
            kalendarType = KalendarType.Firey,
            daySelectionMode = DaySelectionMode.Range,
            events = KalendarEvents(events1 + events1 + events1),
            onRangeSelected = { range, rangeEvents ->
                Log.d(":KalenderEvent", range.toString())
                Log.d(":EventSelector", rangeEvents.toString())
            }
        )
        Spacer(modifier = Modifier.padding(vertical = 8.dp))
        com.himanshoe.kalendar.endlos.Kalendar(modifier = Modifier.fillMaxSize())
        Kalendar(
            currentDay = Clock.System.todayIn(
                TimeZone.currentSystemDefault()
            ),
            kalendarType = KalendarType.Firey,
            modifier = Modifier.fillMaxSize(),
            events = KalendarEvents(events + events)
        )
    }
}
@Preview
@Composable
fun CalendarEventPreview(){
    CalenderEventComposeTheme {
        CalendarEvent()
    }
}

