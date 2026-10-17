package com.spire.presentation.packages;


import com.spire.presentation.packages.sprbn;
import com.spire.presentation.packages.sprddm;
import com.spire.presentation.packages.sprepk;
import com.spire.presentation.packages.sprvhm;
import com.spire.presentation.packages.spryvf;
import java.io.IOException;
import java.security.SecureRandom;

public class sprmbg {
   public final sprepk spr_u203C_;
   public final SecureRandom spr_u201D_;
   public boolean spr_u2031_ = false;

   public sprmbg(sprddm sprddm, byte[] abyte, byte[] abyte1, SecureRandom securerandom) {
      this.spr_u203C_ = new sprepk(sprddm, abyte, abyte1);
      this.spr_u201D_ = securerandom;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 2 << 3 ^ 5;
      int k1 = 5 << 3 ^ 4;
      int l1 = (2 ^ 5) << 3 ^ 4;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   public static /* synthetic */ spryvf spr_u215B__u222E_(byte[] arg0) {
        return sprmbg.spr_u2157__u222F_(arg0);
    }

   public static byte[] spr_u2579__u2243_(com.spire.presentation.packages.spryvf arg0) {
      byte[] recoveredValue0 = com.spire.presentation.packages.sprmbg.spr_u2328__u224B_((com.spire.presentation.packages.spryvf)(arg0));
      return (byte[])(recoveredValue0);
   }

   private static com.spire.presentation.packages.spryvf spr_u2157__u222F_(byte[] arg0) {
      com.spire.presentation.packages.sprvhm recoveredValue0 = com.spire.presentation.packages.sprvhm.spr_u2531__u201C_((java.lang.Object)(arg0));
      com.spire.presentation.packages.sprvhm recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.spryvf recoveredValue5 = new com.spire.presentation.packages.spryvf((byte[])((((com.spire.presentation.packages.sprgbf)((((com.spire.presentation.packages.sprvhm)(recoveredValue1)).spr_u2153__u21A0_()))).spr_u222D__u21C6_())));
      return (com.spire.presentation.packages.spryvf)(recoveredValue5);
   }

   private static byte[] spr_u2328__u224B_(com.spire.presentation.packages.spryvf arg0) {
      try {
         com.spire.presentation.packages.sprddm recoveredValue2 = new com.spire.presentation.packages.sprddm((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprbn.spr_u2326_)));
         com.spire.presentation.packages.sprddm recoveredValue3 = recoveredValue2;
         com.spire.presentation.packages.sprvhm recoveredValue6 = new com.spire.presentation.packages.sprvhm((com.spire.presentation.packages.sprddm)(recoveredValue3), (byte[])((((com.spire.presentation.packages.spryvf)(arg0)).spr_u2555__u224B_())));
         byte[] recoveredValue7 = ((com.spire.presentation.packages.sprvhm)(recoveredValue6)).spr_u2018_();
         return (byte[])(recoveredValue7);
      } catch (java.io.IOException recoveredValue8) {
         return (byte[])(null);
      }
   }
}
