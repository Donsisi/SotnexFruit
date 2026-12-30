@Composable
fun HomeScreen() {
    var scrollState rememberScrollState = rememberScrollState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = "میوه‌یار", style = MaterialTheme.typography.h6) },
                navigationIcon = {
                    IconButton(onClick = {}) {
                        Icon(Icons.Default.Search, contentDescription = "جستجو")
                    }
                }
            )
        }
    ) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            state = scrollState
        ) {
            // Welcome section
            Text(
                text = "خوش آمدید",
                style = MaterialTheme.typography.h5,
                modifier = Modifier.padding(16.dp)
            )

            // Fruit grid section
            Text(
                text = "فروشگاه شما",
                style = MaterialTheme.typography.h6,
                modifier = Modifier.padding(8.dp, 16.dp)
            )

            // Fruit grid in a scrollable column
            itemCount = 16 // number of fruit types
            contentPadding = PaddingValues(8.dp)
            verticalArrangement = Arrangement.spacedBy(8.dp) {
                // Fruit grid items
                FruitGridItem(fruitName = "سیب", emoji = "🍎", onTap = { /* handle tap */ })
                FruitGridItem(fruitName = "پرتقال", emoji = "🍊", onTap = { /* handle tap */ })
                FruitGridItem(fruitName = "موز", emoji = "🍌", onTap = { /* handle tap */ })
                FruitGridItem(fruitName = "هندوانه", emoji = "🥭", onTap = { /* handle tap */ })
                FruitGridItem(fruitName = "خربزه", emoji = "🍆", onTap = { /* handle tap */ })
                FruitGridItem(fruitName = "انگور", emoji = "🍇", onTap = { /* handle tap */ })
                FruitGridItem(fruitName = "هلو", emoji = "🍈", onTap = { /* handle tap */ })
                FruitGridItem(fruitName = "انار", emoji = "🍎", onTap = { /* handle tap */ })
                FruitGridItem(fruitName = "خیار", emoji = "🥒", onTap = { /* handle tap */ })
                FruitGridItem(fruitName = "گوجه", emoji = "🍇", onTap = { /* handle tap */ })
                FruitGridItem(fruitName = "سیب‌زمینی", emoji = "🥔", onTap = { /* handle tap */ })
                FruitGridItem(fruitName = "پیاز", emoji = "🧅", onTap = { /* handle tap */ })
                FruitGridItem(fruitName = "لیمو", emoji = "🍋", onTap = { /* handle tap */ })
                FruitGridItem(fruitName = "توت‌فرنگی", emoji = "🍓", onTap = { /* handle tap */ })
                FruitGridItem(fruitName = "بابالو", emoji = "🍍", onTap = { /* handle tap */ })
            }
        }
    }
}

@Composable
fun FruitGridItem(
    fruitName: String,
    emoji: String,
    onTap: () -> Unit
) {
    Button(
        onClick = onTap,
        modifier = Modifier.fillMaxWidth().padding(4.dp),
        style = ButtonStyle(
            shape = RoundedCornerShape(12.dp),
            backgroundColor = MaterialTheme.colors.surface,
            contentPadding = PaddingValues(12.dp)
        )
    ) {
        Column(
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = emoji,
                style = MaterialTheme.typography.displayLarge,
                modifier = Modifier.padding(bottom = 4.dp)
            )
            Text(
                text = fruitName,
                style = MaterialTheme.typography.body1,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                textAlign = TextAlign.Center
            )
        }
    }
}