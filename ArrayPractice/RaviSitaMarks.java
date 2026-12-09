package ArrayPractice;

public class RaviSitaMarks 
{
    public  int morescore(int[] ravi, int[] sita)
    {
        int count = 0;
        
    }
    
    public static void main(String[] args) 
    {
        int[] ravi = {78, 65, 90, 55, 82};
        int[] sita = {70, 80, 85, 60, 82};
        RaviSitaMarks obj = new RaviSitaMarks();
        int res = obj.morescore(ravi, sita);
        System.out.println(res);
    }
}
