package modele.dao;

import java.util.List;

import modele.Enseignant;

public class DaoEnseignant implements Dao<Enseignant> {

	@Override
	public Enseignant findById(String... id) {
		if (DaoTest.selectEnseignant(id).isEmpty()) {
			return null;
		}
		return DaoTest.selectEnseignant(id).get(0);
	}

	@Override
	public List<Enseignant> findAll() {
		return DaoTest.selectEnseignant();
	}

	@Override
	public void create(Enseignant obj) {
		DaoTest.insertEnseignant(obj);
	}

	@Override
	public void update(Enseignant obj) {
		DaoTest.updateEnseignant(obj);
	}

	@Override
	public void delete(Enseignant obj) {
		DaoTest.deleteEnseignant(obj);
	}
}
