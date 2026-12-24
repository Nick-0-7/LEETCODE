class Solution {
    public int countStudents(int[] students, int[] sandwiches) {
        int csandwich=0;
        int sqsandwich=0;
        
        for(int choice:students){
            if(choice==0){
                csandwich++;
            }else{
                sqsandwich++;
            }
        }
        for(int sandwich:sandwiches){
            if(sandwich==0 && csandwich==0 ){
                return sqsandwich;
            }
            if(sandwich==1 && sqsandwich==0){
                return csandwich;
            }if(sandwich==0){
                csandwich--;
            }else{

                sqsandwich--;
            }
        }
        return 0;
    }
}