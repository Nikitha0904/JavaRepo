class Main {
    public static void main(String[] args) {
//        String make, model;
//        double engineSize;
//        byte gear;
//        make = "Suzuki";
//        model = "Dzire";
//        engineSize = 2.5;
//        gear = 3;
//        System.out.println(make+model);
//        System.out.println(engineSize);
//        System.out.println(gear);
//        short speed = (short) (gear * 20);
//        System.out.println(speed);
//        if(engineSize > 1.3){
//            System.out.println("Powerful Car");
//        }else{
//            System.out.println("Weak Car");
//        }
//        int cnt = 0;
//        for(int i = 1900; i <= 2000; i++){
//            if(i % 4 == 0){
//                System.out.println(i);
//                cnt+=1;
//                if(cnt==5){
//                    break;
//                }
//            }
//        }
//        System.out.println("Finished");
//        switch(gear){
//            case 1:
//                System.out.println("Speed up to 10 mph");
//                break;
//
//            case 2:
//                System.out.println("Speed between 11-20 mph");
//                break;
//            case 3:
//                System.out.println("Speed between 21-30 mph");
//                break;
//            case 4:
//                System.out.println("Speed between 31-40 mph");
//                break;
//            case 5:
//                System.out.println("Speed between 41-50 mph");
//                break;
//            default:
//                System.out.println("Speed above 50 mph");
//                break;
//        }
        int[] newarr = new int[10];
        int cnt = 0;
        for(int i = 1900; i <= 2000; i++){
            if(i % 4 == 0){
                newarr[cnt] = i;
                cnt+=1;
                if(cnt==10){
                    break;
                }
            }
        }
        for(int i = 0; i < newarr.length; i++){
            System.out.println(newarr[i]);
        }

    }
}