package org.thoughtcrime.securesms.push;

import android.content.Context;

import org.thoughtcrime.securesms.BuildConfig;
import org.thoughtcrime.securesms.R;
import org.signal.network.config.TrustStore;

import java.io.InputStream;

public class SignalServiceTrustStore implements TrustStore {

  private final Context context;

  public SignalServiceTrustStore(Context context) {
    this.context = context.getApplicationContext();
  }

  @Override
  public InputStream getKeyStoreInputStream() {
    // A self-hosted server uses an ordinary publicly trusted certificate, not Signal's pinned CA.
    // Returning null makes BlacklistingTrustManager fall back to the platform's trusted CAs.
    if (BuildConfig.SELF_HOSTED_SERVER) {
      return null;
    }
    return context.getResources().openRawResource(R.raw.whisper);
  }

  @Override
  public String getKeyStorePassword() {
    return "whisper";
  }
}
