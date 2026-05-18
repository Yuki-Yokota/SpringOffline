package common;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import model.Customer;
import model.User;
import model.Venue;
import model.Wedding;
import model.WeddingDTO;
import repository.CustomerMapper;
import repository.UserMapper;
import repository.VenueMapper;
import repository.WeddingMapper;

@Component
public class WeddingFunction implements ThrowExcepFunction<Wedding,WeddingDTO>{
	
	@Autowired
	public WeddingMapper wedMapper;
	
	@Autowired
	public VenueMapper venMapper;
	
	@Autowired
	public CustomerMapper cusMapper;
	
	@Autowired
	public UserMapper userMapper;

	@Override
	public WeddingDTO apply(Wedding wed) throws ApplicationException {
		WeddingDTO wedDto = new WeddingDTO();
		wedDto.setWeddingId(wed.getWeddingId());
		Integer customerId = wed.getCustomerId();
		Integer venueId = wed.getVenueId();
		Venue venue = venMapper.findById(venueId);
		wedDto.setVenueName(venue.getVenueName());
		Customer customer = cusMapper.findByCustomerId(customerId);
		wedDto.setGroomName(customer.getGroomName());
		wedDto.setBrideName(customer.getBrideName());
		User userTemp = userMapper.findById(customer.getUserId());
		wedDto.setPlannerName(userTemp.getUserName());
		wedDto.setWeddingDate(wed.getWeddingDate()!=null ? wed.getWeddingDate().toString() : "");
		return wedDto;
	}
}
