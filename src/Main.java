class Human{
    private int age=23;
    private String name="Ravi";

    public int getAge(){
        return age;
    }
    public String getName(){
        return name;
    }

    public void setAge(int age){
        this.age=age;
    }

    public void setName(String name) {
        this.name = name;
    }
}

class Main{
    public static void main(String[] args){
        Human Ravi=new Human();
        Ravi.setAge(22);
        Ravi.setName("Shiva");
        System.out.println(Ravi.getAge()+" "+ Ravi.getName());
    }
}