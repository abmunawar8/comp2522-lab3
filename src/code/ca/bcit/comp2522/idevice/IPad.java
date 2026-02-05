package ca.bcit.comp2522.idevice;

/**
 * Models an IPad for learning.
 *
 * @author Abdullah Munawar Set D
 * @author Ryan Guan Set D
 * @version 1.0
 */
abstract class IPad extends IDevice
{
    final static String IPAD_PURPOSE = "learning";

    final boolean protectiveCase;
    final String  operatingSystem;

    /**
     * Constructs an IPad.
     *
     * @param protectiveCase  true if it has a case
     * @param operatingSystem the OS version
     */
    public IPad(final boolean protectiveCase,
                final String  operatingSystem) {
        super(IPAD_PURPOSE);

        validateIPad(operatingSystem);

        this.protectiveCase  = protectiveCase;
        this.operatingSystem = operatingSystem;
    }

    /*
     * Validates the operating system string.
     */
    private static void validateIPad(final String operatingSystem)
    {
        if(operatingSystem == null ||
            operatingSystem.isBlank())
        {
            throw new IllegalArgumentException("Operating System cannot be null or blank");
        }
    }

    /**
     * Returns a String representation of the IPad.
     *
     * @return the device details as a String
     */
    @Override
    public String toString()
    {
        return "";
    }

    /**
     * Checks equality based on the operating system version.
     *
     * @param ipadO the object to compare
     * @return true if operating systems match
     */
    @Override
    public boolean equals(final Object ipadO)
    {
        if(!(ipadO instanceof IPad))
        {
            return false;
        }

        final IPad ipad;
        ipad = (IPad)ipadO;

        return this.operatingSystem.equalsIgnoreCase(ipad.operatingSystem);
    }

    /**
     * Returns a hash code value for the IPad.
     *
     * @return the hash code
     */
    @Override
    public int hashCode()
    {
        return 2010;
    }
}
