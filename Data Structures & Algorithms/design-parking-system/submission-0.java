class ParkingSystem {
    int b,m,s;
    int bb,mm,ss;
    public ParkingSystem(int big, int medium, int small) {
        b=big;m=medium;s=small;
    }
    public boolean addCar(int carType) {
        if(carType==1){
            if(bb==b)return false;
            bb++;
            return true;
        }
        else if(carType==2){
            if(mm==m)return false;
            mm++;
            return true;
        }
        if(ss==s)return false;
        ss++;
        return true;

    }
}
