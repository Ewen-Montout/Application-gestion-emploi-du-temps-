package modele.dao;

import java.util.List;
import modele.Creneau;

public class DaoCreneau implements Dao<Creneau> {

	@Override
	public Creneau findById(String... id) {
		if (DaoTest.selectCreneau(id).isEmpty()) {
			return null;
		}
		return DaoTest.selectCreneau(id).get(0);
	}

	@Override
	public List<Creneau> findAll() {
		return DaoTest.selectCreneau();
	}

	@Override
	public void create(Creneau obj) {
		DaoTest.insertCreneau(obj);
	}

	@Override
	public void update(Creneau obj) {
		DaoTest.updateCreneau(obj);
	}

	@Override
	public void delete(Creneau obj) {
		DaoTest.deleteCreneau(obj);
	}
}
