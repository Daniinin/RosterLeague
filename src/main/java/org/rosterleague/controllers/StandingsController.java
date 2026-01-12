package org.rosterleague.controllers;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import org.rosterleague.common.TeamStanding;
import org.rosterleague.ejb.MatchesBean;
import org.rosterleague.entities.Match;
import java.io.Serializable;
import java.util.List;

@Named
@RequestScoped
public class StandingsController implements Serializable {

    @Inject
    private MatchesBean matchesBean;

    public List<TeamStanding> getStandings(Long leagueId) {
        if (leagueId == null) return null;
        return matchesBean.getStandings(leagueId);
    }

    public List<Match> getMatchesForTeam(Long teamId) {
        if (teamId == null) return null;
        return matchesBean.getMatchesForTeam(teamId);
    }
}