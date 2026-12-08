package semester1.practice07;

import java.util.Locale;

public class Practice07 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);

        // 1
        {
            Book b1 = new Book();
            Book b2 = new Book("Кобзар", "Тарас Шевченко", 1840, 350.0);
            b1.printInfo();
            b2.printInfo();
        }

        // 2
        {
            Student s1 = new Student("Олександр", 20, 4.8);
            Student s2 = new Student("Тест", 150, -2.0);
            s1.printStudent();
            s2.printStudent();
        }

        // 3
        {
            BankAccount acc = new BankAccount("UA123", "Іван", 1000.0);
            acc.deposit(500.0);
            System.out.println("Зняття 2000: " + acc.withdraw(2000.0));
            System.out.println("Зняття 400: " + acc.withdraw(400.0));
            acc.printAccount();
        }

        // 4
        {
            Point2D p1 = new Point2D();
            Point2D p2 = new Point2D(3.0, 4.0);
            p1.printPoint();
            p2.printPoint();
            System.out.println("Відстань p2 до (0,0): " + p2.distanceToOrigin());
            System.out.println("Відстань p1 до (3,4): " + p1.distanceTo(3.0, 4.0));
        }

        // 5
        {
            Product prod = new Product("Монітор", 10000.0, 3, "Електроніка");
            prod.printProduct();
            prod.applyDiscount(20.0);
            prod.printProduct();
        }

        // 6
        {
            Time t = new Time(23, 59, 59);
            System.out.println(t.toUniversalString() + " | " + t.toStandardString());
            t.tick();
            System.out.println(t.toUniversalString() + " | " + t.toStandardString());
        }

        // 7
        {
            Rectangle r1 = new Rectangle();
            Rectangle r2 = new Rectangle(5.0);
            Rectangle r3 = new Rectangle(4.0, 6.0);
            System.out.println("r1 квадрат: " + r1.isSquare() + ", площа: " + r1.getArea());
            System.out.println("r2 квадрат: " + r2.isSquare() + ", площа: " + r2.getArea() + ", периметр: " + r2.getPerimeter());
            System.out.println("r3 квадрат: " + r3.isSquare() + ", площа: " + r3.getArea() + ", периметр: " + r3.getPerimeter());
        }

        // 8
        {
            Employee emp = new Employee(1, "Марія Коваль", "Developer", 40000.0);
            emp.printBadge();
            emp.raiseSalary(15.0);
            emp.printBadge();
            System.out.println("Річна зарплата: " + emp.getAnnualSalary());
        }

        // 9
        {
            User u1 = new User();
            User u2 = new User("alex");
            User u3 = new User("olena", "olena@ukr.net");
            User u4 = new User("admin", "admin@sys.ua", "ADMIN", true);
            u1.printProfile();
            u2.printProfile();
            u3.printProfile();
            u4.printProfile();
        }

        // 10
        {
            Fraction f1 = new Fraction();
            Fraction f2 = new Fraction(5);
            Fraction f3 = new Fraction(6, -8);
            f1.print();
            f2.print();
            f3.print();
            System.out.println("f3 double: " + f3.toDouble());
        }

        // 11
        {
            Car c1 = new Car();
            Car c2 = new Car("Mazda", "CX-5", 2024);
            c2.drive(150);
            c2.startEngine();
            c2.drive(150);
            System.out.println(c1.brand + " | " + c2.brand + " пробіг: " + c2.mileage);
        }

        // 12
        {
            SmartBulb b1 = new SmartBulb();
            SmartBulb b2 = new SmartBulb(80);
            SmartBulb b3 = new SmartBulb(120, 7000, true);
            b1.printStatus();
            b2.printStatus();
            b3.printStatus();
        }

        // 13
        {
            String sql = new QueryBuilder("users")
                    .select("id, name, email")
                    .where("age >= 18")
                    .build();
            System.out.println(sql);
        }

        // 14
        {
            CoffeeOrder o1 = new CoffeeOrder("Еспресо");
            CoffeeOrder o2 = new CoffeeOrder("Капучино", "Large");
            CoffeeOrder o3 = new CoffeeOrder("Лате", "Medium", 2, true);
            o1.printReceipt();
            o2.printReceipt();
            o3.printReceipt();
        }

        // 15
        {
            Box box1 = new Box(4.0, "Картон");
            Box box2 = new Box(box1);
            box1.printBox();
            box2.printBox();
            System.out.println("Об'єми однакові: " + (box1.getVolume() == box2.getVolume()));
        }

        // 16
        {
            FlightTicket ticket = new FlightTicket("TK-001", "Петро Іванов", "PS101", "KBP", "WAW");
            ticket.printBoardingPass();
            ticket.assignSeat("14A");
            ticket.printBoardingPass();
        }

        // 17
        {
            MathOperations ops = new MathOperations();
            System.out.println(ops.add(2, 3));
            System.out.println(ops.add(2.5, 3.5));
            System.out.println(ops.add(1, 2, 3));
            System.out.println(ops.add("Hello", "Java"));
            System.out.println(ops.multiply(4, 5));
            System.out.println(ops.multiply(2.5, 4.0));
            System.out.println(ops.multiply("Hi!", 3));
        }

        // 18
        {
            DocumentPrinter dp = new DocumentPrinter();
            dp.print("Звичайний текст");
            dp.print(123);
            dp.print(3.14159, 2);
            dp.print(new String[]{"Перший", "Другий", "Третій"});
            dp.print("гучно", true);
        }

        // 19
        {
            AreaCalculator ac = new AreaCalculator();
            System.out.println("Квадрат: " + ac.calculateArea(5.0));
            System.out.println("Прямокутник: " + ac.calculateArea(4.0, 6.0));
            System.out.println("Коло: " + ac.calculateArea(3.0, true));
            System.out.println("Трапеція: " + ac.calculateArea(4.0, 6.0, 5.0));
        }

        // 20
        {
            Logger logger = new Logger();
            logger.log("Старт програми");
            logger.log("WARN", "Низька пам'ять");
            logger.log("ERROR", 404, "Не знайдено");
            logger.log("NET", "Пакет відправлено", true);
        }

        // 21
        {
            ArraySearcher searcher = new ArraySearcher();
            int[] nums = {5, 10, 15, 10, 20};
            String[] words = {"Java", "python", "JAVA"};
            System.out.println(searcher.find(nums, 10));
            System.out.println(searcher.find(nums, 10, 2));
            System.out.println(searcher.find(words, "JAVA"));
            System.out.println(searcher.find(words, "java", true));
        }

        // 22
        {
            DateService date = new DateService(15, 3, 2024);
            date.add(20);
            date.printDate();
            date.add(0, 3);
            date.printDate();
        }

        // 23
        {
            SalaryCalculator sc = new SalaryCalculator();
            System.out.println(sc.calculate(20000.0));
            System.out.println(sc.calculate(20000.0, 3000.0));
            System.out.println(sc.calculate(20000.0, 20.0, true));
            System.out.println(sc.calculate(20000.0, 10, 250.0));
        }

        // 24
        {
            ArrayFilter filter = new ArrayFilter();
            int[] arr = {12, 5, 8, 19, 24, 3, 16};
            int[] f1 = filter.filter(arr, 12);
            int[] f2 = filter.filter(arr, 8, 19);
            int[] f3 = filter.filter(arr, true);
            System.out.println("f1 len: " + f1.length + ", f2 len: " + f2.length + ", f3 len: " + f3.length);
        }

        // 25
        {
            UserAccount a1 = new UserAccount("u1", "u1@mail.com");
            UserAccount a2 = new UserAccount("u2", "u2@mail.com");
            UserAccount a3 = new UserAccount("u3", "u3@mail.com");
            System.out.println("IDs: " + a1.getId() + ", " + a2.getId() + ", " + a3.getId());
            System.out.println("Next ID: " + UserAccount.getNextAvailableId());
        }

        // 26
        {
            for (int i = 1; i <= 6; i++) {
                System.out.println("Підключення " + i + ": " + ServerConfig.connect());
            }
            ServerConfig.printServerStatus();
            ServerConfig.disconnect();
            ServerConfig.printServerStatus();
        }

        // 27
        {
            System.out.println("PI: " + MathUtils.PI + ", E: " + MathUtils.E);
            System.out.println("5! = " + MathUtils.factorial(5));
            System.out.println("2^-2 = " + MathUtils.power(2, -2));
            System.out.println("gcd(48, 18) = " + MathUtils.gcd(48, 18));
            System.out.println("clamp(15, 0, 10) = " + MathUtils.clamp(15, 0, 10));
        }

        // 28
        {
            System.out.println("4150 UAH -> USD: " + CurrencyExchange.uahToUsd(4150));
            CurrencyExchange.updateRates(42.0, 46.0);
            System.out.println("4200 UAH -> USD: " + CurrencyExchange.uahToUsd(4200));
        }

        // 29
        {
            FleetCar fc1 = new FleetCar("VIN1", 1000);
            FleetCar fc2 = new FleetCar("VIN2", 2000);
            FleetCar fc3 = new FleetCar("VIN3", 500);
            fc1.addTrip(120);
            fc2.addTrip(300);
            fc3.addTrip(80);
            FleetCar.printFleetSummary();
        }

        // 30
        {
            System.out.println("Palindrome: " + StringUtils.isPalindrome("А роза упала на лапу Азора"));
            System.out.println("Reverse: " + StringUtils.reverse("abcdef"));
            System.out.println("Vowels: " + StringUtils.countVowels("Привіт світ"));
            System.out.println("Card: " + StringUtils.maskCardNumber("4149499312345678"));
        }

        // 31
        {
            GameSession s1 = GameSession.createSession("Host1");
            GameSession s2 = GameSession.createSession("Host2");
            GameSession s3 = GameSession.createSession("Host3");
            GameSession s4 = GameSession.createSession("Host4");
            System.out.println("s4 is null: " + (s4 == null));
            if (s1 != null) s1.terminate();
            GameSession s5 = GameSession.createSession("Host5");
            System.out.println("s5 created: " + (s5 != null) + ", s2 active: " + s2.isActive());
        }

        // 32
        {
            System.out.println("Fall 5s: " + PhysicsEngine.freeFallDistance(5.0));
            System.out.println("Rest energy 0.001kg: " + PhysicsEngine.restEnergy(0.001));
        }

        // 33
        {
            LineSegment seg = new LineSegment(0.0, 0.0, 4.0, 6.0);
            seg.printSegment();
            System.out.println("Довжина: " + seg.getLength());
            Point mid = seg.getMidPoint();
            System.out.println("Середина: (" + mid.getX() + "; " + mid.getY() + ")");
        }

        // 34
        {
            ClientAccount acc1 = new ClientAccount("UA111", "Іван", 10000.0);
            ClientAccount acc2 = new ClientAccount("UA222", "Марія", 2000.0);
            acc1.transferTo(acc2, 3500.0);
            acc1.printAccount();
            acc2.printAccount();
        }

        // 35
        {
            Engine eng = new Engine("SN-999", 200);
            CarWithEngine car = new CarWithEngine("Ford", "Focus", eng);
            car.printSpecs();
            car.startCar();
            car.turnOff();
        }

        // 36
        {
            Processor cpu = new Processor("Ryzen 7", 4.5, 12000.0);
            Memory ram16 = new Memory(16, 3600, 2500.0);
            Memory ram32 = new Memory(32, 3600, 4800.0);
            Computer pc = new Computer("Workstation", cpu, ram16, 3000.0);
            pc.printSpecs();
            System.out.println("Ціна: " + pc.calculateTotalPrice());
            pc.upgradeMemory(ram32);
            System.out.println("Нова ціна: " + pc.calculateTotalPrice());
        }

        // 37
        {
            Hero knight = new Hero("Лицар", 100, 25, 10);
            Hero orc = new Hero("Орк", 110, 22, 8);
            while (knight.isAlive() && orc.isAlive()) {
                knight.attack(orc);
                if (orc.isAlive()) {
                    orc.attack(knight);
                }
            }
            System.out.println("Переможець: " + (knight.isAlive() ? knight.getName() : orc.getName()));
        }

        // 38
        {
            StoreItem p1 = new StoreItem(1, "Миша", 800.0);
            StoreItem p2 = new StoreItem(2, "Клавіатура", 1500.0);
            Customer cust1 = new Customer("Артем", 3000.0);
            Order order1 = new Order(cust1, 5);
            order1.addProduct(p1);
            order1.addProduct(p2);
            System.out.println("Оплата 1: " + order1.checkout());

            Customer cust2 = new Customer("Софія", 500.0);
            Order order2 = new Order(cust2, 5);
            order2.addProduct(p2);
            System.out.println("Оплата 2: " + order2.checkout());
        }

        // 39
        {
            Vector3D v1 = new Vector3D(1, 0, 0);
            Vector3D v2 = new Vector3D(0, 1, 0);
            Vector3D sum = v1.add(v2);
            Vector3D cross = v1.crossProduct(v2);
            System.out.println("Sum: (" + sum.getX() + ", " + sum.getY() + ", " + sum.getZ() + ")");
            System.out.println("Dot: " + v1.dotProduct(v2));
            System.out.println("Cross: (" + cross.getX() + ", " + cross.getY() + ", " + cross.getZ() + ")");
            System.out.println("Orthogonal: " + v1.isOrthogonalTo(v2));
            System.out.println("Equal: " + v1.isEqualTo(new Vector3D(1, 0, 0)));
        }

        // 40
        {
            LibraryCatalog catalog = new LibraryCatalog(5);
            catalog.addBook(new BookItem("ISBN-1", "Книга 1", "Автор 1"));
            catalog.addBook(new BookItem("ISBN-2", "Книга 2", "Автор 2"));
            catalog.addBook(new BookItem("ISBN-3", "Книга 3", "Автор 3"));
            catalog.printCatalog();
            System.out.println("Взяли 1-й раз: " + catalog.borrowBook("Книга 2"));
            System.out.println("Взяли 2-й раз: " + catalog.borrowBook("Книга 2"));
            catalog.printCatalog();
        }
    }
}

// 1
class Book {
    private String title;
    private String author;
    private int year;
    private double price;

    public Book() {
        this.title = "Невідомо";
        this.author = "Невідомий";
        this.year = 2000;
        this.price = 0.0;
    }

    public Book(String title, String author, int year, double price) {
        this.title = title;
        this.author = author;
        this.year = year < 0 ? 2000 : year;
        this.price = price < 0.0 ? 0.0 : price;
    }

    public void printInfo() {
        System.out.println(title + " | " + author + " | " + year + " | " + price);
    }
}

// 2
class Student {
    private String name;
    private int age;
    private double gpa;

    public Student(String name, int age, double gpa) {
        this.name = name;
        this.age = (age < 15 || age > 80) ? 18 : age;
        this.gpa = (gpa < 0.0 || gpa > 5.0) ? 0.0 : gpa;
    }

    public boolean isHonorStudent() {
        return gpa >= 4.5;
    }

    public void printStudent() {
        String status = isHonorStudent() ? "Відмінник" : "Звичайний студент";
        System.out.println(name + ", вік: " + age + ", бал: " + gpa + " (" + status + ")");
    }
}

// 3
class BankAccount {
    private String accountNumber;
    private String ownerName;
    private double balance;

    public BankAccount(String accountNumber, String ownerName, double initialBalance) {
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        this.balance = initialBalance < 0 ? 0.0 : initialBalance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    public boolean withdraw(double amount) {
        if (amount <= 0 || amount > balance) {
            return false;
        }
        balance -= amount;
        return true;
    }

    public void printAccount() {
        System.out.println("Рахунок: " + accountNumber + ", Власник: " + ownerName + ", Баланс: " + balance);
    }
}

// 4
class Point2D {
    private double x;
    private double y;

    public Point2D() {
        this.x = 0.0;
        this.y = 0.0;
    }

    public Point2D(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double distanceToOrigin() {
        return Math.sqrt(x * x + y * y);
    }

    public double distanceTo(double targetX, double targetY) {
        return Math.sqrt(Math.pow(targetX - x, 2) + Math.pow(targetY - y, 2));
    }

    public void printPoint() {
        System.out.println("Point(" + x + "; " + y + ")");
    }
}

// 5
class Product {
    private String name;
    private double price;
    private int quantity;
    private String category;

    public Product(String name, double price, int quantity, String category) {
        this.name = name;
        this.price = price < 0 ? 0.0 : price;
        this.quantity = quantity < 0 ? 0 : quantity;
        this.category = category;
    }

    public double getTotalValue() {
        return price * quantity;
    }

    public void applyDiscount(double percent) {
        if (percent >= 0.0 && percent <= 100.0) {
            price = price * (1.0 - percent / 100.0);
        }
    }

    public void printProduct() {
        System.out.println("[" + category + "] " + name + ": ціна=" + price + ", к-сть=" + quantity + ", сума=" + getTotalValue());
    }
}

// 6
class Time {
    private int hours;
    private int minutes;
    private int seconds;

    public Time(int hours, int minutes, int seconds) {
        this.hours = (hours >= 0 && hours <= 23) ? hours : 0;
        this.minutes = (minutes >= 0 && minutes <= 59) ? minutes : 0;
        this.seconds = (seconds >= 0 && seconds <= 59) ? seconds : 0;
    }

    public void tick() {
        seconds++;
        if (seconds == 60) {
            seconds = 0;
            minutes++;
            if (minutes == 60) {
                minutes = 0;
                hours = (hours + 1) % 24;
            }
        }
    }

    public String toUniversalString() {
        return String.format("%02d:%02d:%02d", hours, minutes, seconds);
    }

    public String toStandardString() {
        String period = hours < 12 ? "AM" : "PM";
        int h12 = hours % 12;
        if (h12 == 0) h12 = 12;
        return String.format("%d:%02d:%02d %s", h12, minutes, seconds, period);
    }
}

// 7
class Rectangle {
    private double width;
    private double height;

    public Rectangle() {
        this.width = 1.0;
        this.height = 1.0;
    }

    public Rectangle(double size) {
        this.width = size;
        this.height = size;
    }

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    public double getArea() {
        return width * height;
    }

    public double getPerimeter() {
        return 2 * (width + height);
    }

    public boolean isSquare() {
        return Double.compare(width, height) == 0;
    }
}

// 8
class Employee {
    private int id;
    private String fullName;
    private String position;
    private double monthlySalary;

    public Employee(int id, String fullName, String position, double monthlySalary) {
        this.id = id;
        this.fullName = fullName;
        this.position = position;
        this.monthlySalary = Math.max(0.0, monthlySalary);
    }

    public void raiseSalary(double percent) {
        if (percent > 0) {
            monthlySalary *= (1.0 + percent / 100.0);
        }
    }

    public double getAnnualSalary() {
        return monthlySalary * 12;
    }

    public void printBadge() {
        System.out.println("#" + id + " " + fullName + " (" + position + ") — " + monthlySalary + " грн/міс");
    }
}

// 9
class User {
    private String login;
    private String email;
    private String role;
    private boolean isActive;

    public User(String login, String email, String role, boolean isActive) {
        this.login = login;
        this.email = email;
        this.role = role;
        this.isActive = isActive;
    }

    public User(String login, String email) {
        this(login, email, "USER", true);
    }

    public User(String login) {
        this(login, login + "@domain.com");
    }

    public User() {
        this("guest");
    }

    public void printProfile() {
        System.out.println(login + " | " + email + " | " + role + " | active=" + isActive);
    }
}

// 10
class Fraction {
    private int numerator;
    private int denominator;

    public Fraction(int numerator, int denominator) {
        if (denominator == 0) {
            System.out.println("Помилка: знаменник не може бути 0. Встановлено 1.");
            denominator = 1;
        }
        if (denominator < 0) {
            numerator = -numerator;
            denominator = -denominator;
        }
        int g = gcd(Math.abs(numerator), denominator);
        this.numerator = numerator / g;
        this.denominator = denominator / g;
    }

    public Fraction(int wholeNumber) {
        this(wholeNumber, 1);
    }

    public Fraction() {
        this(0, 1);
    }

    private int gcd(int a, int b) {
        while (b != 0) {
            int tmp = b;
            b = a % b;
            a = tmp;
        }
        return a == 0 ? 1 : a;
    }

    public void print() {
        if (denominator == 1) {
            System.out.println(numerator);
        } else {
            System.out.println(numerator + "/" + denominator);
        }
    }

    public double toDouble() {
        return (double) numerator / denominator;
    }
}

// 11
class Car {
    public String brand;
    public String model;
    public int year;
    public double mileage;
    public boolean engineStarted;

    public Car(String brand, String model, int year, double mileage) {
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.mileage = Math.max(0.0, mileage);
        this.engineStarted = false;
    }

    public Car(String brand, String model, int year) {
        this(brand, model, year, 0.0);
    }

    public Car() {
        this("Unknown", "Standard", 2024);
    }

    public void startEngine() {
        engineStarted = true;
    }

    public void stopEngine() {
        engineStarted = false;
    }

    public void drive(double distance) {
        if (!engineStarted) {
            System.out.println("Спершу заведіть двигун!");
            return;
        }
        if (distance > 0) {
            mileage += distance;
        }
    }
}

// 12
class SmartBulb {
    private int brightness;
    private int colorTemp;
    private boolean isOn;

    public SmartBulb(int brightness, int colorTemp, boolean isOn) {
        this.brightness = Math.max(0, Math.min(100, brightness));
        this.colorTemp = Math.max(2700, Math.min(6500, colorTemp));
        this.isOn = isOn;
    }

    public SmartBulb(int brightness) {
        this(brightness, 4000, true);
    }

    public SmartBulb() {
        this(50);
    }

    public void printStatus() {
        System.out.println("on=" + isOn + ", brightness=" + brightness + "%, temp=" + colorTemp + "K");
    }
}

// 13
class QueryBuilder {
    private String table;
    private String fields = "*";
    private String whereClause = "";

    public QueryBuilder(String table) {
        this.table = table;
    }

    public QueryBuilder select(String fields) {
        this.fields = fields;
        return this;
    }

    public QueryBuilder where(String condition) {
        this.whereClause = condition;
        return this;
    }

    public String build() {
        return "SELECT " + fields + " FROM " + table + (whereClause.isEmpty() ? "" : " WHERE " + whereClause) + ";";
    }
}

// 14
class CoffeeOrder {
    private String type;
    private String size;
    private int sugarCount;
    private boolean withSyrup;
    private double finalPrice;

    public CoffeeOrder(String type, String size, int sugarCount, boolean withSyrup) {
        this.type = type;
        this.size = size;
        this.sugarCount = Math.max(0, sugarCount);
        this.withSyrup = withSyrup;
        this.finalPrice = calculatePrice();
    }

    public CoffeeOrder(String type, String size) {
        this(type, size, 0, false);
    }

    public CoffeeOrder(String type) {
        this(type, "Medium");
    }

    private double calculatePrice() {
        double base = 40.0;
        if ("Капучино".equalsIgnoreCase(type)) base = 55.0;
        else if ("Лате".equalsIgnoreCase(type)) base = 60.0;

        double factor = 1.0;
        if ("Medium".equalsIgnoreCase(size)) factor = 1.3;
        else if ("Large".equalsIgnoreCase(size)) factor = 1.6;

        double price = base * factor;
        if (withSyrup) price += 15.0;
        return price;
    }

    public void printReceipt() {
        System.out.println(type + " (" + size + "), цукор: " + sugarCount + ", сироп: " + withSyrup + " -> " + finalPrice + " грн");
    }
}

// 15
class Box {
    private double width;
    private double height;
    private double depth;
    private String material;

    public Box(double width, double height, double depth, String material) {
        this.width = width;
        this.height = height;
        this.depth = depth;
        this.material = material;
    }

    public Box(double size, String material) {
        this(size, size, size, material);
    }

    public Box(Box other) {
        this(other.width, other.height, other.depth, other.material);
    }

    public double getVolume() {
        return width * height * depth;
    }

    public double getSurfaceArea() {
        return 2 * (width * height + width * depth + height * depth);
    }

    public void printBox() {
        System.out.println(material + " [" + width + "x" + height + "x" + depth + "] V=" + getVolume() + ", S=" + getSurfaceArea());
    }
}

// 16
class FlightTicket {
    private String ticketNumber;
    private String passengerName;
    private String flightNumber;
    private String departureCity;
    private String arrivalCity;
    private String seatNumber;
    private boolean hasBaggage;

    public FlightTicket(String ticketNumber, String passengerName, String flightNumber,
                        String departureCity, String arrivalCity, String seatNumber, boolean hasBaggage) {
        this.ticketNumber = ticketNumber;
        this.passengerName = passengerName;
        this.flightNumber = flightNumber;
        this.departureCity = departureCity;
        this.arrivalCity = arrivalCity;
        this.seatNumber = seatNumber;
        this.hasBaggage = hasBaggage;
    }

    public FlightTicket(String ticketNumber, String passengerName, String flightNumber,
                        String departureCity, String arrivalCity) {
        this(ticketNumber, passengerName, flightNumber, departureCity, arrivalCity, "UNASSIGNED", false);
    }

    public void assignSeat(String seat) {
        this.seatNumber = seat;
    }

    public void printBoardingPass() {
        System.out.println(ticketNumber + " | " + passengerName + " | " + flightNumber + " " + departureCity + "->" + arrivalCity + " | Seat: " + seatNumber + " | Bag: " + hasBaggage);
    }
}

// 17
class MathOperations {
    public int add(int a, int b) {
        return a + b;
    }

    public double add(double a, double b) {
        return a + b;
    }

    public int add(int a, int b, int c) {
        return a + b + c;
    }

    public String add(String a, String b) {
        return a + " " + b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }

    public double multiply(double a, double b) {
        return a * b;
    }

    public String multiply(String text, int times) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < times; i++) {
            sb.append(text);
        }
        return sb.toString();
    }
}

// 18
class DocumentPrinter {
    public void print(String message) {
        System.out.println(message);
    }

    public void print(int number) {
        System.out.println("[INT]: " + number);
    }

    public void print(double number, int decimals) {
        System.out.println(String.format("%." + decimals + "f", number));
    }

    public void print(String[] lines) {
        for (int i = 0; i < lines.length; i++) {
            System.out.println((i + 1) + ". " + lines[i]);
        }
    }

    public void print(String message, boolean uppercase) {
        System.out.println(uppercase ? message.toUpperCase() : message);
    }
}

// 19
class AreaCalculator {
    public double calculateArea(double side) {
        return side * side;
    }

    public double calculateArea(double width, double height) {
        return width * height;
    }

    public double calculateArea(double radius, boolean isCircle) {
        return isCircle ? Math.PI * radius * radius : radius * radius;
    }

    public double calculateArea(double a, double b, double c) {
        double p = (a + b + c) / 2.0;
        return Math.sqrt(p * (p - a) * (p - b) * (p - c));
    }

    public double calculateArea(double base1, double base2, double height, boolean trapezoid) {
        return ((base1 + base2) / 2.0) * height;
    }
}

// 20
class Logger {
    public void log(String message) {
        System.out.println("[INFO] " + message);
    }

    public void log(String level, String message) {
        System.out.println("[" + level + "] " + message);
    }

    public void log(String level, int errorCode, String message) {
        System.out.println("[" + level + "] (Code: " + errorCode + "): " + message);
    }

    public void log(String tag, String message, boolean timestamp) {
        if (timestamp) {
            System.out.println("[" + tag + "] (" + System.currentTimeMillis() + ") " + message);
        } else {
            System.out.println("[" + tag + "] " + message);
        }
    }
}

// 21
class ArraySearcher {
    public int find(int[] arr, int target) {
        return find(arr, target, 0);
    }

    public int find(int[] arr, int target, int startIndex) {
        for (int i = Math.max(0, startIndex); i < arr.length; i++) {
            if (arr[i] == target) return i;
        }
        return -1;
    }

    public int find(String[] arr, String target) {
        return find(arr, target, false);
    }

    public int find(String[] arr, String target, boolean ignoreCase) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null) {
                if (ignoreCase ? arr[i].equalsIgnoreCase(target) : arr[i].equals(target)) {
                    return i;
                }
            }
        }
        return -1;
    }
}

// 22
class DateService {
    private int day;
    private int month;
    private int year;

    public DateService(int day, int month, int year) {
        this.day = day;
        this.month = month;
        this.year = year;
    }

    public void add(int days) {
        int totalDays = (day - 1) + days;
        day = (totalDays % 30) + 1;
        int extraMonths = totalDays / 30;
        add(0, extraMonths);
    }

    public void add(int days, int months) {
        add(days);
        int totalMonths = (month - 1) + months;
        month = (totalMonths % 12) + 1;
        year += totalMonths / 12;
    }

    public void add(int days, int months, int years) {
        add(days, months);
        this.year += years;
    }

    public void printDate() {
        System.out.printf("%02d.%02d.%04d%n", day, month, year);
    }
}

// 23
class SalaryCalculator {
    public double calculate(double baseRate) {
        return baseRate;
    }

    public double calculate(double baseRate, double fixedBonus) {
        return baseRate + fixedBonus;
    }

    public double calculate(double baseRate, double bonusPercent, boolean isTaxDeducted) {
        double total = baseRate * (1.0 + bonusPercent / 100.0);
        return isTaxDeducted ? total * (1.0 - 0.195) : total;
    }

    public double calculate(double baseRate, int overtimeHours, double overtimeHourlyRate) {
        return baseRate + overtimeHours * overtimeHourlyRate;
    }
}

// 24
class ArrayFilter {
    public int[] filter(int[] arr, int threshold) {
        int count = 0;
        for (int v : arr) if (v > threshold) count++;
        int[] res = new int[count];
        int idx = 0;
        for (int v : arr) if (v > threshold) res[idx++] = v;
        return res;
    }

    public int[] filter(int[] arr, int min, int max) {
        int count = 0;
        for (int v : arr) if (v >= min && v <= max) count++;
        int[] res = new int[count];
        int idx = 0;
        for (int v : arr) if (v >= min && v <= max) res[idx++] = v;
        return res;
    }

    public int[] filter(int[] arr, boolean keepEvens) {
        int count = 0;
        for (int v : arr) if ((v % 2 == 0) == keepEvens) count++;
        int[] res = new int[count];
        int idx = 0;
        for (int v : arr) if ((v % 2 == 0) == keepEvens) res[idx++] = v;
        return res;
    }
}

// 25
class UserAccount {
    private static int nextId = 1001;

    private int id;
    private String username;
    private String email;

    public UserAccount(String username, String email) {
        this.id = nextId++;
        this.username = username;
        this.email = email;
    }

    public int getId() {
        return id;
    }

    public static int getNextAvailableId() {
        return nextId;
    }

    public static void resetIdSequence(int startId) {
        nextId = startId;
    }
}

// 26
class ServerConfig {
    public static final String SERVER_NAME = "AlphaEnterprise";
    public static final int MAX_CONNECTIONS = 5;
    private static int activeConnections = 0;

    public static boolean connect() {
        if (activeConnections < MAX_CONNECTIONS) {
            activeConnections++;
            return true;
        }
        return false;
    }

    public static void disconnect() {
        if (activeConnections > 0) {
            activeConnections--;
        }
    }

    public static void printServerStatus() {
        System.out.println(SERVER_NAME + ": активних=" + activeConnections + ", вільних=" + (MAX_CONNECTIONS - activeConnections));
    }
}

// 27
class MathUtils {
    public static final double PI = 3.1415926535;
    public static final double E = 2.7182818284;

    private MathUtils() {
    }

    public static long factorial(int n) {
        long res = 1L;
        for (int i = 2; i <= n; i++) res *= i;
        return res;
    }

    public static double power(double base, int exp) {
        if (exp == 0) return 1.0;
        boolean neg = exp < 0;
        int absExp = Math.abs(exp);
        double res = 1.0;
        for (int i = 0; i < absExp; i++) res *= base;
        return neg ? 1.0 / res : res;
    }

    public static int gcd(int a, int b) {
        a = Math.abs(a);
        b = Math.abs(b);
        while (b != 0) {
            int t = b;
            b = a % b;
            a = t;
        }
        return a;
    }

    public static int clamp(int val, int min, int max) {
        return Math.max(min, Math.min(max, val));
    }
}

// 28
class CurrencyExchange {
    private static double usdToUahRate = 41.5;
    private static double eurToUahRate = 45.2;

    public static void updateRates(double newUsd, double newEur) {
        if (newUsd > 0) usdToUahRate = newUsd;
        if (newEur > 0) eurToUahRate = newEur;
    }

    public static double uahToUsd(double uah) {
        return uah / usdToUahRate;
    }

    public static double usdToUah(double usd) {
        return usd * usdToUahRate;
    }

    public static double eurToUah(double eur) {
        return eur * eurToUahRate;
    }
}

// 29
class FleetCar {
    private static int totalCars = 0;
    private static double totalCompanyMileage = 0.0;

    private String vinCode;
    private double currentMileage;

    public FleetCar(String vinCode, double initialMileage) {
        this.vinCode = vinCode;
        this.currentMileage = Math.max(0.0, initialMileage);
        totalCars++;
        totalCompanyMileage += this.currentMileage;
    }

    public void addTrip(double km) {
        if (km > 0) {
            this.currentMileage += km;
            totalCompanyMileage += km;
        }
    }

    public static void printFleetSummary() {
        System.out.println("Автомобілів: " + totalCars + ", Загальний пробіг: " + totalCompanyMileage + " км");
    }
}

// 30
class StringUtils {
    private StringUtils() {
    }

    public static boolean isPalindrome(String s) {
        String cleaned = s.replaceAll("\\s+", "").toLowerCase();
        int l = 0, r = cleaned.length() - 1;
        while (l < r) {
            if (cleaned.charAt(l) != cleaned.charAt(r)) return false;
            l++;
            r--;
        }
        return true;
    }

    public static String reverse(String s) {
        return new StringBuilder(s).reverse().toString();
    }

    public static int countVowels(String s) {
        int count = 0;
        String vowels = "аоуеиіяюєїaeyuio";
        String lower = s.toLowerCase();
        for (int i = 0; i < lower.length(); i++) {
            if (vowels.indexOf(lower.charAt(i)) != -1) count++;
        }
        return count;
    }

    public static String maskCardNumber(String cardNumber) {
        if (cardNumber == null || cardNumber.length() < 4) return cardNumber;
        String last4 = cardNumber.substring(cardNumber.length() - 4);
        return "**** **** **** " + last4;
    }
}

// 31
class GameSession {
    public static final int MAX_SESSIONS = 3;
    private static int activeSessionsCount = 0;
    private static int tokenCounter = 1;

    private String sessionToken;
    private String hostPlayer;
    private boolean isActive;

    private GameSession(String host) {
        this.sessionToken = "SES-" + (tokenCounter++);
        this.hostPlayer = host;
        this.isActive = true;
    }

    public static GameSession createSession(String host) {
        if (activeSessionsCount >= MAX_SESSIONS) {
            System.out.println("Помилка: усі сервера перевантажені!");
            return null;
        }
        activeSessionsCount++;
        return new GameSession(host);
    }

    public void terminate() {
        if (isActive) {
            isActive = false;
            activeSessionsCount--;
        }
    }

    public boolean isActive() {
        return isActive;
    }
}

// 32
class PhysicsEngine {
    public static final double G = 9.80665;
    public static final double SPEED_OF_LIGHT = 299792458.0;

    private PhysicsEngine() {
    }

    public static double freeFallDistance(double seconds) {
        return 0.5 * G * seconds * seconds;
    }

    public static double kineticEnergy(double massKg, double velocityMs) {
        return 0.5 * massKg * velocityMs * velocityMs;
    }

    public static double restEnergy(double massKg) {
        return massKg * SPEED_OF_LIGHT * SPEED_OF_LIGHT;
    }
}

// 33
class Point {
    private double x;
    private double y;

    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }
}

class LineSegment {
    private Point start;
    private Point end;

    public LineSegment(Point start, Point end) {
        this.start = start;
        this.end = end;
    }

    public LineSegment(double x1, double y1, double x2, double y2) {
        this(new Point(x1, y1), new Point(x2, y2));
    }

    public double getLength() {
        double dx = end.getX() - start.getX();
        double dy = end.getY() - start.getY();
        return Math.sqrt(dx * dx + dy * dy);
    }

    public Point getMidPoint() {
        return new Point((start.getX() + end.getX()) / 2.0, (start.getY() + end.getY()) / 2.0);
    }

    public void printSegment() {
        System.out.println("Відрізок (" + start.getX() + ";" + start.getY() + ") -> (" + end.getX() + ";" + end.getY() + ")");
    }
}

// 34
class ClientAccount {
    private String iban;
    private String owner;
    private double balance;

    public ClientAccount(String iban, String owner, double balance) {
        this.iban = iban;
        this.owner = owner;
        this.balance = Math.max(0.0, balance);
    }

    public boolean transferTo(ClientAccount recipient, double amount) {
        if (recipient == null || recipient == this || amount <= 0 || this.balance < amount) {
            return false;
        }
        this.balance -= amount;
        recipient.balance += amount;
        return true;
    }

    public void printAccount() {
        System.out.println(owner + " (" + iban + "): " + balance + " грн");
    }
}

// 35
class Engine {
    private String serialNumber;
    private int horsePower;
    private boolean isRunning;

    public Engine(String serialNumber, int horsePower) {
        this.serialNumber = serialNumber;
        this.horsePower = horsePower;
        this.isRunning = false;
    }

    public void start() {
        isRunning = true;
    }

    public void stop() {
        isRunning = false;
    }

    public boolean isRunning() {
        return isRunning;
    }

    public int getHorsePower() {
        return horsePower;
    }
}

class CarWithEngine {
    private String brand;
    private String model;
    private Engine engine;

    public CarWithEngine(String brand, String model, Engine engine) {
        this.brand = brand;
        this.model = model;
        this.engine = engine;
    }

    public void startCar() {
        this.engine.start();
        System.out.println(brand + " готовий до руху!");
    }

    public void turnOff() {
        this.engine.stop();
    }

    public void printSpecs() {
        System.out.println(brand + " " + model + ", потужність: " + engine.getHorsePower() + " к.с.");
    }
}

// 36
class Processor {
    private String model;
    private double frequencyGHz;
    private double price;

    public Processor(String model, double frequencyGHz, double price) {
        this.model = model;
        this.frequencyGHz = frequencyGHz;
        this.price = price;
    }

    public double getPrice() {
        return price;
    }

    public String getModel() {
        return model;
    }
}

class Memory {
    private int sizeGB;
    private int frequencyMHz;
    private double price;

    public Memory(int sizeGB, int frequencyMHz, double price) {
        this.sizeGB = sizeGB;
        this.frequencyMHz = frequencyMHz;
        this.price = price;
    }

    public double getPrice() {
        return price;
    }

    public int getSizeGB() {
        return sizeGB;
    }
}

class Computer {
    private String title;
    private Processor cpu;
    private Memory ram;
    private double casePrice;

    public Computer(String title, Processor cpu, Memory ram, double casePrice) {
        this.title = title;
        this.cpu = cpu;
        this.ram = ram;
        this.casePrice = casePrice;
    }

    public double calculateTotalPrice() {
        return cpu.getPrice() + ram.getPrice() + casePrice;
    }

    public void upgradeMemory(Memory newRam) {
        this.ram = newRam;
        System.out.println("Апгрейд RAM до " + newRam.getSizeGB() + "GB");
    }

    public void printSpecs() {
        System.out.println(title + ": CPU=" + cpu.getModel() + ", RAM=" + ram.getSizeGB() + "GB");
    }
}

// 37
class Hero {
    private String name;
    private int health;
    private int attackPower;
    private int defense;

    public Hero(String name, int health, int attackPower, int defense) {
        this.name = name;
        this.health = Math.max(0, health);
        this.attackPower = attackPower;
        this.defense = defense;
    }

    public void attack(Hero target) {
        int damage = this.attackPower - target.defense;
        if (damage <= 0) {
            damage = 1;
        }
        target.health -= damage;
        if (target.health < 0) {
            target.health = 0;
        }
        System.out.println(this.name + " атакує " + target.name + " на " + damage + " шкоди (HP цілі: " + target.health + ")");
    }

    public boolean isAlive() {
        return this.health > 0;
    }

    public String getName() {
        return name;
    }
}

// 38
class StoreItem {
    private int id;
    private String title;
    private double price;

    public StoreItem(int id, String title, double price) {
        this.id = id;
        this.title = title;
        this.price = price;
    }

    public double getPrice() {
        return price;
    }

    public String getTitle() {
        return title;
    }
}

class Customer {
    private String name;
    private double walletBalance;

    public Customer(String name, double walletBalance) {
        this.name = name;
        this.walletBalance = Math.max(0.0, walletBalance);
    }

    public boolean pay(double amount) {
        if (amount < 0 || walletBalance < amount) {
            return false;
        }
        walletBalance -= amount;
        return true;
    }

    public String getName() {
        return name;
    }
}

class Order {
    private Customer customer;
    private StoreItem[] items;
    private int itemCount;

    public Order(Customer customer, int maxItems) {
        this.customer = customer;
        this.items = new StoreItem[maxItems];
        this.itemCount = 0;
    }

    public void addProduct(StoreItem p) {
        if (itemCount < items.length) {
            items[itemCount++] = p;
        }
    }

    public double calculateTotal() {
        double sum = 0.0;
        for (int i = 0; i < itemCount; i++) {
            sum += items[i].getPrice();
        }
        return sum;
    }

    public boolean checkout() {
        double total = calculateTotal();
        if (customer.pay(total)) {
            System.out.println("Чек для " + customer.getName() + ": " + total + " грн. Оплачено.");
            return true;
        }
        System.out.println("Недостатньо коштів у " + customer.getName() + " для оплати " + total + " грн.");
        return false;
    }
}

// 39
class Vector3D {
    private double x;
    private double y;
    private double z;

    public Vector3D(double x, double y, double z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }

    public Vector3D() {
        this(0, 0, 0);
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public double getZ() {
        return z;
    }

    public Vector3D add(Vector3D other) {
        return new Vector3D(this.x + other.x, this.y + other.y, this.z + other.z);
    }

    public double dotProduct(Vector3D other) {
        return this.x * other.x + this.y * other.y + this.z * other.z;
    }

    public Vector3D crossProduct(Vector3D other) {
        double cx = this.y * other.z - this.z * other.y;
        double cy = this.z * other.x - this.x * other.z;
        double cz = this.x * other.y - this.y * other.x;
        return new Vector3D(cx, cy, cz);
    }

    public boolean isOrthogonalTo(Vector3D other) {
        return Double.compare(dotProduct(other), 0.0) == 0;
    }

    public boolean isEqualTo(Vector3D other) {
        return Double.compare(this.x, other.x) == 0
                && Double.compare(this.y, other.y) == 0
                && Double.compare(this.z, other.z) == 0;
    }
}

// 40
class BookItem {
    private String isbn;
    private String title;
    private String author;
    private boolean isAvailable;

    public BookItem(String isbn, String title, String author) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.isAvailable = true;
    }

    public String getTitle() {
        return title;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void borrowBook() {
        isAvailable = false;
    }

    public void returnBook() {
        isAvailable = true;
    }

    public void printBook() {
        System.out.println("[" + isbn + "] " + title + " — " + author + " | доступно: " + isAvailable);
    }
}

class LibraryCatalog {
    private BookItem[] books;
    private int size;

    public LibraryCatalog(int capacity) {
        this.books = new BookItem[capacity];
        this.size = 0;
    }

    public void addBook(BookItem book) {
        if (size < books.length) {
            books[size++] = book;
        }
    }

    public BookItem findBookByTitle(String title) {
        for (int i = 0; i < size; i++) {
            if (books[i].getTitle().equals(title)) {
                return books[i];
            }
        }
        return null;
    }

    public boolean borrowBook(String title) {
        BookItem book = findBookByTitle(title);
        if (book != null && book.isAvailable()) {
            book.borrowBook();
            return true;
        }
        return false;
    }

    public void printCatalog() {
        for (int i = 0; i < size; i++) {
            books[i].printBook();
        }
    }
}
```[cite: 8]