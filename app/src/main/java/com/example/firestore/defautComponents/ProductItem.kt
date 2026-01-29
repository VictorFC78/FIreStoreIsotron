package com.example.firestore.defautComponents

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.firestore.R
import com.example.firestore.domain.Product
import com.example.firestore.domain.ZonePermission
import com.example.firestore.viewModels.products.ProductsViewModel
import com.google.android.play.core.integrity.p


@Composable
fun ProductItem(product: Product,image:Int,
                zonePermission:String,
                navigateToInsertUnits:(Product,Boolean)->Unit){




    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Image(painter = painterResource(image), contentDescription = "",
            contentScale = ContentScale.Crop, modifier = Modifier.fillMaxSize().alpha(0.50f))
        Column(modifier = Modifier.fillMaxSize()) {

            if(ZonePermission.AVILES.name == zonePermission){
               val colorStockAviles = if(product.stockAviles <= product.stockMin) Color.Red else Color.Black
                Text(text = "TIPO: ${product.characteristics}", modifier = Modifier
                    .padding( top = 10.dp, bottom = 3.dp, start = 20.dp, end = 20.dp),
                    color = Color.Black, fontWeight = FontWeight.Bold)
                Text(text = "STOCK: ${product.stockAviles}", modifier = Modifier
                    .padding( top = 10.dp, bottom = 3.dp, start = 20.dp, end = 20.dp),
                    color = colorStockAviles, fontWeight = FontWeight.Bold)
                Row(modifier = Modifier.fillMaxWidth().padding(start = 30.dp, end = 30.dp), horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically){

                    OutlinedButton(onClick ={navigateToInsertUnits(product,true)},
                        modifier = Modifier.wrapContentWidth().wrapContentHeight()) {
                        Text("RECEPCIONAR", fontWeight = FontWeight.Bold,color = Color.Black)
                    }
                    if (product.stockAviles>0){
                        OutlinedButton(onClick ={navigateToInsertUnits(product,false)},
                            modifier = Modifier.wrapContentWidth().wrapContentHeight()) {
                            Text("DESPACHAR", fontWeight = FontWeight.Bold, color = Color.Black)
                        }
                    }

                }

            }else if(ZonePermission.GIJON.name == zonePermission){
                val colorStockGijon = if(product.stockGijon<= product.stockMin) Color.Red else Color.Black
                Text(text = "TIPO: ${product.characteristics}", modifier = Modifier
                    .padding( top = 10.dp, bottom = 3.dp, start = 20.dp, end = 20.dp),
                    color = Color.Black, fontWeight = FontWeight.Bold)
                Text(text = "STOCK: ${product.stockGijon}", modifier = Modifier
                    .padding( top = 10.dp, bottom = 3.dp, start = 20.dp, end = 20.dp),
                    color = colorStockGijon, fontWeight = FontWeight.Bold)

                Row(modifier = Modifier.fillMaxWidth().padding(start = 30.dp, end = 30.dp), horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically){

                    OutlinedButton(onClick ={navigateToInsertUnits(product,true)},
                        modifier = Modifier.wrapContentWidth().wrapContentHeight()) {
                        Text("RECEPCIONAR", fontWeight = FontWeight.Bold,color = Color.Black)
                    }
                    if (product.stockGijon>0){
                        OutlinedButton(onClick ={navigateToInsertUnits(product,false)},
                            modifier = Modifier.wrapContentWidth().wrapContentHeight()) {
                            Text("DESPACHAR", fontWeight = FontWeight.Bold, color = Color.Black)
                        }
                    }

                }
            }else if(ZonePermission.AZSA.name == zonePermission){
                val colorStockAzsa = if(product.stockAzsa <= product.stockMin) Color.Red else Color.Black
                Text(text = "TIPO: ${product.characteristics}", modifier = Modifier
                    .padding( top = 10.dp, bottom = 3.dp, start = 20.dp, end = 20.dp),
                    color =Color.Black, fontWeight = FontWeight.Bold)
                Text(text = "STOCK: ${product.stockAzsa}", modifier = Modifier
                    .padding( top = 10.dp, bottom = 3.dp, start = 20.dp, end = 20.dp),
                    color =colorStockAzsa, fontWeight = FontWeight.Bold)
                Row(modifier = Modifier.fillMaxWidth().padding(start = 30.dp, end = 30.dp), horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically){

                    OutlinedButton(onClick ={navigateToInsertUnits(product,true)},
                        modifier = Modifier.wrapContentWidth().wrapContentHeight()) {
                        Text("RECEPCIONAR", fontWeight = FontWeight.Bold,color = Color.Black)
                    }
                    if (product.stockAzsa>0){
                        OutlinedButton(onClick ={navigateToInsertUnits(product,false)},
                            modifier = Modifier.wrapContentWidth().wrapContentHeight()) {
                            Text("DESPACHAR", fontWeight = FontWeight.Bold, color = Color.Black)
                        }
                    }

                }
            }else{
                val colorStockAviles = if(product.stockAviles <= product.stockMin) Color.Red else Color.Black
                val colorStockGijon = if(product.stockGijon <= product.stockMin) Color.Red else Color.Black
                val colorStockAzsa = if(product.stockAzsa <= product.stockMin) Color.Red else Color.Black
                Text(text = "TIPO: ${product.characteristics}", modifier = Modifier
                    .padding( top = 10.dp, bottom = 3.dp, start = 20.dp, end = 20.dp),
                    color = Color.Black, fontWeight = FontWeight.Bold)
                Text(text = "STOCK AVILES: ${product.stockAviles}", modifier = Modifier
                    .padding( top = 10.dp, bottom = 3.dp, start = 20.dp, end = 20.dp),
                    color = colorStockAviles, fontWeight = FontWeight.Bold)
                Text(text = "STOCK GIJON: ${product.stockGijon}", modifier = Modifier
                    .padding( top = 10.dp, bottom = 3.dp, start = 20.dp, end = 20.dp),
                    color = colorStockGijon, fontWeight = FontWeight.Bold)
                Text(text = "STOCK AZSA: ${product.stockAzsa}", modifier = Modifier
                    .padding( top = 10.dp, bottom = 3.dp, start = 20.dp, end = 20.dp),
                    color = colorStockAzsa, fontWeight = FontWeight.Bold)
            }


        }
    }
}
