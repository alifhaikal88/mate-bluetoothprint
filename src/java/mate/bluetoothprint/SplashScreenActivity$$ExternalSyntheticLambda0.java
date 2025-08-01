/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.android.gms.tasks.OnCompleteListener
 *  com.google.android.gms.tasks.Task
 *  com.google.firebase.remoteconfig.FirebaseRemoteConfig
 *  java.lang.Object
 *  mate.bluetoothprint.SplashScreenActivity
 */
package mate.bluetoothprint;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import mate.bluetoothprint.SplashScreenActivity;

public final class SplashScreenActivity$$ExternalSyntheticLambda0
implements OnCompleteListener {
    public final /* synthetic */ FirebaseRemoteConfig f$0;

    public /* synthetic */ SplashScreenActivity$$ExternalSyntheticLambda0(FirebaseRemoteConfig firebaseRemoteConfig) {
        this.f$0 = firebaseRemoteConfig;
    }

    public final void onComplete(Task task) {
        SplashScreenActivity.lambda$getFirebaseSettings$0((FirebaseRemoteConfig)this.f$0, (Task)task);
    }
}

