import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
class login extends JFrame
{
		JFrame f1;
		Label l1,l2,l3;
		TextField t1,t2;
		Button b1,b2;
		void getdata()
		{
			f1=new JFrame();
			setLayout(null);
			setTitle("Login interface");
			
			l1=new Label("Username",Label.CENTER);
			add(l1);
			l1.setBounds(100,200,100,70);
			l1.setBackground(Color.red);
			l1.setForeground(Color.white);
			
			t1=new TextField();
			add(t1);
			t1.setBounds(400,200,100,70);
			t1.setBackground(Color.black);
			t1.setForeground(Color.white);

			l2=new Label("Password",Label.CENTER);
			add(l2);
			l2.setBounds(100,400,100,70);
			l2.setBackground(Color.red);
			l2.setForeground(Color.white);
			
			t2=new TextField();
			add(t2);
			t2.setBounds(400,400,100,70);
			t2.setBackground(Color.black);
			t2.setForeground(Color.white);

			b1=new Button("Clear");
			add(b1);
			b1.setBounds(100,600,100,70);
			b1.setBackground(Color.red);
			b1.setForeground(Color.white);
			
			b2=new Button("Login");
			add(b2);
			b2.setBounds(400,600,100,70);
			b2.setBackground(Color.red);
			b2.setForeground(Color.white);

			l3=new Label("");
			add(l3);
			l3.setBounds(100,700,100,70);
			l3.setBackground(Color.red);
			l3.setForeground(Color.white);			

			b2.addActionListener(new data());
			b1.addActionListener(new clear());	
			setVisible(true);
			setSize(800,900);
			setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
			
			
		}

class data implements ActionListener
{
	public void actionPerformed(ActionEvent e1)
	{
		String name=t1.getText();
		String pass=t2.getText();
		if(name.equals("Dev") && pass.equals("1234"))
		{
			l3.setText("Password Ok");
			
		}
		else
		{
			l3.setText("Wrong Password Try Again");
			JOptionPane.showMessageDialog(null,"Wrong Password");
		}
	}
}
class clear implements ActionListener
{
	public void actionPerformed(ActionEvent e2)
	{
		t1.setText("");
		t2.setText("");
		l3.setText("");
	}
}

		public static void main(String args[])
		{
			login obj=new login();
			obj.getdata();
		}
}