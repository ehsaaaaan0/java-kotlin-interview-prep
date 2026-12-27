import java.util.*;

public class ReservationService {
    public record Reservation(String id, String roomId, int startHour, int endHour, boolean cancelled) {}

    private final Map<String, Reservation> byId = new HashMap<>();
    private final Map<String, Integer> capacityByRoom = new HashMap<>();

    public void addRoom(String roomId, int capacity) {
        capacityByRoom.put(roomId, capacity);
    }

    public boolean book(String id, String roomId, int startHour, int endHour, int people) {
        if (byId.containsKey(id)) return false;
        if (endHour <= startHour) return false;
        Integer cap = capacityByRoom.get(roomId);
        if (cap == null || people > cap) return false;
        for (Reservation r : byId.values()) {
            if (r.roomId().equals(roomId) && !r.cancelled()
                    && startHour < r.endHour() && r.startHour() < endHour) {
                return false;
            }
        }
        byId.put(id, new Reservation(id, roomId, startHour, endHour, false));
        return true;
    }

    public boolean cancel(String id) {
        Reservation r = byId.get(id);
        if (r == null || r.cancelled()) return false;
        byId.put(id, new Reservation(r.id(), r.roomId(), r.startHour(), r.endHour(), true));
        return true;
    }

    public int bookedHours(String roomId) {
        int total = 0;
        for (Reservation r : byId.values()) {
            if (r.roomId().equals(roomId)) total += r.endHour() - r.startHour();
        }
        return total;
    }

    // Extension task (write during mock): return ids of active reservations
    // for roomId that overlap [startHour, endHour), sorted by startHour then id.
    public List<String> activeOverlapping(String roomId, int startHour, int endHour) {
        return List.of();
    }
}
