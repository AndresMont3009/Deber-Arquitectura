import java.util.concurrent.ForkJoinPool;

import maDataAccess.maSexoAnteDAO;
import maDataAccess.maDTO.maSexoAnteDTO;

public class App {
    public static void main(String[] args) throws Exception {
        try {
            maSexoAnteDAO sexoDAO = new maSexoAnteDAO();
            for (maSexoAnteDTO s : sexoDAO.readAll()) {
                System.out.println(s.toString());
            }
        } catch (Exception e) {
            System.out.println(e.toString());
        }
    }
}
