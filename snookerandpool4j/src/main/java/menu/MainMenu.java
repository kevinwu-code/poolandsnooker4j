package menu;

import java.awt.EventQueue;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.File;
import java.net.URL;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

public class MainMenu extends JFrame {

	private static final long serialVersionUID = 1L;
	private static final int X_SIZE = 1000;
	private static final int Y_SIZE = 885;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					MainMenu frame = new MainMenu();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public MainMenu() {
		setDefaultCloseOperation(
				JFrame.EXIT_ON_CLOSE);
		setTitle("Pool & Snooker 4J");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setSize(X_SIZE, Y_SIZE);
		setLocationRelativeTo(null);
		setResizable(false);

		AnimatedBackground contentPane = new AnimatedBackground();
		contentPane.setLayout(new BorderLayout());
		contentPane.setBorder(new EmptyBorder(32, 48, 36, 48));
		setContentPane(contentPane);

		JPanel center = new JPanel(new GridBagLayout());
		center.setOpaque(false);
		GridBagConstraints constraints = new GridBagConstraints();
		constraints.gridx = 0;
		constraints.insets = new Insets(12, 0, 12, 0);

		JLabel logo = new JLabel(loadLogo());
		constraints.gridy = 0;
		center.add(logo, constraints);

		JLabel title = new JLabel("POOL & SNOOKER", SwingConstants.CENTER);
		title.setForeground(new Color(244, 236, 211));
		title.setFont(new Font(Font.SERIF, Font.BOLD, 38));
		constraints.gridy = 1;
		center.add(title, constraints);

		JLabel subtitle = new JLabel("THE CLASSIC TABLE GAME", SwingConstants.CENTER);
		subtitle.setForeground(new Color(169, 185, 166));
		subtitle.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 14));
		constraints.gridy = 2;
		center.add(subtitle, constraints);

		JButton playButton = new JButton("PLAY POOL");
		styleButton(playButton, true);
		playButton.addActionListener(event -> {
			setVisible(false);
			try {
				new snooker4j.PoolGame();
				dispose();
			} catch (RuntimeException exception) {
				setVisible(true);
				throw exception;
			}
		});
		constraints.gridy = 3;
		constraints.insets = new Insets(38, 0, 10, 0);
		center.add(playButton, constraints);

		JButton exitButton = new JButton("EXIT");
		styleButton(exitButton, false);
		exitButton.addActionListener(event -> dispose());
		constraints.gridy = 4;
		constraints.insets = new Insets(10, 0, 12, 0);
		center.add(exitButton, constraints);
		contentPane.add(center, BorderLayout.CENTER);

		JLabel footer = new JLabel("A POOL & SNOOKER 4J GAME", SwingConstants.CENTER);
		footer.setForeground(new Color(126, 145, 132));
		footer.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 11));
		contentPane.add(footer, BorderLayout.SOUTH);
	}

	private static ImageIcon loadLogo() {
		URL resource = MainMenu.class.getResource("/Pool-and-Snooker.png");
		if (resource != null) {
			return new ImageIcon(resource);
		}
		File image = new File("images/Pool-and-Snooker.png");
		if (image.isFile()) {
			return new ImageIcon(image.getAbsolutePath());
		}
		return new ImageIcon(new BufferedImage(1, 1, BufferedImage.TYPE_INT_ARGB));
	}

	private static void styleButton(JButton button, boolean primary) {
		button.setPreferredSize(new Dimension(260, 54));
		button.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 15));
		button.setForeground(primary ? new Color(18, 28, 25) : new Color(229, 235, 222));
		button.setBackground(primary ? new Color(199, 166, 91) : new Color(40, 57, 49));
		button.setFocusPainted(false);
		button.setBorderPainted(false);
		button.setOpaque(true);
	}

	private static final class AnimatedBackground extends JPanel {
		private static final long serialVersionUID = 1L;
		private final ImageIcon background = loadBackground();

		private AnimatedBackground() {
			setOpaque(true);
		}

		@Override
		protected void paintComponent(Graphics graphics) {
			super.paintComponent(graphics);
			if (background.getIconWidth() > 1) {
				int imageWidth = background.getIconWidth();
				int imageHeight = background.getIconHeight();
				double scale = Math.max((double) getWidth() / imageWidth, (double) getHeight() / imageHeight);
				int drawWidth = (int) (imageWidth * scale);
				int drawHeight = (int) (imageHeight * scale);
				graphics.drawImage(background.getImage(), (getWidth() - drawWidth) / 2,
						(getHeight() - drawHeight) / 2, drawWidth, drawHeight, this);
			}
			graphics.setColor(new Color(8, 20, 15, 150));
			graphics.fillRect(0, 0, getWidth(), getHeight());
		}
	}

	private static ImageIcon loadBackground() {
		URL resource = MainMenu.class.getResource("/images/menu-pool-table.jpg");
		if (resource != null) {
			return new ImageIcon(resource);
		}
		File image = new File("images/menu-pool-table.jpg");
		return image.isFile() ? new ImageIcon(image.getAbsolutePath())
				: new ImageIcon(new BufferedImage(1, 1, BufferedImage.TYPE_INT_ARGB));
	}

}
