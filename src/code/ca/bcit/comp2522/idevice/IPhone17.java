package ca.bcit.comp2522.idevice;

/**
 * Models an IPhone17 with details about the existance of a
 * high-resolution camera and memory size.
 *
 * @author Abdullah Munawar Set D
 * @author Ryan Guan Set D
 *
 * @version 1.0
 */
final class IPhone17 extends IPhone
{
    final static int MIN_MEMORY_GB     = 0;
    final static int IPHONE17_HASHCODE = 2025;
    
    final boolean highResolutionCamera;
    final int     memoryGB;

    /**
     * Constructs an IPhone17 object.
     *
     * @param phonePlanMinutes     minutes remaining on plan
     * @param phonePlanCarrier     the cellular carrier
     * @param highResolutionCamera true if it has a high-res camera
     * @param memoryGB             gigabytes of memory
     */
    public IPhone17(final double  phonePlanMinutes,
                    final String  phonePlanCarrier,
                    final boolean highResolutionCamera,
                    final int     memoryGB)
    {
        super(phonePlanMinutes,
                phonePlanCarrier);
        
        validateIPhone17(memoryGB);

        this.highResolutionCamera = highResolutionCamera;
        this.memoryGB             = memoryGB;
    }


    /**
     * Validates the constructor arguments.
     *
     * @param memoryGB gigabytes of memory
     */
    private static void validateIPhone17(final int memoryGB)
    {
        if (memoryGB <= MIN_MEMORY_GB)
        {
            throw new IllegalArgumentException("The amount of memory in gigabytes is invalid");
        }
    }

    /**
     * Returns whether the iPhone 17 has a high-resolution camera.
     *
     * @return true if high-res, false otherwise
     */
    public boolean isHighResolutionCamera()
    {
        return highResolutionCamera;
    }

    /**
     * Returns the amount of memory in gigabytes.
     *
     * @return the memoryGB
     */
    public int getMemoryGB()
    {
        return memoryGB;
    }

    /**
     * Prints the details of the IPhone17.
     */
    @Override
    public void printDetails()
    {
        System.out.println(toString());
    }

    /**
     * Returns a String representation of the IPhone17.
     *
     * @return the device details as a String
     */
    @Override
    public String toString()
    {
        final StringBuilder builder;

        builder = new StringBuilder();

        builder.append(super.toString());
        builder.append("\nHigh Resolution Camera: ");
        builder.append(highResolutionCamera);
        builder.append("\nMemory in GB: ");
        builder.append(memoryGB);

        return builder.toString();
    }

    /**
     * Checks equality based on minutes and camera status.
     *
     * @param iphone17O the object to compare
     * @return true if minutes and camera status match
     */
    @Override
    public boolean equals(final Object iphone17O)
    {
        if(!(iphone17O instanceof IPhone17))
        {
            return false;
        }

        final IPhone17 iphone17;
        final boolean iphoneEquals;

        iphone17 = (IPhone17)iphone17O;
        iphoneEquals = super.equals(iphone17O);

        return this.phonePlanMinutes == iphone17.phonePlanMinutes &&
                this.highResolutionCamera == iphone17.highResolutionCamera &&
                iphoneEquals;
    }

    /**
     * Returns a hash code value for the IPhone17.
     *
     * @return the hash code
     */
    @Override
    public int hashCode()
    {
        return super.hashCode() + IPHONE17_HASHCODE;
    }
}
