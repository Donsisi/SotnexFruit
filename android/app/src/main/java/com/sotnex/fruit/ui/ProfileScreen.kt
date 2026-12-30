@Composable
fun ProfileScreen() {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = "پروفایل", style = MaterialTheme.typography.h6) },
                actions = {
                    Button(onClick = {}) {
                        Text(text = "بستن")
                    }
                }
            )
        }
    ) {
        Column(
            modifier = Modifier.fillMaxSize().padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp) {
                // User info card
                UserInfoCard()

                // App info section
                Text(
                    text = "درباره اپلیکیشن",
                    style = MaterialTheme.typography.h5,
                    modifier = Modifier.padding(bottom = 8.dp)
                )

                // App info items
                AppInfoItem(
                    icon = Icons.Default.Info,
                    label = "نسخه اپلیکیشن",
                    value = "۱.۰.۰"
                )
                AppInfoItem(
                    icon = Icons.Default.Privacy,
                    label = "سیاست حریم خصوصی",
                    value = ""
                )
                AppInfoItem(
                    icon = Icons.Default.Settings,
                    label = "تنظیمات",
                    value = ""
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Log out button
                Button(
                    onClick = { /* Handle logout */ },
                    style = ButtonStyle(
                        backgroundColor = MaterialTheme.colors.error,
                        contentPadding = PaddingValues(16.dp)
                    )
                ) {
                    Text(
                        text = "خروج از حساب",
                        style = MaterialTheme.typography.button,
                        color = MaterialTheme.colors.onError
                    )
                }
            }
        )
    }
}

@Composable
fun UserInfoCard() {
    Card(
        modifier = Modifier.fillMaxWidth().padding(4.dp),
        elevation = 2.dp
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                icon = Icons.Default.Person,
                contentDescription = "کاربر",
                tint = MaterialTheme.colorScheme.primary,
                width = 64.dp,
                height = 64.dp
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "میوه‌فروش",
                style = MaterialTheme.typography.h5,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "فروشگر میوه درboden",
                style = MaterialTheme.typography.body1,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@Composable
fun AppInfoItem(
    icon: IconAxis,
    label: String,
    value: String
) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(4.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Icon(
            painter = painterResource(id = icon),
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSurface,
            width = 24.dp,
            height = 24.dp
        )
        Spacer(modifier = Modifier.width(8.dp))
        Column(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = label, style = MaterialTheme.typography.body2)
            if (!value.isEmpty()) {
                Text(text = value, style = MaterialTheme.typography.body1)
            }
        }
        Spacer(modifier = Modifier.width(8.dp))
        Icon(
            painter = painterResource(id = Icons.Default.ArrowForward),
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSurfaceVariant,
            width = 16.dp,
            height = 16.dp
        )
    }
}