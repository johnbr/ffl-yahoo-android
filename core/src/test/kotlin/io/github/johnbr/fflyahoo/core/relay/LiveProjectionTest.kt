package io.github.johnbr.fflyahoo.core.relay

import io.github.johnbr.fflyahoo.core.gameRow
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

/**
 * A D/ST's live projection and the win probability's spread, matching the integration's
 * `test_a_defence_in_play_matches_yahoos_live_number` and neighbours.
 */
class LiveProjectionTest {
    private val shutout = mapOf("pointsAllowed0" to 10.0)

    /** Yahoo's app, 2026-12-06: Broncos D/ST, 12.7 points at Q3 12:32 on a 21.49 projection, shown as 17.97. */
    @Test
    fun aDefenceInPlayMatchesYahoosLiveNumber() {
        val game = gameRow(period = "3", clock = "12:32")
        val banked = Relay.bankedAtKickoff(game, true, shutout)
        assertEquals(10.0, banked)
        assertEquals(17.97, Relay.liveProjection(12.7, 21.49, game, banked))
    }

    @Test
    fun aDefenceIsWorthItsProjectionAtKickoff() {
        val kickoff = gameRow(period = "1", clock = "15:00")
        assertEquals(21.49, Relay.liveProjection(10.0, 21.49, kickoff, Relay.bankedAtKickoff(kickoff, true, shutout)))
        val pre = gameRow(state = "pre")
        assertEquals(21.49, Relay.liveProjection(0.0, 21.49, pre, Relay.bankedAtKickoff(pre, true, shutout)))
    }

    @Test
    fun onlyADefenceInARunningGameBanksAnything() {
        val running = gameRow(period = "3", clock = "12:32")
        assertEquals(0.0, Relay.bankedAtKickoff(running, false, shutout))
        assertEquals(0.0, Relay.bankedAtKickoff(gameRow(state = "pre"), true, shutout))
        assertEquals(0.0, Relay.bankedAtKickoff(gameRow(state = "post", period = "4", clock = "0:00"), true, shutout))
        assertEquals(0.0, Relay.bankedAtKickoff(null, true, shutout))
        assertEquals(0.0, Relay.bankedAtKickoff(running, true, emptyMap()))
    }

    @Test
    fun varianceShrinksWithTheTimeLeftNotItsSquare() {
        assertEquals(400.0, Relay.remainingVariance(20.0, gameRow(state = "pre")))
        assertEquals(200.0, Relay.remainingVariance(20.0, gameRow(period = "3", clock = "15:00")), 1e-9)
        assertEquals(0.0, Relay.remainingVariance(20.0, gameRow(state = "post", period = "4", clock = "0:00")))
        assertEquals(0.0, Relay.remainingVariance(null, gameRow(state = "pre")))
    }
}
