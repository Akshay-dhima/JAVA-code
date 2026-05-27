import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
class display extends JFrame
{

	JFrame f1;
	Label l1,l2,l3;
	TextField t1;
	JPasswordField t2;
	Button b1,b2,b3;
	void getdata()
	{
		Cursor c1=new Cursor(Cursor.HAND_CURSOR);
		Cursor c2=new Cursor(Cursor.CROSSHAIR_CURSOR);
		Font f1=new Font("TimesNewRoman",Font.BOLD,18);
		setTitle("My Name Akshay Kumar");
		setLayout(null);
		l1=new Label("Enter the 1st Number=");
		l1.setFont(f1);
		l1.setBounds(530,150,200,50);
		l1.setForeground(Color.white);
		l1.setBackground(Color.red);
		add(l1);

		t1=new TextField("");
		t1.setBounds(930,150,200,50);
		t1.setBackground(Color.red);
		t1.setForeground(Color.white);
		add(t1);

		l2=new Label("Enter the 2nd Number=");
		l2.setBounds(530,350,200,50);
		l2.setBackground(Color.blue);
		l2.setForeground(Color.white);
		add(l2);

		t2=new JPasswordField();
		t2.setBounds(930,350,200,50);
		t2.setEchoChar('D');
		t2.setBackground(Color.yellow);
		add(t2);

		b1=new Button("ADD");
		b1.setBounds(930,450,200,50);
		b1.setBackground(Color.pink);
		l2.setForeground(Color.white);
		b1.setCursor(c1);
		
		add(b1);
			
		b2=new Button("Clear");
		b2.setBounds(530,450,200,50);
		b2.setBackground(Color.pink);
		b2.setForeground(Color.white);
		b2.setCursor(c2);
		add(b2);

		l3=new Label("");
		l3.setBounds(530,650,200,50);
		l3.setBackground(Color.orange);
		add(l3);

		b3=new Button("Auto");
		b3.setBounds(930, 650, 200, 50);
		b3.setBackground(Color.pink);
		add(b3);

		b1.addActionListener(new cal());
		b2.addActionListener(new clearr());
		b3.addActionListener(new auto1());

		setVisible(true);
		setSize(500,1000);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

		
	}
	class cal implements ActionListener
	{
		public void actionPerformed(ActionEvent e1)
		{
			int a=Integer.parseInt(t1.getText());
			int b=Integer.parseInt(t2.getText());
			int c=a+b;
			JOptionPane.showMessageDialog(null,"Value add successfull "+c);
			l3.setText(""+c);
			

		}
	}
	class clearr implements ActionListener
	{
		public void actionPerformed(ActionEvent e1)
		{
			l3.setText("");
			t1.setText("");
			t2.setText("");
		}
	}

	class auto1 implements ActionListener
	{
		public void actionPerformed(ActionEvent e1)
		{
			t1.setText("200");
			t2.setText("300");
		}
	}
	public static void main(String args[])
	{
		display obj=new display();
		obj.getdata();
		
	}
}