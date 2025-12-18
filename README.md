# Playlist Maker

Учебный проект по созданию мобильного приложения для поиска и управления плейлистами.

## Сборка
- Android Studio 2024.2.1+
- Min SDK 24, Target SDK 36
- Compose BOM 2025.11.00
- Kotlin 2.2.21
- Navigation Compose 2.9.6

## Изменения по спринтам
- **Sprint-3:** Главный экран, переходы на Search/Settings Activities.
- **Sprint-4:** Переход на Compose Navigation, рефакторинг MainActivity в Single Activity, создание `PlaylistNavHost` и enum `Screen`
- **Sprint-5:** Внедрена Clean Architecture, создан эмулятор сервера для поиска треков, реализован слой Data/Domain/UI с репозиторием и DTO
- **Sprint-6:** Реализован SearchScreen с MVVM, подпиской на состояние ViewModel, обработкой всех состояний (Empty/Loading/Content/Error)
- **Sprint-7:** Реализован PlaylistsScreen с плавающей кнопкой FloatingActionButton и логикой
- **Sprint-8:** Экран PlaylistsScreen со списком и созданием новых плейлистов, переход на PlaylistDetailsScreen, экран TrackDetailsScreen с добавлением в избранное и выбором плейлиста через BottomSheet
- **Sprint-9:** Реализованы экраны списка плейлистов, создания плейлиста и деталей с отображением названия, описания, треков и навигацией по Figma

## Чек-листы
- [Sprint-3](checklists/sprint-3.md)
- [Sprint-4](checklists/sprint-4.md)
- [Sprint-5](checklists/sprint-5.md)
- [Sprint-6](checklists/sprint-6.md)
- [Sprint-7](checklists/sprint-7.md)
- [Sprint-8](checklists/sprint-8.md)
- [Sprint-9](checklists/sprint-9.md)