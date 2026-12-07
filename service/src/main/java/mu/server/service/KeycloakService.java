package mu.server.service;

import mu.server.service.dto.user.UserRequest;

public interface KeycloakService {

    void register(UserRequest userRequest);
}
