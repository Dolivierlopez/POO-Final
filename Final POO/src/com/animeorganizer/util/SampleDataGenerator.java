package com.animeorganizer.util;

import com.animeorganizer.model.Anime;
import com.animeorganizer.model.Estado;
import com.animeorganizer.model.Genero;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class SampleDataGenerator {

    public static List<Anime> createSampleAnimeList() {
        List<Anime> animes = new ArrayList<>();

        animes.add(new Anime("Attack on Titan", 2013, "Wit Studio", 75, Estado.FINALIZADO, 5, Set.of(Genero.SHONEN, Genero.DRAMA, Genero.FANTASY)));
        animes.add(new Anime("Death Note", 2006, "Madhouse", 37, Estado.FINALIZADO, 5, Set.of(Genero.SEINEN, Genero.MYSTERY, Genero.DRAMA)));
        animes.add(new Anime("Steins;Gate", 2011, "White Fox", 24, Estado.FINALIZADO, 5, Set.of(Genero.SCI_FI, Genero.DRAMA)));
        animes.add(new Anime("Fullmetal Alchemist: Brotherhood", 2009, "Bones", 64, Estado.FINALIZADO, 5, Set.of(Genero.SHONEN, Genero.FANTASY, Genero.DRAMA)));
        animes.add(new Anime("Naruto", 2002, "Studio Pierrot", 220, Estado.FINALIZADO, 4, Set.of(Genero.SHONEN, Genero.FANTASY)));
        animes.add(new Anime("Naruto: Shippuden", 2007, "Studio Pierrot", 500, Estado.FINALIZADO, 4, Set.of(Genero.SHONEN, Genero.FANTASY)));
        animes.add(new Anime("One Piece", 1999, "Toei Animation", 1000, Estado.VIENDO, 5, Set.of(Genero.SHONEN, Genero.FANTASY)));
        animes.add(new Anime("Dragon Ball Z", 1989, "Toei Animation", 291, Estado.FINALIZADO, 4, Set.of(Genero.SHONEN)));
        animes.add(new Anime("Hunter x Hunter (2011)", 2011, "Madhouse", 148, Estado.FINALIZADO, 5, Set.of(Genero.SHONEN, Genero.FANTASY)));
        animes.add(new Anime("Code Geass", 2006, "Sunrise", 50, Estado.FINALIZADO, 5, Set.of(Genero.MECHA, Genero.DRAMA, Genero.SCI_FI)));
        animes.add(new Anime("Cowboy Bebop", 1998, "Sunrise", 26, Estado.FINALIZADO, 5, Set.of(Genero.SEINEN, Genero.SCI_FI)));
        animes.add(new Anime("Neon Genesis Evangelion", 1995, "Gainax", 26, Estado.FINALIZADO, 5, Set.of(Genero.MECHA, Genero.DRAMA, Genero.SCI_FI)));
        animes.add(new Anime("Demon Slayer: Kimetsu no Yaiba", 2019, "ufotable", 44, Estado.VIENDO, 5, Set.of(Genero.SHONEN, Genero.FANTASY)));
        animes.add(new Anime("Jujutsu Kaisen", 2020, "MAPPA", 47, Estado.VIENDO, 5, Set.of(Genero.SHONEN, Genero.FANTASY)));
        animes.add(new Anime("My Hero Academia", 2016, "Bones", 138, Estado.VIENDO, 4, Set.of(Genero.SHONEN, Genero.FANTASY)));
        animes.add(new Anime("Vinland Saga", 2019, "Wit Studio", 48, Estado.VIENDO, 5, Set.of(Genero.SEINEN, Genero.DRAMA)));
        animes.add(new Anime("Haikyuu!!", 2014, "Production I.G", 85, Estado.FINALIZADO, 4, Set.of(Genero.SHONEN, Genero.SLICE_OF_LIFE)));
        animes.add(new Anime("Your Lie in April", 2014, "A-1 Pictures", 22, Estado.FINALIZADO, 4, Set.of(Genero.SHOJO, Genero.DRAMA, Genero.SLICE_OF_LIFE)));
        animes.add(new Anime("Clannad: After Story", 2008, "Kyoto Animation", 24, Estado.FINALIZADO, 5, Set.of(Genero.DRAMA, Genero.SLICE_OF_LIFE)));
        animes.add(new Anime("Gintama", 2006, "Sunrise", 367, Estado.FINALIZADO, 5, Set.of(Genero.SHONEN, Genero.COMEDY)));
        animes.add(new Anime("Mob Psycho 100", 2016, "Bones", 37, Estado.FINALIZADO, 4, Set.of(Genero.SHONEN, Genero.COMEDY)));
        animes.add(new Anime("One-Punch Man", 2015, "Madhouse", 24, Estado.VIENDO, 4, Set.of(Genero.SEINEN, Genero.COMEDY)));
        animes.add(new Anime("Re:Zero - Starting Life in Another World", 2016, "White Fox", 50, Estado.VIENDO, 4, Set.of(Genero.ISEKAI, Genero.FANTASY, Genero.DRAMA)));
        animes.add(new Anime("Mushoku Tensei: Jobless Reincarnation", 2021, "Studio Bind", 40, Estado.VIENDO, 5, Set.of(Genero.ISEKAI, Genero.FANTASY)));
        animes.add(new Anime("Kaguya-sama: Love Is War", 2019, "A-1 Pictures", 37, Estado.FINALIZADO, 5, Set.of(Genero.SEINEN, Genero.COMEDY, Genero.SLICE_OF_LIFE)));
        animes.add(new Anime("The Promised Neverland", 2019, "CloverWorks", 23, Estado.FINALIZADO, 3, Set.of(Genero.SHONEN, Genero.MYSTERY, Genero.HORROR)));
        animes.add(new Anime("Made in Abyss", 2017, "Kinema Citrus", 25, Estado.VIENDO, 5, Set.of(Genero.SEINEN, Genero.FANTASY, Genero.DRAMA)));
        animes.add(new Anime("Fruits Basket (2019)", 2019, "TMS Entertainment", 63, Estado.FINALIZADO, 4, Set.of(Genero.SHOJO, Genero.DRAMA, Genero.SLICE_OF_LIFE)));
        animes.add(new Anime("Violet Evergarden", 2018, "Kyoto Animation", 13, Estado.FINALIZADO, 5, Set.of(Genero.DRAMA, Genero.SLICE_OF_LIFE)));
        animes.add(new Anime("Toradora!", 2008, "J.C.Staff", 25, Estado.FINALIZADO, 4, Set.of(Genero.SHOJO, Genero.COMEDY, Genero.SLICE_OF_LIFE)));
        animes.add(new Anime("Anohana: The Flower We Saw That Day", 2011, "A-1 Pictures", 11, Estado.FINALIZADO, 4, Set.of(Genero.DRAMA, Genero.SLICE_OF_LIFE)));
        animes.add(new Anime("Gurren Lagann", 2007, "Gainax", 27, Estado.FINALIZADO, 5, Set.of(Genero.MECHA, Genero.SHONEN)));
        animes.add(new Anime("Kill la Kill", 2013, "Trigger", 24, Estado.FINALIZADO, 4, Set.of(Genero.SHONEN, Genero.COMEDY)));
        animes.add(new Anime("Psycho-Pass", 2012, "Production I.G", 33, Estado.FINALIZADO, 4, Set.of(Genero.SEINEN, Genero.SCI_FI, Genero.MYSTERY)));
        animes.add(new Anime("Black Clover", 2017, "Studio Pierrot", 170, Estado.FINALIZADO, 3, Set.of(Genero.SHONEN, Genero.FANTASY)));
        animes.add(new Anime("Fairy Tail", 2009, "A-1 Pictures", 328, Estado.FINALIZADO, 3, Set.of(Genero.SHONEN, Genero.FANTASY)));
        animes.add(new Anime("Sword Art Online", 2012, "A-1 Pictures", 96, Estado.VIENDO, 3, Set.of(Genero.ISEKAI, Genero.FANTASY)));
        animes.add(new Anime("No Game No Life", 2014, "Madhouse", 12, Estado.FINALIZADO, 4, Set.of(Genero.ISEKAI, Genero.FANTASY, Genero.COMEDY)));
        animes.add(new Anime("Overlord", 2015, "Madhouse", 52, Estado.VIENDO, 4, Set.of(Genero.ISEKAI, Genero.FANTASY)));
        animes.add(new Anime("That Time I Got Reincarnated as a Slime", 2018, "8bit", 48, Estado.VIENDO, 4, Set.of(Genero.ISEKAI, Genero.FANTASY)));
        animes.add(new Anime("Bleach", 2004, "Studio Pierrot", 366, Estado.FINALIZADO, 4, Set.of(Genero.SHONEN, Genero.FANTASY)));
        animes.add(new Anime("Tokyo Ghoul", 2014, "Studio Pierrot", 48, Estado.FINALIZADO, 3, Set.of(Genero.SEINEN, Genero.HORROR, Genero.DRAMA)));
        animes.add(new Anime("Elfen Lied", 2004, "Arms", 13, Estado.FINALIZADO, 3, Set.of(Genero.SEINEN, Genero.HORROR, Genero.DRAMA)));
        animes.add(new Anime("Mirai Nikki", 2011, "Asread", 26, Estado.FINALIZADO, 3, Set.of(Genero.SHONEN, Genero.MYSTERY, Genero.HORROR)));
        animes.add(new Anime("Parasyte: The Maxim", 2014, "Madhouse", 24, Estado.FINALIZADO, 4, Set.of(Genero.SEINEN, Genero.HORROR, Genero.SCI_FI)));
        animes.add(new Anime("Samurai Champloo", 2004, "Manglobe", 26, Estado.FINALIZADO, 5, Set.of(Genero.SEINEN, Genero.COMEDY, Genero.DRAMA)));
        animes.add(new Anime("Trigun", 1998, "Madhouse", 26, Estado.FINALIZADO, 4, Set.of(Genero.SHONEN, Genero.SCI_FI, Genero.COMEDY)));
        animes.add(new Anime("Berserk (1997)", 1997, "OLM, Inc.", 25, Estado.FINALIZADO, 5, Set.of(Genero.SEINEN, Genero.FANTASY, Genero.HORROR)));
        animes.add(new Anime("Monster", 2004, "Madhouse", 74, Estado.FINALIZADO, 5, Set.of(Genero.SEINEN, Genero.MYSTERY, Genero.DRAMA)));
        animes.add(new Anime("Great Teacher Onizuka", 1999, "Studio Pierrot", 43, Estado.FINALIZADO, 5, Set.of(Genero.SHONEN, Genero.COMEDY, Genero.SLICE_OF_LIFE)));

        int target = 200;
        int startIndex = animes.size() + 1;
        Genero[] allGeneros = Genero.values();
        Estado[] allEstados = Estado.values();
        String[] studios = new String[]{"Studio A", "Studio B", "Studio C", "Studio D", "Studio E"};

        for (int i = startIndex; i <= target; i++) {
            String title = "Sample Anime " + i;
            int year = 1980 + (i % 40); 
            String studio = studios[i % studios.length];
            int chapters = 12 + (i % 100);
            Estado estado = allEstados[i % allEstados.length];
            int rating = 1 + (i % 5);
            Set<Genero> generos = new java.util.HashSet<>();
            generos.add(allGeneros[i % allGeneros.length]);
            generos.add(allGeneros[(i+3) % allGeneros.length]);
            if (i % 5 == 0) generos.add(allGeneros[(i+7) % allGeneros.length]);

            try {
                animes.add(new Anime(title, year, studio, chapters, estado, rating, generos));
            } catch (IllegalArgumentException ex) {
            }
        }

        return animes;
    }
}