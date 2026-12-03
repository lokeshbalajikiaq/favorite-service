package in.balu.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FavouriteDto {

    private Integer userId;

    private Long productId;

    private UserDto userDto;
}
