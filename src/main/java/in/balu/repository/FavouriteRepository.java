package in.balu.repository;
import in.balu.model.Favourite;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface FavouriteRepository extends JpaRepository<Favourite, Long> {

    Optional<Favourite> findByUserIdAndProductId(Integer userId, Long productId);

}