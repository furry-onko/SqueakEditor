import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.*;

@SuppressWarnings("ConvertToStringSwitch")

public class Main {
	static final Color CLR_BLACK = new Color(0x00, 0x00, 0x00);
	static final Color CLR_LIGHTGRAY = new Color(0xF0, 0xF0, 0xF0);
	static final Color CLR_DARKGRAY = new Color(0x50, 0x50, 0x50);
	static final Color CLR_WHITE = new Color(0xFF, 0xFF, 0xFF);

	static String mode = "VISUAL";

	static JFrame window;

	static JButton newTabButton;

	static JPanel topBarContainer;
	static JPanel tabPanel;

	static ArrayList<JPanel> tabList = new ArrayList<>();
	static int selected_tab;

	public static void main(String[] argv) {
		window = new JFrame("Squeak Editor v1.0");
		window.setLayout(new BorderLayout());
		window.setSize(1280, 720);
		window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

		drawTopBar();
		window.requestFocusInWindow();
		drawTabsBar();

		window.repaint();
		window.setVisible(true);
	}

	static void drawTopBar() {
		topBarContainer = new JPanel();
		topBarContainer.setLayout(new BoxLayout(topBarContainer, BoxLayout.Y_AXIS));
		topBarContainer.setBackground(CLR_DARKGRAY);

		JMenuBar topBar = new JMenuBar();
		topBar.setForeground(CLR_LIGHTGRAY);
		topBar.setBackground(CLR_DARKGRAY);
		topBar.setBorder(null);

		topBar.add(drawTopBarOption("File", new String[] {"New", "Open", "Save", "Save As", "Close All Tabs", "Exit"}));
		topBar.add(Box.createHorizontalStrut(10));

		topBar.add(drawTopBarOption("Edit", new String[] {"Cut", "Copy", "Paste", "Undo", "Redo"}));
		topBar.add(Box.createHorizontalStrut(10));
		
		topBar.add(drawTopBarOption("Preferences", new String[] {"Settings", "Themes"}));
		topBar.add(Box.createHorizontalStrut(10));
		
		topBar.add(drawTopBarOption("Help", new String[] {"About", "Documentation"}));
		topBar.add(Box.createHorizontalStrut(10));

		JLabel modeDisplay = new JLabel("<html><nobr><font color='#FFFFFF'>Current mode: </font><font color='#FBBB16'>VISUAL</font></nobr></html>");
		
		JRootPane root = window.getRootPane();
		root.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).
			put(KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0), "toggleMode");
		
		root.getActionMap().
			put("toggleMode", new AbstractAction() {
			@Override
			public void actionPerformed(ActionEvent e) {
				if (mode.equals("VISUAL"))
					mode = "INSERT";
				else if (mode.equals("INSERT"))
					mode = "REPLACE";
				else
					mode = "VISUAL";

				updateMode(modeDisplay);
			}
		});

		topBar.add(modeDisplay);
		topBarContainer.add(topBar);
		window.add(topBarContainer, BorderLayout.NORTH);

	}

	static void updateMode(JLabel modeDisplay) {
		switch (mode) {
			case "VISUAL":
				modeDisplay.setText("<html><nobr><font color='#FFFFFF'>Current mode: </font><font color='#FBBB16'>VISUAL</font></nobr></html>");
				break;

			case "INSERT":
				modeDisplay.setText("<html><nobr><font color='#FFFFFF'>Current mode: </font><font color='#7FF770'>INSERT</font></nobr></html>");
				break;

			case "REPLACE":
				modeDisplay.setText("<html><nobr><font color='#FFFFFF'>Current mode: </font><font color='#A4B8FC'>REPLACE</font></nobr></html>");
				break;

			default:
				modeDisplay.setText("<html><nobr><font color='#FFFFFF'>Current mode: </font><font color='#FF0000'>UNKNOWN</font></nobr></html>");
				break;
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
				if (element.equals("New")) {
					JPanel tab = addTab("Untitled " + (tabList.size() +1));
					tabList.add(tab);

					tabPanel.add(tab, tabPanel.getComponentCount() -1);
					tabPanel.revalidate();
					tabPanel.repaint();

					SwingUtilities.invokeLater(() -> {
						JScrollBar hBar = ((JScrollPane) tabPanel.getParent().getParent()).getHorizontalScrollBar();
						hBar.setValue(hBar.getMaximum());
					});
				}

				else if (element.equals("Close All Tabs")) {
					for (JPanel tab : tabList) {
						tabPanel.remove(tab);
					}
					tabList = new ArrayList<>();

					tabPanel.revalidate();
					tabPanel.repaint();
				}

				else if (element.equals("Exit")) {
					int exit_confirm = JOptionPane.showConfirmDialog (
						null,
						"Are you sure you want to quit?",
						"Exitting",
						JOptionPane.YES_NO_OPTION,
						JOptionPane.QUESTION_MESSAGE
					);

					if (exit_confirm == JOptionPane.YES_OPTION)
						System.exit(0);
				}
				
				else if (element.equals("About")) {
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

	static void drawTabsBar() {
		tabPanel = new JPanel();
		tabPanel.setLayout(new BoxLayout(tabPanel, BoxLayout.X_AXIS));
		tabPanel.setBackground(CLR_DARKGRAY);

		newTabButton = createNewTabButton();
		tabPanel.add(newTabButton);

		JScrollPane scrollPane = new JScrollPane (tabPanel,
			JScrollPane.VERTICAL_SCROLLBAR_NEVER,
			JScrollPane.HORIZONTAL_SCROLLBAR_NEVER
		);

		scrollPane.setBorder(null);
		scrollPane.getHorizontalScrollBar().setUnitIncrement(20);
		scrollPane.getHorizontalScrollBar().setPreferredSize(new Dimension(0, 0));
		scrollPane.getHorizontalScrollBar().setOpaque(false);
		scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);

		topBarContainer.add(scrollPane);
	}

	static JButton createNewTabButton() {
		newTabButton = new JButton("+");
		newTabButton.setToolTipText("New Tab");
		newTabButton.setBorder(null);
		newTabButton.setBackground(CLR_DARKGRAY);
		newTabButton.setForeground(CLR_LIGHTGRAY);
		newTabButton.setFont(new Font("Cantarell", Font.PLAIN, 24));

		newTabButton.addActionListener(e -> {
			JPanel tab = addTab("Untitled " + (tabList.size() +1));
			tabList.add(tab);

			tabPanel.add(tab, tabPanel.getComponentCount() -1);
			tabPanel.revalidate();
			tabPanel.repaint();

			SwingUtilities.invokeLater(() -> {
				JScrollBar hBar = ((JScrollPane) tabPanel.getParent().getParent()).getHorizontalScrollBar();
				hBar.setValue(hBar.getMaximum());
			});
		});

		return newTabButton;
	}

	static JPanel addTab(String title) {
		JPanel tab = new JPanel();
		tab.setLayout(new BoxLayout(tab, BoxLayout.X_AXIS));
		tab.setAlignmentY(Component.CENTER_ALIGNMENT);

		tab.setBackground(CLR_DARKGRAY);
		tab.setForeground(CLR_WHITE);
		tab.setMinimumSize(new Dimension(0, 30));
		tab.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
		tab.setPreferredSize(new Dimension(0, 30));

		JLabel tabTitle = new JLabel(title);
		tabTitle.setAlignmentY(Component.CENTER_ALIGNMENT);
		tabTitle.setFont(new Font("Cantarell", Font.PLAIN, 24));
		tabTitle.setForeground(CLR_WHITE);
		JButton closeTabButton = new JButton("\u00D7");
		closeTabButton.setAlignmentY(Component.CENTER_ALIGNMENT);
		closeTabButton.setToolTipText("Close Tab");
		closeTabButton.setBorder(null);
		closeTabButton.setBackground(CLR_DARKGRAY);
		closeTabButton.setForeground(CLR_WHITE);
		closeTabButton.setFont(new Font("Cantarell", Font.PLAIN, 24));

		closeTabButton.addActionListener(e -> {
			tabList.remove(tab);
			tabPanel.remove(tab);
			tabPanel.revalidate();
			tabPanel.repaint();
		});

		tab.add(tabTitle);
		tab.add(Box.createHorizontalStrut(5));
		tab.add(closeTabButton);

		FontMetrics fm = tabTitle.getFontMetrics(tabTitle.getFont());
		int text_width = fm.stringWidth(title);
		int button_width = 35;
		int padding = 20;
		int total_width = text_width + button_width + padding;

		tab.setPreferredSize(new Dimension(total_width, 30));
		tab.setMaximumSize(new Dimension(total_width, 30));

		return tab;
	}
}