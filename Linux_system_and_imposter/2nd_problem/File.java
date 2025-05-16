import java.util.Date;

public class File implements Component{
    private String name;
    private float size;
    private String directory;
    private String creationTime;
    //private float componentCount=0;

    public File(String name,float size,String directory,String creationTime)
    {
        this.name=name;
        this.size=size;
        this.directory=directory;
        this.creationTime=creationTime;

    }
    public String getName()
    {
        return name;
    }
    public String getDirectory(){
        return this.directory;
    }
    public float getSize(){
        return this.size;

    }

    @Override
    public void details() {
        System.out.println("Name: "+this.name+'\n'+
                "Type: "+"File\n"+
                "Size: "+size+'\n'+
        "Directory:"+ this.directory+'\n'+
        "Component Count:"+"0"+'\n'+
        "Creation time:" +creationTime+'\n'
);

    }

    public void listing(int tabCount){
        String s="";
        for(int i=0;i<tabCount;i++)
            s+='\t';
        System.out.println(s+this.name+"\t\t"+size+"\t\t"+creationTime);
    }
    public Component find(String s){
        return null;
    }
    public boolean delete(String s){
        return false;
    }

    @Override
    public boolean recursiveDelete(Component c) {
        return false;
    }
    public void add(Component c)
    {}
}
