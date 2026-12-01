package fr.hykiuidustries.createboxed.plot.data;

import fr.hykiuidustries.createboxed.Keys.Nbt;
import fr.hykiuidustries.createboxed.plot.geometry.PlotCell;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import java.util.BitSet;

import static fr.hykiuidustries.createboxed.plot.geometry.PlotGeometry.*;

/**
 * Persistent record of one plot (a slot in user-facing messages).
 */
@Getter
@Accessors(fluent = true)
@NullMarked
public final class PlotEntry {
    private final int index;
    private final PlotCell cell;
    private final int originX;
    private final int originZ;
    private final int teamId;
    @Getter
    private BitSet unlocked;
    @Setter
    private PlotStatus status;
    @Setter
    private int nextChunk;
    @Setter
    private @Nullable BlockPos spawnPoint;

    public PlotEntry(int index, PlotCell cell, int originX, int originZ, int teamId) {
        this(
            index,
            cell,
            originX,
            originZ,
            teamId,
            PlotStatus.GENERATING,
            0,
            new BitSet(CHUNKS_PER_PLOT)
        );
        setUnlockedSlot(HALF_CHUNKS, HALF_CHUNKS);
    }

    private PlotEntry(
        int index,
        PlotCell cell,
        int originX,
        int originZ,
        int teamId,
        PlotStatus status,
        int nextChunk,
        BitSet unlocked
    ) {
        this.index = index;
        this.cell = cell;
        this.originX = originX;
        this.originZ = originZ;
        this.teamId = teamId;
        this.status = status;
        this.nextChunk = nextChunk;
        this.spawnPoint = null;
        this.unlocked = unlocked;
    }

    public static PlotEntry read(CompoundTag tag) {
        PlotStatus status;
        try {
            status = PlotStatus.valueOf(tag.getString(Nbt.STATUS));
        } catch (IllegalArgumentException ignored) {
            status = PlotStatus.GENERATING;
        }
        PlotEntry entry = new PlotEntry(
            tag.getInt(Nbt.INDEX),
            new PlotCell(tag.getInt(Nbt.CELL_X), tag.getInt(Nbt.CELL_Z)),
            tag.getInt(Nbt.ORIGIN_X),
            tag.getInt(Nbt.ORIGIN_Z),
            tag.getInt(Nbt.TEAM_ID),
            status,
            tag.getInt(Nbt.NEXT_CHUNK),
            BitSet.valueOf(tag.getByteArray(Nbt.UNLOCKED_SLOT))
        );
        if (tag.contains(Nbt.SPAWN_POINT, Tag.TAG_LONG)) {
            entry.spawnPoint(BlockPos.of(tag.getLong(Nbt.SPAWN_POINT)));
        }
        return entry;
    }

    public void setUnlocked(BitSet set) {
        if (set.length() != CHUNKS_PER_PLOT) {
            return;
        }
        this.unlocked = set;
    }

    @SuppressWarnings("UnusedReturnValue")
    public boolean setUnlockedSlot(int x, int y) {
        if (x < 0 || y < 0 || x >= PLOT_CHUNKS || y >= PLOT_CHUNKS) {
            return false;
        }
        unlocked.set(y * PLOT_CHUNKS + x);
        return true;
    }

    public CompoundTag write(CompoundTag tag) {
        tag.putInt(Nbt.INDEX, index);
        tag.putInt(Nbt.CELL_X, cell.cx());
        tag.putInt(Nbt.CELL_Z, cell.cz());
        tag.putInt(Nbt.ORIGIN_X, originX);
        tag.putInt(Nbt.ORIGIN_Z, originZ);
        tag.putInt(Nbt.TEAM_ID, teamId);
        tag.putString(Nbt.STATUS, status.name());
        tag.putInt(Nbt.NEXT_CHUNK, nextChunk);
        tag.putByteArray(Nbt.UNLOCKED_SLOT, unlocked.toByteArray());
        if (spawnPoint != null) {
            tag.putLong(Nbt.SPAWN_POINT, spawnPoint.asLong());
        }
        return tag;
    }
}
