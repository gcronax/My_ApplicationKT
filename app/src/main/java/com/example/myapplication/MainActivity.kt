package com.example.myapplication

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Card
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SuggestionChip
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.VerticalAlignmentLine
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.myapplication.ui.theme.MyApplicationTheme
import com.example.myapplication.ui.theme.Primary
import com.example.myapplication.ui.theme.blanco
import com.example.myapplication.ui.theme.fuente
import kotlinx.coroutines.launch
import kotlin.math.round

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                var tituloPasado by rememberSaveable { mutableStateOf("Comunitat Valenciana") }
                var show by remember { mutableStateOf(false) }

                val navController = rememberNavController()
                val snackbarHostState = remember { SnackbarHostState() }

                Scaffold(modifier = Modifier.fillMaxSize(),
                    snackbarHost = { SnackbarHost(hostState = snackbarHostState) },

                    topBar = {
                        CenterAlignedTopAppBar(
                            title = {

                                Row (
                                    verticalAlignment = Alignment.CenterVertically
                                ){
                                    Image(painter=painterResource( R.drawable.logo),
                                        contentDescription = null)
                                    Text(text = tituloPasado,
                                        fontFamily = fuente
                                    )
                                }

                            }
                        )
                    },
                    floatingActionButton = {
                        if (show){
                            FloatingActionButton(
                                onClick = { show=false
                                    navController.navigate("Principal")
                                    tituloPasado= "Comunitat Valenciana"
                                }
                            ) {
                                Icon(Icons.AutoMirrored.Filled.ArrowBack, "Floating action button.")
                            }
                        }

                    }
                )
                { innerPadding ->

                    NavHost(navController = navController, startDestination = "Principal") {
                        composable("Principal") {
                            principal(modifier = Modifier.padding(innerPadding),navController,{ tituloPasado = it },{ show = it })
                        }
                        composable("Secundario") {
                            secundario(modifier = Modifier.padding(innerPadding),
                                tituloPasado,snackbarHostState)
                        }

                    }
                }
            }
        }
    }
}

@Composable
fun principal(modifier: Modifier,navController: NavHostController,titulo: (String) -> Unit,show: (Boolean)->Unit) {

    Column (
        modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Box(
            modifier = Modifier.padding(5.dp).clickable(
                onClick = {
                    titulo("Alicante")
                    show(true)
                    navController.navigate("Secundario")
                }
            )
        ) {

            Image(
                painter = painterResource(R.drawable.alicante),
                contentDescription = null
            )
            Text(
                text = "Alicante",
                modifier = Modifier.padding(5.dp),
                fontFamily = fuente,
                color = blanco

            )
        }
        Box(
            modifier = Modifier.padding(5.dp).clickable(
                onClick = {
                    titulo("Castello")
                    show(true)
                    navController.navigate("Secundario")
                }
            )
        ) {

            Image(
                painter = painterResource(R.drawable.castellon_de_la_plana),
                contentDescription = null
            )
            Text(
                text = "Castello",
                modifier = Modifier.padding(5.dp),
                fontFamily = fuente,
                color = blanco
            )
        }
        Box(
            modifier = Modifier.padding(5.dp).clickable(
                onClick = {
                    titulo("Valencia")
                    show(true)
                    navController.navigate("Secundario")
                }
            )

        ) {

            Image(
                painter = painterResource(R.drawable.valencia),
                contentDescription = null
            )
            Text(
                text = "Valencia",
                modifier = Modifier.padding(5.dp),
                fontFamily = fuente,
                color = blanco
            )
        }

        Row {
            val context = LocalContext.current

            SuggestionChip(
                onClick = {
                    Toast.makeText(context, "Turisme Rural", Toast.LENGTH_LONG).show()
                },
                label = {
                    Text("Turisme Rural")
                }

            )
            SuggestionChip(
                onClick = {
                    Toast.makeText(context, "Turisme de Costa", Toast.LENGTH_LONG).show()
                },
                label = {
                    Text("Turisme de Costa")
                }

            )
            SuggestionChip(
                onClick = {
                    Toast.makeText(context, "Turisme Cultural", Toast.LENGTH_LONG).show()
                },
                label = {
                    Text("Turisme Cultural")
                }

            )


        }
    }
}
@Composable
fun secundario(modifier: Modifier,titulo: String,snackbarHostState:SnackbarHostState ){
    data class comarcas(
        val Comarca: String,
        val Capital: String,
        val Poblacion: String,
        val Imagen: Int,
        val Descripcion: String,
        val Latitud: Double,
        val Longitud: Double,


        )
    val cardsCasrellon = remember {
        mutableStateListOf(
            comarcas(
                "L'Alcalatén",
                "L'Alcora",
                "16.036",
                R.drawable.penyagolosa,
                "L'Alcalatén és una comarca del nord del País Valencià, amb capital a " +
                        "l'Alcora. Limita al nord amb l'Alt Maestrat i l'Aragó, a l'est amb la Plana Alta, al " +
                        "sud amb la Plana Baixa i a l'oest amb l'Alt Millars.",
                40.0744223,
                -0.2138589
            ),
            comarcas(
                "L'Alt Maestrat",
                "Albocàsser",
                "7.128",
                R.drawable.albocasser,
                "L'Alt Maestrat és una comarca valenciana del nord i muntanyosa, amb " +
                        "capital a Albocàsser. Limita al nord amb els Ports, a l'oest amb l'Aragó, al sud amb " +
                        "l'Alcalatén i a l'est amb el Baix Maestrat i la Plana Alta.",
                40.3571915,
                0.0245058
            ),
            comarcas(
                "El Baix Maestrat",
                "Vinaròs",
                "82.120",
                R.drawable.alcala_chivert,
                "El Baix Maestrat és una comarca del nord del País Valencià, amb capital a " +
                        "Vinaròs. Fa de límit nord-oriental amb Catalunya, per la comarca del Montsià, i toca " +
                        "la comarca aragonesa del Matarranya. A l'est limita amb la mar Mediterrània. Al sud " +
                        "limita amb la Plana Alta i a l'interior (oest) limita amb l'Alt Maestrat i els " +
                        "Ports.",
                40.4703992,
                0.4746076
            ),
            comarcas(
                "La Plana Alta",
                "Castelló de la Plana",
                "243.056",
                R.drawable.castellon_de_la_plana,
                "La Plana Alta és una comarca costera del nord del País Valencià, amb " +
                        "capital a Castelló de la Plana.",
                39.9860347,
                -0.0377354
            ),
            comarcas(
                "La Plana Baixa",
                "Borriana",
                "191.859",
                R.drawable.mijares_sitjar_ribesalbes,
                "La Plana Baixa és una comarca valenciana, costanera i valencianoparlant " +
                        "del nord del País Valencià, amb capital a Borriana. Limita al nord amb la Plana Alta i " +
                        "l'Alcalatén, a l'est amb la mar Mediterrània, al sud amb el Camp de Morvedre, a l'oest " +
                        "amb l'Alt Millars i l'Alt Palància. ",
                39.8873342,
                -0.0838341
            ),
            comarcas(
                "Els Ports",
                "Morella",
                "4.434",
                R.drawable.morella,
                "Els Ports és una comarca valenciana del nord muntanyenca, amb capital a " +
                        "Morella; de paisatges espectaculars molt muntanyencs, nombrosos jaciments arqueològics " +
                        "i paleontològics, i gastronomia diversa. És la comarca amb major percentatge de " +
                        "valencianoparlants del País Valencià (més del 80% saben parlar valencià)",
                40.6188277,
                -0.0998026
            ),
            comarcas(
                "L'Alt Palànicia",
                "Sogorb",
                "24.737",
                R.drawable.sogorb,
                "L'Alt Palància és una comarca de l'interior del País Valencià, amb capital " +
                        "a Sogorb. Limita al nord amb l'Alt Millars, a l'est amb la Plana Baixa i el Camp de " +
                        "Morvedre, al sud amb el Camp de Túria i a l'oest amb els Serrans i l'Aragó.",
                39.8519011,
                -0.4895537
            ),
            comarcas(
                "L'Alt Millars",
                "Cirat",
                "4.055",
                R.drawable.alt_millars,
                "L'Alt Millars, o la Conca del Millars, és una comarca d'interior i " +
                        "muntanyosa del nord de la Comunitat Valenciana, amb capital a Cirat. Limita al nord i " +
                        "oest amb Aragó, a l'est amb l'Alcalatén i al sud amb la Plana Baixa i l'Alt Palància. " +
                        "Es tracta d'una de les dues comarques de l'interior de la província de Castelló on es " +
                        "parla el castellà.",
                40.0547973,
                -0.462651
            )
        )
    }
    if (titulo=="Castello"){
        val scope = rememberCoroutineScope()
        LazyColumn(
            modifier = modifier.fillMaxSize(),
            content = {
                items(cardsCasrellon.size) { indice ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(5.dp)
                            .clickable {
                                scope.launch {
                                    snackbarHostState.showSnackbar(
                                        cardsCasrellon[indice].Descripcion,
                                        duration = SnackbarDuration.Short
                                    )
                                }
                            }
                    ) {
                        Row (){
                            Box {
                                Image(
                                    painter = painterResource(id = cardsCasrellon[indice].Imagen),
                                    contentDescription = null,
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier
                                        .width(220.dp).height(220.dp)
                                )
                                Text(
                                    text = cardsCasrellon[indice].Comarca,
                                    modifier = Modifier.padding(5.dp) ,
                                    fontWeight = FontWeight.Bold,
                                    fontFamily = fuente,
                                    color = blanco
                                )
                            }
                            Column (
                                verticalArrangement = Arrangement.Center,
                                horizontalAlignment = Alignment.CenterHorizontally
                            ){
                                Text(
                                    text = cardsCasrellon[indice].Capital,
                                    modifier = Modifier.padding(5.dp),
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "Habitants: ${cardsCasrellon[indice].Poblacion}",
                                    modifier = Modifier.padding(5.dp),
                                )
                                Text(
                                    text = "Lat: ${cardsCasrellon[indice].Latitud}",
                                    modifier = Modifier.padding(5.dp),
                                )
                                Text(
                                    text = "Long: ${cardsCasrellon[indice].Longitud}",
                                    modifier = Modifier.padding(5.dp),
                                )

                            }
                        }



                    }
                }
            }
        )
    }

}

