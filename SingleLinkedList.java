
import java.util.Scanner;

class Node{
    int data;
    Node next;
    Node(int x){
        data = x;
        next = null;
    }
    Node(int x, Node t){
        data = x;
        next = t;
    }
}
public class SingleLinkedList {
    Node head = null;
    void nhap(){
        Node cuoi = null;
        Scanner s = new Scanner(System.in);
        int x = 1;
        while(x>0){
            System.out.print("Nhap so x>0 de them vao ds: ");
            x = s.nextInt();
            if(x<=0)
                break;
            else{
                Node t = new Node(x);
                if(head==null)
                    head = cuoi = t;
                else{
                    cuoi.next = t;
                    cuoi = t;
                }
            }
        }
    }
    void in(){
        System.out.print("Noi dung ds: ");
        Node p = head;
        while(p!=null){
            System.out.print(p.data + " -> ");
            p = p.next;
        }
        System.out.println("null");
    }
    int dem(){
        int k=0;
        Node p = head;
        while(p!=null){
            k++;
            p = p.next;
        }
        return k;
    }
    int tong(){
        int k=0;
        Node p = head;
        while(p!=null){
            k+=p.data;
            p = p.next;
        }
        return k;
    }
    int demLe(){
        int k=0;
        Node p = head;
        while(p!=null){
            if((p.data % 2)!=0)
                k++;
            p = p.next;
        }
        return k;
    }
    int max(){
        Node p = head;
        int max = p.data;
        while(p!=null){
            if(p.data > max)
                max = p.data;
            p = p.next;
        }
        return max;
    }
    boolean timX(int x){
        Node p = head;
        while(p!=null){
            if(p.data == x)
                return true;
            p = p.next;
        }
        return false;
    }
    void inNodeCuoi(){
        System.out.print("Not cuoi cua ds: ");
        Node p = head;
        while(p!=null){
            if(p.next==null)
                System.out.println(p.data);
            p = p.next;
        }
    }
    void inKeCuoi(){
        System.out.print("Not ke cuoi cua ds: ");
        Node p = head;
        while(p!=null){
            if(p.next.next==null){
                System.out.println(p.data);
                break;
            }
            p = p.next;
        }
    }
    public static void main(String[] args) {
        SingleLinkedList l = new SingleLinkedList();
        l.nhap();
        l.in();
        System.out.println("So not trong ds: " + l.dem());
        System.out.println("Tong ds: " + l.tong());
        System.out.println("So not le trong ds: " + l.demLe());
        System.out.println("Not lon nhat trong ds: " + l.max());
        if(l.timX(0))
            System.out.println("Co not 0 trong ds");
        else
            System.out.println("Khong co not 0 trong ds");
        l.inNodeCuoi();
        l.inKeCuoi();
    }
}
