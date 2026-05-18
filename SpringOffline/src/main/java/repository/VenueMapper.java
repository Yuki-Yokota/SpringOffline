package repository;
import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import model.Venue;
import model.WeddingType;

@Mapper
public interface VenueMapper {
	List<Venue> findAllVenue();
	Venue findById(Integer venueId);
	Venue findByName(String venueName);
	List<WeddingType> findAllWeddingType(String venueName);
}
