package com.volunteer.common;

public class ResultCode {
    public static final int SUCCESS = 200;
    public static final int BAD_REQUEST = 400;
    public static final int UNAUTHORIZED = 401;
    public static final int FORBIDDEN = 403;
    public static final int NOT_FOUND = 404;
    public static final int CONFLICT = 409;
    public static final int ERROR = 500;
    public static final int USERNAME_EXISTS = 1001;
    public static final int LOGIN_FAILED = 1002;
    public static final int ACCOUNT_DISABLED = 1003;
    public static final int NOT_CERTIFIED = 1004;
    public static final int ORG_NOT_CERTIFIED = 1005;
    public static final int NO_PERMISSION = 1006;
    public static final int ACTIVITY_NOT_FOUND = 2001;
    public static final int ACTIVITY_STATE_INVALID = 2002;
    public static final int ALREADY_SIGNED_UP = 2003;
    public static final int SIGNUP_FULL = 2004;
    public static final int SIGNUP_CANNOT_CANCEL = 2005;
    public static final int POSITION_INVALID = 2006;
}
