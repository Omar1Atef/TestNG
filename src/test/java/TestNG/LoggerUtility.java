package TestNG;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LoggerUtility
{
    public final static Logger logger = LogManager.getLogger(Thread.currentThread().getStackTrace()[2].toString());
}
