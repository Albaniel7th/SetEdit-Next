package io.github.Albaniel7th.setedit;

import androidx.annotation.Keep;

@Keep
public interface PropertyCallback {
    void handleProperty(String key, String value);
}
