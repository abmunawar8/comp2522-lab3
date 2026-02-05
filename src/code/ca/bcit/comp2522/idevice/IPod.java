package ca.bcit.comp2522.idevice;

/**
 * Models an IPod for storing music.
 *
 * @author Abdullah Munawar Set D
 * @author Ryan Guan Set D
 * @version 1.0
 */
abstract class IPod extends IDevice
{
    final static String IPOD_PURPOSE = "music";
    final static int    MIN_SONGS    = 0;
    final static int    MAX_SONGS    = 99999999;
    final static int    MAX_DB       = 130;

    final int    songsInStorage;
    final double maxVolumeDB;

    /**
     * Constructs an IPod.
     *
     * @param songsInStorage the number of songs stored
     * @param maxVolumeDB    the maximum volume in decibels
     */
    public IPod(final int    songsInStorage,
                final double maxVolumeDB)
    {
        super(IPOD_PURPOSE);

        validateIPod(songsInStorage,
                    maxVolumeDB);

        this.songsInStorage = songsInStorage;
        this.maxVolumeDB    = maxVolumeDB;
    }

    /*
     * Validates the IPod's specific parameters.
     */
    private static void validateIPod(final int    songsInStorage,
                                     final double maxVolumeDB)
    {
        if (songsInStorage < MIN_SONGS ||
            songsInStorage > MAX_SONGS)
        {
            throw new IllegalArgumentException("Amount of songs cannot be below " +
                    MIN_SONGS +
                    " or above " +
                    MAX_SONGS);
        }

        if (maxVolumeDB > MAX_DB)
        {
            throw new IllegalArgumentException("Volume cannot be above " + MAX_DB);
        }
    }

    /**
     * Returns a String representation of the IPod.
     *
     * @return the device details as a String
     */
    @Override
    public String toString()
    {
        return "";
    }

    /**
     * Checks equality based on the number of songs stored.
     *
     * @param ipodO the object to compare
     * @return true if songsInStorage is identical
     */
    @Override
    public boolean equals(final Object ipodO)
    {
        if(!(ipodO instanceof IPod))
        {
            return false;
        }

        final IPod ipod;
        ipod = (IPod)ipodO;

        return this.songsInStorage == ipod.songsInStorage;
    }

    /**
     * Returns a hash code value for the IPod.
     *
     * @return the hash code
     */
    @Override
    public int hashCode()
    {
        return 2001;
    }
}
