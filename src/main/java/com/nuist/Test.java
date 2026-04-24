package com.nuist;

public class Test {
    public static void main(String[] args) {
        // 1.输出8种基本数据类型的值(值随便)
        System.out.println("int: " + 6);
        System.out.println("long: " + 6L);
        System.out.println("float: " + 6.0f);
        System.out.println("double: " + 6.0);
        System.out.println("char: " + 'a');
        System.out.println("boolean: " + true);
        System.out.println("byte: " + 6);
        System.out.println("String: " + "6");
        System.out.println(" ");

        // 2.演示基本数据类型转换(强制转换、隐式转换)
        long a = 335503360000L;
        int b = (int) a;
        System.out.println("a: " + a);
        System.out.println("b: " + b);
        System.out.println(" ");

        int c = 6;
        double d = 6.4;
        System.out.println(c + d);
        System.out.println(" ");

        // 3、演示数组的动态初始化和静态初始化、并演示它的特性
        int[] arr1 = new int[5];
        int[] arr2 = {1, 2, 3, 4, 5};
        System.out.println(arr1[1]);
        System.out.println(arr2[1]);
        System.out.println(" ");

        // 4、使用2种方式遍历数组并输出到控制台
        for (int i = 0; i < arr2.length; i++) {
            System.out.printf(arr2[i] + " ");
        }
        System.out.println(" ");
        for (int i : arr2) {
            System.out.printf(i + " ");
        }
        System.out.println(" ");

        //使用构造函数重载进行属性初始化
        Person s1 = new Person("张三", 18, 90.0);
        s1.show();
        Person s2 = new Person("李四");
        s2.show();

        // 使用set/get方法调用属性
        s1.setAge(20);
        System.out.println("age: " + s1.getAge());
        System.out.println(" ");

        // 10、创建一个类,定义一个求和的方法,并调用
        System.out.println("sum: " + Sum.sum(1, 2));

        // 11、演示继承及其特性
        // 12、演示方法重载并调用
        // 13、演示方法重写并调用
        // 17、演示super的用法
        Student s3 = new Student("王五", 20, 80.0);
        s3.show();
        System.out.println(" ");

        // 14、演示运行时多态
        Person p4 = new Student("赵六", 20, 80.0);
        p4.show();
        System.out.println(" ");

        // 16、演示接口和抽象类的区别,边说边演示
        // 接口:
        //- 使用 interface 定义
        //- 不能实例化
        //- 不能定义构造方法
        //- 不能定义普通成员变量 (只能定义常量)
        //- JDK 1.8 之前：只能定义抽象方法和常量
        //- JDK 1.8 之后：可以定义静态方法和默认方法 (default)
        // 抽象类:
//        - 使用 abstract 修饰
//        - 可以包含抽象方法 (没有方法体的方法)
//        - 可以包含非抽象方法和成员变量
//        - 可以有构造方法 (供子类调用)

        // 18、演示instanceof的用法
        System.out.println(s3 instanceof Student);

        // 19、演示运行时异常和检查异常
        try {
            int num = 10 / 0;
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("除数不能为0");
        }

        // 20、演示String和StringBuffer StringBuilder的区别
        // 21、演示String的常用方法5个
        String str1 = "hello";
        System.out.println(str1);
        System.out.println(str1.length());
        System.out.println(str1.charAt(0));
        System.out.println(str1.substring(0, 3));
        System.out.println(str1.toUpperCase());
        System.out.println(str1.equals("hello"));
        System.out.println(str1.concat(" world"));


        // StringBuffer特性：
        //- 可变字符串
        //- 不保证线程安全
        //- 效率较高
        StringBuffer sb1 = new StringBuffer("hello");
        sb1.append(" world");
        System.out.println(sb1);


    }
}