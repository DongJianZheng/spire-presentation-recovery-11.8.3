package com.spire.presentation.packages;

import java.security.NoSuchProviderException;
import java.security.Provider;
import java.security.SecureRandom;
import java.security.Security;
import javax.net.ssl.KeyManager;
import javax.net.ssl.X509TrustManager;

public class spryjk {
   public String spr_u2020_ = "TLS";
   public SecureRandom spr_u2026_;
   public X509TrustManager[] spr_u203C_;
   public Provider spr_u201D_;
   public KeyManager[] spr_u2031_;

   public sprsy spr_u2535__u2013_/* $VF was: spr┵– */() {
      return new spryik(this);
   }

   public spryjk spr_u2512__u2440_/* $VF was: spr┒⑀ */(String s) {
      this.spr_u2020_ = s;
      return this;
   }

   public spryjk spr_u222F__u2444_/* $VF was: spr∯⑄ */(KeyManager keymanager) {
      if (keymanager == null) {
         this.spr_u2031_ = null;
         return this;
      } else {
         KeyManager[] akeymanager = new KeyManager[1];
         boolean flag = true;
         akeymanager[0] = keymanager;
         this.spr_u2031_ = akeymanager;
         return this;
      }
   }

   public spryjk spr_u2516__u2440_/* $VF was: spr┖⑀ */(SecureRandom securerandom) {
      this.spr_u2026_ = securerandom;
      return this;
   }

   public spryjk spr_u2554__u2440_/* $VF was: spr╔⑀ */(String s) throws NoSuchProviderException {
      this.spr_u201D_ = Security.getProvider(s);
      if (this.spr_u201D_ == null) {
         throw new NoSuchProviderException(
            new StringBuilder()
               .insert(0, sprhjea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b=\u0012+a\u001e3\u00017\u0007%\u000b3N/\u00015N'\u00014\u0000%Ta"))
               .append(s)
               .toString()
         );
      } else {
         return this;
      }
   }

   public spryjk(X509TrustManager x509trustmanager) {
      if (x509trustmanager == null) {
         throw new NullPointerException(
            sprjjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("r\u0013S\u0012RAK\u0000H\u0000A\u0004T\u0012\u0006\u0002G\u000f\u0006\u000fI\u0015\u0006\u0003CAH\u0014J\r")
         );
      }

      X509TrustManager[] ax509trustmanager = new X509TrustManager[1];
      boolean flag = true;
      ax509trustmanager[0] = x509trustmanager;
      this.spr_u203C_ = ax509trustmanager;
   }

   public spryjk spr_u2540__u2440_/* $VF was: spr╀⑀ */(KeyManager[] akeymanager) {
      this.spr_u2031_ = akeymanager;
      return this;
   }

   public spryjk spr_u2533__u2440_/* $VF was: spr┳⑀ */(Provider provider) {
      this.spr_u201D_ = provider;
      return this;
   }

   public spryjk(X509TrustManager[] ax509trustmanager) {
      if (ax509trustmanager == null) {
         throw new NullPointerException(sprhjea.spr_u2156__u201C_/* $VF was: spr⅖“ */(":3\u001b2\u001aa\u0003 \u0000 \t$\u001c2N\"\u000f/N/\u00015N#\u000ba\u00004\u0002-"));
      }

      this.spr_u203C_ = ax509trustmanager;
   }
}
