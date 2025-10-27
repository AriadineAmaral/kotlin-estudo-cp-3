package br.com.fiap.doceria

import BoardDoceCard
import DocePublisherCard
import DoceSearchBar
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FormatListBulleted
import androidx.compose.material.icons.filled.FormatListNumberedRtl
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ViewList
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import br.com.fiap.doceria.repository.getAllBoardDoces
import br.com.fiap.doceria.repository.getAllDocesPublishers
import br.com.fiap.doceria.repository.getBoardDoceBy
import br.com.fiap.doceria.repository.getBoardDocesBy
import br.com.fiap.doceria.ui.theme.DoceriaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState:
                          Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
           DoceriaTheme {
                Scaffold(modifier =
                    Modifier.fillMaxSize()) { innerPadding ->
                    DoceriaScreen(modifier =
                        Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun DoceriaScreen(modifier: Modifier = Modifier) {



    var searchTextState by remember { mutableStateOf("") }
    var docePublisherState by remember { mutableStateOf(getAllDocesPublishers()) }
    var boardDocesListState by remember {mutableStateOf(getAllBoardDoces()) }
    var isGrid by remember { mutableStateOf(false) }

    Column(modifier = modifier
        .fillMaxSize()
        .background(color = Color(0xFF98C9D3))
        .padding(horizontal = 20.dp)
        ) {

        Row(
            modifier = modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Row(verticalAlignment = Alignment.CenterVertically) {
                Image(
                    painter = painterResource(id = R.drawable.ic_bonbon),
                    contentDescription = "Ícone de doce",
                    modifier = Modifier.size(40.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Doceria",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF493939)
                )
            }

            // Espaço que empurra o ícone para a direita
            Spacer(modifier = Modifier.weight(1f))


            IconButton(onClick = { isGrid = !isGrid }) {
                Icon(
                    imageVector = if (isGrid) Icons.Default.FormatListBulleted else Icons.Default.GridView,
                    contentDescription = if (isGrid) "Modo Lista" else "Modo Grade",
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(32.dp)
                )
            }
        }




        DoceSearchBar(
            label = "Pesquise",
            searchText = searchTextState,
            onSearchTextChange = {
                searchTextState = it
            },
            onSearch = {
                boardDocesListState =
                    getBoardDocesBy(it)
            },
            onClear = {
                searchTextState = ""
                boardDocesListState =
                    getAllBoardDoces()
            }
        )

        Spacer(modifier = Modifier.height(16.dp))
        LazyRow (
            contentPadding =
                PaddingValues(horizontal = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp))

        {


            items(docePublisherState){ docePublisher ->
                DocePublisherCard(docePublisher ){
                    boardDocesListState = getBoardDoceBy(it)
                }
            }
        }

        if (boardDocesListState.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(32.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment =
                        Alignment.CenterHorizontally
                ) {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = "Nenhum produto encontrado",
                        tint =
                            MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(64.dp)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Nenhum produto encontrado",
                        style =
                            MaterialTheme.typography.bodyLarge,
                        color =
                            MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        } else {
            Spacer(modifier = Modifier.height(16.dp))
            if (!isGrid){
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 8.dp)
                        .heightIn(max = 1200.dp), // limita o scroll interno
                            horizontalArrangement =
                        Arrangement.spacedBy(12.dp),
                    verticalArrangement =
                        Arrangement.spacedBy(12.dp)
                ) {
                    items(boardDocesListState) { doce ->
                        BoardDoceCard(doce, isGrid)
                    }
                }
            } else {
                LazyColumn(modifier =
                    Modifier.fillMaxWidth().padding(8.dp)) {
                    items(boardDocesListState) { doce ->
                        BoardDoceCard(doce, isGrid)
                    }
                }
            }



        }


    }



}