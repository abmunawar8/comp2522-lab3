package ca.bcit.comp2522.idevice;

/**
 * Models an IPad for learning.
 *
 * @author Abdullah Munawar Set D
 * @author Ryan Guan Set D
 *
 * @version 1.0
 */
class IPad extends IDevice
{
    final static String IPAD_PURPOSE  = "learning";
    final static int    IPAD_HASHCODE = 2010;

    final boolean protectiveCase;
    final String  operatingSystem;

    /**
     * Constructs an IPad object.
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

    /**
     * Validates the constructor arguments.
     *
     * @param operatingSystem the OS version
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
     * Returns the IPad's operating system
     *
     * @return operatingSystem
     */
    public String getOperatingSystem()
    {
        return operatingSystem;
    }

    /**
     * Returns the IPad's protective case
     *
     * @return protectiveCase
     */
    public boolean isProtectiveCase()
    {
        return protectiveCase;
    }

    /**
     * Prints the details of the Ipad.
     */
    @Override
    public void printDetails()
    {
        System.out.println(toString());
    }

    /**
     * Returns a String representation of the IPad.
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
        builder.append("\nProtective Case: ");
        builder.append(protectiveCase);
        builder.append("\nOperating System: ");
        builder.append(operatingSystem);

        return builder.toString();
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
        final boolean ideviceEquals;

        ipad = (IPad)ipadO;
        ideviceEquals = super.equals(ipadO);

        return this.operatingSystem.equalsIgnoreCase(ipad.operatingSystem) &&
                ideviceEquals;
    }

    /**
     * Returns a hash code value for the IPad.
     *
     * @return the hash code
     */
    @Override
    public int hashCode()
    {
        return super.hashCode() + IPAD_HASHCODE;
    }
}
