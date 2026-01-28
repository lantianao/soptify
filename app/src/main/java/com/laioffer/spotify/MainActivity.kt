package com.laioffer.spotify

import android.os.Bundle
import android.util.Log
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.material.darkColors
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.NavigationUI
import coil.compose.AsyncImage
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.laioffer.spotify.database.DatabaseDao
import com.laioffer.spotify.datamodel.Album
import com.laioffer.spotify.datamodel.Section
import com.laioffer.spotify.network.NetworkApi
import com.laioffer.spotify.network.NetworkModule
import com.laioffer.spotify.player.PlayerBar
import com.laioffer.spotify.player.PlayerViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import retrofit2.Call
import javax.inject.Inject


//dependency injection
// customized extend AppCompatActivity
@AndroidEntryPoint
class MainActivity : AppCompatActivity() {
    private val TAG = "lifecycle"
    @Inject
    lateinit var api: NetworkApi
    @Inject
    lateinit var databaseDao: DatabaseDao
    private val playerViewModel: PlayerViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
//        onCreate 是 Activity 创建时第一个执行的方法
//        super.onCreate 必须先调用
        super.onCreate(savedInstanceState)
        Log.d(TAG, "We are at onCreate()")
//        setContent {
//            SpotifyTheme {
//                // A surface container using the 'background' color from the theme
//                Surface(
//                    modifier = Modifier.fillMaxSize(),
//                    color = MaterialTheme.colors.background
//                ) {
////                    Greeting("Android")
//                    //HelloContent()
//                    AlbumCover()
//                }
//            }
//        }
        //加载 XML 布局
        setContentView(R.layout.activity_main)

//        获取底部导航栏
//        nav_view 是 BottomNavigationView
//        用来让用户点击切换页面
        val navView = findViewById<BottomNavigationView>(R.id.nav_view)
        // navHost, navController
        // using navController to change the fragment in navHost
        val navHostFragment =supportFragmentManager
            .findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        val navController = navHostFragment.navController
        navController.setGraph(R.navigation.nav_graph)
//        点击底部导航项 → 自动切换 Fragment
//        自动处理选中状态
        NavigationUI.setupWithNavController(navView, navController)

        // https://stackoverflow.com/questions/70703505/navigationui-not-working-correctly-with-bottom-navigation-view-implementation
        navView.setOnItemSelectedListener{
            NavigationUI.onNavDestinationSelected(it, navController)
            navController.popBackStack(it.itemId, inclusive = false)
            true
        }
        // Test Retrofit
//        val retrofit = NetworkModule.provideRetrofit()
//        val api: NetworkApi = retrofit.create(NetworkApi::class.java)
        val responseCall: Call<List<Section>> = api.getHomeFeed()
        val playerBar = findViewById<ComposeView>(R.id.player_bar)
        playerBar.apply {
            setContent {
                MaterialTheme(colors = darkColors()) {
                    PlayerBar(
                        playerViewModel
                    )
                }
            }
        }

        GlobalScope.launch(Dispatchers.IO) {
            val response = responseCall.execute()
            val sections = response.body()
            Log.d("Network", sections.toString())
        }
        // remember it runs everytime you start the app
        GlobalScope.launch {
            withContext(Dispatchers.IO) {
                val album = Album(
                    id = 1,
                    name =  "Hexagonal",
                    year = "2008",
                    cover = "https://upload.wikimedia.org/wikipedia/en/6/6d/Leessang-Hexagonal_%28cover%29.jpg",
                    artists = "Lesssang",
                    description = "Leessang (Korean: 리쌍) was a South Korean hip hop duo, composed of Kang Hee-gun (Gary or Garie) and Gil Seong-joon (Gil)"
                )
                databaseDao.favoriteAlbum(album)
            }
        }


    }
}
//Activity
//├── NavHostFragment   ← 负责“显示”
//│      └── Fragment A
//│      └── Fragment B
//│      └── Fragment C
//│
//└── NavController     ← 负责“切换”


//@Composable
//fun ArtistCardBox() {
//    Box {
//        Text("Alfred Sisley")
//        Text("3 minutes ago")
//    }
//}
//
//@Composable
//fun ArtistCardColumn() {
//    Column {
//        Text("Alfred Sisley")
//        Text("3 minutes ago")
//    }
//}
//
//@Composable
//fun ArtistCardRow() {
//    Row {
//        Text("Alfred Sisley")
//        Text("3 minutes ago")
//    }
//}
//
//@Preview
//@Composable
//fun PreviewArtistCardBox() {
//    SpotifyTheme {
//        Surface {
//            ArtistCardBox()
//        }
//    }
//}
//
//@Preview
//@Composable
//fun PreviewArtistCardRow() {
//    SpotifyTheme {
//        Surface {
//            ArtistCardRow()
//        }
//    }
//}
//
//@Preview
//@Composable
//fun PreviewArtistCardColumn() {
//    SpotifyTheme {
//        Surface {
//            ArtistCardColumn()
//        }
//    }
//}

//fillMaxWidth() → 撑满宽度
//
//wrapContentHeight() → 高度包内容
//
//background(Color.Yellow) → 背景先画
//
//padding(24.dp) → 内边距
//@Composable
//private fun Greeting(name: String) {
//    Column(modifier = Modifier
//        .fillMaxWidth()
//        .wrapContentHeight()
////        .padding(24.dp)
//        .background(Color.Yellow)
//        .padding(24.dp)
//
//    ) {
//        Text(text = "Hello,")
//        Text(text = name)
//    }
//}
//
//@Composable
//fun HelloContent() {
////    var name: String = "" // state
//    // by: delegation
//    //composable再刷新时会reset
//    //记住之前的状态防止name被reset
//    var name by remember { mutableStateOf("") } // 声明state
//    Column {
//        if (name.isNotEmpty()) {
//            Text(
//                modifier = Modifier.padding(bottom = 8.dp),
//                text = "Hello! $name",
//                style = MaterialTheme.typography.body2
//            )
//        }
//        OutlinedTextField(
//            value = name,
//            onValueChange = {
//                name = it//这是一个lambda函数，it：只有一个参数时的默认名字
//            },
//            label = { Text(text = "name") }
//        )
//    }
//}
//
//@Composable
////(String) -> Unit:接收一个 String 参数，不返回值的函数;Unit类似于Void
//fun HelloContentStateless(name: String, onNameChange: (String) -> Unit) {
//    Column {
//        if (name.isNotEmpty()) {
//            Text(
//                modifier = Modifier.padding(bottom = 8.dp),
//                text = "Hello! $name",
//                style = MaterialTheme.typography.body2
//            )
//        }
//        OutlinedTextField(
//            value = name,
//            onValueChange = onNameChange,
//            label = { Text(text = "name") }
//        )
//    }
//}
//
//@Preview(showBackground = true)
//@Composable
//fun PreviewGreeting() {
//    SpotifyTheme {
//        Surface {
//            HelloContent()
//        }
//    }
//}

@Composable
fun AlbumCover() {
    Column {
        Box(modifier = Modifier.size(160.dp)) {
            // "https://upload.wikimedia.org/wikipedia/en/d/d1/Stillfantasy.jpg"
//            Image(painter = , contentDescription = )
            AsyncImage(
                model = "https://upload.wikimedia.org/wikipedia/en/d/d1/Stillfantasy.jpg",
                contentDescription = null,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.FillBounds)
            Text(
                text = "Still Fantasy",
                color = Color.White,
                modifier = Modifier
                    .padding(bottom = 4.dp, start = 2.dp)
                    .align(Alignment.BottomStart)
            )
        }
        Text(
            text = "Jay Chou",
            modifier = Modifier.padding(top = 4.dp, start = 2.dp),
            color = Color.LightGray,
            // kotlin data class
            style = MaterialTheme.typography.body2.copy(fontWeight = FontWeight.Bold)
        )
    }
}


