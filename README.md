# Kalambury po polsku

Prosta, ciemna aplikacja Android do gry w kalambury. Działa offline, zawiera polskie hasła, kategorie i poziomy trudności. Losuje bez powtórek aż do wyczerpania wybranej puli.

## Pobranie APK

Po każdym pushu GitHub Actions buduje aplikację. Otwórz zakładkę **Actions**, wybierz najnowszy workflow **Build Android APK**, a następnie pobierz artefakt **kalambury-po-polsku-apk**.

## Budowanie lokalne

Wymagane JDK 17 i Gradle 8.9:
`gradle :app:assembleDebug`

APK: `app/build/outputs/apk/debug/app-debug.apk`
