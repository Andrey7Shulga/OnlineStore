package sel.automation.practice.listeners;

import org.junit.jupiter.api.extension.BeforeTestExecutionCallback;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.TestWatcher;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TestWatcherExtension
        implements TestWatcher, BeforeTestExecutionCallback {

    private static final Logger logger =
            LoggerFactory.getLogger(TestWatcherExtension.class);

    @Override
    public void beforeTestExecution(ExtensionContext context) {
        logger.info("Test started: {}", context.getDisplayName());
    }

    @Override
    public void testSuccessful(ExtensionContext context) {
        logger.info("Test is successful: {}", context.getDisplayName());
    }

    @Override
    public void testFailed(ExtensionContext context, Throwable cause) {
        logger.error("Test failed: {}", context.getDisplayName(), cause);
    }

    @Override
    public void testAborted(ExtensionContext context, Throwable cause) {
        logger.warn(
                "Test aborted: {}",
                context.getDisplayName(),
                cause
        );
    }

    @Override
    public void testDisabled(ExtensionContext context, java.util.Optional<String> reason) {
        logger.info("Test disabled: {}. Reason: {}", context.getDisplayName(), reason.orElse("No reason provided"));
    }
}