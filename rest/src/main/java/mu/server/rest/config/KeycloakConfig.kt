package mu.server.rest.config

import mu.server.rest.config.properties.ApiConfiguration
import org.jboss.resteasy.client.jaxrs.ResteasyClientBuilder
import org.keycloak.OAuth2Constants
import org.keycloak.admin.client.Keycloak
import org.keycloak.admin.client.KeycloakBuilder
import org.keycloak.admin.client.resource.RealmResource
import org.keycloak.admin.client.resource.UsersResource
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import java.util.concurrent.TimeUnit.SECONDS

@Configuration
class KeycloakConfig(val apiConfiguration: ApiConfiguration) {
    @Bean
    fun adminKeycloak(): Keycloak = KeycloakBuilder
        .builder()
        .serverUrl(apiConfiguration.serverUrl)
        .realm(apiConfiguration.realm)
        .grantType(OAuth2Constants.CLIENT_CREDENTIALS)
        .clientId(apiConfiguration.adminClientId)
        .clientSecret(apiConfiguration.adminClientSecret)
        .resteasyClient(resteasyClient())
        .build()

    @Bean
    fun realmResource(keycloak: Keycloak): RealmResource = keycloak.realm(apiConfiguration.realm)

    @Bean
    fun usersResource(realmResource: RealmResource): UsersResource = realmResource.users()

    @Bean
    fun apiConfiguration(): ApiConfiguration = ApiConfiguration()

    private fun resteasyClient() = ResteasyClientBuilder
        .newBuilder()
        .connectTimeout(CONNECT_TIMEOUT_SECONDS, SECONDS)
        .readTimeout(READ_TIMEOUT_SECONDS, SECONDS)
        .build()

    companion object {
        private const val CONNECT_TIMEOUT_SECONDS = 5L
        private const val READ_TIMEOUT_SECONDS = 10L
    }
}
