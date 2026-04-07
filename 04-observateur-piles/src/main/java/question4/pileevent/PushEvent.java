package question4.pileevent;

public class PushEvent implements PileEvent {
    public final int value;

    public PushEvent(int value) {
        this.value = value;
    }
}
