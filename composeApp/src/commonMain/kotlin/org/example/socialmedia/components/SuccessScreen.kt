package org.example.socialmedia.components


//
//@Composable
//fun SuccessScreen(paymentId: String) {
//    Column(modifier = Modifier
//        .fillMaxSize()
//        .background(Color.White),
//        verticalArrangement = Arrangement.Center,
//        horizontalAlignment = Alignment.CenterHorizontally) {
//        Column(modifier = Modifier
//            .fillMaxHeight(0.66f)
//            .fillMaxWidth(),
//            verticalArrangement = Arrangement.Center,
//            horizontalAlignment = Alignment.CenterHorizontally) {
//            Column(modifier= Modifier.size(200.dp)) {
////                LottieAnimationView(animationResId = R.raw.tick)
//            }
//            Spacer(modifier = Modifier.height(60.dp))
//            Row(
//                modifier = Modifier.fillMaxWidth(),
//                verticalAlignment = Alignment.CenterVertically,
//                horizontalArrangement = Arrangement.Center
//            ) {
//                Text(
//                    text = buildAnnotatedString {
//                        withStyle(
//                            style = SpanStyle(
//                                DarkBlue,
//                                fontFamily = Montserrat,
//                                fontWeight = FontWeight.Medium
//                            )
//                        ) {
//                            append("Your Order has been Accepted")
//                        }
//
//                        withStyle(
//                            style = SpanStyle(
//                                Color.DarkGray,
//                                fontFamily = Montserrat,
//                                fontWeight = FontWeight.Bold
//                            )
//                        ) {
//                            append("\t\nOrder Id: $paymentId")
//                        }
//
//                    },
//                    fontFamily = Montserrat,
//                    fontWeight = FontWeight.Bold,
//                    modifier = Modifier,
//                    fontSize = 18.sp,
//                    textAlign = TextAlign.Center
//                )
//            }
//
//            Spacer(modifier = Modifier.height(20.dp))
//            Text(text = "Your order has been placed and is on",  fontFamily = Montserrat,
//                fontWeight = FontWeight.Normal)
//            Text(text = "its way to being processed",  fontFamily = Montserrat,
//                fontWeight = FontWeight.Normal)
//        }
//        Button(
//            modifier = Modifier
//                .height(57.dp)
//                .fillMaxWidth()
//                .padding(horizontal = 16.dp),
//            onClick = {
////                navController.navigate(Screen.Main.route) {
////                    popUpTo(0) // ✅ Clears the entire back stack
////                }
//            },
//            colors = ButtonDefaults.buttonColors(
//                containerColor = Color(0xFF53B175),
//                contentColor = Color(0xFFFFFFFF)
//            ),
//            shape = RoundedCornerShape(19),
//            elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp,
//                pressedElevation = 8.dp)
//        ) {
//            Text(
//                text = "Back To Shop",
//                fontFamily = Montserrat,
//                fontWeight = FontWeight.Bold,
//                color = Color(0xFFFFFFFF)
//            )
//        }
//    }
//}