package dev.rm20.anglersalmanac.AlmanacBook;

import com.hypixel.hytale.logger.HytaleLogger;
import dev.rm20.anglersalmanac.Metadata.MinigamePRating;
import dev.rm20.anglersalmanac.api.IAlmanacProvider;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CompletableFuture;


/**
 * This class used to implement an SQL database. It has been gutted for being an antipattern and
 * will need to be reimplemented if we want to use its functionality.
 */
public class AlmanacDatabase implements IAlmanacProvider {
    private static final HytaleLogger LOGGER = HytaleLogger.forEnclosingClass();

    public AlmanacDatabase() {
    }

    public CompletableFuture<Boolean> saveCatchAsync(String uuid, String fishId, boolean isLegendary, MinigamePRating.PerformanceRating rating) {
        return null;
    }

    public PlayerStatsData getPlayerStats(String uuid) {
        LOGGER.atSevere().log("Failed to load player stats for: " + uuid);
        return new PlayerStatsData();
    }

    public boolean hasPlayerCaught(String playerUUID, String fishId) {
        LOGGER.atSevere().log("Failed to check catch status for player: " + playerUUID);
        return false;
    }

    public void addFishEntry(String uuid, String fishId) {
        LOGGER.atSevere().log("Failed to add fish entry for player: " + uuid);
    }

    public void removeFishEntry(String uuid, String fishId) {
        LOGGER.atSevere().log("Failed to remove fish entry for player: " + uuid + " (Fish: " + fishId + ")");
    }

    public Map<String, Integer> getAllFishCounts(String playerUUID) {
        LOGGER.atSevere().log("Failed to fetch fish counts for player: " + playerUUID);
        return new HashMap<>();
    }
}
