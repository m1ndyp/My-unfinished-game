package sk.stu.fiit.parallelechoes.logic;

public class StabilityZeroException extends RuntimeException {
    public StabilityZeroException() {
        super("Mark's stability reached zero - he is lost forever");
    }
}
