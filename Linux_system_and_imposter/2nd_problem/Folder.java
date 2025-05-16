import java.security.SecureRandom;
import java.util.ArrayList;

public class Folder implements Component{
    private String name;
    private ArrayList<Component> components;
    private String creationTime;

    private float size=0;
    private String directory;

    public Folder(String name,String creationTime,String directory)
    {
        this.name=name;
        this.creationTime=creationTime;
        this.directory=directory;
        components=new ArrayList<>();
    }

    public void add(Component c)
    {
        components.add(c);

    }
    public String getDirectory()
    {
        return directory;
    }


    @Override
    public void details() {

        System.out.println("Name: "+this.name+'\n'+
                "Type: "+"Folder\n"+
                "Size: "+getSize()+'\n'+
                "Directory:"+ directory+'\n'+
                "Component Count:"+this.components.size()+'\n'+
                "Creation time:" +creationTime+'\n'
        );
    }

    @Override
    public void listing(int tabCount) {
        for (Component c:this.components
             ) {

            if(c instanceof Folder)
            {
                String s="";
                if(((Folder) c).components.size()!=0) {
                    for (int i = 0; i < tabCount; i++)
                        s += '\t';
                    System.out.println(s + ((Folder) c).getName());

                    ((Folder) c).listing(++tabCount);
                    --tabCount;
                }
            }
            else if(c instanceof File)
            {
                c.listing(tabCount);

            }

        }
    }
    public String getName(){
        return name;
    }

    public float getSize(){
        float temp=0;
//        if(c instanceof Folder)
//        {
//            for (Component i:((Folder) c).components) {
//                 temp+=getSize(i);
//            }
//        }
//        else if(c instanceof File)
//        {
//            return ((File) c).getSize();
//        }
//        return temp;

        for (Component i:this.components) {
                temp+=i.getSize();
        }
        return temp;



    }
    public boolean delete(String s)
    {
        Component temp=find(s);
        for (Component i:this.components) {
            if(i==temp)
            {
                if (i instanceof Folder && ((Folder) i).components.size() == 0) {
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
    public boolean recursiveDelete(Component c){

        if(c instanceof File)  {
            this.components.remove(c);

        }
        else {
            for (Component i:((Folder)c).components) {
                    if(i instanceof Folder) {
                        recursiveDelete((Folder) i);

                    }


            }
            this.components.remove(c);

            }
        return true;
        }
        public Component find(String s) {

        for (Component i:components) {
            if(i.getName().equals(s))
            {
                if(i instanceof Folder)
                {
                    return (Folder) i;
                }
                else
                {
                    return (File)i;
                }
            }

        }
        return null;
    }

}
