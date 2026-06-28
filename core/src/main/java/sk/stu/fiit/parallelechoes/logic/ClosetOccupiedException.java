package sk.stu.fiit.parallelechoes.logic;

public class ClosetOccupiedException extends RuntimeException {
    public ClosetOccupiedException() {
        super("Closet is already occupied");
    }
}
