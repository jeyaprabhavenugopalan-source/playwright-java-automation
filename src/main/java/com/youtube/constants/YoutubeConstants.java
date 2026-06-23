package com.youtube.constants;

public class YoutubeConstants {

    public static final class URLs {
        public static final String BASE_URL = "https://www.youtube.com/";
        public static final String SIGN_IN_URL = "accounts.google.com";

        private URLs() {
            throw new AssertionError("Cannot instantiate utility class");
        }
    }

    public static final class Selectors {
        public static final String HOME_BUTTON = "a[href=\"/\"]";
        public static final String HOME_LINK = "[aria-label=\"Home\"]";
        public static final String SIDEBAR_HOME = "ytd-guide-entry-renderer[href=\"/\"]";
        public static final String YT_APP = "ytd-app";
        public static final String SIGN_IN_BUTTON = "a[aria-label=\"Sign in\"]";
        public static final String SIGN_IN_LINK = "a[href*=\"accounts.google.com\"]";

        private Selectors() {
            throw new AssertionError("Cannot instantiate utility class");
        }
    }
}
