package pl.kalambury

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private data class Word(val text: String, val category: String, val level: String)

private val baseWords = listOf(
    Word("Mycie zębów", "Czynności", "Łatwe"), Word("Jazda na rowerze", "Czynności", "Łatwe"),
    Word("Gotowanie zupy", "Czynności", "Łatwe"), Word("Taniec", "Czynności", "Łatwe"),
    Word("Odkurzanie", "Czynności", "Łatwe"), Word("Łowienie ryb", "Czynności", "Średnie"),
    Word("Rozbijanie namiotu", "Czynności", "Średnie"), Word("Robienie selfie", "Czynności", "Łatwe"),
    Word("Gra na gitarze", "Czynności", "Średnie"), Word("Zasypianie", "Czynności", "Łatwe"),
    Word("Słoń", "Zwierzęta", "Łatwe"), Word("Pingwin", "Zwierzęta", "Łatwe"),
    Word("Żyrafa", "Zwierzęta", "Łatwe"), Word("Kameleon", "Zwierzęta", "Średnie"),
    Word("Ośmiornica", "Zwierzęta", "Średnie"), Word("Nietoperz", "Zwierzęta", "Średnie"),
    Word("Paw", "Zwierzęta", "Łatwe"), Word("Jeż", "Zwierzęta", "Łatwe"),
    Word("Kangur", "Zwierzęta", "Łatwe"), Word("Wielbłąd", "Zwierzęta", "Średnie"),
    Word("Parasol", "Przedmioty", "Łatwe"), Word("Budzik", "Przedmioty", "Łatwe"),
    Word("Odkurzacz", "Przedmioty", "Łatwe"), Word("Lornetka", "Przedmioty", "Średnie"),
    Word("Hulajnoga", "Przedmioty", "Łatwe"), Word("Mikrofalówka", "Przedmioty", "Średnie"),
    Word("Szczoteczka do zębów", "Przedmioty", "Łatwe"), Word("Walizka", "Przedmioty", "Łatwe"),
    Word("Kompas", "Przedmioty", "Średnie"), Word("Dmuchany materac", "Przedmioty", "Trudne"),
    Word("Strażak", "Zawody", "Łatwe"), Word("Dentysta", "Zawody", "Łatwe"),
    Word("Piekarz", "Zawody", "Łatwe"), Word("Astronauta", "Zawody", "Średnie"),
    Word("Dyrygent", "Zawody", "Średnie"), Word("Weterynarz", "Zawody", "Średnie"),
    Word("Fotograf", "Zawody", "Łatwe"), Word("Krawiec", "Zawody", "Średnie"),
    Word("Magik", "Zawody", "Łatwe"), Word("Archeolog", "Zawody", "Trudne"),
    Word("Pierogi", "Jedzenie", "Łatwe"), Word("Popcorn", "Jedzenie", "Łatwe"),
    Word("Arbuz", "Jedzenie", "Łatwe"), Word("Spaghetti", "Jedzenie", "Średnie"),
    Word("Lody na patyku", "Jedzenie", "Łatwe"), Word("Sushi", "Jedzenie", "Średnie"),
    Word("Naleśniki", "Jedzenie", "Łatwe"), Word("Tort urodzinowy", "Jedzenie", "Łatwe"),
    Word("Kukurydza", "Jedzenie", "Łatwe"), Word("Gofry", "Jedzenie", "Łatwe"),
    Word("Król Lew", "Filmy i bajki", "Średnie"), Word("Shrek", "Filmy i bajki", "Łatwe"),
    Word("Harry Potter", "Filmy i bajki", "Średnie"), Word("Kubuś Puchatek", "Filmy i bajki", "Średnie"),
    Word("Kraina lodu", "Filmy i bajki", "Średnie"), Word("Spider-Man", "Filmy i bajki", "Średnie"),
    Word("Minionki", "Filmy i bajki", "Łatwe"), Word("Auta", "Filmy i bajki", "Łatwe"),
    Word("Mała Syrenka", "Filmy i bajki", "Średnie"), Word("Pinokio", "Filmy i bajki", "Średnie"),
    Word("Burza z piorunami", "Zjawiska", "Średnie"), Word("Tęcza", "Zjawiska", "Łatwe"),
    Word("Trzęsienie ziemi", "Zjawiska", "Trudne"), Word("Wulkan", "Zjawiska", "Średnie"),
    Word("Zaćmienie słońca", "Zjawiska", "Trudne"), Word("Bańki mydlane", "Różne", "Łatwe"),
    Word("Jazda kolejką górską", "Różne", "Średnie"), Word("Wizyta u fryzjera", "Różne", "Łatwe"),
    Word("Zgubione klucze", "Różne", "Średnie"), Word("Walka na poduszki", "Różne", "Łatwe"),
    Word("Robot", "Różne", "Łatwe"), Word("Detektyw", "Różne", "Średnie"),
    Word("Maraton", "Sport", "Średnie"), Word("Rzut młotem", "Sport", "Trudne"),
    Word("Bramkarz", "Sport", "Łatwe"), Word("Joga", "Sport", "Łatwe"),
    Word("Narciarz", "Sport", "Łatwe"), Word("Wspinaczka", "Sport", "Średnie"),
    Word("Ping-pong", "Sport", "Łatwe"), Word("Skok o tyczce", "Sport", "Trudne"),
    Word("Kapitan statku", "Zawody", "Średnie"), Word("Kierowca autobusu", "Zawody", "Łatwe")
)

private val curatedWords = listOf(
    Word("Wiązanie sznurowadeł", "Czynności", "Łatwe"),
    Word("Mycie okien", "Czynności", "Łatwe"),
    Word("Pieczenie ciasta", "Czynności", "Łatwe"),
    Word("Wieszanie prania", "Czynności", "Łatwe"),
    Word("Otwieranie parasola", "Czynności", "Łatwe"),
    Word("Krojenie warzyw", "Czynności", "Łatwe"),
    Word("Jazda na łyżwach", "Czynności", "Średnie"),
    Word("Wiosłowanie łódką", "Czynności", "Średnie"),
    Word("Wspinanie się po drabinie", "Czynności", "Średnie"),
    Word("Pakowanie walizki", "Czynności", "Łatwe"),
    Word("Szukanie zgubionego telefonu", "Czynności", "Średnie"),
    Word("Próba złapania motyla", "Czynności", "Średnie"),
    Word("Gaszenie pożaru", "Czynności", "Średnie"),
    Word("Gra w klasy", "Czynności", "Łatwe"),
    Word("Robienie pompki", "Czynności", "Łatwe"),
    Word("Przyszywanie guzika", "Czynności", "Średnie"),
    Word("Dmuchanie balona", "Czynności", "Łatwe"),
    Word("Karmienie gołębi", "Czynności", "Łatwe"),
    Word("Przechodzenie przez kałużę", "Czynności", "Łatwe"),
    Word("Zasłanianie oczu", "Czynności", "Łatwe"),
    Word("Kot polujący na mysz", "Zwierzęta", "Łatwe"),
    Word("Pies aportujący patyk", "Zwierzęta", "Łatwe"),
    Word("Małpa jedząca banana", "Zwierzęta", "Łatwe"),
    Word("Żaba skacząca po liściach", "Zwierzęta", "Średnie"),
    Word("Kura znosząca jajko", "Zwierzęta", "Średnie"),
    Word("Wąż pełzający po ziemi", "Zwierzęta", "Łatwe"),
    Word("Niedźwiedź łowiący ryby", "Zwierzęta", "Średnie"),
    Word("Kaczka pływająca po stawie", "Zwierzęta", "Łatwe"),
    Word("Pająk tkający sieć", "Zwierzęta", "Średnie"),
    Word("Dzięcioł stukający w drzewo", "Zwierzęta", "Średnie"),
    Word("Paw rozkładający ogon", "Zwierzęta", "Średnie"),
    Word("Kangur skaczący po łące", "Zwierzęta", "Łatwe"),
    Word("Pingwin ślizgający się po lodzie", "Zwierzęta", "Średnie"),
    Word("Słoń trąbiący trąbą", "Zwierzęta", "Łatwe"),
    Word("Telefon komórkowy", "Przedmioty", "Łatwe"),
    Word("Zegar z kukułką", "Przedmioty", "Średnie"),
    Word("Maszyna do szycia", "Przedmioty", "Średnie"),
    Word("Suszarka do włosów", "Przedmioty", "Łatwe"),
    Word("Ekspres do kawy", "Przedmioty", "Łatwe"),
    Word("Wózek sklepowy", "Przedmioty", "Łatwe"),
    Word("Gogle narciarskie", "Przedmioty", "Średnie"),
    Word("Gitara elektryczna", "Przedmioty", "Średnie"),
    Word("Otwieracz do konserw", "Przedmioty", "Trudne"),
    Word("Dmuchany materac", "Przedmioty", "Trudne"),
    Word("Lampa błyskowa", "Przedmioty", "Trudne"),
    Word("Mikser kuchenny", "Przedmioty", "Łatwe"),
    Word("Szczotka do zamiatania", "Przedmioty", "Łatwe"),
    Word("Pilot do telewizora", "Przedmioty", "Łatwe"),
    Word("Jedzenie spaghetti", "Jedzenie", "Łatwe"),
    Word("Obieranie banana", "Jedzenie", "Łatwe"),
    Word("Pieczenie kiełbasek na ognisku", "Jedzenie", "Średnie"),
    Word("Picie gorącej herbaty", "Jedzenie", "Łatwe"),
    Word("Jedzenie kwaśnej cytryny", "Jedzenie", "Łatwe"),
    Word("Lepienie pierogów", "Jedzenie", "Średnie"),
    Word("Dekorowanie tortu", "Jedzenie", "Średnie"),
    Word("Robienie popcornu", "Jedzenie", "Łatwe"),
    Word("Jedzenie lodów w upalny dzień", "Jedzenie", "Łatwe"),
    Word("Próbowanie bardzo ostrej papryki", "Jedzenie", "Średnie"),
    Word("Wąchanie świeżego chleba", "Jedzenie", "Łatwe"),
    Word("Rozbijanie jajka do miski", "Jedzenie", "Łatwe"),
    Word("Strzelanie gola", "Sport", "Łatwe"),
    Word("Rzucanie piłką do kosza", "Sport", "Łatwe"),
    Word("Skok przez płotki", "Sport", "Średnie"),
    Word("Jazda na deskorolce", "Sport", "Łatwe"),
    Word("Gra w tenisa", "Sport", "Łatwe"),
    Word("Podnoszenie ciężarów", "Sport", "Łatwe"),
    Word("Pływanie żabką", "Sport", "Łatwe"),
    Word("Jazda na nartach", "Sport", "Łatwe"),
    Word("Boksowanie na ringu", "Sport", "Średnie"),
    Word("Wykonywanie salta", "Sport", "Trudne"),
    Word("Gra w kręgle", "Sport", "Łatwe"),
    Word("Start w maratonie", "Sport", "Średnie"),
    Word("Lekarz badający pacjenta", "Zawody", "Łatwe"),
    Word("Strażak gaszący pożar", "Zawody", "Łatwe"),
    Word("Kucharz podrzucający naleśnik", "Zawody", "Łatwe"),
    Word("Fryzjer obcinający włosy", "Zawody", "Łatwe"),
    Word("Fotograf robiący zdjęcie", "Zawody", "Łatwe"),
    Word("Dyrygent prowadzący orkiestrę", "Zawody", "Średnie"),
    Word("Piekarz wyjmujący chleb z pieca", "Zawody", "Średnie"),
    Word("Dentysta sprawdzający zęby", "Zawody", "Łatwe"),
    Word("Listonosz roznoszący listy", "Zawody", "Łatwe"),
    Word("Malarz malujący ścianę", "Zawody", "Łatwe"),
    Word("Kelner niosący tacę", "Zawody", "Łatwe"),
    Word("Mechanik naprawiający samochód", "Zawody", "Średnie"),
    Word("Kapitan sterujący statkiem", "Zawody", "Średnie"),
    Word("Ogrodnik przycinający żywopłot", "Zawody", "Średnie"),
    Word("Spóźnienie się na autobus", "Różne", "Łatwe"),
    Word("Pierwszy dzień w szkole", "Różne", "Łatwe"),
    Word("Oświadczyny", "Różne", "Średnie"),
    Word("Rozpakowywanie prezentu", "Różne", "Łatwe"),
    Word("Burza z piorunami", "Różne", "Średnie"),
    Word("Ucieczka przed komarami", "Różne", "Łatwe"),
    Word("Robienie bałwana", "Różne", "Łatwe"),
    Word("Zgubienie kluczy", "Różne", "Średnie"),
    Word("Próba zrobienia idealnego selfie", "Różne", "Średnie"),
    Word("Wizyta u dentysty", "Różne", "Łatwe"),
    Word("Jazda kolejką górską", "Różne", "Średnie"),
    Word("Taniec na weselu", "Różne", "Łatwe"),
    Word("Łapanie spadającego kapelusza", "Różne", "Średnie"),
    Word("Oglądanie filmu w kinie", "Różne", "Łatwe"),
    Word("Shrek", "Filmy i bajki", "Łatwe"),
    Word("Harry Potter", "Filmy i bajki", "Średnie"),
    Word("Król Lew", "Filmy i bajki", "Średnie"),
    Word("Spider-Man", "Filmy i bajki", "Średnie"),
    Word("Kubuś Puchatek", "Filmy i bajki", "Łatwe"),
    Word("Kraina lodu", "Filmy i bajki", "Średnie"),
    Word("Tęcza po deszczu", "Zjawiska", "Łatwe"),
    Word("Erupcja wulkanu", "Zjawiska", "Trudne"),
    Word("Trzęsienie ziemi", "Zjawiska", "Trudne"),
    Word("Zaćmienie słońca", "Zjawiska", "Trudne"),
    Word("Topnienie lodu", "Zjawiska", "Średnie")
)

private val words = (baseWords + curatedWords).distinctBy { it.text }

private val bg = Color(0xFF101114)
private val panel = Color(0xFF1B1D22)
private val accent = Color(0xFFB7F36B)
private val muted = Color(0xFF9A9DA5)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { GameScreen() }
    }
}

@Composable
private fun GameScreen() {
    var category by remember { mutableStateOf("Wszystkie") }
    var level by remember { mutableStateOf("Wszystkie") }
    var current by remember { mutableStateOf<Word?>(null) }
    var shown by remember { mutableStateOf(false) }
    var used by remember { mutableStateOf(setOf<String>()) }
    val categories = listOf("Wszystkie") + words.map { it.category }.distinct().sorted()
    val levels = listOf("Wszystkie", "Łatwe", "Średnie", "Trudne")
    val pool = words.filter { (category == "Wszystkie" || it.category == category) && (level == "Wszystkie" || it.level == level) }
    val remaining = pool.filter { it.text !in used }

    MaterialTheme(colorScheme = darkColorScheme(
        background = bg, surface = panel, primary = accent,
        onBackground = Color.White, onSurface = Color.White, onPrimary = bg
    )) {
        Column(
            modifier = Modifier.fillMaxSize().background(bg).padding(horizontal = 24.dp, vertical = 22.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("KALAMBURY", color = accent, fontSize = 13.sp, fontWeight = FontWeight.Bold, letterSpacing = 4.sp)
                Spacer(Modifier.height(6.dp))
                Text("PO POLSKU", color = Color.White, fontSize = 27.sp, fontWeight = FontWeight.Black, letterSpacing = 1.sp)
                Spacer(Modifier.height(8.dp))
                Text("${words.size} haseł • bez internetu", color = muted, fontSize = 13.sp)
            }
            Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                Text("KATEGORIA", color = muted, fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.5.sp)
                ChoiceRow(categories, category) { category = it; current = null; shown = false; used = emptySet() }
                Text("TRUDNOŚĆ", color = muted, fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.5.sp)
                ChoiceRow(levels, level) { level = it; current = null; shown = false; used = emptySet() }
            }
            Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(16.dp)) {
                Surface(onClick = { if (current != null) shown = !shown }, color = panel, shape = RoundedCornerShape(24.dp), modifier = Modifier.fillMaxWidth().height(190.dp)) {
                    Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(22.dp)) {
                        if (current == null) {
                            Text("GOTOWY NA HASŁO?", color = muted, fontSize = 17.sp, fontWeight = FontWeight.SemiBold, textAlign = TextAlign.Center)
                        } else if (shown) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(current!!.category.uppercase(), color = accent, fontSize = 11.sp, letterSpacing = 2.sp)
                                Spacer(Modifier.height(12.dp))
                                Text(current!!.text, color = Color.White, fontSize = 27.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
                                Spacer(Modifier.height(8.dp))
                                Text(current!!.level, color = muted, fontSize = 12.sp)
                            }
                        } else {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text("HASŁO UKRYTE", color = muted, fontSize = 16.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
                                Spacer(Modifier.height(8.dp))
                                Text("DOTKNIJ, ABY ODSŁONIĆ", color = accent, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
                            }
                        }
                    }
                }
                Text("Pozostało: ${remaining.size} / ${pool.size}", color = muted, fontSize = 12.sp)
                Button(
                    onClick = {
                        if (remaining.isEmpty()) { used = emptySet(); current = null; shown = false }
                        else { shown = false; current = remaining.random(); used = used + current!!.text }
                    },
                    modifier = Modifier.fillMaxWidth().height(58.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = accent, contentColor = bg),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Text(if (remaining.isEmpty()) "ZACZNIJ OD NOWA" else "LOSUJ HASŁO", fontWeight = FontWeight.Black, letterSpacing = 1.sp)
                }
                OutlinedButton(
                    onClick = { shown = !shown },
                    enabled = current != null,
                    modifier = Modifier.fillMaxWidth().height(52.dp),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.White),
                    shape = RoundedCornerShape(16.dp)
                ) { Text(if (shown) "UKRYJ HASŁO" else "POKAŻ HASŁO") }
            }
            Text("Hasła nie powtarzają się, dopóki nie wyczerpiesz puli.", color = muted, fontSize = 11.sp, textAlign = TextAlign.Center)
        }
    }
}

@Composable
private fun ChoiceRow(options: List<String>, selected: String, onSelect: (String) -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        options.chunked(3).forEach { group ->
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                group.forEach { option ->
                    val active = option == selected
                    Surface(
                        onClick = { onSelect(option) },
                        color = if (active) accent else panel,
                        contentColor = if (active) bg else Color.White,
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Box(Modifier.padding(horizontal = 8.dp, vertical = 11.dp), contentAlignment = Alignment.Center) {
                            Text(option, fontSize = 11.sp, fontWeight = if (active) FontWeight.Bold else FontWeight.Medium, textAlign = TextAlign.Center)
                        }
                    }
                }
                repeat(3 - group.size) { Spacer(Modifier.weight(1f)) }
            }
        }
    }
}
