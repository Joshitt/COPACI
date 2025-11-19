package config;

import java.util.logging.*;

public class ConfigInicio
{

    private static final Logger logger = Logger.getLogger("COPACI");

    static
    {
        try
        {
            LogManager.getLogManager().reset();
            logger.setLevel(Level.ALL);

            ConsoleHandler ch = new ConsoleHandler();
            ch.setLevel(Level.ALL);
            logger.addHandler(ch);

            FileHandler fh = new FileHandler("copaci.log", true);
            fh.setFormatter(new SimpleFormatter());
            fh.setLevel(Level.INFO);
            logger.addHandler(fh);

        } catch (Exception e)
        {
            System.err.println("Error inicializando logger: " + e.getMessage());
        }
    }

    public static Logger getLogger()
    {
        return logger;
    }
}
