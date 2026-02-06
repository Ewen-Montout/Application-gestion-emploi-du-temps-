package modele.dao;

import java.util.List;

import modele.Groupe;

public class DaoGroupe implements Dao<Groupe> {

	@Override
	public Groupe findById(String... id) {
		if (DaoTest.selectGroupe(id).isEmpty()) {
			return null;
		}
		return DaoTest.selectGroupe(id).get(0);
	}

	@Override
	public List<Groupe> findAll() {
		return DaoTest.selectGroupe();
	}

	@Override
	public void create(Groupe obj) {
		DaoTest.insertGroupe(obj);
	}

	@Override
	public void update(Groupe obj) {
		DaoTest.updateGoupe(obj);
	}

	@Override
	public void delete(Groupe obj) {
		DaoTest.deleteGroupe(obj);
	}
}
