package club.model;
public class PremiumMembership extends Membership implements Freezable
{
    private int frozenDays=0;
    public PremiumMembership(String name,int months) 
    {
        super(name,months);
    }
    public PremiumMembership(String name) 
    {
        super(name);
    }
    public String type() 
    {
        return "PREMIUM";
    }
    protected double monthlyFee() 
    {
        return 2500;
    }
    public double totalFee() 
    {
        double fee=super.totalFee();
        if(getMonths()>=6)
            fee=fee-(fee*0.10);
        return fee;
    }
    public void freeze(int days) throws FreezeLimitException 
    {
        if(frozenDays+days>MAX_FREEZE_DAYS) 
        {
            int left=MAX_FREEZE_DAYS-frozenDays;
            throw new FreezeLimitException("Freeze limit exceeded: only "+left+" day(s) left");
        }
        frozenDays=frozenDays+days;
    }
    public int getFrozenDays() 
    {
        return frozenDays;
    }
}