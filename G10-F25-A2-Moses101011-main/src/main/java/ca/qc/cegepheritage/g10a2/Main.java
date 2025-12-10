package ca.qc.cegepheritage.g10a2;

import java.util.Scanner;

public class Main {

    enum Action {GO, LOOK, HELP, QUIT, INVALID}

    enum Direction {NORTH, SOUTH, EAST, WEST}

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String path = "";           // all moves: N, S, E, W
        String place = "trailhead";

        System.out.println("Welcome to kat's Hiking Trail Navigator!!");
        System.out.println("You are at the Trailhead");
        System.out.println("Type 'help' to see available help options.\n");

        String line;

        do {
            System.out.print("> ");
            line = input.nextLine().trim().toLowerCase();

            if (line.equals("")) {
                System.out.println("Type something! or Try 'help'\n");

            }

            // split into first word and rest
            String word1 = line;
            String word2 = "";
            int space = line.indexOf(" ");
            if (space > 0) {
                word1 = line.substring(0, space);
                word2 = line.substring(space + 1).trim();
            }

            Action actionType = getAction(word1);


            if (actionType == Action.HELP) {
                showHelp();

            } else if (actionType == Action.QUIT) {
                System.out.println("Thanks for hiking!! Safe travels");

            } else if (actionType == Action.LOOK) {
                showPlace(place);

            } else if (actionType == Action.GO) {
                if (word2.equals("")) {
                    System.out.println("Say a direction: either north, south, east, west\n");
                }

                Direction dir = getDir(word2);
                if (dir == null) {
                    System.out.println("Only north, south, east, west\n");

                }

                // add move
                char letter = 'X';
                if (dir == Direction.NORTH) letter = 'N';

                if (dir == Direction.SOUTH) letter = 'S';
                if (dir == Direction.EAST) letter = 'E';
                if (dir == Direction.WEST) letter = 'W';

                path = path + letter;

                // new location
                place = checkPlace(path);

                // show status
                showResult(path, place);

            } else {
                System.out.println("Bad command: " + line + ". Try help\n");
            }

        } while (true);


    }

    // --- help  ---

   static Action getAction(String w) {
        if (w.equals("go")) return Action.GO;

        if (w.equals("look")) return Action.LOOK;

        if (w.equals("help")) return Action.HELP;

        if (w.equals("quit")) return Action.QUIT;
        return Action.INVALID;
    }

    static Direction getDir(String w) {
        if (w.equals("north")) return Direction.NORTH;

        if (w.equals("south")) return Direction.SOUTH;

        if (w.equals("east")) return Direction.EAST;

        if (w.equals("west")) return Direction.WEST;
        return null;
    }

    static String checkPlace(String p) {
        int len = p.length();
        if (len == 0) return "trailhead";

        if (len >= 5 && p.charAt(len - 1) == 'N') {
            return "summit";
        }

        if (len >= 3 && isSame(p)) {
            return "trailhead";
        }

        if (eBeforeN(p)) {
            return "waterfall";
        }

        if (p.indexOf("NN") >= 0) {
            return "ridge";
        }

        return "forest";
    }

    static boolean isSame(String s) {
        for (int i = 0; i < s.length() / 2; i++) {
            if (s.charAt(i) != s.charAt(s.length() - 1 - i))
                return false;
        }
        return true;
    }

    static boolean eBeforeN(String s) {
        boolean sawE = false;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == 'E') sawE = true;

            if (s.charAt(i) == 'N' && sawE) return true;
        }
        return false;
    }

    static void showHelp() {
        System.out.println("\n--- HELP ---");
        System.out.println("go north / go south / go east / go west ");
        System.out.println("look");

        System.out.println("help");
        System.out.println("quit\n");
        System.out.println("Tip: 5 moves + end N = summit");
        System.out.println("Tip: N E N = back to start");
        System.out.println("Tip: go east then north = waterfall\n");
    }

    static void showPlace(String p) {
        if (p.equals("trailhead"))
            System.out.println("At the Trailhead: maps, logbook, water.\n");
        else if (p.equals("forest"))
            System.out.println("In the forest: light, birds, soft ground.\n");
        else if (p.equals("ridge"))
            System.out.println("On the ridge: lakes, fog, eagles.\n");
        else if (p.equals("waterfall"))

            System.out.println("At the waterfall: mist, rocks, water sound.\n");

        else if (p.equals("summit"))
            System.out.println("Summit: peaks, rocks, big view!!\n");
    }

    static void showResult(String path, String place) {
        int n = 0, s = 0, e = 0, w = 0;
        for (int i = 0; i < path.length(); i++) {
            char c = path.charAt(i);
            if (c == 'N') n++;
            if (c == 'S') s++;
            if (c == 'E') e++;
            if (c == 'W') w++;
        }
        System.out.printf("You are now at the %s\n", place);
        System.out.printf("Segments: %d | N:%d S:%d E:%d W:%d\n\n", path.length(), n, s, e, w);
    }
}





