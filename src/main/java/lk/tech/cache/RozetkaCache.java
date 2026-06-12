package lk.tech.cache;

import lombok.Getter;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Getter
@Component
public class RozetkaCache {

    private final Map<Long, String> actions;

    public RozetkaCache() {
        this.actions = new HashMap<>();
    }
}
