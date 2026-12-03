package in.balu.service;
import in.balu.dto.FavouriteDto;
import in.balu.dto.UserDto;
import in.balu.exception.ResourceNotFoundException;
import in.balu.feignclients.ProductFeignClient;
import in.balu.feignclients.UserFeignClient;
import in.balu.model.Favourite;
import in.balu.repository.FavouriteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class FavouriteService {

    @Autowired
    private FavouriteRepository favouriteRepository;

    @Autowired
    private ProductFeignClient productFeignClient;

    @Autowired
    private UserFeignClient userFeignClient;

    public FavouriteDto addProductToWishList(Integer userId, Long productId) {

        // Check Product Exists or Not
        // Check User Exists or Not

        boolean productExists = productFeignClient.isProductExists(productId);

        UserDto userDto = userFeignClient.findById(userId);

        if(userDto == null) {
            throw new ResourceNotFoundException("User Not Found in DB");
        }

        if(!productExists) {
            throw new ResourceNotFoundException("Product Not Exists");
        }

        Favourite favourite = favouriteRepository.findByUserIdAndProductId(userId, productId)
                .orElse(new Favourite());

        favourite.setUserId(userDto.getUserId().longValue());
        favourite.setProductId(productId);

        favouriteRepository.save(favourite);
        
        var response = mapToDto(favourite);

        response.setUserDto(userDto);

        return response;

    }

    public void removeProductFromWishList(Integer userId, Long productId) {

        Favourite dbFavorite = favouriteRepository.findByUserIdAndProductId(userId, productId)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found in wishlist"));

        favouriteRepository.delete(dbFavorite);
    }

    private FavouriteDto mapToDto(Favourite favourite) {

        FavouriteDto favouriteDto = new FavouriteDto();

        favouriteDto.setProductId(favourite.getProductId());
        favouriteDto.setUserId(favourite.getUserId().intValue());

        return favouriteDto;

    }

}
