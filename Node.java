import java.util.ArrayList;
//Double Array System is better most times (pos i = node #i, number at node #i = children)
public class Node {
    public static ArrayList<Node> nodes;
    public int number = 0;
    public ArrayList<Node> children = new ArrayList<>();
    public Node parent;
    public Node(int number, ArrayList<Node> children, Node parent){
        this.number = number;
        this.children = children;
        nodes.add(this);
        this.parent = parent;
    }
    public Node(int number){
        this.number = number;
    }
    public Node(ArrayList<Node> children){
        this.children = children;
    }
    public void addChild(Node node){
        children.add(node);
        node.parent = this;
    }
    public void setValue(int number){
        this.number = number;
    }
    public Node getParent(){
        return this.parent;
    }
    public Node getRoot(){
        Node cur = this;
        while (cur.parent != null) {
            cur = cur.parent;
        }
        return cur;
    }
    @Override
    public String toString(){
        return "Children: " + children.toString() + " && Number = " + number;
    }

    public static void main(String[] args) {
        Node root = new Node(-1);
        root.setValue(2);
        root.children.add(new Node(1));
        root.addChild(new Node(2));
        root.children.get(1).addChild(new Node(12));
        System.out.println(root.children.get(1).children.get(0).getRoot());
        System.out.println(root);
    }
}
/*
class Node {
    public static ArrayList<Node> nodes;
    public int number = 0;
    public ArrayList<Node> children = new ArrayList<>();
    public Node parent;
    public Node(int number, ArrayList<Node> children, Node parent){
        this.number = number;
        this.children = children;
        nodes.add(this);
        this.parent = parent;
    }
    public Node(int number){
        this.number = number;
    }
    public Node(ArrayList<Node> children){
        this.children = children;
    }
    public void addChild(Node node){
        children.add(node);
        node.parent = this;
    }
    public void setValue(int number){
        this.number = number;
    }
    public Node getParent(){
        return this.parent;
    }
    public Node getRoot(){
        Node cur = this;
        while (cur.parent != null) {
            cur = cur.parent;
        }
        return cur;
    }
    @Override
    public String toString(){
        return "Children: " + children.toString() + " && Number = " + number;
    }
}
*/