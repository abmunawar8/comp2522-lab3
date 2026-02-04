package ca.bcit.comp2522.idevice;

abstract class IDevice
{
    private final String purpose;

    IDevice(final String purpose)
    {
        validatePurpose(purpose);

        this.purpose = purpose;
    }

    private static void validatePurpose(final String purpose)
    {
        if(purpose == null ||
                purpose.isBlank())
        {
            throw new IllegalArgumentException("Purpose cannot be null or blank");
        }
    }

    public String getPurpose()
    {
        return purpose;
    }

    abstract void printDetails();

    @Override
    public abstract String toString();

    @Override
    public abstract boolean equals(Object IDevice);

    @Override
    public int hashCode()
    {
        return 1998;
    }
}
