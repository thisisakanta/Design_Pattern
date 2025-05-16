import javax.swing.*;
import javax.swing.text.DefaultStyledDocument;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    //private static Component currentDrive =null, currentFolder =null;
    private static Component currentPosition=null;
    public static Component find(ArrayList<Component> root,String s)
    {
        for (Component i:root) {
            if(i.getName().equals(s))
            {
                return (Drive) i;
            }
        }

        return null;
    }

    public static void main(String[] args)
    {
        ArrayList<Component> root=new ArrayList<>();
        Scanner scn=new Scanner(System.in);
        while(true)
        {
            String input=scn.nextLine();
            String[] inputArray=input.split(" ");

             if(inputArray[0].equals("cd")) {
                if (inputArray[1].equals("~")){
//                    currentDrive=null;
//                    currentFolder=null;
                    currentPosition=null;
                }

                else {
//                    if (currentDrive == null) {
//                       Component temp = find(root, inputArray[1]);
//                        if (temp == null) {
//                            System.out.println("YOU ARE IN ROOT DIRECTORY.DRIVE DOSENOT EXIST");
//                        } else {
//                            currentDrive = temp;
//                        }
//
//                    } else if (currentFolder == null) {
//                        Component c = ((Drive) currentDrive).find(inputArray[1]);
//                        if (c instanceof File) {
//                            System.out.println("CANT CHANGE DIRECTORY AS IT IS A FILE");
//                        } else if (c instanceof Folder && c!=null) {
//                            currentFolder = (Folder) c;
//                        } else {
//                            System.out.println(" SUCH DIRECTORY DOESNOT EXIST");
//                        }
//
//
//                    } else {
//                        Component c = ((Folder) currentFolder).find(inputArray[1]);
//                        if (c instanceof File) {
//                            System.out.println("CANT CHANGE DIRECTORY AS IT IS A FILE");
//                        } else if (c instanceof Folder && c!=null) {
//                            currentFolder = (Folder) c;
//                        }
//                        else {
//                            System.out.println(" SUCH DIRECTORY DOESNOT EXIST");
//                        }
//                    }
                    if(currentPosition==null)
                    {
                        Component temp = find(root, inputArray[1]);
                        if (temp == null) {
                            System.out.println("YOU ARE IN ROOT DIRECTORY.DRIVE DOSENOT EXIST");
                        } else {
                            currentPosition = temp;
                        }
                    }
                    else
                    {
                        Component c = currentPosition.find(inputArray[1]);
                        if (c instanceof File) {
                            System.out.println("CANT CHANGE DIRECTORY AS IT IS A FILE");
                        } else if (c instanceof Folder && c!=null) {
                            currentPosition= c;
                        }
                        else
                        {
                            System.out.println(" SUCH DIRECTORY DOESNOT EXIST");
                        }



                    }

            }

            }
            else if(inputArray[0].equals("list"))
            {
//                if(currentDrive !=null && currentFolder ==null)
//                {
//                    currentDrive.listing(0);
//                }
//                else if(currentDrive !=null && currentFolder !=null)
//                {
//                    currentFolder.listing(0);
//                }
                if(currentPosition!=null)
                {
                    currentPosition.listing(0);
                }
                else {
                    System.out.println("ERROR");
                }

            }
            else if(inputArray[0].equals("delete"))
            {
                if(inputArray.length==2) {
//                    if (currentDrive != null && currentFolder == null) {
//                        ((Drive) currentDrive).delete(inputArray[1]);
//                    } else if (currentDrive != null && currentFolder != null) {
//                        ((Folder) currentFolder).delete(inputArray[1]);
//                    }
                    if(currentPosition!=null){
                        currentPosition.delete(inputArray[1]);
                    }
                    else {
                        System.out.println("ERROR");
                    }
                }
                else if(inputArray.length==3)
                {
//                    if (currentDrive != null && currentFolder == null) {
//                        ((Drive) currentDrive).recursiveDelete(((Drive)currentDrive).find(inputArray[2]));
//                    } else if (currentDrive != null && currentFolder != null) {
//                        ((Folder) currentFolder).recursiveDelete(((Folder) currentFolder).find(inputArray[2]));
//                    }
                    if(currentPosition!=null){

                        currentPosition.recursiveDelete(currentPosition.find(inputArray[2]));

                    }
                       else {
                        System.out.println("ERROR");
                    }

                }
                else
                {
                    System.out.println("command does not exist");
                }
            }
            else if(inputArray[0].equals("mkdir"))
            {

//                if (currentDrive != null && currentFolder == null) {
//                    String directory=currentDrive.getName()+inputArray[1];
//                    Component c=new Folder(inputArray[1],LocalTime.now()+" "+LocalTime.now(),directory);
//                    ((Drive) currentDrive).add(c);
//                } else if (currentDrive != null &&currentFolder != null) {
//                    String directory=((Folder)currentFolder).getDirectory()+"\\"+inputArray[1];
//                    Component c=new Folder(inputArray[1],LocalTime.now()+" "+LocalTime.now(),directory);
//                    ((Folder) currentFolder).add(c);
//                }
                if(currentPosition!=null)
                {
                    String directory=currentPosition.getDirectory()+"\\"+inputArray[1];
                    Component c=new Folder(inputArray[1],LocalTime.now()+" "+LocalTime.now(),directory);
                    currentPosition.add(c);

                }
                   else {
                    System.out.println("ERROR");
                }


            }
            else if(inputArray[0].equals("touch"))
            {
//                if (currentDrive != null && currentFolder == null) {
//                    String directory=currentDrive.getName()+inputArray[1];
//                    Component c=new File(inputArray[1],Float.parseFloat(inputArray[2]),LocalTime.now()+" "+LocalTime.now(),directory);
//                    ((Drive) currentDrive).add(c);
//                } else if (currentDrive != null &&currentFolder != null) {
//                    String directory=((Folder)currentFolder).getDirectory()+"\\"+inputArray[1];
//                    Component c=new File(inputArray[1],Float.parseFloat(inputArray[2]),LocalTime.now()+" "+LocalTime.now(),directory);
//                    ((Folder) currentFolder).add(c);
//                }
                if(currentPosition!=null){
                    String directory=currentPosition.getDirectory()+"\\"+inputArray[1];
                    Component c=new File(inputArray[1],Float.parseFloat(inputArray[2]),LocalTime.now()+" "+LocalDate.now(),directory);
                    currentPosition.add(c);
                }
                else {
                    System.out.println("ERROR");
                }


            }
            else if(inputArray[0].equals("mkdrive"))
            {
//                if(currentFolder==null)
//                {
//                    currentDrive =new Drive(inputArray[1],LocalTime.now()+" "+LocalDate.now());
//                    root.add(currentDrive);
//                    currentDrive=null;
//                }
                if(currentPosition==null)
                {
                    Component c =new Drive(inputArray[1],LocalTime.now()+" "+LocalDate.now());
                   root.add(c);
                }
                else
                {
                    System.out.println("DRIVE CAN NOT BE CREATED");
                }
            }
            else if(inputArray[0].equals("ls"))
             {
//                 if(currentDrive==null)
//                 {
//                     Component temp=find(root,inputArray[1]);
//                     if(temp==null)
//                     {
//                         System.out.println("DRIVE DOES NOT EXIST");
//                     }
//                     else
//                     {
//                         temp.details();
//                     }
//                 }
//                 else if (currentDrive != null && currentFolder == null) {
//                      ((Drive)currentDrive).find(inputArray[1]).details();
//
//                } else if (currentDrive != null &&currentFolder != null) {
//                      ((Folder)currentFolder).find(inputArray[1]).details();
//                }
                 if(currentPosition==null){
                     Component temp=find(root,inputArray[1]);
                     if(temp==null)
                     {
                         System.out.println("DRIVE DOES NOT EXIST");
                     }
                     else
                     {
                         temp.details();
                     }
                 }
                  else{
                      Component c=currentPosition.find(inputArray[1]);
                      if(c!=null)
                      {
                          c.details();
                      }else {
                          System.out.println("ERROR");
                      }
                 }
             }
            else
            {
                System.out.println("COMMAND DOES NOT EXIST");
            }

        }
    }
}
