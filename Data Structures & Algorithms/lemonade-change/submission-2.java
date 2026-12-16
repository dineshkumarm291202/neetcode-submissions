class Solution {
    public  boolean lemonadeChange(int[] bills) {
            int fivesCount = 0;
            int tensCount = 0;
            for(int i =0;i<bills.length;i++){
                if(bills[i]==5){
                    fivesCount++;
                }
                else if(bills[i]==10){
                    if(fivesCount>0){
                        fivesCount--;
                        tensCount++;
                    }else{
                        return false;
                    }
                }
                else if(bills[i]==20){
                    int total =0;
                    if(tensCount>0){
                        tensCount--;
                        total=10;
                    }if(fivesCount<1){
                        return false;
                    }
                    else{
                        if(total==10){
                            fivesCount--;
                        }
                        else if(fivesCount<3){
    return false;
}
else{
    fivesCount=fivesCount-3;
}
                    }
                }
            }
            return true;
        }
}