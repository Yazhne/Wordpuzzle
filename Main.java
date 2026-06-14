import java.util.*;

public class Main{

    static Scanner sc = new Scanner(System.in);
    static int lives = 5;
    static int score = 0;

    static HashMap<String, HashMap<String, ArrayList<String>>> words = new HashMap<>();
    static HashMap<String, HashMap<String, String>> clues = new HashMap<>();

    public static void main(String[] args) {

        setupData();

        System.out.println("=================================");
        System.out.println("       WORD PUZZ GAME 🎮         ");
        System.out.println("=================================");

        String[] levels = {"easy", "medium", "hard"};
        String[] categories = {
                "animals", "fruits", "countries", "sports",
                "tech", "movies", "colors", "vehicles"
        };

        while (lives > 0) {

            // LEVEL
            System.out.println("\nSelect Level:");
            System.out.println("1. Easy");
            System.out.println("2. Medium");
            System.out.println("3. Hard");
            System.out.println("4. Exit");

            int levelChoice = sc.nextInt();

            if (levelChoice == 4) break;
            if (levelChoice < 1 || levelChoice > 3) continue;

            String level = levels[levelChoice - 1];

            // CATEGORY
            System.out.println("\nSelect Category:");

            for (int i = 0; i < categories.length; i++) {
                System.out.println((i + 1) + ". " + categories[i]);
            }

            int catChoice = sc.nextInt();

            if (catChoice < 1 || catChoice > categories.length) continue;

            String category = categories[catChoice - 1];

            play(level, category);
        }

        System.out.println("\nGAME OVER");
        System.out.println("Score: " + score);
    }

    // ================= GAME =================
    static void play(String level, String category) {

        ArrayList<String> list = words.get(level).get(category);

        String word = list.get(new Random().nextInt(list.size()));
        String clue = clues.get(category).get(word);

        System.out.println("\nClue: " + clue);

        System.out.print("Answer: ");
        String ans = sc.next().toLowerCase();

        if (ans.equals(word)) {
            System.out.println("Correct!");
            score += 10;
        } else {
            System.out.println("Wrong! Answer: " + word);
            lives--;
        }

        System.out.println("Score: " + score + " | Lives: " + lives);
    }

    // ================= DATA =================
    @SuppressWarnings("ConvertToStringSwitch")
    static void setupData() {

        String[] levels = {"easy", "medium", "hard"};
        String[] categories = {
                "animals", "fruits", "countries", "sports",
                "tech", "movies", "colors", "vehicles"
        };

        // INIT
        for (String l : levels) {
            words.put(l, new HashMap<>());
            for (String c : categories) {
                words.get(l).put(c, new ArrayList<>());
            }
        }

        for (String c : categories) {
            clues.put(c, new HashMap<>());

            // ================= ANIMALS =================
            if (c.equals("animals")) {

                add("easy", c, "cat", "Small pet animal");
                add("easy", c, "dog", "Loyal animal");
                add("easy", c, "lion", "King of jungle");
                add("easy", c, "frog", "Jumps in water");
                add("easy", c, "fish", "Lives in water");
                add("easy", c, "cow", "Gives milk");
                add("easy", c, "hen", "Lays eggs");
                add("easy", c, "duck", "Water bird");

                add("medium", c, "tiger", "Striped animal");
                add("medium", c, "zebra", "Black white animal");
                add("medium", c, "rabbit", "Hopping animal");
                add("medium", c, "monkey", "Tree climber");
                add("medium", c, "giraffe", "Long neck");
                add("medium", c, "cheetah", "Fast animal");
                add("medium", c, "panda", "Black white bear");
                add("medium", c, "donkey", "Load carrier");

                add("hard", c, "crocodile", "Large reptile");
                add("hard", c, "chimpanzee", "Smart ape");
                add("hard", c, "hippopotamus", "River animal");
                add("hard", c, "rhinoceros", "Horn animal");
                add("hard", c, "orangutan", "Big ape");
                add("hard", c, "armadillo", "Armored animal");
                add("hard", c, "kangaroo", "Jumping animal");
                add("hard", c, "butterfly", "Color insect");
            }

            // ================= FRUITS =================
            else if (c.equals("fruits")) {

                add("easy", c, "apple", "Red or green fruit");
                add("easy", c, "banana", "Yellow fruit with white flesh");
                add("easy", c, "mango", "King of fruits");
                add("easy", c, "grape", "Small fruit in bunch");
                add("easy", c, "pear", "Bell shape fruit");
                add("easy", c, "plum", "Red fruit size like amla");
                add("easy", c, "kiwi", "Brown fruit");
                add("easy", c, "lime", "Green citrus");

                add("medium", c, "orange", "Citrus fruit");
                add("medium", c, "papaya", "Soft fruit");
                add("medium", c, "guava", "Tropical fruit");
                add("medium", c, "cherry", "Small red fruit");
                add("medium", c, "peach", "Soft fruit");
                add("medium", c, "coconut", "Hard fruit");
                add("medium", c, "lemon", "Sour fruit");
                add("medium", c, "melon", "Juicy fruit");

                add("hard", c, "watermelon", "Big fruit");
                add("hard", c, "pomegranate", "Seed fruit");
                add("hard", c, "blueberry", "Small berry");
                add("hard", c, "strawberry", "Seeds outside");
                add("hard", c, "raspberry", "Soft berry");
                add("hard", c, "blackberry", "Dark berry");
                add("hard", c, "dragonfruit", "Exotic fruit");
                add("hard", c, "passionfruit", "Tropical fruit");
            }

            // ================= COUNTRIES =================
            else if (c.equals("countries")) {

                add("easy", c, "india", "Taj Mahal country");
                add("easy", c, "china", "Great wall country");
                add("easy", c, "japan", "Rising sun");
                add("easy", c, "nepal", "Himalaya country");
                add("easy", c, "italy", "Pizza country");
                add("easy", c, "spain", "Bull country");
                add("easy", c, "egypt", "Pyramids country");
                add("easy", c, "canada", "Maple leaf");

                add("medium", c, "france", "Eiffel Tower");
                add("medium", c, "germany", "Car country");
                add("medium", c, "brazil", "Football country");
                add("medium", c, "mexico", "Taco country");
                add("medium", c, "sweden", "Nordic country");
                add("medium", c, "norway", "Snow country");
                add("medium", c, "turkey", "Bridge country");
                add("medium", c, "poland", "European country");

                add("hard", c, "australia", "Island continent");
                add("hard", c, "switzerland", "Alps country");
                add("hard", c, "netherlands", "Windmill country");
                add("hard", c, "argentina", "South America");
                add("hard", c, "indonesia", "Island nation");
                add("hard", c, "philippines", "Asian country");
                add("hard", c, "kazakhstan", "Large country");
                add("hard", c, "madagascar", "Island country");
            }

            // ================= SPORTS =================
            else if (c.equals("sports")) {

                add("easy", c, "cricket", "Bat ball sport");
                add("easy", c, "football", "World sport");
                add("easy", c, "tennis", "Racket sport");
                add("easy", c, "boxing", "Fighting sport");
                add("easy", c, "hockey", "Stick sport");
                add("easy", c, "golf", "Club sport");
                add("easy", c, "ski", "Snow sport");
                add("easy", c, "jog", "Running");

                add("medium", c, "swimming", "Water sport");
                add("medium", c, "badminton", "Shuttle sport");
                add("medium", c, "cycling", "Bike sport");
                add("medium", c, "archery", "Bow sport");
                add("medium", c, "wrestling", "Grappling sport");
                add("medium", c, "baseball", "Bat sport");
                add("medium", c, "volleyball", "Team sport");
                add("medium", c, "rugby", "Contact sport");

                add("hard", c, "olympics", "Global event");
                add("hard", c, "triathlon", "3 sports");
                add("hard", c, "decathlon", "10 events");
                add("hard", c, "gymnastics", "Flex sport");
                add("hard", c, "skateboarding", "Board sport");
                add("hard", c, "mountaineering", "Climbing sport");
                add("hard", c, "paralympics", "Disabled games");
                add("hard", c, "championship", "Final match");
            }

            // ================= TECH =================
            else if (c.equals("tech")) {

                add("easy", c, "java", "Language");
                add("easy", c, "code", "Instructions");
                add("easy", c, "app", "Software");
                add("easy", c, "web", "Internet");
                add("easy", c, "cpu", "Brain");
                add("easy", c, "ram", "Memory");
                add("easy", c, "usb", "Storage");
                add("easy", c, "wifi", "Internet");

                add("medium", c, "python", "Language");
                add("medium", c, "laptop", "Computer");
                add("medium", c, "server", "System");
                add("medium", c, "router", "Network");
                add("medium", c, "android", "OS");
                add("medium", c, "software", "Programs");
                add("medium", c, "hardware", "Parts");
                add("medium", c, "network", "Connected system");

                add("hard", c, "algorithm", "Steps");
                add("hard", c, "encryption", "Security");
                add("hard", c, "cybersecurity", "Protection");
                add("hard", c, "microprocessor", "Chip");
                add("hard", c, "virtualization", "Simulation");
                add("hard", c, "blockchain", "Ledger");
                add("hard", c, "automation", "Auto system");
                add("hard", c, "artificial", "AI related");
            }

            // ================= MOVIES =================
            else if (c.equals("movies")) {

                add("easy", c, "joker", "Villain movie");
                add("easy", c, "titanic", "Ship movie");
                add("easy", c, "avatar", "Blue movie");
                add("easy", c, "frozen", "Ice movie");
                add("easy", c, "shrek", "Ogre movie");
                add("easy", c, "rocky", "Boxing movie");
                add("easy", c, "matrix", "Virtual world");
                add("easy", c, "up", "Flying house");

                add("medium", c, "inception", "Dream movie");
                add("medium", c, "gladiator", "War movie");
                add("medium", c, "interstellar", "Space movie");
                add("medium", c, "gravity", "Space survival");
                add("medium", c, "batman", "Hero");
                add("medium", c, "superman", "Hero");
                add("medium", c, "spiderman", "Hero");
                add("medium", c, "terminator", "Robot movie");

                add("hard", c, "avengersendgame", "Marvel finale");
                add("hard", c, "jurassicpark", "Dinosaur movie");
                add("hard", c, "missionimpossible", "Spy movie");
                add("hard", c, "transformers", "Robot war");
                add("hard", c, "darkknight", "Batman film");
                add("hard", c, "doctorstrange", "Magic hero");
                add("hard", c, "spidermanhomecoming", "Spider film");
                add("hard", c, "hungerhames", "Survival movie");
            }

            // ================= COLORS =================
            else if (c.equals("colors")) {

                add("easy", c, "red", "Color");
                add("easy", c, "blue", "Color");
                add("easy", c, "green", "Color");
                add("easy", c, "pink", "Color");
                add("easy", c, "black", "Color");
                add("easy", c, "white", "Color");
                add("easy", c, "yellow", "Color");
                add("easy", c, "brown", "Color");

                add("medium", c, "purple", "Mix color");
                add("medium", c, "orange", "Fruit color");
                add("medium", c, "silver", "Metal color");
                add("medium", c, "golden", "Shiny color");
                add("medium", c, "maroon", "Dark red");
                add("medium", c, "cyan", "Light blue");
                add("medium", c, "beige", "Light brown");
                add("medium", c, "violet", "Shade");

                add("hard", c, "turquoise", "Blue green");
                add("hard", c, "crimson", "Red shade");
                add("hard", c, "indigo", "Blue shade");
                add("hard", c, "magenta", "Pink shade");
                add("hard", c, "lavender", "Purple shade");
                add("hard", c, "emerald", "Green shade");
                add("hard", c, "aquamarine", "Sea color");
                add("hard", c, "chartreuse", "Yellow green");
            }

            // ================= VEHICLES =================
            else if (c.equals("vehicles")) {

                add("easy", c, "car", "Road vehicle");
                add("easy", c, "bus", "Transport");
                add("easy", c, "bike", "Two wheeler");
                add("easy", c, "train", "Rail");
                add("easy", c, "van", "Small vehicle");
                add("easy", c, "truck", "Goods vehicle");
                add("easy", c, "boat", "Water");
                add("easy", c, "ship", "Big water vehicle");

                add("medium", c, "airplane", "Flying");
                add("medium", c, "helicopter", "Rotor vehicle");
                add("medium", c, "scooter", "Small bike");
                add("medium", c, "submarine", "Underwater");
                add("medium", c, "tractor", "Farm vehicle");
                add("medium", c, "motorcycle", "Bike");
                add("medium", c, "jeep", "Off-road");
                add("medium", c, "ambulance", "Emergency");

                add("hard", c, "locomotive", "Train engine");
                add("hard", c, "monorail", "Single rail");
                add("hard", c, "hovercraft", "Air cushion");
                add("hard", c, "spacecraft", "Space vehicle");
                add("hard", c, "battleship", "War ship");
                add("hard", c, "motorcarriage", "Old vehicle");
                add("hard", c, "armoredvehicle", "Military vehicle");
                add("hard", c, "aeroplane", "Flying machine");
            }
        }
    }

    static void add(String level, String category, String word, String clue) {
        words.get(level).get(category).add(word);
        clues.get(category).put(word, clue);
    }
}