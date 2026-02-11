package com.iosofatov.Oauth2._Task.service;

import com.iosofatov.Oauth2._Task.model.entities.User;
import com.iosofatov.Oauth2._Task.model.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserService;
import org.springframework.security.oauth2.core.user.DefaultOAuth2User;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.HashSet;
import java.util.Set;

@Service
@AllArgsConstructor
public class SocialAppService implements OAuth2UserService<OAuth2UserRequest, OAuth2User> {

    private final UserRepository userRepository;

    private static final Logger logger = LoggerFactory.getLogger(SocialAppService.class);
    private static final String ADMIN_EMAIL = "golemios89@gmail.com";


    @Override
    @Transactional
    public OAuth2User loadUser(OAuth2UserRequest userRequest) {
        OAuth2UserService<OAuth2UserRequest, OAuth2User> delegate = new DefaultOAuth2UserService();
        OAuth2User oAuth2User = delegate.loadUser(userRequest);

        // Получаем email
        String email = oAuth2User.getAttribute("email");

        // Определяем роли
        Set<GrantedAuthority> authorities = new HashSet<>();
        authorities.add(new SimpleGrantedAuthority("ROLE_USER")); // всем USER

        if (ADMIN_EMAIL.equalsIgnoreCase(email)) {
            authorities.add(new SimpleGrantedAuthority("ROLE_ADMIN")); // только админ
        }

        // Сохраняем пользователя в базу
        User savedUser = userRepository.findByEmail(email)
                .orElseGet(() -> userRepository.save(new User(email, oAuth2User.getAttribute("name"))));

        logger.info("Пользователь {} вошёл в систему с ролями {}", email, authorities);

        // Возвращаем OAuth2User с ролями
        return new DefaultOAuth2User(authorities, oAuth2User.getAttributes(), "name");
    }
}
