import java.util.*;

class Voter {
    String voterId;
    String name;
    String password;
    boolean hasVoted = false;

    Voter(String voterId, String name, String password) {
        this.voterId = voterId;
        this.name = name;
        this.password = password;
    }
}

class Candidate {
    String candidateId;
    String name;
    int votes = 0;

    Candidate(String candidateId, String name) {
        this.candidateId = candidateId;
        this.name = name;
    }
}

public class OnlineVotingSystem {
    static Scanner scanner = new Scanner(System.in);

    static Map<String, Voter> voters = new HashMap<>();
    static Map<String, Candidate> candidates = new LinkedHashMap<>();
    static String loggedInVoterId = null;

    public static void main(String[] args) {
        seedCandidates();
        seedVoters();

        int choice;
        do {
            System.out.println("\n--- Online Voting System ---");
            System.out.println("1. Voter Registration");
            System.out.println("2. Voter Login");
            System.out.println("3. Cast Vote");
            System.out.println("4. View Results");
            System.out.println("5. Logout");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");
            choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1 -> registerVoter();
                case 2 -> loginVoter();
                case 3 -> castVote();
                case 4 -> viewResults();
                case 5 -> logout();
                case 6 -> System.out.println("Exiting system.");
                default -> System.out.println("Invalid option, try again.");
            }
        } while (choice != 6);
    }

    static void seedCandidates() {
        candidates.put("C001", new Candidate("C001", "Abhishek Nayak"));
        candidates.put("C002", new Candidate("C002", "Mayank Sharma"));
        candidates.put("C003", new Candidate("C003", "Sujal Chikara"));
    }

    static void seedVoters() {
        voters.put("V001", new Voter("V001", "Abhishek Nayak", "pass123"));
        voters.put("V002", new Voter("V002", "JMayank Sharma", "password"));
    }

    static void registerVoter() {
        System.out.print("Enter Voter ID: ");
        String id = scanner.nextLine();
        if (voters.containsKey(id)) {
            System.out.println("Voter ID already registered!");
            return;
        }

        System.out.print("Enter Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Password: ");
        String password = scanner.nextLine();

        voters.put(id, new Voter(id, name, password));
        System.out.println("Voter registered successfully!");
    }

    static void loginVoter() {
        if (loggedInVoterId != null) {
            System.out.println("Already logged in as " + loggedInVoterId);
            return;
        }

        System.out.print("Enter Voter ID: ");
        String id = scanner.nextLine();
        System.out.print("Enter Password: ");
        String pwd = scanner.nextLine();

        Voter voter = voters.get(id);
        if (voter != null && voter.password.equals(pwd)) {
            loggedInVoterId = id;
            System.out.println("Login successful! Welcome " + voter.name);
        } else {
            System.out.println("Invalid Voter ID or Password.");
        }
    }

    static void castVote() {
        if (loggedInVoterId == null) {
            System.out.println("Please login first to vote.");
            return;
        }

        Voter voter = voters.get(loggedInVoterId);
        if (voter.hasVoted) {
            System.out.println("You have already voted.");
            return;
        }

        System.out.println("Candidates List:");
        for (Candidate candidate : candidates.values()) {
            System.out.println(candidate.candidateId + ": " + candidate.name);
        }
        System.out.print("Enter Candidate ID to vote: ");
        String candidateId = scanner.nextLine();

        Candidate candidate = candidates.get(candidateId);
        if (candidate != null) {
            candidate.votes++;
            voter.hasVoted = true;
            System.out.println("Vote cast successfully for " + candidate.name);
        } else {
            System.out.println("Invalid Candidate ID.");
        }
    }

    static void viewResults() {
        System.out.println("\n--- Election Results ---");
        for (Candidate candidate : candidates.values()) {
            System.out.println(candidate.name + " - Votes: " + candidate.votes);
        }
    }

    static void logout() {
        if (loggedInVoterId == null) {
            System.out.println("No user is logged in.");
        } else {
            System.out.println("User " + loggedInVoterId + " logged out.");
            loggedInVoterId = null;
        }
    }
}
