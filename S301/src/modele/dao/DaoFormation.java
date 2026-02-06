package modele.dao;

import java.util.List;

import modele.Formation;

public class DaoFormation implements Dao<Formation> {

	@Override
	public Formation findById(String... id) {
		if (DaoTest.selectFormation(id).isEmpty()) {
			return null;
		}
		return DaoTest.selectFormation(id).get(0);
	}

	@Override
	public List<Formation> findAll() {
		return DaoTest.selectFormation();
	}

	@Override
	public void create(Formation obj) {
		DaoTest.insertFormation(obj);
	}

	@Override
	public void update(Formation obj) {
		DaoTest.updateFormation(obj);
	}

	@Override
	public void delete(Formation obj) {
		DaoTest.deleteFormation(obj);
	}
}
