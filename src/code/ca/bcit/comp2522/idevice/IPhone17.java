package ca.bcit.comp2522.idevice;

final class IPhone17 extends IPhone
{
    final boolean highResolutionCamera;
    final int     memoryGB;

    public IPhone17(final double phonePlanMinutes,
                    final String phonePlanCarrier,
                    final boolean highResolutionCamera,
                    final int memoryGB)
    {
        super(phonePlanMinutes,
                phonePlanCarrier);

        this.highResolutionCamera = highResolutionCamera;
        this.memoryGB             = memoryGB;
    }

    @Override
    public void printDetails()
    {
        System.out.println();
    }
    @Override
    public String toString()
    {
        return "";
    }

    @Override
    public boolean equals(final Object iphone17O)
    {
        if(!(iphone17O instanceof IPhone17))
        {
            return false;
        }

        final IPhone17 iphone17;
        iphone17 = (IPhone17)iphone17O;

        return this.phonePlanMinutes == iphone17.phonePlanMinutes &&
                this.highResolutionCamera == iphone17.highResolutionCamera;
    }

    @Override
    public int hashCode()
    {
        return 2025;
    }


}
