package sprint;

import java.util.List;
import java.util.stream.Collectors;

public class EmailDomainExtractor {
    public List<String> extractDomains(List<String> emails) {

        return emails.stream()
            //Leave only right emails
            .filter(this::isValidEmail)
            //Separate domein part (after @) and toLowerCase
            .map(email -> {
                String domain = email.substring(email.indexOf('@') + 1);
                return domain.toLowerCase();
            })
            //remove duplicate
            .distinct()
            //collect finall string array
            .collect(Collectors.toList());
    }

    //Helper method / check is email validate
    private boolean isValidEmail(String email) {
        if (email == null || email.isEmpty()) {
            return false;
        }
        //What is first '@' index
        int firstAt = email.indexOf('@');
        //What is last '@' index
        int lastAt = email.lastIndexOf('@');

        //Thats there is '@' and that there is only one '@'
        boolean hasSingleAt = (firstAt != -1) && (firstAt == lastAt);
        //First '@' need to be bigger then 0 and that last @ need to be email legnth -1 / so that its not the last on
        boolean hasParts = firstAt > 0 && lastAt < email.length() -1;

        return hasSingleAt && hasParts;
    }
}
