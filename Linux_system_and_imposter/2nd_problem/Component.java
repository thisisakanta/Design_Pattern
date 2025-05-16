public interface Component {
    void details();
    void listing(int tabCount);
    String getName();


    float getSize();
    Component find(String S);
    boolean delete(String s);
    String getDirectory();
    boolean recursiveDelete(Component c);
    void add(Component c);



}
