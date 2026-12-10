package workshop.task_2_1;

import java.util.List;
import java.util.stream.Collectors;

public class DeveloperService {

    public static List<String> getLanguages(List<Developer> team) {
        return team.stream()
                .flatMap(dev -> dev.getLanguages().stream())
                .distinct()
                .collect(Collectors.toList());
    }
}
