package in.balu.controller;

import in.balu.dto.FavouriteDto;
import in.balu.service.FavouriteService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/favourites")
@Slf4j
public class FavouriteController {

    @Autowired
    private FavouriteService favouriteService;

    @PostMapping("/user/{userId}")
    public FavouriteDto addProductToWishlist(@PathVariable Integer userId, @RequestParam Long productId) {

        log.info("FavouriteController addProductToWishlist");

        return favouriteService.addProductToWishList(userId, productId);
    }

    @DeleteMapping("/{userId}/{productId}")
    public ResponseEntity<Void> removeProductFromWishlist(
            @PathVariable Integer userId,
            @PathVariable Long productId) {

        log.info("Favourite Controller removeProductFromWishList");
        favouriteService.removeProductFromWishList(userId, productId);

        return ResponseEntity.noContent().build();

    }



}
