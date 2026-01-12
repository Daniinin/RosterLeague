package org.rosterleague.ejb;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.rosterleague.common.TeamStanding;
import org.rosterleague.entities.Match;
import org.rosterleague.entities.Team;

import java.util.*;

@Stateless
public class MatchesBean {
    @PersistenceContext
    private EntityManager em;

    /**
     * CERINȚA 1: Calculează clasamentul pentru o ligă primită ca parametru.
     */
    public List<TeamStanding> getStandings(Long leagueId) {
        // 1. Extragem toate echipele din liga respectivă
        List<Team> teams = em.createQuery("SELECT t FROM Team t WHERE t.league.id = :id", Team.class)
                .setParameter("id", leagueId)
                .getResultList();

        // 2. Extragem toate meciurile jucate în acea ligă
        List<Match> matches = em.createQuery("SELECT m FROM Match m WHERE m.league.id = :id", Match.class)
                .setParameter("id", leagueId)
                .getResultList();

        // 3. Mapăm fiecare echipă la un obiect de tip TeamStanding pentru calcul
        Map<Long, TeamStanding> report = new HashMap<>();
        for (Team t : teams) {
            report.put(t.getId(), new TeamStanding(t.getName(), 0, 0));
        }

        // 4. Parcurgem meciurile și aplicăm regulile de punctaj
        for (Match m : matches) {
            TeamStanding home = report.get(m.getHomeTeam().getId());
            TeamStanding away = report.get(m.getAwayTeam().getId());

            if (home != null && away != null) {
                // Incrementăm meciurile jucate pentru ambele echipe
                home.setMatchesPlayed(home.getMatchesPlayed() + 1);
                away.setMatchesPlayed(away.getMatchesPlayed() + 1);

                // Verificăm scorul
                if (m.getHomeGoals() > m.getAwayGoals()) {
                    home.setPoints(home.getPoints() + 3);      // Victorie Gazde
                } else if (m.getHomeGoals() < m.getAwayGoals()) {
                    away.setPoints(away.getPoints() + 3);      // Victorie Oaspeți
                } else {
                    home.setPoints(home.getPoints() + 1);      // Egalitate
                    away.setPoints(away.getPoints() + 1);
                }
            }
        }

        // 5. Transformăm Map-ul în Listă pentru a o putea sorta
        List<TeamStanding> result = new ArrayList<>(report.values());

        // 6. Sortăm descrescător după numărul de puncte
        result.sort((a, b) -> Integer.compare(b.getPoints(), a.getPoints()));

        // --- PRINT PENTRU CONSOLĂ (Cerința temei pentru screenshot) ---
        System.out.println("--- LOG CLASAMENT LIGA ID: " + leagueId + " ---");
        for (int i = 0; i < result.size(); i++) {
            TeamStanding ts = result.get(i);
            System.out.println((i + 1) + ". " + ts.getTeamName() + " | Meciuri: " + ts.getMatchesPlayed() + " | Puncte: " + ts.getPoints());
        }
        System.out.println("-------------------------------------------");

        return result;
    }

    /**
     * CERINȚA 2: Returnează toate meciurile unei echipe (acasă sau deplasare)
     */
    public List<Match> getMatchesForTeam(Long teamId) {
        List<Match> teamMatches = em.createQuery(
                        "SELECT m FROM Match m WHERE m.homeTeam.id = :id OR m.awayTeam.id = :id", Match.class)
                .setParameter("id", teamId)
                .getResultList();

        // --- PRINT PENTRU CONSOLĂ (Cerința temei pentru screenshot) ---
        System.out.println("--- LOG MECIURI ECHIPA ID: " + teamId + " ---");
        for (Match m : teamMatches) {
            System.out.println(m.getHomeTeam().getName() + " " + m.getHomeGoals() + " - " + m.getAwayGoals() + " " + m.getAwayTeam().getName());
        }

        return teamMatches;
    }
}