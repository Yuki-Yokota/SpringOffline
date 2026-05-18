package service;

import java.util.List;

import model.Contract;

public interface ContractService {

	List<String> getVenueNameList();

	List<Integer> getDishAmountList();

	List<Integer> getDrinkAmountList();

	List<Integer> getGroomDressAmountList();

	List<Integer> getBrideDressAmountList();

	Contract registerContract(Contract data, String customerId);

	List<String> getWeddingTypeList(String id);

	void checkContract(String venueName);

	void contract(String id);

	byte[] convertToPDF(String id,String funcName);

}
