package proyectofinal;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import com.google.auth.oauth2.GoogleCredentials;
import com.google.cloud.firestore.Firestore;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.google.firebase.cloud.FirestoreClient;
import java.io.FileInputStream;
import java.io.IOException;
public class proyectofinal extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					conectarFirebase();
					proyectofinal frame = new proyectofinal();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}public static void conectarFirebase() {
		        try {
		            FileInputStream serviceAccount = new FileInputStream("conexion.json");

		            FirebaseOptions options = new FirebaseOptions.Builder()
		                .setCredentials(GoogleCredentials.fromStream(serviceAccount))
		                .build();

		            if (FirebaseApp.getApps().isEmpty()) {
		                FirebaseApp.initializeApp(options);
		            }
		            System.out.println(">>> ¡Conexión exitosa a Firebase! <<<");

		            
		        } catch (Exception e) {
		            System.err.println("Error al conectar: " + e.getMessage());
		        }
		    }
		});
	}

	
	
	
	/**
	 * Create the frame.
	 */
	public proyectofinal() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 450, 300);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
    }
	

}
//envio final