package com.spire.presentation.packages;

import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;

public class spryik implements sprsy {
   public final spryjk spr_u2031_;

   public spryik(spryjk spryjk) {
      this.spr_u2031_ = spryjk;
   }

   @Override
   public boolean spr_u2019__u2013_/* $VF was: spr’– */() {
      int i;
      for (int j = i = 0; j != this.spr_u2031_.spr_u203C_.length; j = ++i) {
         if (this.spr_u2031_.spr_u203C_[i].getAcceptedIssuers().length > 0) {
            return true;
         }
      }

      return false;
   }

   @Override
   public SSLSocketFactory spr_u322F__u20E0__u2013_/* $VF was: spr㈯⃠– */() throws NoSuchAlgorithmException, NoSuchProviderException, KeyManagementException {
      SSLContext sslcontext;
      (this.spr_u2031_.spr_u201D_ != null ? (sslcontext = SSLContext.getInstance(this.spr_u2031_.spr_u2020_, this.spr_u2031_.spr_u201D_)) : (sslcontext = SSLContext.getInstance(this.spr_u2031_.spr_u2020_)))
         .init(this.spr_u2031_.spr_u2031_, this.spr_u2031_.spr_u203C_, this.spr_u2031_.spr_u2026_);
      return sslcontext.getSocketFactory();
   }
}
