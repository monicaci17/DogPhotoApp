package com.mexiti.catphotoapp.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.mexiti.catphotoapp.R
import com.mexiti.catphotoapp.model.DogPhoto
import com.mexiti.catphotoapp.viewmodel.CatUiState


@Composable

fun HomeScreen(
    catUiState: CatUiState,
    modifier: Modifier= Modifier,
    contentPadding: PaddingValues = PaddingValues(0.dp)
               ){
    when(catUiState){
        is CatUiState.Loading -> LoadingScreen(modifier=modifier.fillMaxSize())
        is CatUiState.Success -> PhotosGridScreen(catUiState.photos, modifier, contentPadding)
        is CatUiState.Error -> ErrorScreen(modifier = modifier.fillMaxSize())
    }


}

@Composable
fun PhotosGridScreen(
    photos: List<DogPhoto>,
    modifier: Modifier = Modifier,
    contentPadding: PaddingValues = PaddingValues(0.dp)
){
    LazyVerticalGrid(
        columns = GridCells.Adaptive(150.dp),
        modifier = modifier.padding(horizontal = 4.dp),
        contentPadding = contentPadding
    ) {
        items(items = photos,
            key = { photo -> photo.id }
        ){
                photo -> CatPhotoCard(photo=photo,
                    modifier = modifier
                        .padding(4.dp)
                        .fillMaxWidth()
                        .aspectRatio(1.5f)
                )
        }
    }
}

@Composable
fun CatPhotoCard(photo: DogPhoto, modifier: Modifier){
    Card(
        modifier = modifier,
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        AsyncImage(
            model = ImageRequest.Builder(context = LocalContext.current)
                .data(photo.url)
                .crossfade(true)
                .build(),
            error = painterResource(id = R.drawable.error_404),
            placeholder = painterResource(id = R.drawable.carga),
            contentDescription = stringResource(R.string.cat_image),
            contentScale = ContentScale.Crop,
            modifier = modifier.fillMaxWidth()
        )
    }
}

@Composable
fun ResultScreen(photos:String, modifier: Modifier = Modifier){
    Box(modifier = modifier,
        contentAlignment = Alignment.Center
        ){
        Text(text = photos )
    }
}

@Composable
fun LoadingScreen(modifier: Modifier = Modifier){
    Box(modifier=modifier,
        contentAlignment = Alignment.Center){
        Image(painter=painterResource(id=R.drawable.loader),
            contentDescription = stringResource(R.string.loading)
            )
    }

}

@Composable
fun ErrorScreen(modifier: Modifier = Modifier){
    Box(
        modifier = modifier,
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {

            Image(
                painter = painterResource(id = R.drawable.error_load),
                contentDescription = stringResource(R.string.error)
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text("Error de conexión con el servidor")
        }
    }

}

/*
@Preview
@Composable
fun HomeScreenPreview(){
    Surface(
        modifier = Modifier.fillMaxSize()
    ) {
        HomeScreen(stringResource(R.string.placeholder_result))
    }

}
*/