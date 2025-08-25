# Конфигурация PuffUI (PuffUI Configuration)

Этот файл объясняет, как настраивать PuffUI с помощью системы тем.

This file explains how to configure PuffUI using the theme system.

## Система тем (Theming System)

PuffUI использует систему тем, чтобы дать вам максимальный контроль над внешним видом HUD.

PuffUI uses a theming system to give you maximum control over the look and feel of your HUD.

### Расположение папки (Folder Location)

Папка с темами находится в вашем игровом каталоге по пути:
The themes folder is located in your game directory at:
`.minecraft/puffui/themes/`

При первом запуске мода эта папка будет создана автоматически, и в ней появится тема `default`.

On first launch, the mod will create this folder automatically, along with a `default` theme to get you started.

### Структура темы (Theme Structure)

Каждая папка внутри `puffui/themes/` считается отдельной темой. Структура каждой темы выглядит так:

Each folder inside `puffui/themes/` is considered a separate theme. The structure for each theme is as follows:

```
.minecraft/puffui/themes/
└── my_awesome_theme/
    ├── theme.json
    └── textures/
        ├── heart.png
        └── ...
```

*   `theme.json`: (Функционал в разработке) Главный конфигурационный файл для темы. Здесь вы будете настраивать положение, размер и другие свойства каждого элемента HUD.
*   `textures/`: (Функционал в разработке) Папка для ваших собственных текстур. Вы сможете заменять стандартные иконки (сердечки, броня, хотбар) своими собственными.

*(Functionality for `theme.json` and `textures/` is currently in development.)*

### Как переключать темы (How to Switch Themes)

(Функционал в разработке) В будущем вы сможете выбирать активную тему через меню настроек мода, если у вас установлен ModMenu.

*(Functionality for switching themes is currently in development.) You will be able to select the active theme from the mod's config screen if you have ModMenu installed.*
