package modele.dao;

import java.util.List;

import modele.Salle;

public class DaoSalle implements Dao<Salle> {

	@Override
	public Salle findById(String... id) {
		if (DaoTest.selectSalle(id).isEmpty()) {
			return null;
		}
		return DaoTest.selectSalle(id).get(0);
	}

	@Override
	public List<Salle> findAll() {
		return DaoTest.selectSalle();
	}

	@Override
	public void create(Salle obj) {
		DaoTest.insertSalle(obj);
	}

	@Override
	public void update(Salle obj) {
		DaoTest.updateSalle(obj);
	}

	@Override
	public void delete(Salle obj) {
		DaoTest.deleteSalle(obj);
	}
}
