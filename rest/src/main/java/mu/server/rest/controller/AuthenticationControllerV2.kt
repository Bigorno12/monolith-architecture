package mu.server.rest.controller

import mu.server.service.KeycloakService
import mu.server.service.dto.user.UserRequest
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.validation.annotation.Validated
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping(version = "2.0", value = ["/api/auth"], produces = ["application/json"])
class AuthenticationControllerV2(
    private val keycloakService: KeycloakService,
) {
    @PostMapping(version = "2.0", value = ["/register"], produces = ["application/json"])
    fun register(
        @Validated @RequestBody userRequest: UserRequest,
    ): ResponseEntity<Void> {
        keycloakService.register(userRequest)
        return ResponseEntity.status(HttpStatus.CREATED).build()
    }
}
