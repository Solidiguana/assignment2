public abstract class Person{
    private static int id_counter = 1;
    private int id;
    private String name;
    private String surname;

    public Person(){
        this.id = id_counter++;
    }
    public Person(String name, String surname){
        this();
        this.name = name;
        this.surname = surname;
    }
    public int getId(){}
}
