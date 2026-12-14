package Recursion;

public class TowerOfHanoi {
    

    public static void toh(int n,char source,char auxillary,char destination)
    {
        if(n==1)
        {
            System.out.println("Move Disk from "+source+" to "+destination);
            return;
        }
        toh(n-1,source,destination,auxillary);
        System.out.println("Move Disk from "+source+" to "+destination);
        toh(n-1,auxillary,source,destination);
    }

    public static void main(String[] args) {
        toh(3, 'A', 'B', 'C');
    }
}
