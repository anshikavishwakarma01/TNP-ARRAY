import java.lang.Math;
public class TrappingRainwater {
    public static int trappedwater(int height[]){
        int n= height.length;
        //LeftMax
        int leftmax[] = new int [n];
        leftmax[0]= height[0];
        for(int i = 1; i<n; i++){
          leftmax[i] = Math.max(height[i], leftmax[i-1]);
        }
        //RightMax
        int RightMax[] = new int [n];
        RightMax[n-1]= height[n-1];
        for(int i =n-2; i>=0; i--){
            RightMax[i]= Math.max(height[i], RightMax[i+1]);
        }
        //waterlevel
         int trappedwater =0;
         for(int i=0; i<n; i++){
          int  Waterlevel = Math.min(leftmax[i],RightMax[i]);
          trappedwater += Waterlevel- height[i];
         }
         return trappedwater;
    }
    public static void main(String[] args) {
        int height[]= {4,2,0,6,3,2,5};
        System.out.println(trappedwater(height));
    }
}

