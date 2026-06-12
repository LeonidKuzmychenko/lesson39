package lk.tech.model;

import lombok.*;

@ToString
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Subscription {

    @EqualsAndHashCode.Include
    private Long id;

    private Long chatId;
    private String name;
    private String imageUrl;
    private Long price;
}
