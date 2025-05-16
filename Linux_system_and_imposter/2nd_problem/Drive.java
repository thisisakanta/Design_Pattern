import java.util.ArrayList;

public class Drive implements Component{
    private String name;
    private ArrayList<Component> components;
    private String creationTime;


    public Drive(String name,String creationTime)
    {
        this.name=name;
        //System.out.println(this.name);
        this.creationTime=creationTime;
        components=new ArrayList<>();
    }
    public void add(Component c)
    {
        components.add(c);

    }
    public boolean delete(String s)
    {

        for (Component i:components) {
            if(i.getName().equals(s))
            {
                if (i instanceof Folder && ((Folder) i).getSize() == 0) {
                    this.components.remove(i);
                    return true;
                }
                if(i instanceof File)
                {
                    this.components.remove(i);
                    return true;
                }
            }

        }
        return false;
    }

    @Override
    public String getDirectory() {
        return this.name+":";
    }

    public boolean recursiveDelete(Component i){


            if(i instanceof File){
                  this.components.remove(i);
                  return true;
                }
                else if(i instanceof Folder){
                    ((Folder) i).recursiveDelete(i);
                    this.components.remove(i);
                    return true;
                }


        return false;
    }
    @Override
    public void details() {
        System.out.println("Name: "+this.name+'\n'+
                "Type: "+"Drive\n"+
                "Size: "+getSize()+'\n'+
                "Directory:"+ name+"\n"+
                "Component Count:"+this.components.size()+'\n'+
                "Creation time:" +creationTime+'\n'
        );
    }

    @Override
    public void listing(int tabCount) {

        for (Component i:components) {
            if(i instanceof Folder)
            {
                System.out.println(i.getName());
                i.listing(++tabCount);
                --tabCount;
            }
            else
            {
                i.listing(tabCount);
            }

        }

    }

    @Override
    public String getName() {
        return this.name+":\\";
    }
    public float getSize(){
        float temp=0;
        for (Component i:components) {
            if(i instanceof Folder)
            {
                temp+=((Folder) i).getSize();
            }
            else
            {
                temp+=((File) i).getSize();
            }

        }
        return temp;
    }
    public Component find(String s){
        for (Component i:components) {
            if(i.getName().equals(s)) {
                if (i instanceof File)
                    return (File) i;
                else
                    return (Folder) i;
            }

        }
    return null;
    }
}
