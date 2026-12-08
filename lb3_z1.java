package app;

import java.util.Scanner;

// Интерфейс 1: описывает объект с выводом информации (по схеме)
interface Printable {
    void printInfo();
}

// Интерфейс 2: базовый интерфейс «Фильм» (по схеме)
interface Film {
    String getDirector();
    int getDuration();
    String getAudience();
    String getTitle();
}

// Реализующий класс 1: «Мультфильм»
class Cartoon implements Film, Printable {
    private String title;
    private String director;
    private int duration;
    private String audience;
    private String artist;
    private String graphicsStyle;

    // 1. Конструктор по умолчанию
    public Cartoon() {
        this("Без названия", "Неизвестен", 0, "0+", "Неизвестен", "2D");
    }

    // 2. Конструктор с частью параметров
    public Cartoon(String title, String director, String artist) {
        this(title, director, 90, "6+", artist, "Классическая анимация");
    }

    // 3. Конструктор с полным набором параметров
    public Cartoon(String title, String director, int duration, String audience, String artist, String graphicsStyle) {
        this.title = title;
        this.director = director;
        this.duration = duration;
        this.audience = audience;
        this.artist = artist;
        this.graphicsStyle = graphicsStyle;
    }

    @Override
    public String getDirector() {
        return director;
    }

    @Override
    public int getDuration() {
        return duration;
    }

    @Override
    public String getAudience() {
        return audience;
    }

    @Override
    public String getTitle() {
        return title;
    }

    public String getArtist() {
        return artist;
    }

    public String getGraphicsStyle() {
        return graphicsStyle;
    }

    @Override
    public void printInfo() {
        System.out.printf("[Мультфильм] «%s» | Режиссер: %s | %d мин. | Аудитория: %s | Художник: %s | Стиль: %s%n",
                getTitle(), director, duration, audience, artist, graphicsStyle);
    }
}

// Реализующий класс 2: «Мюзикл»
class Musical implements Film, Printable {
    private String title;
    private String director;
    private int duration;
    private String audience;
    private String musicalInstrument;
    private int songsCount;

    // 1. Конструктор по умолчанию
    public Musical() {
        this("Без названия", "Неизвестен", 0, "12+", "Фортепиано", 0);
    }

    // 2. Конструктор с частью параметров
    public Musical(String title, String director, int songsCount) {
        this(title, director, 120, "12+", "Оркестр", songsCount);
    }

    // 3. Конструктор с полным набором параметров
    public Musical(String title, String director, int duration, String audience, String musicalInstrument, int songsCount) {
        this.title = title;
        this.director = director;
        this.duration = duration;
        this.audience = audience;
        this.musicalInstrument = musicalInstrument;
        this.songsCount = songsCount;
    }

    @Override
    public String getDirector() {
        return director;
    }

    @Override
    public int getDuration() {
        return duration;
    }

    @Override
    public String getAudience() {
        return audience;
    }

    @Override
    public String getTitle() {
        return title;
    }

    public String getMusicalInstrument() {
        return musicalInstrument;
    }

    public int getSongsCount() {
        return songsCount;
    }

    @Override
    public void printInfo() {
        System.out.printf("[Мюзикл] «%s» | Режиссер: %s | %d мин. | Аудитория: %s | Инструмент: %s | Песен: %d%n",
                getTitle(), director, duration, audience, musicalInstrument, songsCount);
    }
}

// Абстрактный класс: «Исторический» (по финальной схеме)
abstract class HistoricalFilm implements Film, Printable {
    private String title;
    private String director;
    private int duration;
    private String audience;
    private String historicalPeriod;
    private String historicalAccuracy;

    // 1. Конструктор по умолчанию
    public HistoricalFilm() {
        this("Без названия", "Неизвестен", 0, "16+", "Не указан", "Средняя");
    }

    // 2. Конструктор с частью параметров
    public HistoricalFilm(String title, String director, String historicalPeriod) {
        this(title, director, 140, "16+", historicalPeriod, "Высокая");
    }

    // 3. Конструктор с полным набором параметров
    public HistoricalFilm(String title, String director, int duration, String audience, String historicalPeriod, String historicalAccuracy) {
        this.title = title;
        this.director = director;
        this.duration = duration;
        this.audience = audience;
        this.historicalPeriod = historicalPeriod;
        this.historicalAccuracy = historicalAccuracy;
    }

    @Override
    public String getDirector() {
        return director;
    }

    @Override
    public int getDuration() {
        return duration;
    }

    @Override
    public String getAudience() {
        return audience;
    }

    @Override
    public String getTitle() {
        return title;
    }

    public String getHistoricalPeriod() {
        return historicalPeriod;
    }

    public String getHistoricalAccuracy() {
        return historicalAccuracy;
    }
}

// Производный класс 1 от абстрактного класса: «Документальный исторический»
class DocumentaryHistoricalFilm extends HistoricalFilm {
    private String narrator;

    public DocumentaryHistoricalFilm() {
        super();
        this.narrator = "Неизвестен";
    }

    public DocumentaryHistoricalFilm(String title, String director, String historicalPeriod, String narrator) {
        super(title, director, historicalPeriod);
        this.narrator = narrator;
    }

    public DocumentaryHistoricalFilm(String title, String director, int duration, String audience,
                                     String historicalPeriod, String historicalAccuracy, String narrator) {
        super(title, director, duration, audience, historicalPeriod, historicalAccuracy);
        this.narrator = narrator;
    }

    public String getNarrator() {
        return narrator;
    }

    @Override
    public void printInfo() {
        System.out.printf("[Документальный исторический] «%s» | Режиссер: %s | %d мин. | Период: %s | Точность: %s | Диктор: %s%n",
                getTitle(), getDirector(), getDuration(), getHistoricalPeriod(), getHistoricalAccuracy(), narrator);
    }
}

// Производный класс 2 от абстрактного класса: «Художественный исторический»
class FeatureHistoricalFilm extends HistoricalFilm {
    private String leadActor;

    public FeatureHistoricalFilm() {
        super();
        this.leadActor = "Неизвестен";
    }

    public FeatureHistoricalFilm(String title, String director, String historicalPeriod, String leadActor) {
        super(title, director, historicalPeriod);
        this.leadActor = leadActor;
    }

    public FeatureHistoricalFilm(String title, String director, int duration, String audience,
                                 String historicalPeriod, String historicalAccuracy, String leadActor) {
        super(title, director, duration, audience, historicalPeriod, historicalAccuracy);
        this.leadActor = leadActor;
    }

    public String getLeadActor() {
        return leadActor;
    }

    @Override
    public void printInfo() {
        System.out.printf("[Художественный исторический] «%s» | Режиссер: %s | %d мин. | Период: %s | Точность: %s | В главной роли: %s%n",
                getTitle(), getDirector(), getDuration(), getHistoricalPeriod(), getHistoricalAccuracy(), leadActor);
    }
}

// Дополнительный класс WriterInfo для вывода информации об объектах
class WriterInfo {
    public static void write(Printable item) {
        if (item != null) {
            item.printInfo();
        }
    }

    public static void writeAll(Printable[] items) {
        for (Printable item : items) {
            write(item);
        }
    }
}

// Главный класс для запуска из файла lb3_z1.java
public class lb3_z1 {
    public static void main(String[] args) {
        Printable[] films = new Printable[] {
            new Cartoon("Унесённые призраками", "Хаяо Миядзаки", 125, "12+", "Ёдзи Такэсигэ", "Ручная 2D-анимация"),
            new Musical("Ла-Ла Ленд", "Дэмьен Шазелл", 15),
            new DocumentaryHistoricalFilm("Вторая мировая в цвете", "Ник Бэррет", 650, "16+", "1939–1945", "Максимальная", "Роберт Пауэлл"),
            new FeatureHistoricalFilm("Гладиатор", "Ридли Скотт", "Древний Рим", "Рассел Кроу"),
            new Cartoon()
        };

        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("\n1. Вывести информацию обо всех фильмах");
            System.out.println("0. Выход");
            System.out.print("Выберите действие: ");

            String choice = scanner.nextLine();
            if ("1".equals(choice)) {
                WriterInfo.writeAll(films);
            } else if ("0".equals(choice)) {
                break;
            } else {
                System.out.println("Неверный ввод.");
            }
        }
        scanner.close();
    }
}
