package ca.bcit.comp2522.idevice;

/**
 * Models an IPod for storing music.
 *
 * @author Abdullah Munawar Set D
 * @author Ryan Guan Set D
 *
 * @version 1.0
 */
class IPod extends IDevice
{
    final static String IPOD_PURPOSE  = "music";
    final static int    IPOD_HASHCODE = 2001;
    final static int    MIN_SONGS     = 0;
    final static int    MAX_SONGS     = 99999999;
    final static int    MAX_DB        = 130;

    final int    songsInStorage;
    final double maxVolumeDB;

    /**
     * Constructs an IPod object.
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

    /**
     * Validates the constructor arguments.
     *
     * @param songsInStorage the number of songs stored
     * @param maxVolumeDB    the maximum volume in decibels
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
     * Returns the number of songs in storage.
     *
     * @return the songsInStorage
     */
    public int getSongsInStorage()
    {
        return songsInStorage;
    }

    /**
     * Returns the maximum volume in decibels.
     *
     * @return the maxVolumeDB
     */
    public double getMaxVolumeDB()
    {
        return maxVolumeDB;
    }

    /**
     * Prints the details of the Ipod.
     */
    @Override
    public void printDetails()
    {
        System.out.println(toString());
    }

    /**
     * Returns a String representation of the IPod.
     *
     * @return the device details as a String
     */
    @Override
    public String toString()
    {
        final StringBuilder builder;

        builder = new StringBuilder();

        builder.append("Purpose: ");
        builder.append(super.toString());
        builder.append("\nSongs in storage: ");
        builder.append(songsInStorage);
        builder.append("\n Max Volume in DB: ");
        builder.append(maxVolumeDB);

        return builder.toString();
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
        final boolean ideviceEquals;

        ipod = (IPod)ipodO;
        ideviceEquals = super.equals(ipodO);

        return this.songsInStorage == ipod.songsInStorage &&
                ideviceEquals;
    }

    /**
     * Returns a hash code value for the IPod.
     *
     * @return the hash code
     */
    @Override
    public int hashCode()
    {
        return super.hashCode() + IPOD_HASHCODE;
    }
}
