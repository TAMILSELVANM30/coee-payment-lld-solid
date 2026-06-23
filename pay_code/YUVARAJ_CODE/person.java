package is;
public class Person implements Workable,Eatable Talkable{
    @Override
    public void work(){
        System.out.println("working ");
    }
    @Override
    public void eat(){
        System.out.println("eat");
    }
    public void talk(){
        System.out.println("talk");
    }
}