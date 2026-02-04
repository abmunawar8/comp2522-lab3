package ca.bcit.comp2522.idevice;

abstract class IPod extends IDevice
{
    final static String IPOD_PURPOSE = "music";
    final static int    MIN_SONGS    = 0;
    final static int    MAX_SONGS    = 99999999;
    final static int    MAX_DB       = 130.0;

    final int    songsInStorage;
    final double maxVolumeDB;

    public IPod(final int songsInStorage,
                final double maxVolumeDB)
    {
        super(IPOD_PURPOSE);

        this.songsInStorage = songsInStorage;
        this.maxVolumeDB    = maxVolumeDB;
    }

    private static void validateIPod(final int songsInStorage,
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

    @Override
    public String toString()
    {

    }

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

    @Override
    public int hashCode()
    {
        return 2001;
    }
}
