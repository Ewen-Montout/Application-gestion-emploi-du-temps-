package modele.dao;

import java.util.List;

import modele.Mat;

public class DaoMat implements Dao<Mat> {

	@Override
	public Mat findById(String... id) {
		if (DaoTest.selectMat(id).isEmpty()) {
			return null;
		}
		return DaoTest.selectMat(id).get(0);
	}

	@Override
	public List<Mat> findAll() {
		return DaoTest.selectMat();
	}

	@Override
	public void create(Mat obj) {
		DaoTest.insertMat(obj);
	}

	@Override
	public void update(Mat obj) {
		DaoTest.updateMat(obj);
	}

	@Override
	public void delete(Mat obj) {
		DaoTest.deleteMat(obj);
	}
}
