package modele.dao;

import java.util.List;

import modele.Statut;

public class DaoStatut implements Dao<Statut> {

	@Override
	public Statut findById(String... id) {
		if (DaoTest.selectStatut(id).isEmpty()) {
			return null;
		}
		return DaoTest.selectStatut(id).get(0);
	}

	@Override
	public List<Statut> findAll() {
		return DaoTest.selectStatut();
	}

	@Override
	public void create(Statut obj) {
		DaoTest.insertStatut(obj);
	}

	@Override
	public void update(Statut obj) {
		DaoTest.updateStatut(obj);
	}

	@Override
	public void delete(Statut obj) {
		DaoTest.deleteStatut(obj);
	}
}
