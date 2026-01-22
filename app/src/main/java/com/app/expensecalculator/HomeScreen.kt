package com.app.expensecalculator

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.constraintlayout.compose.Dimension
import com.app.expensecalculator.ui.theme.ExpensePreview
import com.app.expensecalculator.ui.theme.Green
import com.app.expensecalculator.ui.theme.LightGrey
import com.app.expensecalculator.ui.theme.PurpleGrey40
import com.app.expensecalculator.ui.theme.Red
import com.app.expensecalculator.ui.theme.White
import com.app.expensecalculator.ui.theme.Zinc

@Composable
fun HomeScreen() {
    Surface(modifier = Modifier.fillMaxSize()) {

        ConstraintLayout(modifier = Modifier.fillMaxSize()) {
            val (nameRow,list,card,topbar) = createRefs()
            Image(painter = painterResource(R.drawable.ic_topbar), contentDescription = "",
                modifier = Modifier.constrainAs(topbar){
                    top.linkTo(parent.top)
                    start.linkTo(parent.start)
                    end.linkTo(parent.end)
                }
            )
            Box(modifier = Modifier.fillMaxWidth().padding(top = 32.dp, start = 16.dp, end = 16.dp).constrainAs(nameRow){
                top.linkTo(parent.top)
                start.linkTo(parent.start)
                end.linkTo(parent.end)
            }) {
                Column {
                    Text(text = "Good Morning,", fontSize = 16.sp, color = White)
                    Text(text = "Shams Sheikh", fontSize = 18.sp, color =  White, fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 2.dp) )
                }
                Image(painter = painterResource(R.drawable.ic_notification), contentDescription = "notification",
                    modifier = Modifier.align(Alignment.CenterEnd)
                )
            }

            CardItem(modifier = Modifier.constrainAs(card){
                top.linkTo(nameRow.bottom, margin = 30.dp)
                start.linkTo(parent.start)
                end.linkTo(parent.end)
            })
            TransactionList(modifier = Modifier.fillMaxWidth().constrainAs(list){
                top.linkTo(card.bottom)
                start.linkTo(parent.start)
                end.linkTo(parent.end)
            })
        }

    }
}

@Composable
fun CardItem(modifier: Modifier){
    Column (modifier = modifier
        .padding(16.dp)
        .fillMaxWidth()
        .height(200.dp)
        .clip(RoundedCornerShape(16.dp))
        .background(Zinc)
        .padding(16.dp)
    ) {
        Box(modifier = Modifier.fillMaxWidth().weight(1f)) {
            Column(modifier = Modifier.align(Alignment.CenterStart)) {
                Text(text = "Total Balance", fontSize = 16.sp, color = White)
                Spacer(modifier = Modifier.size(2.dp))
                Text(
                    text = "$12,345.67",
                    fontSize = 24.sp,
                    color = White,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(top = 4.dp)
                )

            }

            Image(painter = painterResource(R.drawable.ic_dot), contentDescription = "notification",
                modifier = Modifier.align(Alignment.CenterEnd)
            )
        }


        Box (modifier = Modifier.fillMaxWidth().weight(1f)) {
            CardRowItem(
                modifier = Modifier
                    .align(Alignment.CenterStart),
                title = "Income",
                amount = "$ 284.00",
                image = R.drawable.ic_income
            )
            Spacer(modifier = Modifier.size(8.dp))
            CardRowItem(
                modifier = Modifier
                    .align(Alignment.CenterEnd),
                title = "Expense",
                amount = "$ 12.22",
                image = R.drawable.ic_expense
            )
        }
    }
}


@Composable
fun CardRowItem(modifier: Modifier,title: String, amount: String, image: Int){
    Column(modifier = modifier) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Image(painter = painterResource(image), contentDescription = null)
            Spacer(modifier = Modifier.size(5.dp))
            Text(text = title, fontSize = 16.sp, color = White)
        }
        Text(text = amount, fontSize = 20.sp, fontWeight = FontWeight.SemiBold, color = White, modifier = Modifier.padding(top = 4.dp))
    }
}


@Composable
fun TransactionList(modifier: Modifier){
    Column(modifier = modifier.padding(16.dp)) {
        Box(modifier = Modifier.fillMaxWidth()) {
            Text(text = "Recent Transactions", fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Text(text = "Sell all", fontSize = 18.sp, modifier = Modifier.align(Alignment.CenterEnd))
        }


        TransactionItem(
            title = "Salary",
            amount = "+ $2500",
            icon = R.drawable.ic_notification,
            date = "25 Aug, 2023",
            color = Green,
            Modifier
        )

        TransactionItem(
            title = "Salary",
            amount = "+ $2500",
            icon = R.drawable.ic_notification,
            date = "25 Aug, 2023",
            color = Green,
            Modifier
        )
    }

}

@Composable
fun TransactionItem(
    title: String,
    amount: String,
    icon: Int,
    date: String,
    color: Color,
    modifier: Modifier
) {

    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Image(
                painter = painterResource(id = icon),
                contentDescription = null,
                modifier = Modifier.size(51.dp)
            )
            Spacer(modifier = Modifier.size(8.dp))
            Column {
                Text(text = title, fontSize = 16.sp, fontWeight = FontWeight.Medium)
                Spacer(modifier = Modifier.size(6.dp))
                Text(text = date, fontSize = 13.sp, color = LightGrey)
            }
        }
        Text(
            text = amount,
            fontSize = 18.sp,
            fontWeight = FontWeight.Medium,
            modifier = Modifier.align(Alignment.CenterEnd),
            color = color
        )
    }
}

@Composable
@ExpensePreview
fun HomeScreenPreview(){
    HomeScreen()
}
