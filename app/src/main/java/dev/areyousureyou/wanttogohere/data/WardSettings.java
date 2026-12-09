package com.auwimo.areyousure.data;

import android.content.Context;
import android.content.SharedPreferences;

/** Small user-configurable enforcement settings, stored separately from profiles. */
public final class WardSettings {
    public static final int DEFAULT_SCREEN_OFF_GRACE_MINUTES = 5;
    public static final int MIN_SCREEN_OFF_GRACE_MINUTES = 1;
    public static final int MAX_SCREEN_OFF_GRACE_MINUTES = 1440;

    private static final String PREFERENCES_NAME = "ward_settings";
    private static final String SCREEN_OFF_GRACE_MINUTES_KEY = "screen_off_grace_minutes";
    private static final String SCREEN_OFF_STARTED_AT_MILLIS_KEY = "screen_off_started_at_millis";

    private WardSettings() {
    }

    public static int getScreenOffGraceMinutes(Context context) {
        return preferences(context).getInt(
                SCREEN_OFF_GRACE_MINUTES_KEY, DEFAULT_SCREEN_OFF_GRACE_MINUTES);
    }

    public static boolean setScreenOffGraceMinutes(Context context, int minutes) {
        if (minutes < MIN_SCREEN_OFF_GRACE_MINUTES
                || minutes > MAX_SCREEN_OFF_GRACE_MINUTES) {
            return false;
        }
        preferences(context).edit().putInt(SCREEN_OFF_GRACE_MINUTES_KEY, minutes).apply();
        return true;
    }

    public static long getScreenOffStartedAtMillis(Context context) {
        return preferences(context).getLong(SCREEN_OFF_STARTED_AT_MILLIS_KEY, 0L);
    }

    public static void setScreenOffStartedAtMillis(Context context, long timestampMillis) {
        SharedPreferences.Editor editor = preferences(context).edit();
        if (timestampMillis <= 0L) {
            editor.remove(SCREEN_OFF_STARTED_AT_MILLIS_KEY);
        } else {
            editor.putLong(SCREEN_OFF_STARTED_AT_MILLIS_KEY, timestampMillis);
        }
        editor.apply();
    }

    private static SharedPreferences preferences(Context context) {
        return context.getApplicationContext()
                .getSharedPreferences(PREFERENCES_NAME, Context.MODE_PRIVATE);
    }
}
