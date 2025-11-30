package com.company.util;

import com.company.dto.JWTDto;
import com.company.enums.Role;
import io.jsonwebtoken.*;

import java.util.Date;

public class JWTUtil {

    public static String secretKey="salomjhbshbfsuegbfvakkfnhbfhueeygfbsbvead64465";

    public static String encode(long id, String email, Role role) {

        JwtBuilder jwtBuilder = Jwts.builder();
        jwtBuilder.setIssuedAt(new Date());
        jwtBuilder.setExpiration(new Date(System.currentTimeMillis() + ( 60 * 60 * 1000)));
        jwtBuilder.setIssuer("Sardor");
        jwtBuilder.signWith(SignatureAlgorithm.HS256, secretKey);
        jwtBuilder.claim("id", id);
        jwtBuilder.claim("email", email);
        jwtBuilder.claim("role", role.toString());

        return jwtBuilder.compact();
    }


    public static JWTDto decode (String token) {

        JWTDto jwtDto = new JWTDto();

        Integer id = null;
        String email = null;
        String role = null;

        try {
            JwtParser build = Jwts.parser().setSigningKey(secretKey).build();
            Claims claims = build.parseClaimsJws(token).getBody();

            id = (Integer) claims.get("id");
            email = (String) claims.get("login");
            role = (String) claims.get("role");

            Role role1 = Role.valueOf(role);

            jwtDto.setId(id);
            jwtDto.setEmail(email);
            jwtDto.setRole(role1);

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Token is incorrect");
        }

        return jwtDto;
    }
}
