package com.example.bakeryapp2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.bakeryapp2.data.Datasource
import com.example.bakeryapp2.model.Items
import com.example.bakeryapp2.ui.theme.BakeryApp2Theme
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.navArgument
import android.net.Uri
import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.IconButton
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.runtime.remember
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextDecoration
import com.example.bakeryapp2.AuthoScreen
import com.google.firebase.auth.FirebaseAuth

//import io.github.jan.supabase.createSupabaseClient
private const val TAG = "MainActivity"

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(TAG, "onCreate Called")
        enableEdgeToEdge()
        setContent {
            BakeryApp2Theme {
                MainScreen()
            }
        }
    }

    //logging purpose
    override fun onStart() {
        super.onStart()
        Log.d(TAG, "onStart Called")

    }

    override fun onResume() {
        super.onResume()
        Log.d(TAG, "onResume Called")

    }

    override fun onRestart() {
        super.onRestart()
        Log.d(TAG, "onRestart Called")

    }

    override fun onPause() {
        super.onPause()
        Log.d(TAG, "onPause Called")

    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d(TAG, "onDestroy Called")

    }
}

@Composable
fun BakeryApp2() {
    val layoutDirection = LocalLayoutDirection.current
    Surface(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .padding(
                //adds left and right padding so the content doesnt get cut off
                start = WindowInsets.safeDrawing.asPaddingValues()
                    .calculateStartPadding(layoutDirection),
                end = WindowInsets.safeDrawing.asPaddingValues()
                    .calculateEndPadding(layoutDirection),
            ),
    ) {
        MainScreen()
    }
}

//getting client for supabase database - not used
//private fun gettingClient() {
//    val client = createSupabaseClient(
//        supabaseUrl = "https://vadbusuupgqfrkuwlqfo.supabase.co",
//        supabaseKey = "sb_publishable_BpQlrP2aXoRVyjbDUSp6kA_tZ0gUwH_"
//
//        )
//}

@Composable
fun MainScreen() {
    val navController = rememberNavController()
    var cartItems by rememberSaveable { mutableStateOf(listOf<Items>()) }

    //nav bar tabs
    val items = listOf(
        BottomNavItem.Home,
        BottomNavItem.Menu,
        BottomNavItem.Cart,
    )

    Scaffold(
        //Navigation Bar
        bottomBar = {
            NavigationBar(containerColor = Color(0xFFE0BBE4)
            ) {
                val currentRoute = navController.currentBackStackEntryAsState().value?.destination?.route

                items.forEach { item ->
                    NavigationBarItem(
                        icon = { Icon(
                                painterResource(id = item.icon),
                                contentDescription = item.title)
                               },
                        label = { Text(item.title) },
                        selected = currentRoute == item.screenRoute,
                        onClick = {
                            navController.navigate(item.screenRoute) {
                                popUpTo(navController.graph.startDestinationId) { inclusive = false }
                                launchSingleTop = true
                            }
                        },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = Color(0xFFBA55D3),
                            selectedTextColor = Color(0xFFBA55D3),
                            unselectedIconColor = Color(0xFFBA55D3),
                            unselectedTextColor = Color(0xFFBA55D3)
                        )
                    )
                }
            }
        }
    ) { innerPadding ->
        //Routing
        NavHost(
            navController = navController,
            startDestination = BottomNavItem.Home.screenRoute,//first screen shown
            modifier = Modifier.padding(innerPadding)
        ) {

            //home screen rout
            composable(BottomNavItem.Home.screenRoute) {
                HomeScreen(
                    onViewMenuClick = { navController.navigate(BottomNavItem.Menu.screenRoute) },
                    navController = navController
                )
            }

            //menu screen rout
            composable(BottomNavItem.Menu.screenRoute) {
                MenuScreen(onAddToCart = { item -> cartItems = cartItems + item },
                    navController = navController)
            }

            //cart screen
            composable(BottomNavItem.Cart.screenRoute) {
                CartScreen(
                    cartItems = cartItems,
                    onRemoveItem = { item -> cartItems = cartItems - item },
                    onAddItems = { items -> cartItems = cartItems + items },
                    navController = navController

                )
            }
            //login screen route
            composable(AuthoScreen.Login.route){
                LoginScreen (
                   onLoginSuccess = {
                       navController.navigate(AuthoScreen.Checkout.route){

                       }
                   },
                    onSignUpClick = {navController.navigate(AuthoScreen.SignUp.route)}
                )
            }

            //Signup screen route
            composable(AuthoScreen.SignUp.route){
                SignUpScreen (
                    onSignInSuccess = {navController.navigate(AuthoScreen.Checkout.route) {
                        popUpTo(AuthoScreen.Login.route) { inclusive = true }
                    }
                    }
                )
            }


            //item detail screen route, receives itemName as argument
            composable(
                "itemDetail/{itemName}",
                arguments = listOf(navArgument("itemName") { type = NavType.StringType })
            ) { backStackEntry ->
                //try to get "itemName"from nav argument,if null it exits
                val encodedName = backStackEntry.arguments?.getString("itemName") ?: return@composable
                val itemName = Uri.decode(encodedName)//decode the URI to get actual item name
                val allItems = Datasource().loadItems() + Datasource().loadHomeItems()
                val item = allItems.first {
                    LocalContext.current.getString(it.stringResourceId) == itemName
                }


                ItemDetailScreen(
                    item = item,
                    onAddToCart = { addedItem, quantity ->
                        repeat(quantity) { cartItems = cartItems + addedItem }
                    },
                    navController = navController
                )
            }
            //category menu screen route, receives category as argument
            composable(
                "categoryMenu/{category}",
                arguments = listOf(navArgument("category") { type = NavType.StringType })
            ) { backStackEntry ->
                val category = Uri.decode(backStackEntry.arguments?.getString("category") ?: "")
                CategoryMenuScreen(
                    category = category,
                    navController = navController,
                    onAddToCart = { item -> cartItems = cartItems + item })
            }
            //checkout screen route
            composable(AuthoScreen.Checkout.route){
                    CheckoutScreen(cartItems=cartItems, navController=navController)
                }
            //order confirmation screen
            composable("orderConfirmation") {
                OrderConfirmationScreen(navController = navController)
            }
            }

        }
    }

@Composable
//Full Menu screen
fun MenuScreen(
    onAddToCart: (Items) -> Unit,
    navController: NavHostController) {

    val items = Datasource().loadItems()//load all menu
    val context = LocalContext.current

    var searchQuery by rememberSaveable { mutableStateOf("") }//state for search
    var filteredItems by rememberSaveable {  mutableStateOf(items)}//filtered list

    Column {
        Text(
            "Menu",
            style = MaterialTheme.typography.headlineSmall,
            fontStyle = FontStyle.Italic,
            modifier = Modifier.padding(16.dp)
        )
        //search bar for menu items
       OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },//update search text
            placeholder = { Text("Search items...") },

            //search icon that filters items when tapped
           trailingIcon = {
                Icon(
                    painter = painterResource(R.drawable.baseline_arrow_forward_24),
                    contentDescription = "Search",
                    modifier = Modifier
                        .clickable {
                            //filter items based on search text
                            filteredItems = items.filter {
                                context.getString(it.stringResourceId)
                                    .contains(searchQuery, ignoreCase = true)
                            }
                        }
                        .padding(8.dp)
                )
            },
            shape=RoundedCornerShape(24.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp))

        //display menu items in a grid
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.padding(8.dp)
        ) {
            items(filteredItems.size) { index ->
                val item = filteredItems[index]


                Card(
                    modifier= Modifier
                        .fillMaxWidth()
                        .clickable{
                            //navigate to item detail screen
                            val encodedName = Uri.encode(context.getString(item.stringResourceId))
                            navController.navigate("itemDetail/$encodedName")
                        },
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                ) {
                    Column {
                        Image(
                            painter = painterResource(item.imageResourceId),
                            contentDescription = null,
                            modifier = Modifier.height(130.dp).fillMaxSize(),
                            contentScale = ContentScale.Crop
                        )

                        //item name and price
                        Text(
                            LocalContext.current.getString(item.stringResourceId),
                            modifier = Modifier.padding(start = 8.dp, top = 8.dp)
                        )

                        Text(
                            "$${item.price}",
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(start = 8.dp, bottom = 8.dp)
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Button(
                            onClick = { onAddToCart(items[index]) },//adds selected item to cart
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFBA55D3))

                        ) {
                            Text("Add to Cart")
                        }


                    }
                }
            }
        }
    }
}

//Cart Screen
@Composable
fun CartScreen(
    cartItems: List<Items>,
    onRemoveItem: (Items) -> Unit,
    onAddItems: (Items) -> Unit,
    navController: NavHostController) {

    //group items by their ID and count how many item is in the cart
    val groupedItems = cartItems.groupingBy { it.id }.eachCount()
    //create a list of pairs for easily display
    val groupedItemsWithDetails = groupedItems.map { (id, quantity) ->
        val item = cartItems.first { it.id == id }
        item to quantity
    }

    val totalPrice = groupedItemsWithDetails.sumOf {(item,quantity) ->item.price*quantity }
    Column(Modifier.padding(16.dp)) {
        Text("My Cart", style = MaterialTheme.typography.headlineSmall)

        if (groupedItems.isEmpty()) {
            Text("Your cart is empty", style = MaterialTheme.typography.bodyLarge)
        } else {

            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.weight(1f).fillMaxWidth()
            ) {
                items(groupedItemsWithDetails.size) { index -> val (item, quantity) = groupedItemsWithDetails.toList()[index]
                    Card {
                        Column {
                            Image(
                                painter = painterResource(item.imageResourceId),
                                contentDescription = stringResource(item.stringResourceId),
                                modifier = Modifier
                                    .height(130.dp)
                                    .fillMaxWidth(),
                                contentScale = ContentScale.Crop
                            )
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(8.dp)
                            ) {


                                Text(
                                    LocalContext.current.getString(item.stringResourceId),
                                    modifier = Modifier.weight(1f)
                                )

                                Text(quantity.toString(), fontWeight = FontWeight.Bold)
                                Spacer(Modifier.width(8.dp))

                                Button(
                                    onClick = { onAddItems(item) },
                                    modifier = Modifier.size(30.dp),
                                    contentPadding = PaddingValues(0.dp),
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = Color(0xFFBA55D3))
                                ) {
                                    Text("+", fontWeight = FontWeight.Bold)
                                }
                            }
                            Text(
                                "$${item.price}",
                                fontWeight=FontWeight.Bold,
                                modifier = Modifier.padding(start=8.dp,bottom=8.dp)
                            )


                            // Remove button
                            Button(
                                onClick = { onRemoveItem(item) },
                                modifier = Modifier.fillMaxWidth(),
                                colors= ButtonDefaults.buttonColors(
                                    containerColor = Color(0xFFBA55D3),
                                )
                            ) {
                                Text("Remove")
                            }
                        }
                    }
                } }

            Text(
                text = "Total: $${String.format("%.2f",totalPrice)}",
                style=MaterialTheme.typography.headlineSmall,
                modifier= Modifier
                    .padding(top=16.dp)
                    .fillMaxWidth(),
                textAlign= TextAlign.End
            )

            Button(
                onClick= {navController.navigate("login")}, //change to AuthoScreen.Login.route
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top=16.dp),
                colors= ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFBA55D3)
                )
            ){
                Text("checkout")
            }

        }
    }
}

//Homescreen
@Composable
fun HomeScreen(onViewMenuClick: () -> Unit, navController: NavHostController) {
    val homeItems = Datasource().loadHomeItems()
    val context = LocalContext.current

//shows welcome message and button to open menu
    Column(Modifier.padding(16.dp)) {
       Box(
           modifier= Modifier
               .fillMaxWidth()
               .height(120.dp)
               .clip(RoundedCornerShape(16.dp))
               .background(Color(0xFFE0BBE4))
               .padding(16.dp)
       ){
           Column(Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
               Text(
                   "Fresh Bakes",
                   style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
                   fontStyle = FontStyle.Italic,
                   textAlign = TextAlign.Center
        )


               Text(
                   "Fresh treats, baked daily",
                   style = MaterialTheme.typography.bodyMedium.copy(
                       fontWeight = FontWeight.Medium,
                       fontStyle = FontStyle.Italic,
                       fontSize = 18.sp
                   ),
                   textAlign = TextAlign.Center
               )
           }
       }

        Spacer(Modifier.height(12.dp))

        Text("Featured Items", style = MaterialTheme.typography.titleMedium)

               Spacer(Modifier.height(8.dp))



        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.weight(1f, fill = false)
        ) {
            items(homeItems.size) { index ->
                val item = homeItems[index]

                //card for each featured item
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            //navigate to category menu when card clicked
                            val categoryName = Uri.encode(context.getString(item.stringResourceId))
                            navController.navigate("categoryMenu/$categoryName")
                        },
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                ) {


                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(8.dp)
                    ) {
                        Image(
                            painter = painterResource(item.imageResourceId),
                            contentDescription = stringResource(item.stringResourceId),
                            modifier = Modifier.size(80.dp),
                            contentScale = ContentScale.Crop
                        )

                        Spacer(modifier = Modifier.width(16.dp))

                        //name of the featured item
                        Text(
                            text = LocalContext.current.getString(item.stringResourceId),
                            style = MaterialTheme.typography.titleMedium
                        )
                    }
                }
            }
        }

            Spacer(Modifier.height(16.dp))

        //button to view full menu
            Button(
                onClick = onViewMenuClick,
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFBA55D3),)
            )
                    {
                        Text("View Full Menu")
            }
        }
}

//Description Page
@Composable
fun ItemDetailScreen(item: Items,
                     onAddToCart: (Items, Int) -> Unit,
                     navController: NavHostController
){
    var quantity by remember { mutableStateOf(1)}


    Column (modifier = Modifier.padding(16.dp)){
        IconButton(onClick = { navController.popBackStack() }) {
            Icon(
                imageVector = Icons.Filled.ArrowBack,
                contentDescription = "Back",
                tint = Color(0xFFBA55D3)
            )
        }

        Spacer(Modifier.height(8.dp))
        //Title
        Text(
            text = LocalContext.current.getString(item.stringResourceId),
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            fontStyle = FontStyle.Italic,
            modifier = Modifier
                .fillMaxWidth(),
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(16.dp))

        Image(

            painter = painterResource(item.imageResourceId),
            contentDescription = stringResource(item.stringResourceId),
            modifier = Modifier.fillMaxWidth().height(250.dp)
                .clip(RoundedCornerShape(16.dp)),
            contentScale = ContentScale.Crop
        )

        Text(
            text = "Price: $${item.price}",
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.padding(top = 16.dp)
        )

        Text(
            text = item.description,
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.padding(top = 8.dp)
        )

        Row(verticalAlignment = Alignment.CenterVertically)
        {
            Button(
                onClick =  { if (quantity>1)quantity--},
                modifier = Modifier.size(36.dp),
                contentPadding = PaddingValues(0.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFBA55D3))
            )
            {
                Text("-")
            }

            Text(
                text=quantity.toString(),
                modifier = Modifier.padding(horizontal = 16.dp),
                style=MaterialTheme.typography.titleMedium
            )
            Button(
                onClick = { quantity++ },
                modifier = Modifier.size(36.dp),
                contentPadding = PaddingValues(0.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFBA55D3))
            )
            {
                Text("+")
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        // Add to Cart Button
        Button(
            onClick = { onAddToCart(item, quantity) },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFBA55D3),
            )
        )
        {
            Text("Add $quantity to Cart")
        }
    }

}

@Composable
fun CheckoutScreen(cartItems:List<Items>, navController: NavHostController){
    val scrollState= rememberScrollState()//scrollable checkout screen
    //calculate pricing
    val subtotal = cartItems.sumOf { it.price }
    val taxRate = 0.08875
    val taxAmount = subtotal * taxRate
    val total = subtotal + taxAmount

    //user info
    var firstName by remember { mutableStateOf("") }
    var lastName by remember { mutableStateOf("") }
    var address by remember { mutableStateOf("") }
    var deliveryOption by remember { mutableStateOf("Standard") }
    val deliveryOptions = listOf("Standard Delivery", "Express Delivery", "Local Pickup")

    //card info
    var cardNumber by remember { mutableStateOf("") }
    var cardName by remember { mutableStateOf("") }
    var expirationDate by remember { mutableStateOf("") }
    var cvv by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .padding(16.dp)
            .fillMaxSize().verticalScroll(scrollState),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Checkout", style = MaterialTheme.typography.headlineSmall)

        //user info section
        OutlinedTextField(value = firstName, onValueChange = { firstName = it }, label = { Text("First Name") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = lastName, onValueChange = { lastName = it }, label = { Text("Last Name") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = address, onValueChange = { address = it }, label = { Text("Address") }, modifier = Modifier.fillMaxWidth())

        //delivery options section
        Text("Delivery Option", style = MaterialTheme.typography.titleMedium)
        deliveryOptions.forEach { option ->
            Row(verticalAlignment = Alignment.CenterVertically) {
                RadioButton(
                    selected = deliveryOption == option,
                    onClick = { deliveryOption = option },
                    colors = RadioButtonDefaults.colors(selectedColor = Color(0xFFBA55D3))
                )
                Text(option, modifier = Modifier.padding(start = 8.dp))
            }
        }
        //payment section
        Text("Payment Method", style = MaterialTheme.typography.titleMedium)
        OutlinedTextField(value = cardNumber, onValueChange = { cardNumber = it }, label = { Text("Card Number") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = cardName, onValueChange = { cardName = it }, label = { Text("Name on Card") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = expirationDate, onValueChange = { expirationDate = it }, label = { Text("Expiration Date (MM/YY)") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = cvv, onValueChange = { cvv = it }, label = { Text("CVV") }, modifier = Modifier.fillMaxWidth())


        Spacer(modifier = Modifier.height(16.dp))

        //price summary
        Text("Subtotal: \$${"%.2f".format(subtotal)}", style = MaterialTheme.typography.titleMedium)
        Text("Tax: \$${"%.2f".format(taxAmount)}", style = MaterialTheme.typography.titleMedium)
        Text("Total: \$${"%.2f".format(total)}", style = MaterialTheme.typography.titleMedium)

        Spacer(modifier = Modifier.height(16.dp))

        //place order button
        Button(
            onClick = {
                //validate inputs here before navigating
                navController.navigate("orderConfirmation")
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFBA55D3))
        ) {
            Text("Place Order")
        }
    }
}

@Composable
fun OrderConfirmationScreen(navController: NavHostController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Thank You!", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold,fontStyle = FontStyle.Italic,
        )
        //confirmation message
        Spacer(modifier = Modifier.height(16.dp))
        Text("Your order has been placed successfully.", style = MaterialTheme.typography.titleMedium,fontStyle = FontStyle.Italic,
        )
        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = { navController.navigate(BottomNavItem.Home.screenRoute) },
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFBA55D3))
        ) {
            Text("Back to Home")
        }
    }
}

//Login screen
@Composable
fun LoginScreen(onLoginSuccess: () ->Unit, onSignUpClick: () -> Unit){

    //variables to hold user input
    var email by remember { mutableStateOf("")}
    var password by remember { mutableStateOf("") }
    val auth = remember { FirebaseAuth.getInstance() }
    var error by rememberSaveable { mutableStateOf<String?>(null) }




    //main layout
    Column (
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text("Login", style= MaterialTheme.typography.headlineSmall)

        Spacer(Modifier.height(16.dp))

        //email input field
        OutlinedTextField(
            value=email,
            onValueChange={email= it},
            label={ Text("Email")},
            modifier= Modifier.fillMaxWidth()

        )
        Spacer(Modifier.height(8.dp))


        //password inout field
        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Password") },
            modifier = Modifier.fillMaxWidth(),
            visualTransformation = PasswordVisualTransformation()
        )
        Spacer(Modifier.height(16.dp))

        Row {
            Text(text = "Don't have an account? ")

            Text(
                text = "Sign up",
                color = MaterialTheme.colorScheme.primary,
                textDecoration = TextDecoration.Underline,
                modifier = Modifier.clickable {
                    onSignUpClick()
                }
            )
        }


        Spacer(Modifier.height(16.dp))

        Button(
//            onClick = { onLoginSuccess() },
//            modifier = Modifier.fillMaxWidth(),
//            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFBA55D3))

            onClick = {
                error = null
                auth.signInWithEmailAndPassword(email.trim(), password)
                    .addOnCompleteListener { task ->
                        if (task.isSuccessful) {
                            onLoginSuccess()
                            Log.d("AUTH", "Login success")
                        } else {
                            error = task.exception?.localizedMessage
                            Log.e("AUTH", "Sign Up failed", task.exception)
                        }
                    }
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFBA55D3))

        ) {
            Text("Continue")
        }
        error?.let {
            Text(it, Modifier.background(Color.Red))
        }
    }
}


//sign up screen
//SignUpScreen(
//                onBackToLogin = { navController.popBackStack(), onSignInSuccess }
//            )
@Composable
fun SignUpScreen(modifier: Modifier = Modifier,  onSignInSuccess: () -> Unit) {
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordConfirmation by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    // might not use
    var card by remember { mutableStateOf("") }

    val auth = remember { FirebaseAuth.getInstance() }
    var error by rememberSaveable { mutableStateOf<String?>(null) }


    fun validate(): String? {
        if (username.isBlank()) return "Name required"
        if (email.isBlank()) return "Email required"
        if (phone.isBlank()) return "Phone required"
        if (password.length < 6) return "Password must be 6+ characters"
        if (password != passwordConfirmation) return "Passwords do not match"
        return null
    }

    Column (
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center

    ){

        Text("Sign Up", style= MaterialTheme.typography.headlineSmall)

        Spacer(Modifier.height(16.dp))

        OutlinedTextField(
            value=username,
            onValueChange={username= it},
            label={ Text("Enter name")},
            modifier= Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(16.dp))

        OutlinedTextField(
            value=email,
            onValueChange={email= it},
            label={ Text("Enter email")},
            modifier= Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(16.dp))

        OutlinedTextField(
            value=phone,
            onValueChange={ newValue ->
                phone= newValue.filter { it.isDigit()} },
            label={ Text("Enter phone number(no spaces or dashed)")},
            modifier= Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(16.dp))

        OutlinedTextField(
            value=password,
            onValueChange={password= it},
            label={ Text("Enter a password")},
            modifier= Modifier.fillMaxWidth(),
            //makes password blurry
            //visualTransformation = PasswordVisualTransformation()
        )

        Spacer(Modifier.height(16.dp))

        OutlinedTextField(
            value=passwordConfirmation,
            onValueChange={passwordConfirmation= it},
            label={ Text("Confirm password")},
            modifier= Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(16.dp))

        //button would confirm signup then go to checkout
//        Button(
//            onClick = { onSignInSuccess() },
//            modifier = Modifier.fillMaxWidth(),
//            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFBA55D3))
//        ) {
//            Text("Confirm")
//        }
        Button(onClick = {
            error = null
            val validation = validate()
            if (validation != null) {
                error = validation
                return@Button
            }

            auth.createUserWithEmailAndPassword(email.trim(), password)
                .addOnCompleteListener { task ->
                    if (task.isSuccessful) {
                        onSignInSuccess()
                        Log.e("AUTH", "Sign Up success")
                    } else {
                        error = task.exception?.localizedMessage
                        Log.e("AUTH", "Sign Up failed", task.exception)
                    }
                }
        },
            modifier = Modifier.fillMaxWidth(),
           colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFBA55D3))
        ) {
            Text("Confirm")
        }
//        Text(
//            text = "Back to Login",
//            modifier = Modifier.clickable { onBackToLogin() }
//        )

        //change this so error has red background
        error?.let {
            Text(it, Modifier.background(Color.Red))
        }

    }

}




//used to display categories on the homepage then goes to list of items in category
@Composable
fun CategoryMenuScreen(category: String, navController: NavHostController, onAddToCart: (Items) -> Unit) {
    val allItems = Datasource().loadItems()//loads items from data source
    val context = LocalContext.current
    val filteredItems = allItems.filter { it.category == category }

    Column {
        Text(
            text = "$category Menu",
            style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier.padding(16.dp)
        )

        //grid layout to display items
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.padding(8.dp)
        ) {
            items(filteredItems.size) { index ->
                val item = filteredItems[index]

                //card for each item
                Card(
                    modifier = Modifier
                        .clickable{
                            val encodedName=Uri.encode(context.getString(item.stringResourceId))
                            navController.navigate("itemDetail/$encodedName")
                        }
                )


                {
                    Column {
                        Image(
                            painter = painterResource(item.imageResourceId),
                            contentDescription = stringResource(item.stringResourceId),
                            modifier = Modifier
                                .height(130.dp)
                                .fillMaxSize(),
                            contentScale = ContentScale.Crop
                        )

                        Text(
                            LocalContext.current.getString(item.stringResourceId),
                            modifier = Modifier.padding(start = 8.dp, top = 8.dp)
                        )

                        Text(
                            "$${item.price}",
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(start = 8.dp, bottom = 8.dp)
                        )

                        Button(
                            onClick = { onAddToCart(item) },
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color(0xFFBA55D3),
                                )
                        )
                            {
                            Text("Add to Cart")
                        }

                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    BakeryApp2Theme {
        BakeryApp2()
    }
}