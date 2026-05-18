package repository;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import model.BrideDress;
import model.Contract;
import model.Dish;
import model.Drink;
import model.GroomDress;
import model.OptionAmount;
import model.WeddingType;

@Mapper
public interface ContractMapper {
	List<Dish>findAllDish();
	List<Drink>findAllDrink();
	List<GroomDress>findAllGroomDress();
	List<BrideDress>findAllBrideDress();
	WeddingType findWeddingTypeByName(String weddingTypeName);
	OptionAmount findOptionAmountById(Integer optionAmountId);
	Contract findContractById(Integer contractId);
	Integer count();
	void insert(Contract contract);
	void update(Integer contractId);
}
