package ca.bcit.comp2522.idevice;

/**
 * Models an IPhone for talking.
 *
 * @author Abdullah Munawar Set D
 * @author Ryan Guan Set D
 * @version 1.0
 */
abstract class IPhone extends IDevice
{
    final static String IPHONE_PURPOSE = "talking";
    final static double MIN_MINUTES    = 0.0;

    final double phonePlanMinutes;
    final String phonePlanCarrier;

    /**
     * Constructs an IPhone.
     *
     * @param phonePlanMinutes minutes remaining on plan
     * @param phonePlanCarrier the phone plan carrier
     */
    public IPhone(final double phonePlanMinutes,
                  final String phonePlanCarrier)
    {
        super(IPHONE_PURPOSE);

        validateIphone(phonePlanMinutes,
                        phonePlanCarrier);

        this.phonePlanMinutes = phonePlanMinutes;
        this.phonePlanCarrier = phonePlanCarrier;
    }

    /*
     * Validates the IPhone's specific parameters.
     */
    private static void validateIphone(final double phonePlanMinutes,
                                       final String phonePlanCarrier)
    {
        if(phonePlanMinutes < MIN_MINUTES)
        {
            throw new IllegalArgumentException("Phone plan minutes cannot be under " + MIN_MINUTES);
        }

        if(phonePlanCarrier == null ||
            phonePlanCarrier.isBlank())
        {
            throw new IllegalArgumentException("Phone plan carrier cannot be null or blank");
        }
    }

    /**
     * Returns a String representation of the IPhone.
     *
     * @return the device details as a String
     */
    @Override
    public String toString()
    {
        return "";
    }

    /**
     * Checks equality based on plan minutes remaining.
     *
     * @param iphoneO the object to compare
     * @return true if minutes are identical
     */
    @Override
    public boolean equals(final Object iphoneO)
    {
        if(!(iphoneO instanceof IPhone))
        {
            return false;
        }

        final IPhone iphone;
        iphone = (IPhone)iphoneO;

        return this.phonePlanMinutes == iphone.phonePlanMinutes;
    }

    /**
     * Returns a hash code value for the IPhone.
     *
     * @return the hash code
     */
    @Override
    public int hashCode()
    {
        return 2007;
    }
}
