package ca.bcit.comp2522.idevice;

/**
 * Models an IDevice with a specific purpose.
 *
 * @author Abdullah Munawar Set D
 * @author Ryan Guan Set D
 *
 * @version 1.0
 */
abstract class IDevice
{
    final static int IDEVICE_HASHCODE = 1998;

    final String purpose;

    /**
     * Constructs an IDevice object.
     *
     * @param purpose The specific purpose of this device
     */
    IDevice(final String purpose)
    {
        validatePurpose(purpose);

        this.purpose = purpose;
    }

    /**
     * Validates the constructor arguments.
     *
     * @param purpose The specific purpose of this device
     */
    private static void validatePurpose(final String purpose)
    {
        if(purpose == null ||
            purpose.isBlank())
        {
            throw new IllegalArgumentException("Purpose cannot be null or blank");
        }
    }

    /**
     * Returns the purpose of the idevice.
     *
     * @return the purpose as a String
     */
    public String getPurpose()
    {
        return purpose;
    }

    /**
     * Prints the details of the device instance variables.
     */
    abstract void printDetails();

    /**
     * Returns a String representation of the IDevice.
     *
     * @return a String containing all instance variables
     */
    @Override
    public String toString()
    {
        return purpose;
    }

    /**
     * Compares this IDevice to another object for equality.
     *
     * @param ideviceO the object to compare
     * @return true if equal, false otherwise
     */
    @Override
    public boolean equals(final Object ideviceO)
    {
        if(!(ideviceO instanceof IDevice))
        {
            return false;
        }

        final IDevice idevice;
        idevice = (IDevice)ideviceO;

        return this.purpose.equalsIgnoreCase(idevice.purpose);
    }

    /**
     * Returns a hash code value for the object.
     *
     * @return the hash code
     */
    @Override
    public int hashCode()
    {
        return IDEVICE_HASHCODE;
    }
}
