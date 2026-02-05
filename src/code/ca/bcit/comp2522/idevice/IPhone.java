package ca.bcit.comp2522.idevice;

/**
 * Models an IPhone for talking.
 *
 * @author Abdullah Munawar Set D
 * @author Ryan Guan Set D
 *
 * @version 1.0
 */
class IPhone extends IDevice
{
    final static String IPHONE_PURPOSE  = "talking";
    final static int    IPHONE_HASHCODE = 2007;
    final static double MIN_MINUTES     = 0.0;

    final double phonePlanMinutes;
    final String phonePlanCarrier;

    /**
     * Constructs an IPhone object.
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

    /**
     * Validates the constructor arguments.
     *
     * @param phonePlanMinutes minutes remaining on plan
     * @param phonePlanCarrier the phone plan carrier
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
     * Returns the number of minutes remaining on the phone plan.
     *
     * @return the phonePlanMinutes
     */
    public double getPhonePlanMinutes()
    {
        return phonePlanMinutes;
    }

    /**
     * Returns the phone plan carrier.
     *
     * @return the phonePlanCarrier
     */
    public String getPhonePlanCarrier()
    {
        return phonePlanCarrier;
    }

    /**
     * Prints the details of the IPhone.
     */
    @Override
    public void printDetails()
    {
        System.out.println(toString());
    }

    /**
     * Returns a String representation of the IPhone.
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
        builder.append("\nMinutes remaining in Phone plan: ");
        builder.append(phonePlanMinutes);
        builder.append("\nPhone plan carrier: ");
        builder.append(phonePlanCarrier);

        return builder.toString();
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
        final boolean ideviceEquals;

        iphone = (IPhone)iphoneO;
        ideviceEquals = super.equals(iphoneO);

        return this.phonePlanMinutes == iphone.phonePlanMinutes &&
                ideviceEquals;
    }

    /**
     * Returns a hash code value for the IPhone.
     *
     * @return the hash code
     */
    @Override
    public int hashCode()
    {
        return super.hashCode() + IPHONE_HASHCODE;
    }
}
