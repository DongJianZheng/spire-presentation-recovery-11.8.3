package com.spire.presentation.packages;


import com.spire.presentation.packages.sprcia;
import com.spire.presentation.packages.sprdaq;
import com.spire.presentation.packages.sprhla;
import com.spire.presentation.packages.sprjka;
import com.spire.presentation.packages.sprkqp;
import com.spire.presentation.packages.sprlop;
import com.spire.presentation.packages.sprmxp;
import com.spire.presentation.packages.sprqbb;
import com.spire.presentation.packages.sprrpl;
import com.spire.presentation.packages.sprsia;
import com.spire.presentation.packages.sprtja;
import com.spire.presentation.packages.sprvrp;
import java.io.IOException;
import java.util.logging.Logger;

public final class spriup implements sprcia {
   public static final int spr_u2013_ = 16384;
   public static final byte spr_uFEFF__u2014_ = 4;
   public static final byte spr_u00AC_ = 1;
   private static final sprvrp spr_uFE3B_ = sprvrp.spr_u253C__u2536_/* $VF was: spr┼┶ */(sprqbb.spr_u2156__u201C_/* $VF was: spr⅖“ */("]:DH'HE<Y8\"Z#X\u0000b\u0000b^%\u0000b\u0000b"));
   public static final byte spr_u203B_ = 4;
   public static final byte spr_u00A7_ = 2;
   public static final byte spr_u2046_ = 4;
   public static final byte spr_u2122_ = 8;
   public static final byte spr_u2021_ = 9;
   public static final byte spr_u2022_ = 7;
   public static final byte spr_u00AE_ = 1;
   public static final byte spr_u00A9_ = 6;
   public static final byte spr_u2019_ = 0;
   private static final Logger spr_u00B6_ = Logger.getLogger(sprmxp.class.getName());
   public static final byte spr_u201C_ = 32;
   public static final byte spr_u2018_ = 0;
   public static final byte spr_u2020_ = 32;
   public static final byte spr_u2026_ = 1;
   public static final byte spr_u203C_ = 5;
   public static final byte spr_u201D_ = 8;
   public static final byte spr_u2031_ = 3;

   @Override
   public sprjka spr_u2584__u00A9_/* $VF was: spr▄© */(sprsia sprsia, boolean i) {
      return new sprkqp(sprsia, 4096, (boolean)i);
   }

   @Override
   public sprtja spr_u2120__u00A9_/* $VF was: spr℠© */(sprhla sprhla, boolean i) {
      return new sprlop(sprhla, (boolean)i);
   }

   @Override
   public sprdaq spr_u3004__u00A9_/* $VF was: spr〄© */() {
      return sprdaq.spr_u203C_;
   }

   
       public static /* synthetic */ sprvrp spr_u2584__u2022_() {
           return spr_uFE3B_;
       }

   public static Logger spr_u2587__uFE3B_() {
      return spr_u00B6_;
   }

   public static IllegalArgumentException spr_u2532__u2535_(String arg0, Object[] arg1) {
      return spr_u2506__u2534_(arg0, arg1);
   }

   public static /* synthetic */ IOException spr_u2513__u2535_(String arg0, Object[] arg1) throws IOException {
        return spriup.spr_u2042__u2536_(arg0, arg1);
    }

   public static int spr_u2500__u2535_(com.spire.presentation.packages.sprsia arg0) throws java.io.IOException {
      int recoveredValue0 = com.spire.presentation.packages.spriup.spr_u2515__u2535_((com.spire.presentation.packages.sprsia)(arg0));
      return recoveredValue0;
   }

   public static void spr_u2327__u2535_(com.spire.presentation.packages.sprhla arg0, int arg1) throws java.io.IOException {
      com.spire.presentation.packages.spriup.spr_u232E__u2535_((com.spire.presentation.packages.sprhla)(arg0), (int)(arg1));
      return;
   }

   private static int spr_u2515__u2535_(com.spire.presentation.packages.sprsia arg0) throws java.io.IOException {
      byte recoveredValue0 = ((com.spire.presentation.packages.sprsia)(arg0)).spr_u2501__u00A9_();
      int recoveredValue1 = (recoveredValue0 & 255);
      int recoveredValue2 = (recoveredValue1 << 16);
      byte recoveredValue3 = ((com.spire.presentation.packages.sprsia)(arg0)).spr_u2501__u00A9_();
      int recoveredValue4 = (recoveredValue3 & 255);
      int recoveredValue5 = (recoveredValue4 << 8);
      int recoveredValue6 = (recoveredValue2 | recoveredValue5);
      byte recoveredValue7 = ((com.spire.presentation.packages.sprsia)(arg0)).spr_u2501__u00A9_();
      int recoveredValue8 = (recoveredValue7 & 255);
      int recoveredValue9 = (recoveredValue6 | recoveredValue8);
      return (int)(recoveredValue9);
   }

   private static void spr_u232E__u2535_(com.spire.presentation.packages.sprhla arg0, int arg1) throws java.io.IOException {
      int recoveredValue0 = (arg1 >>> 16);
      int recoveredValue1 = (recoveredValue0 & 255);
      com.spire.presentation.packages.sprhla recoveredValue2 = ((com.spire.presentation.packages.sprhla)(arg0)).spr_u2592__u00A9_((int)(recoveredValue1));
      int recoveredValue3 = (arg1 >>> 8);
      int recoveredValue4 = (recoveredValue3 & 255);
      com.spire.presentation.packages.sprhla recoveredValue5 = ((com.spire.presentation.packages.sprhla)(arg0)).spr_u2592__u00A9_((int)(recoveredValue4));
      int recoveredValue6 = (arg1 & 255);
      com.spire.presentation.packages.sprhla recoveredValue7 = ((com.spire.presentation.packages.sprhla)(arg0)).spr_u2592__u00A9_((int)(recoveredValue6));
      return;
   }

   private static java.io.IOException spr_u2042__u2536_(java.lang.String arg0, java.lang.Object[] arg1) throws java.io.IOException {
      java.io.IOException recoveredValue2 = new java.io.IOException((java.lang.String)((java.lang.String.format((java.lang.String)(arg0), (java.lang.Object[])(arg1)))));
      throw recoveredValue2;
   }

   private static java.lang.IllegalArgumentException spr_u2506__u2534_(java.lang.String arg0, java.lang.Object[] arg1) {
      java.lang.IllegalArgumentException recoveredValue2 = new java.lang.IllegalArgumentException((java.lang.String)((java.lang.String.format((java.lang.String)(arg0), (java.lang.Object[])(arg1)))));
      throw recoveredValue2;
   }

   public static int spr_u2449__u2535_(int arg0, byte arg1, short arg2) throws java.io.IOException {
      int recoveredValue0 = com.spire.presentation.packages.spriup.spr_u253E__u2535_((int)(arg0), (byte)(arg1), (short)(arg2));
      return (int)(recoveredValue0);
   }

   private static int spr_u253E__u2535_(int arg0, byte arg1, short arg2) throws java.io.IOException {
      int recoveredValue0 = (arg1 & 8);
      if (recoveredValue0 == 0) {
         if (!(arg2 <= arg0)) {
            java.lang.String recoveredValue1 = "a\u001d~\u001b~\f~\u0003n\nc\u001d~\u001d\u0011?P+U&_(\u0011jBo\u000foC*\\.X!X!Vo]*_(E'\u0011jB";
            java.lang.String recoveredValue2 = com.spire.presentation.packages.sprrpl.spr_u2156__u201C_((java.lang.String)(recoveredValue1));
            java.lang.Object[] recoveredValue3 = new java.lang.Object[2];
            java.lang.Short recoveredValue4 = java.lang.Short.valueOf((short)(arg2));
            ((java.lang.Object[])(recoveredValue3))[0] = recoveredValue4;
            java.lang.Integer recoveredValue5 = java.lang.Integer.valueOf((int)(arg0));
            ((java.lang.Object[])(recoveredValue3))[1] = recoveredValue5;
            java.io.IOException recoveredValue6 = com.spire.presentation.packages.spriup.spr_u2042__u2536_((java.lang.String)(recoveredValue2), (java.lang.Object[])(recoveredValue3));
            throw recoveredValue6;
         }
         int recoveredValue7 = (arg0 - arg2);
         short recoveredValue8 = (short)(recoveredValue7);
         return (int)(recoveredValue8);
      } else {
         int recoveredValue9 = arg0 + (-1);
         if (!(arg2 <= recoveredValue9)) {
            java.lang.String recoveredValue10 = "a\u001d~\u001b~\f~\u0003n\nc\u001d~\u001d\u0011?P+U&_(\u0011jBo\u000foC*\\.X!X!Vo]*_(E'\u0011jB";
            java.lang.String recoveredValue11 = com.spire.presentation.packages.sprrpl.spr_u2156__u201C_((java.lang.String)(recoveredValue10));
            java.lang.Object[] recoveredValue12 = new java.lang.Object[2];
            java.lang.Short recoveredValue13 = java.lang.Short.valueOf((short)(arg2));
            ((java.lang.Object[])(recoveredValue12))[0] = recoveredValue13;
            java.lang.Integer recoveredValue14 = java.lang.Integer.valueOf((int)(recoveredValue9));
            ((java.lang.Object[])(recoveredValue12))[1] = recoveredValue14;
            java.io.IOException recoveredValue15 = com.spire.presentation.packages.spriup.spr_u2042__u2536_((java.lang.String)(recoveredValue11), (java.lang.Object[])(recoveredValue12));
            throw recoveredValue15;
         }
         int recoveredValue16 = (recoveredValue9 - arg2);
         short recoveredValue17 = (short)(recoveredValue16);
         return (int)(recoveredValue17);
      }
   }
}
