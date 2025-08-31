int distanceTraveled(int mainTank, int additionalTank) {
    int distance=0;
   while(mainTank>=5){
       mainTank-=5;
       distance+=50;
       if(additionalTank!=0){
        mainTank++;
        additionalTank--;
       }
   }
   return distance+10*mainTank;
}
