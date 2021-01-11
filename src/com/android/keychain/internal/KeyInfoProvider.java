package com.android.keychain.internal;

import android.system.keystore2.KeyDescriptor;

/** Interface for classes that provide information about keys in KeyChain.  */

public interface KeyInfoProvider {
    /**
     * Indicates whether a key associated with the given key descriptor is allowed
     * to be selected by users.
     * @param key the key descriptor to check.
     *
     * @return true if the provided descriptor is selectable by users.
     */
    public boolean isUserSelectable(KeyDescriptor key);
}
