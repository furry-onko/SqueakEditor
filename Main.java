import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Main {
	static String opened_file;

	static final Color CLR_BLACK = new Color(0x00, 0x00, 0x00);
	static final Color CLR_LIGHTGRAY = new Color(0xF0, 0xF0, 0xF0);
	static final Color CLR_DARKGRAY = new Color(0x50, 0x50, 0x50);

	static String mode = "VISUAL";

	static JFrame window;

	public static void main(String[] argv) {
		window = new JFrame("Squeak Editor v1.0");
		window.setLayout(new BorderLayout());
		window.setBackground(CLR_BLACK);
		window.setForeground(CLR_DARKGRAY);
		window.setSize(1280, 720);
		window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		window.requestFocusInWindow();

		drawTopBar();

		window.repaint();
		window.setVisible(true);
	}

	static void drawTopBar() {
		JPanel topBarContainer = new JPanel(new BorderLayout());
		topBarContainer.setBackground(CLR_BLACK);

		JMenuBar topBar = new JMenuBar();
		topBar.setForeground(CLR_LIGHTGRAY);
		topBar.setBackground(CLR_DARKGRAY);
		topBar.setBorder(null);

		topBar.add(drawTopBarOption("File", new String[] {"New", "Open", "Save", "Save As"}));
		topBar.add(Box.createHorizontalStrut(10));

		topBar.add(drawTopBarOption("Edit", new String[] {"Cut", "Copy", "Paste", "Undo", "Redo"}));
		topBar.add(Box.createHorizontalStrut(10));
		
		topBar.add(drawTopBarOption("Preferences", new String[] {"Settings", "Themes"}));
		topBar.add(Box.createHorizontalStrut(10));
		
		topBar.add(drawTopBarOption("Help", new String[] {"About", "Documentation"}));
		topBar.add(Box.createHorizontalStrut(10));

		JLabel modeDisplay = new JLabel("<html><nobr><font color='#FFFFFF'>Current mode: </font><font color='#FBBB16'>VISUAL</font></nobr></html>");
		
		window.addKeyListener(new KeyAdapter() {
			@Override
			public void keyPressed(KeyEvent e) {
				int code = e.getKeyCode();

				if (code == 27) {
					if (mode.equals("VISUAL"))
						mode = "INSERT";
					else if (mode.equals("INSERT"))
						mode = "REPLACE";
					else
						mode = "VISUAL";
				}

				updateMode(modeDisplay);
			}
		});

		topBar.add(modeDisplay, BorderLayout.CENTER);
		topBarContainer.add(topBar, BorderLayout.CENTER);
		window.add(topBarContainer, BorderLayout.NORTH);

	}

	static void updateMode(JLabel modeDisplay) {
		switch (mode) {
			case "VISUAL" -> modeDisplay.setText("<html><nobr><font color='#FFFFFF'>Current mode: </font><font color='#FBBB16'>VISUAL</font></nobr></html>");

			case "INSERT" -> modeDisplay.setText("<html><nobr><font color='#FFFFFF'>Current mode: </font><font color='#7FF770'>INSERT</font></nobr></html>");

			case "REPLACE" -> modeDisplay.setText("<html><nobr><font color='#FFFFFF'>Current mode: </font><font color='#A4B8FC'>REPLACE</font></nobr></html>");

			default -> modeDisplay.setText("<html><nobr><font color='#FFFFFF'>Current mode: </font><font color='#FF0000'>UNKNOWN</font></nobr></html>");
		}
	}

	static JMenu drawTopBarOption(String display_name, String[] options) {
		JMenu fileOption = new JMenu(display_name);
		fileOption.setForeground(CLR_LIGHTGRAY);
		fileOption.setBackground(CLR_DARKGRAY);
		fileOption.setBorder(null);
		fileOption.setFont(new Font("Cantarell", Font.PLAIN, 20));

		for (String element : options) {
			JMenuItem item = new JMenuItem(element);
			item.setForeground(CLR_LIGHTGRAY);
			item.setBackground(CLR_DARKGRAY);
			item.setBorder(null);
			item.setFont(new Font("Cantarell", Font.PLAIN, 20));

			item.addActionListener(e -> {
				if (element.equals("About")) {
					String[][] about_texts = {
						{"Version: 1.0", "By: Onko Aikuu (@furry_onko)", "©2025 Onko's codeshop"},
						{"Telegram/Instagram DM/Messenger: @furry_onko", "Mail: cute.neko.boy.uwu@gmail.com", "GitHub: https://github.com/furry-onko"}
					};

					JFrame aboutWindow = new JFrame("About");
					aboutWindow.setSize(600, 350);
					aboutWindow.setLayout(new BorderLayout());
					
					JPanel aboutWindowContent = new JPanel();
					aboutWindowContent.setLayout(new BoxLayout(aboutWindowContent, BoxLayout.Y_AXIS));

					JLabel aboutTitle_1 = new JLabel("<html><nobr><strong>Squeak Editor</strong></nobr></html>");
					aboutTitle_1.setFont(new Font("Cantarell", Font.PLAIN, 35));
					aboutWindowContent.add(aboutTitle_1, BorderLayout.NORTH);
					aboutWindowContent.add(Box.createVerticalStrut(5));

					for (String line : about_texts[0]) {
						JLabel textline = new JLabel("<html><nobr><strong>"+line+"</strong></nobr></html>");
						textline.setFont(new Font("Cantarell", Font.PLAIN, 15));
						aboutWindowContent.add(textline, BorderLayout.NORTH);
					}

					aboutWindowContent.add(Box.createVerticalStrut(15));


					JLabel aboutTitle_2 = new JLabel("<html><nobr><strong>Contact</strong></nobr></html>");
					aboutTitle_2.setFont(new Font("Cantarell", Font.PLAIN, 25));
					aboutWindowContent.add(aboutTitle_2, BorderLayout.NORTH);
					aboutWindowContent.add(Box.createVerticalStrut(5));


					for (String line : about_texts[1]) {
						JLabel textline = new JLabel("<html><nobr><strong>"+line+"</strong></nobr></html>");
						textline.setFont(new Font("Cantarell", Font.PLAIN, 15));
						aboutWindowContent.add(textline, BorderLayout.NORTH);
					}

					aboutWindow.add(aboutWindowContent, BorderLayout.CENTER);
					aboutWindow.setResizable(false);
					aboutWindow.setVisible(true);
				}
			});

			fileOption.add(item);
		}
		return fileOption;
	}
}