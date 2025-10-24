import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class DoNotLogofUI{

	public DoNotLogofUI() {
		JFrame f = new JFrame("SPIサボりシステム");
		JPanel pan1 = new JPanel();	
		JButton btn1 = new JButton("実行");	
		JButton btn2 = new JButton("停止");	
		JLabel label1 = new JLabel("<html>" + "実行ボタンを押したら<br>サボりモードが始まります。" + "</html>", JLabel.CENTER); 
		
		f.add(pan1);	//panel生成
		label1.setVerticalAlignment(JLabel.CENTER);
		label1.setHorizontalAlignment(JLabel.CENTER);

		pan1.add(btn1);	//btn1実行
		pan1.add(btn2); //btn2取消
		pan1.add(label1);
		
		DoNotLogoff logoff = new  DoNotLogoff();
		
		// 実行ボタン
		btn1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Thread thread = new Thread(logoff);
				thread.start();
				btn1.setEnabled(false);
				label1.setText("<html>" + "サボりモード中です。"+ "</html>");
				label1.setForeground(Color.RED);
			}
		});
		// 取消ボタン
		btn2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				logoff.stop();
				btn1.setEnabled(true);
				label1.setForeground(Color.BLACK);
				label1.setText("<html>" + "実行ボタンを押したら<br>サボりモードが始まります。" + "</html>");
			}
		});
		f.setVisible(true);
		f.setSize(270, 180);
		f.setResizable(false);
		f.setLocationRelativeTo(null);
		f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	
	}
}
