package app;

import phones.Phone;
import phones.BasicPhone;
import phones.EcoPhone;
import phones.CallCapable;
import phones.PhotoCapable;

public class Main {
    public static void main(String[] args) {

        BasicPhone basic = new BasicPhone("Samsung", 35);
        EcoPhone eco = new EcoPhone("Nokia", 20);

        basic.printInfo();
        eco.printInfo();


        Phone phone = basic;
        CallCapable caller = basic;
        PhotoCapable photographer = basic;

        System.out.println("Звонок: " + caller.call());
        System.out.println("Фото: " + photographer.takePhoto());

        System.out.println("Заряд: " + phone.getBattery());


        CallCapable[] callers = {basic, eco};
        PhotoCapable[] photographers = {basic, eco};

        int calls = makeCalls(callers);
        int photos = makePhotos(photographers);

        System.out.println("Успешных звонков: " + calls);
        System.out.println("Успешных фотографий: " + photos);

        basic.printInfo();
        eco.printInfo();


        while (basic.call()) {
            System.out.println("Звонок выполнен");
        }

        System.out.println("Звонок отклонён");
        System.out.println("Заряд: " + basic.getBattery());

        while (basic.takePhoto()) {
            System.out.println("Фото сделано");
        }

        System.out.println("Фото отклонено");
        System.out.println("Заряд: " + basic.getBattery());

        while (eco.call()) {
            System.out.println("Звонок выполнен");
        }

        System.out.println("Звонок отклонён");
        System.out.println("Заряд: " + eco.getBattery());

        while (eco.takePhoto()) {
            System.out.println("Фото сделано");
        }

        System.out.println("Фото отклонено");
        System.out.println("Заряд: " + eco.getBattery());


        int before = basic.getBattery();

        System.out.println("Звонок: " + basic.call());
        System.out.println("Фото: " + basic.takePhoto());

        System.out.println("Заряд до: " + before);
        System.out.println("Заряд после: " + basic.getBattery());

        before = eco.getBattery();

        System.out.println("Звонок: " + eco.call());
        System.out.println("Фото: " + eco.takePhoto());

        System.out.println("Заряд до: " + before);
        System.out.println("Заряд после: " + eco.getBattery());


        basic.charge(50);
        eco.charge(50);

        System.out.println("После зарядки");

        System.out.println("Успешных звонков: "
                + makeCalls(callers));

        System.out.println("Успешных фотографий: "
                + makePhotos(photographers));

        basic.printInfo();
        eco.printInfo();

        basic.charge(200);
        eco.charge(200);

        System.out.println("Заряд обычного: " + basic.getBattery());
        System.out.println("Заряд экономичного: " + eco.getBattery());
    }

    public static int makeCalls(CallCapable[] callers) {
        int count = 0;

        for (CallCapable caller : callers) {
            if (caller.call()) {
                count++;
            }
        }

        return count;
    }

    public static int makePhotos(PhotoCapable[] photographers) {
        int count = 0;

        for (PhotoCapable photographer : photographers) {
            if (photographer.takePhoto()) {
                count++;
            }
        }

        return count;
    }
}