package ro.uvt.planner.command;

import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

/** Command: the invoker. Each command runs in one database transaction. */
@Component
public class CommandExecutor {
    @Transactional
    public <T> T run(Command<T> command) {
        return command.execute();
    }
}
