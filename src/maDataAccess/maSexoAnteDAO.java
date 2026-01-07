package maDataAccess;

import java.beans.Statement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import maDataAccess.maDTO.maSexoAnteDTO;

public class maSexoAnteDAO extends maSQLiteDataHelper implements IDAO<maSexoAnteDTO> {

    @Override
    public List<maSexoAnteDTO> readAll() throws Exception {
        List<maSexoAnteDTO> lst = new ArrayList<>();
        String query = " SELECT IdSexo "
                + " ,Nombre "
                + " ,Estado "
                + " ,FechaCrea "
                + " ,FechaModiFica "
                + " FROM SEXO "
                + " WHERE Estado ='A' ";
        try {
            Connection conn = openConnection(); // conectar a DB
            Statement stmt = (Statement) conn.createStatement(); // CRUD : select * ...
            ResultSet rs = ((java.sql.Statement) stmt).executeQuery(query); // ejecutar la
            while (rs.next()) {
                maSexoAnteDTO s = new maSexoAnteDTO( rs.getInt(1) // IdSexo
                                            ,rs.getString(2) // Nombre
                                            ,rs.getString(3) // Estado
                                            ,rs.getString(4) // FechaCrea
                                            ,rs.getString(5));
                lst.add(s);
            }
        } catch (SQLException e) {
            throw e; // PatException(e.getMessage(), getClass().getName(), "readALL()");
        }
        return lst;
    }

    @Override
    public boolean create(maSexoAnteDTO entity) throws Exception {
        String query = " INSERT INTO SEXO (Nombre) VALUES(?) ";
        try {
            Connection conn = openConnection(); // conectar a DB
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setString(1, entity.getNombre());
            pstmt.executeUpdate();
            return true;
        } 
        catch (SQLException e) {
            throw e; // PatException(e.getMessage(), getClass().getName(), "create()");
        }
    }

    @Override
    public maSexoAnteDTO readBy(Integer id) throws Exception {
        maSexoAnteDTO oS = new maSexoAnteDTO();
        String query = " SELECT IdSexo "
                + " ,Nombre "
                + " ,Estado "
                + " ,FechaCrea "
                + " ,FechaModiFica "
                + " FROM SEXO "
                + " WHERE Estado =  'A' AND IdSexo =  " + id.toString();
        try {
            Connection conn = openConnection(); // conectar a DB
            Statement stmt = (Statement) conn.createStatement(); // CRUD : select * ...
            ResultSet rs = ((java.sql.Statement) stmt).executeQuery(query); // ejecutar la
            while (rs.next()) {
                oS = new maSexoAnteDTO(rs.getInt(1)
                        , rs.getString(2)
                        , rs.getString(3)
                        , rs.getString(4)
                        , rs.getString(5)); 

            }
        } catch (SQLException e) {
            throw e; // PatException(e.getMessage(), getClass().getName(), "readBy()");
        }
        return oS;
    }

    @Override
    public boolean update(maSexoAnteDTO entity) throws Exception {
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        LocalDateTime now = LocalDateTime.now();
        String query = "UPDATE SEXO SET Nombre = ?, FechaModiFica = ? WHERE IdSexo = ?";
        try {
            Connection conn = openConnection();
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setString(1, entity.getNombre());
            pstmt.setString(2, dtf.format(now).toString());
            pstmt.setInt(3, entity.getIdSexo());
            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            throw e; //new PatException(e.getMessage(), getClass().getName(), "update()");
        }
    }

    @Override
    public boolean delete(Integer id) throws Exception {
        String query = "UPDATE SEXO SET Estado = ? WHERE IdSexo = ?";
        try {
            Connection conn = openConnection();
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setString(1, "x");
            pstmt.setInt(2, id);
            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            throw e; // new PatException(e.getMessage(), getClass().getName(), "delete()");
        }
    }

    @Override
    public Integer getMaxRow() throws Exception {
        String query = "SELECT COUNT(*) TotalReg FROM SEXO WHERE Estado ='A' ";
        try {
            Connection conn = openConnection(); // conectar a DB
            java.sql.Statement stmt = conn.createStatement(); // CRUD : select * ...
            ResultSet rs = stmt.executeQuery(query); // ejecutar la
            while (rs.next()) {
                return rs.getInt(1); // TotalReg
            }
        } catch (SQLException e) {
            throw e; //new PatException(e.getMessage(), getClass().getName(), "getMaxRow()");
        }
        return 0;
    }
    
}
