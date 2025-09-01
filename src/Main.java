//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //1 task
        byte clientOS = 0;
        if (clientOS == 0){
            System.out.println("Установите версию приложения для iOS по ссылке.");
        }else{
            System.out.println("Установите версию приложения для Android по ссылке.");
        }
        //2 task
        short clientDeviceYear = 2015;
        if(clientDeviceYear <2015){
            if (clientOS == 0){
            System.out.println("Установите облегченную версию приложения для iOS по ссылке.");
            }else{
                System.out.println("Установите облегченную версию приложения для Android по ссылке.");
            }
        }else{
            if (clientOS == 0){
                System.out.println("Установите версию приложения для iOS по ссылке.");
            }else{
                System.out.println("Установите версию приложения для Android по ссылке.");
            }
        }
        //3 task
        short year =2021;
        if(year%4==0 && year%100!=0){
            System.out.println(year +" год является високосным.");
        }else if (year%400==0){
            System.out.println(year +" год является високосным.");
        }else{
            System.out.println(year +" год не является високосным.");
        }
        //4 task
        short d = 95;
        byte days = 1;
        if (d <=20){
            System.out.println("Потребуется дней: 1 ");
        }
        else if(20< d && d<60){

            System.out.println("Потребуется дней: 2 ");
        }else if (60<= d && d<=100){

            System.out.println("Потребуется дней: 3 ");
        }else{
            System.out.println("Нет доставки.");
        }
        //5 task
        byte monthNumber=12;
        switch(monthNumber){
            case 1:
                System.out.println("1-й месяц (он же январь) принадлежит к сезону зима");
                break;
            case 2:
                System.out.println("2-й месяц (он же февраль) принадлежит к сезону зима");
                break;
            case 3:
                System.out.println("3-й месяц (он же март) принадлежит к сезону весна");
                break;
            case 4:
                System.out.println("4-й месяц (он же апрель) принадлежит к сезону весна");
                break;
            case 5:
                System.out.println("5-й месяц (он же май) принадлежит к сезону весна");
                break;
            case 6:
                System.out.println("6-й месяц (он же июнь) принадлежит к сезону лето");
                break;
            case 7:
                System.out.println("7-й месяц (он же июль) принадлежит к сезону лето");
                break;
            case 8:
                System.out.println("8-й месяц (он же август) принадлежит к сезону лето");
                break;
            case 9:
                System.out.println("9-й месяц (он же сентябрь) принадлежит к сезону осень");
                break;
            case 10:
                System.out.println("10-й месяц (он же октябрь) принадлежит к сезону осень");
                break;
            case 11:
                System.out.println("11-й месяц (он же ноябрь) принадлежит к сезону осень");
                break;
            case 12:
                System.out.println("12-й месяц (он же декабрь) принадлежит к сезону зима");
                break;

        }
    }
}