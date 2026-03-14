import java.util.ArrayList;
import java.util.Collections;

public class MusicBingo {

    // Task 1: Song list as a String array
    static String[] songs = {
        "Saja Boys - Soda Pop",
        "HUNTR/X - Golden",
        "When In Rome - The Promise",
        "Kendrick Lamar - Now Or Never - Bonus Track",
        "NewJeans - How Sweet",
        "The Neighbourhood - Private",
        "Fleetwood Mac - Silver Springs - 2004 Remaster",
        "Fleetwood Mac - The Chain - 2004 Remaster",
        "Bon Iver - For Emma",
        "The Jackson 5 - Never Can Say Goodbye",
        "The Neighbourhood - Compass",
        "Mariah Carey - All I Want for Christmas Is You",
        "Wham! - Last Christmas",
        "Led Zeppelin - Fool in the Rain - Remaster",
        "Tame Impala - Breathe Deeper",
        "Tame Impala - No Reply",
        "Radiohead - Subterranean Homesick Alien",
        "Tame Impala - New Person, Same Old Mistakes",
        "Tame Impala - Let It Happen",
        "Radiohead - Jigsaw Falling Into Place",
        "Radiohead - Weird Fishes / Arpeggi",
        "Fleetwood Mac - Little Lies",
        "Fleetwood Mac - Everywhere - 2017 Remaster",
        "Fleetwood Mac - Dreams - 2004 Remaster",
        "David Bowie - Starman - 2012 Remaster",
        "Emmy Rossum - The Phantom of the Opera",
        "Devonté Hynes - April's Daydream",
        "Justin Bieber - Right Here",
        "Édouard Lalo - Cello Concerto in D Minor: I. Prélude (Lento) - Allegro maestoso",
        "sombr - Homewrecker",
        "The Neighbourhood - Good Grief",
        "James Newton Howard - Corynorhinus",
        "Fleetwood Mac - Landslide",
        "The Sundays - Nothing Sweet",
        "Frank Ocean - Thinkin Bout You",
        "SZA - Open Arms (feat. Travis Scott)",
        "Hans Zimmer - F1",
        "Keyshia Cole - Love",
        "The Sundays - You're Not The Only One I Know",
        "Daniel Caesar - Hold Me Down",
        "PinkPantheress - Stateside + Zara Larsson",
        "Daniel Caesar - Best Part (feat. H.E.R.)",
        "Daniel Caesar - Get You (feat. Kali Uchis)",
        "Daniel Caesar - Superpowers",
        "Daniel Caesar - Loose",
        "Daniel Caesar - Who Knows",
        "Sade - Like a Tattoo",
        "Tame Impala - One More Hour",
        "Ramones - I Wanna Be Sedated",
        "Ludwig Göransson - Fission",
        "Ludwig Göransson - Can You Hear The Music",
        "Ludwig Göransson - A Lowly Shoe Salesman",
        "Ludwig Göransson - Quantum Mechanics",
        "Ludwig Göransson - American Prometheus",
        "Ludwig Göransson - Oppenheimer",
        "Electric Light Orchestra - Last Train to London",
        "Lukas Graham - 7 Years",
        "Lil Nas X - Old Town Road",
        "Twenty One Pilots - Stressed Out",
        "Eminem - Godzilla (feat. Juice WRLD)",
        "Earth, Wind & Fire - September",
        "Earth, Wind & Fire - Boogie Wonderland (with The Emotions)",
        "August Burns Red - The Legend Of Zelda",
        "Twenty One Pilots - Ride",
        "5 Seconds of Summer - Youngblood",
        "5 Seconds of Summer - Teeth",
        "Billy Joel - Uptown Girl",
        "Harry Styles - Aperture",
        "Noah Kahan - The Great Divide",
        "Gracie Abrams - The blue",
        "cedriK - Nur ein Wort - Techno",
        "Marque S - Voicemail",
        "Max + Johann - Herz über Kopf",
        "S3RL - TRILLIUM HARDTEKK",
        "Los Tucanes De Tijuana - La Chona",
        "Los Hermanos Rosario - La Dueña del Swing",
        "The Jackson 5 - I Want You Back",
        "VHM4D - BABY LAUGH JERSEY FUNK",
        "The All-American Rejects - Dirty Little Secret",
        "Black Eyed Peas - Meet Me Halfway",
        "The Neighbourhood - Lovebomb",
        "Michael Jackson - Chicago",
        "The Marías - No One Noticed",
        "The Long Faces - Jane!",
        "Red Hot Chili Peppers - Scar Tissue",
        "*NSYNC - Tearin' up My Heart - Radio Edit",
        "Train - Drops of Jupiter (Tell Me)",
        "Jeff Buckley - Forget Her",
        "Kali Uchis - Flight 22",
        "Huey Lewis & The News - The Power Of Love",
        "The Jackson 5 - I Saw Mommy Kissing Santa Claus",
        "The Rare Occasions - Origami",
        "All Time Low - Dear Maria, Count Me In",
        "Elliott Smith - Somebody That I Used To Know",
        "Elliott Smith - Needle in the Hay",
        "The Smashing Pumpkins - Luna - 2011 Remaster",
        "The Sundays - Wild Horses",
        "Gwen Stefani - The Sweet Escape",
        "The Beatles - Octopus's Garden - Remastered 2009",
        "Hoobastank - The Reason",
        "Oasis - Don't Look Back In Anger",
        "The Beatles - I Will - Remastered 2009",
        "Kristen Bell - Do You Want to Build a Snowman? - From \"Frozen\"/Soundtrack Version",
        "Idina Menzel - Into the Unknown",
        "Nathan Lane - Hakuna Matata",
        "Justin Timberlake - Hair Up",
        "Cynthia Erivo - Defying Gravity",
        "Justin Bieber - Beauty And A Beat",
        "Blondie - Call Me",
        "Mariah Carey - Fantasy",
        "Olivia Rodrigo - deja vu",
        "Billie Eilish - BIRDS OF A FEATHER",
        "Katy Perry - California Gurls",
        "Tate McRae - greedy",
        "KATSEYE - Gameboy",
        "sombr - back to friends",
        "Sabrina Carpenter - Tears",
        "Kendrick Lamar - luther (with sza)",
        "Billy Joel - Movin' Out (Anthony's Song)",
        "Laufey - Promise",
        "The Neighbourhood - Sweater Weather",
        "Hans Zimmer - Time",
        "Rihanna - SOS",
        "Heidi Montag - I'll Do It",
        "Hans Zimmer - Ripples in the Sand",
        "Soulja Boy - Turn My Swag On",
        "Pitbull - International Love (feat. Chris Brown)",
        "Justin Timberlake - Rock Your Body",
        "Muse - Supermassive Black Hole",
        "The Killers - Mr. Brightside",
        "Third Eye Blind - Semi-Charmed Life"
    };

    public static void main(String[] args) {
        // Task 2: Fill a 5x5 Bingo card with randomly chosen songs
        String[][] bingoCard = new String[5][5];

        // Shuffle a copy of the songs list to pick 24 unique random songs
        ArrayList<String> shuffled = new ArrayList<>();
        for (String song : songs) {
            shuffled.add(song);
        }
        Collections.shuffle(shuffled);

        // Fill the card, skipping the center cell (index 2,2) for FREE SPACE
        int songIndex = 0;
        for (int row = 0; row < 5; row++) {
            for (int col = 0; col < 5; col++) {
                if (row == 2 && col == 2) {
                    bingoCard[row][col] = "FREE SPACE";
                } else {
                    bingoCard[row][col] = shuffled.get(songIndex++);
                }
            }
        }

        // Print the Bingo card
        System.out.println("=== MUSIC BINGO CARD ===\n");
        for (int row = 0; row < 5; row++) {
            for (int col = 0; col < 5; col++) {
                System.out.printf("%-55s", bingoCard[row][col]);
                if (col < 4) System.out.print(" | ");
            }
            System.out.println();
            if (row < 4) System.out.println("-".repeat(290));
        }
    }
}
