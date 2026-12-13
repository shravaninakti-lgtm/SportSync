package sportsync;

public class Tournament extends SportsEvent {
    String date, status, winner;
    int teams;

    Tournament(int id, String name, String sport,
               String date, int teams, String status, String winner) {

        super(id, name, sport);
        this.date = date;
        this.teams = teams;
        this.status = status;
        this.winner = winner;
    }
}