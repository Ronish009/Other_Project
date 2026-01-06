package com.boot.ron.filter;

import org.springframework.security.core.Authentication;

public final class ScopeAuth {

private ScopeAuth(){}

public static final ScopedValue<Authentication> AUTH =
            ScopedValue.newInstance();
}
