

import android.widget.Space
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import br.com.fiap.doceria.models.DocePublisher
import br.com.fiap.doceria.repository.getBoardDoceBy


@Composable
fun DocePublisherCard(
    docePublisher: DocePublisher,
    onClick: ((DocePublisher) -> Unit)? = null
) {

    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Card(
            shape = CircleShape,
            modifier = Modifier.size(70.dp)
                .clickable(enabled = onClick != null) {
                    onClick?.invoke(docePublisher)
                },
            elevation =
                CardDefaults.cardElevation(
                    defaultElevation =
                        4.dp
                )
        ) {
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement =
                    Arrangement.Center,
                horizontalAlignment =
                    Alignment.CenterHorizontally
            ) {
                Image(
                    painter = painterResource(id = docePublisher.img),
                    contentDescription = docePublisher.nome,
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                )


            }

        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            docePublisher.nome, textAlign =
                TextAlign.Center
        )
    }
}