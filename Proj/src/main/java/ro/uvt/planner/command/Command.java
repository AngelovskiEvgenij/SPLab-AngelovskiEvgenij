package ro.uvt.planner.command;

/** Command: one operation of the application. */
public interface Command<T> {
    T execute();
}
