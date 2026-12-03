package com.sebpostigo.rental.security;

import com.sebpostigo.rental.common.ApiException;
import org.springframework.http.HttpStatus;
import org.springframework.security.oauth2.jwt.Jwt;

public final class CurrentUser {

	private CurrentUser() {
	}

	public static long id(Jwt jwt) {
		// A signed token without a numeric uid is not one this API issued: 401, not a NullPointerException.
		Object userId = jwt.getClaim(JwtService.USER_ID_CLAIM);
		if (!(userId instanceof Number number)) {
			throw new ApiException(HttpStatus.UNAUTHORIZED, "Could not validate credentials");
		}
		return number.longValue();
	}

}
