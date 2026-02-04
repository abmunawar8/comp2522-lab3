package ca.bcit.comp2522.idevice;

abstract class IPad extends IDevice
{
    final static String IPAD_PURPOSE = "learning";

    final boolean protectiveCase;
    final String operatingSystem;

    public IPad(final boolean protectiveCase,
                final String operatingSystem) {
        super(IPAD_PURPOSE);

        validateIPad(operatingSystem);

        this.protectiveCase  = protectiveCase;
        this.operatingSystem = operatingSystem;
    }

    private static void validateIPad(final String operatingSystem)
    {
        if(operatingSystem == null ||
                operatingSystem.isBlank())
        {
            throw new IllegalArgumentException("Operating System cannot be null or blank");
        }
    }
    @Override
    public String toString()
    {

    }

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

    @Override
    public int hashCode()
    {
        return 2010;
    }
}
