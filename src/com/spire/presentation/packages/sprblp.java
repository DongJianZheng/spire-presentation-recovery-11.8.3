package com.spire.presentation.packages;

import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.net.UnknownHostException;
import java.util.concurrent.Callable;

public final class sprblp implements Callable<InputStream> {
   public final java.net.URL spr_u201D_;
   public final int spr_u2031_;

   public sprblp(URL url, int i) {
      this.spr_u201D_ = url;
      this.spr_u2031_ = i;
   }

   public InputStream spr_u2594__u2020_/* $VF was: spr▔† */() throws Exception {
      if (sprefp.spr_u2543__u2528_/* $VF was: spr╃┨ */(this.spr_u201D_)) {
         throw new UnknownHostException();
      }

      URLConnection urlconnection;
      return (urlconnection = sprefp.spr_u322B__u20E1__u2528_/* $VF was: spr㈫⃡┨ */(null, this.spr_u201D_, this.spr_u2031_)) instanceof HttpURLConnection
         ? sprefp.spr_u2509__u2528_/* $VF was: spr┉┨ */((HttpURLConnection)urlconnection)
         : urlconnection.getInputStream();
   }
   @Override
   public InputStream call() throws java.lang.Exception {
      return this.spr_u2594__u2020_();
   }
}
