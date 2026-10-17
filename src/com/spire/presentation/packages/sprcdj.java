package com.spire.presentation.packages;


import com.spire.presentation.packages.sprgo;
import com.spire.presentation.packages.sprgyi;
import com.spire.presentation.packages.sprwj;
import java.security.SecureRandom;

public class sprcdj implements sprgo {
   private final SecureRandom spr_u201D_;
   private final boolean spr_u2031_;

   public sprcdj(SecureRandom securerandom, boolean i) {
      this.spr_u201D_ = securerandom;
      this.spr_u2031_ = (boolean)i;
   }

   @Override
   public sprwj spr_u2534_/* $VF was: spr┴ */(int i) {
      return new sprgyi(this, i);
   }

   public static /* synthetic */ void spr_u00A7__u233E_(long arg0) throws InterruptedException {
        sprcdj.spr_u2519__u233E_(arg0);
    }

   public static /* synthetic */ SecureRandom spr_u25CF__u233C_(sprcdj arg0) {
        return arg0.spr_u201D_;
    }

   public static boolean spr_u257C__u233C_(com.spire.presentation.packages.sprcdj arg0) {
      boolean recoveredValue0 = arg0.spr_u2031_;
      return recoveredValue0;
   }

   private static void spr_u2519__u233E_(long arg0) throws java.lang.InterruptedException {
      int recoveredValue0 = (arg0 > 0L ? 1 : arg0 == 0L ? 0 : -1);
      if (recoveredValue0 == 0) {
         return;
      } else {
         java.lang.Thread.sleep((long)(arg0));
         return;
      }
   }
}
