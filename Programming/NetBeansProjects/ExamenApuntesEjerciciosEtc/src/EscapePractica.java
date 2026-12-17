
import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;

public class EscapePractica {


    public static void main(String[] args) {
Scanner s = new Scanner(System.in);
        Random r = new Random();

        int option = -1;
        int bestScore = 0; // 0 means no game won yet
        int gamesWon = 0;
        int gamesLost = 0;

        System.out.println("Welcome to Escape if you can! POKEMON edition");
        System.out.println("You are Ash (P). Reach the gym (D) and run away from Team Rocket (R)!");

        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Play");
            System.out.println("2. Controls");
            System.out.println("3. Stats");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");
            try {
                option = s.nextInt();
            } catch (InputMismatchException e) {
                option = -1;
            }
            s.nextLine();

            if (option == 1) {

                // difficulty = number of Team Rocket members
                int difficulty = 0;
                while (difficulty < 1 || difficulty > 3) {
                    System.out.print("Choose difficulty (1 = easy, 2 = medium, 3 = hard): ");
                    try {
                        difficulty = s.nextInt();
                    } catch (InputMismatchException e) {
                        difficulty = 0;
                    }
                    s.nextLine();
                    if (difficulty < 1 || difficulty > 3) {
                        System.out.println("Invalid difficulty, write 1, 2 or 3.");
                    }
                }
                int numMonsters = difficulty;

                // the map: X = wall, - = free cell
                char[][] map = {
                    {'-', '-', '-', '-', '-'},
                    {'-', '-', '-', 'X', 'X'},
                    {'-', 'X', '-', '-', '-'},
                    {'X', '-', '-', '-', '-'},
                    {'-', '-', 'X', 'X', '-'}
                };

                // show the map with the guides to choose the cells
                System.out.println("\nThis is the map, X are walls:");
                System.out.println("  1 2 3 4 5");
                for (int i = 0; i < map.length; i++) {
                    System.out.print((i + 1) + " ");
                    for (int j = 0; j < map[i].length; j++) {
                        System.out.print(map[i][j] + " ");
                    }
                    System.out.println();
                }

                // ask the positions of Ash and the gym
                String[] questions = {"Ash row (1-5): ", "Ash column (1-5): ", "Gym row (1-5): ", "Gym column (1-5): "};
                int[] pos = new int[4];
                boolean valid = false;
                while (!valid) {
                    for (int i = 0; i < pos.length; i++) {
                        pos[i] = 0;
                        while (pos[i] < 1 || pos[i] > 5) {
                            System.out.print(questions[i]);
                            try {
                                pos[i] = s.nextInt();
                            } catch (InputMismatchException e) {
                                pos[i] = 0;
                            }
                            s.nextLine();
                            if (pos[i] < 1 || pos[i] > 5) {
                                System.out.println("Invalid value, write a whole number from 1 to 5.");
                            }
                        }
                    }
                    // check the cells
                    if (map[pos[0] - 1][pos[1] - 1] == 'X') {
                        System.out.println("Ash can't start on a wall, try again.");
                    } else if (map[pos[2] - 1][pos[3] - 1] == 'X') {
                        System.out.println("The gym can't be on a wall, try again.");
                    } else if (pos[0] == pos[2] && pos[1] == pos[3]) {
                        System.out.println("Ash and the gym can't be in the same cell, try again.");
                    } else {
                        valid = true;
                    }
                }
                int pr = pos[0] - 1; // player row
                int pc = pos[1] - 1; // player column
                int dr = pos[2] - 1; // destination row
                int dc = pos[3] - 1; // destination column

                // Team Rocket starts in random free cells
                int[] mr = new int[numMonsters];
                int[] mc = new int[numMonsters];
                for (int k = 0; k < numMonsters; k++) {
                    boolean freeCell = false;
                    while (!freeCell) {
                        mr[k] = r.nextInt(5);
                        mc[k] = r.nextInt(5);
                        freeCell = true;
                        if (map[mr[k]][mc[k]] == 'X') {
                            freeCell = false;
                        }
                        if (mr[k] == pr && mc[k] == pc) {
                            freeCell = false;
                        }
                        if (mr[k] == dr && mc[k] == dc) {
                            freeCell = false;
                        }
                    }
                }

                int moves = 0;
                boolean playing = true;
                boolean won = false;

                while (playing) {
                    // print the map every turn
                    System.out.println("\n  1 2 3 4 5");
                    for (int i = 0; i < map.length; i++) {
                        System.out.print((i + 1) + " ");
                        for (int j = 0; j < map[i].length; j++) {
                            char c = map[i][j];
                            for (int k = 0; k < numMonsters; k++) {
                                if (i == mr[k] && j == mc[k]) {
                                    c = 'R';
                                }
                            }
                            if (i == dr && j == dc) {
                                c = 'D';
                            }
                            if (i == pr && j == pc) {
                                c = 'P';
                            }
                            System.out.print(c + " ");
                        }
                        System.out.println();
                    }

                    // ask the move
                    System.out.print("Move (w = up, s = down, a = left, d = right): ");
                    String move = s.nextLine();
                    int nr = pr;
                    int nc = pc;
                    if (move.equals("w")) {
                        nr = pr - 1;
                    } else if (move.equals("s")) {
                        nr = pr + 1;
                    } else if (move.equals("a")) {
                        nc = pc - 1;
                    } else if (move.equals("d")) {
                        nc = pc + 1;
                    }

                    // check if the move is wrong
                    boolean wrong = false;
                    if (nr == pr && nc == pc) {
                        System.out.println("Wrong move! Use only w, a, s or d.");
                        wrong = true;
                    } else if (nr < 0 || nr > 4 || nc < 0 || nc > 4) {
                        System.out.println("Wrong move! You can't leave the map.");
                        wrong = true;
                    } else if (map[nr][nc] == 'X') {
                        System.out.println("Wrong move! There is a wall.");
                        wrong = true;
                    }
                    if (wrong) {
                        continue;
                    }

                    pr = nr;
                    pc = nc;
                    moves++;

                    if (pr == dr && pc == dc) {
                        won = true;
                        playing = false;
                    } else {
                        // Team Rocket moves randomly
                        for (int k = 0; k < numMonsters; k++) {
                            if (mr[k] == pr && mc[k] == pc) {
                                playing = false; // Ash walked into a monster
                            }
                            int dir = r.nextInt(4);
                            int tr = mr[k];
                            int tc = mc[k];
                            if (dir == 0) {
                                tr = tr - 1;
                            } else if (dir == 1) {
                                tr = tr + 1;
                            } else if (dir == 2) {
                                tc = tc - 1;
                            } else {
                                tc = tc + 1;
                            }
                            // only moves if the cell is inside the map, is not a wall and is not the gym
                            if (tr >= 0 && tr <= 4 && tc >= 0 && tc <= 4) {
                                if (map[tr][tc] != 'X' && !(tr == dr && tc == dc)) {
                                    mr[k] = tr;
                                    mc[k] = tc;
                                }
                            }
                            if (mr[k] == pr && mc[k] == pc) {
                                playing = false; // a monster caught Ash
                            }
                        }
                    }
                }

                // end of the game
                if (won) {
                    System.out.println("\nYou won! Ash reached the gym in " + moves + " moves.");
                    gamesWon++;
                    if (bestScore == 0 || moves < bestScore) {
                        bestScore = moves;
                        System.out.println("New best score!");
                    }
                } else {
                    System.out.println("\nTeam Rocket caught you! You lost.");
                    gamesLost++;
                }

            } else if (option == 2) {
                System.out.println("\nControls:");
                System.out.println(" W: move one cell up");
                System.out.println(" A: move one cell left");
                System.out.println(" S: move one cell down");
                System.out.println(" D: move one cell right");
                System.out.println("You can't cross walls (X) or leave the map.");
                System.out.println("If Team Rocket (R) touches you, you lose.");
            } else if (option == 3) {
                System.out.println("\nStats:");
                System.out.println(" Games won: " + gamesWon);
                System.out.println(" Games lost: " + gamesLost);
                if (bestScore == 0) {
                    System.out.println(" Best score: no games won yet");
                } else {
                    System.out.println(" Best score: " + bestScore + " moves");
                }
            } else if (option == 0) {
                System.out.println("Bye!");
            } else {
                System.out.println("Invalid option, choose a number from 0 to 3.");
            }

        } while (option != 0);
        
    }
    
}
