package com.eightubah.mod.feat;

import android.os.UserManager;

import com.eightubah.mod.XEntry;

import de.robv.android.xposed.XC_MethodReplacement;
import de.robv.android.xposed.XposedBridge;

/** Makes Rave see a normal profile when it runs inside a work profile / clone. */
public final class WorkProfile {
    private WorkProfile() {}

    public static void install() {
        int n = XposedBridge.hookAllMethods(UserManager.class, "isManagedProfile",
                XC_MethodReplacement.returnConstant(false)).size();
        XEntry.log("work profile hooks: " + n);
    }
}
