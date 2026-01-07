package UserInterface.Form;

public class MainForm extends javax.swing.JFrame {

 
        MenuPanel pnlMenu = new MenuPanel();
        JPanel pnlMain = new MainPanel();

        public MainForm(String titleApp) {
            customizeComponent(titleApp);
            pnlMenu.btnHome.addActionListener(e -> setPanel(new MainPanel()));
            pnlMenu.btnLogin.addActionListener(e -> setPanel(new LoginPanel()));
            pnlMenu.btnSexo.addActionListener(e -> setPanel(new SexoPanel()));
            pnlMenu.btnLocalidad.addActionListener(e -> setPanel(new MainPanel()));
            // agregar
            pnlMenu.btnTest.addActionListener(e -> { IAStyle.showMsgError("mensaje de error"); });
        }

        private void setPanel(JPanel formularioPanel) {
            Container container = getContentPane();
            container.remove(pnlMain);
            pnlMain = formularioPanel;
            container.add(pnlMain, BorderLayout.CENTER);
            revalidate();
            repaint();
        }

        private void customizeComponent(String titleApp) {
            setTitle(titleApp);
            setSize(930, 800);
            setResizable(false);
            setLocationRelativeTo(null); // Centrar en la pantalla
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            // Crear un contenedor para los dos paneles usando BorderLayout
            Container container = getContentPane();
            container.setLayout(new BorderLayout());

            // Agregar los paneles al contenedor
            container.add(pnlMenu, BorderLayout.WEST);
            container.add(pnlMain, BorderLayout.CENTER);
            setVisible(true);
        }
    
    
}
