package com.example.myapplication

import android.content.res.Configuration
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.integerResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.myapplication.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    NumbersGrid()
                }
            }
        }
    }
}

class NumbersViewModel : ViewModel() {
    val items = mutableStateListOf<Int>()

    fun addItem() {
        items.add(items.size)
    }

    fun addItems(count: Int) {
        repeat(count) {
            addItem()
        }
    }

    fun initializeWithCount(count: Int) {
        if (items.isEmpty()) {
            addItems(count)
        }
    }
}

@Composable
fun NumbersGrid(
    viewModel: NumbersViewModel = viewModel()
) {
    val items = viewModel.items
    val startedRectangles = integerResource(R.integer.started_rectangles)
    LaunchedEffect(Unit) {
        viewModel.initializeWithCount(startedRectangles)
    }
    val configuration = LocalConfiguration.current
    val portraitColumns = integerResource(R.integer.portrait_columns)
    val landscapeColumns = integerResource(R.integer.landscape_columns)
    val columnsCount =
        if (configuration.orientation == Configuration.ORIENTATION_PORTRAIT) portraitColumns else landscapeColumns

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
    ) {
        LazyVerticalGrid(
            columns = GridCells.Fixed(columnsCount),
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(bottom = dimensionResource(R.dimen.list_bottom_padding))
        ) {
            items(
                items.size
            ) { position ->
                val number = items[position]
                val color =
                    if (number % 2 == 0) colorResource(R.color.even_color) else colorResource(R.color.odd_color)

                Box(
                    modifier = Modifier
                        .padding(dimensionResource(R.dimen.rectangle_padding))
                        .background(color = color)
                        .aspectRatio(1f),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "$number",
                        color = colorResource(R.color.text_white),
                        fontSize = integerResource(R.integer.rectangle_text_size).sp
                    )
                }
            }
        }

        Button(
            onClick = { viewModel.addItem() },
            modifier = Modifier
                .align(Alignment.End)
                .padding(dimensionResource(R.dimen.button_padding))
                .size(dimensionResource(R.dimen.button_size)),
            colors = ButtonDefaults.buttonColors(
                containerColor = colorResource(R.color.button_background),
                contentColor = colorResource(R.color.button_text)
            ),
            shape = RoundedCornerShape(dimensionResource(R.dimen.button_radius)),
            elevation = ButtonDefaults.buttonElevation(defaultElevation = dimensionResource(R.dimen.button_elevation))
        ) {
            Text(
                text = stringResource(R.string.add_button),
                fontSize = integerResource(R.integer.button_text_size).sp
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun NumbersGridPreview() {
    NumbersGrid()
}