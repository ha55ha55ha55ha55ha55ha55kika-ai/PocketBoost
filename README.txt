PocketBoost 1.0.0 (Fabric 1.21.4)

СБОРКА БЕЗ ПК (через GitHub):
1. Создай репозиторий на github.com, залей все файлы из этого архива
   (важно: папка .github/workflows/build.yml должна попасть в репозиторий).
2. Вкладка Actions -> build -> Run workflow (или просто после загрузки файлов).
3. Когда сборка зелёная, открой её и скачай artifact "pocketboost-jar".
4. Внутри возьми pocketboost-1.0.0.jar (НЕ -sources) и кинь в папку mods Pojav.
   Также нужен Fabric API 0.119.x для 1.21.4 в той же папке mods.

СБОРКА НА ПК: установи JDK 21 и Gradle 8.12, в папке запусти: gradle build
Jar будет в build/libs.
