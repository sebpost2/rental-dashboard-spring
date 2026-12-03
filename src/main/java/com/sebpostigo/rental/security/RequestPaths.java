package com.sebpostigo.rental.security;

import jakarta.servlet.http.HttpServletRequest;

/**
 * The request path as the container decoded it, which is what Spring MVC routes on.
 * {@code getRequestURI()} is the raw, still percent-encoded form: comparing it to a literal lets
 * {@code /auth/%6cogin} reach the login handler while skipping every filter keyed on
 * {@code /auth/login}.
 */
final class RequestPaths {

	private RequestPaths() {
	}

	static String of(HttpServletRequest request) {
		String servletPath = request.getServletPath();
		String pathInfo = request.getPathInfo();
		return pathInfo == null ? servletPath : servletPath + pathInfo;
	}

}
