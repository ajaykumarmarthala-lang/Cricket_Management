package com.library;

import com.cricketer.Cricket;

public interface CricketerService {

	void createCricketer(Cricket cricket);
	void updateCricketer(int jersyNo,String CricketerName,String dob,double country,String style);
	void deleteCricketer(int jersyNo);
	void FindByJersyNo(int jersyNo);
	void FindAllCricketers();
}
