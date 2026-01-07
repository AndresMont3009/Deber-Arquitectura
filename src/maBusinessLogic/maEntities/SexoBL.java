package maBusinessLogic.maEntities;

public class SexoBL {

	private SexoDTO sexo;
	private SexoDAO sDAO = new SexoDAO();

	public SexoBL(){}

	public List<SexoDTO> getALL() throws Exception{
		return sDAO.readALL();
	}

	public SexoDTO getByIdSexo(int idSexo) throws Exception{
		sexo = sDAO.readBy(idSexo);
		return sexo;
	}

	public boolean create(SexoDTO sexoDTO) throws Exception{
		return sDAO.create(sexoDTO);
	}

	public boolean update(SexoDTO sexoDTO) throws Exception{
		return sDAO.update(sexoDTO);
	}

	public boolean delete(int idSexo) throws Exception{
		return sDAO.delete(idSexo);
	}

	public Integer getMaxRow() throws Exception{
		return sDAO.getRowCount();
	}
    
}
