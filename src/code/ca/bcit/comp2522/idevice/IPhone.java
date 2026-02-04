package ca.bcit.comp2522.idevice;

abstract class IPhone extends IDevice
{
    final static String IPHONE_PURPOSE = "talking";
    final static double MIN_MINUTES    = 0.0;

    final double phonePlanMinutes;
    final String phonePlanCarrier;

    public IPhone(final double phonePlanMinutes,
                  final String phonePlanCarrier)
    {
        super(IPHONE_PURPOSE);

        validateIphone(phonePlanMinutes,
                phonePlanCarrier);

        this.phonePlanMinutes = phonePlanMinutes;
        this.phonePlanCarrier = phonePlanCarrier;
    }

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

    @Override
    public String toString()
    {

    }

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

    @Override
    public int hashCode()
    {
        return 2007;
    }

}
