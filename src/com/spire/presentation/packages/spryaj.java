package com.spire.presentation.packages;

import java.io.InputStream;
import java.net.URL;
import java.security.AccessController;

public class spryaj implements sprgo {
   private final InputStream spr_u2031_;

   public spryaj(URL url) {
      this.spr_u2031_ = AccessController.doPrivileged(new sprsxi(this, url));
   }

   @Override
   public sprwj spr_u2534_/* $VF was: spr┴ */(int i) {
      return new sprpxi(this, i);
   }

   public static java.io.InputStream spr_u258B__u233E_(com.spire.presentation.packages.spryaj arg0) {
      java.io.InputStream recoveredValue0 = arg0.spr_u2031_;
      return recoveredValue0;
   }

   public static int spr_u25A0__u233E_(com.spire.presentation.packages.spryaj arg0, byte[] arg1, int arg2, int arg3) {
      int recoveredValue0 = arg0.spr_u2545__u233E_((byte[])(arg1), (int)(arg2), (int)(arg3));
      return recoveredValue0;
   }

   private int spr_u2545__u233E_(byte[] arg0, int arg1, int arg2) {
      com.spire.presentation.packages.sprwgj recoveredValue1 = new com.spire.presentation.packages.sprwgj((com.spire.presentation.packages.spryaj)(this), (byte[])(arg0), (int)(arg1), (int)(arg2));
      java.lang.Object recoveredValue2 = java.security.AccessController.doPrivileged((java.security.PrivilegedAction)(recoveredValue1));
      java.lang.Integer recoveredValue3 = (java.lang.Integer)(recoveredValue2);
      int recoveredValue4 = ((java.lang.Integer)(recoveredValue3)).intValue();
      return (int)(recoveredValue4);
   }
}
