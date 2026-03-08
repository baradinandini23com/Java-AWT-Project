import java.awt.*;
import java.awt.event.*;;
public class Button1 extends Frame implements ActionListener{
TextField t1,t2,t3;
    Button1(){
        setSize(500,500);
        setVisible(true);
        setLayout(null);

        Button b = new Button();
        b.setLabel("click me");

        b.setBounds(300,500,60,30);
        add(b);
      b.addActionListener(this);


      Label l1 = new Label("Enter the name:");
      Label l2 = new Label("Enter the college:");
      Label l3 = new Label("Enter the branch:");

    l1.setBounds(100, 120, 100, 20);
    l2.setBounds(100, 220, 100, 20);
    l3.setBounds(100, 320, 100, 20);

    add(l1);
    add(l2);
    add(l3);
    
    TextField t1 = new TextField();
     TextField t2 = new TextField();
      TextField t3 = new TextField();

      t1.setBounds(250, 120, 150, 30);
      t2.setBounds(250, 220, 150, 30);
      t3.setBounds(250, 313, 150, 30);

      add(t1);
      add(t2);
      add(t3);
    }
    public void actionPerformed(ActionEvent e){
        System.out.println("submition conformed.");
            System.out.println("Name: " + t1.getText());
        System.out.println("College: " + t2.getText());
        System.out.println("Branch: " + t3.getText());
    }
  
 public static void main(String[] args) {
    new Button1();
 }   
}
