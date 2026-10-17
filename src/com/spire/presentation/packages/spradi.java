package com.spire.presentation.packages;


import com.spire.presentation.packages.spraq;
import com.spire.presentation.packages.sprbj;
import com.spire.presentation.packages.sprdei;
import com.spire.presentation.packages.sprfwk;
import com.spire.presentation.packages.sprkkk;
import com.spire.presentation.packages.sprkoe;
import com.spire.presentation.packages.sproze;
import com.spire.presentation.packages.sprtpk;
public class spradi {
   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 2 << 3 ^ 5;
      int l1 = (3 ^ 5) << 3;
      int i2 = 5 << 4 ^ 2 ^ 5;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   public static byte[] spr_u215A__u233E_(com.spire.presentation.packages.sprdei arg0) {
      byte[] recoveredValue0 = com.spire.presentation.packages.spradi.spr_u2516__u233E_((com.spire.presentation.packages.sprdei)(arg0));
      return (byte[])(recoveredValue0);
   }

   public static void spr_u2591__u233E_(com.spire.presentation.packages.spraq arg0, byte[] arg1, byte[] arg2, byte[] arg3) {
      com.spire.presentation.packages.spradi.spr_u00B6__u233E_((com.spire.presentation.packages.spraq)(arg0), (byte[])(arg1), (byte[])(arg2), (byte[])(arg3));
      return;
   }

   private static byte[] spr_u2516__u233E_(com.spire.presentation.packages.sprdei arg0) {
      com.spire.presentation.packages.sprfwk recoveredValue2 = new com.spire.presentation.packages.sprfwk((com.spire.presentation.packages.sprgf)((com.spire.presentation.packages.sprkkk.spr_u222B__u2446_())));
      com.spire.presentation.packages.sprfwk recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprfwk recoveredValue6 = new com.spire.presentation.packages.sprfwk((com.spire.presentation.packages.sprgf)((com.spire.presentation.packages.sprkkk.spr_u2500__u2446_())));
      com.spire.presentation.packages.sprfwk recoveredValue7 = recoveredValue6;
      java.lang.String recoveredValue8 = ((com.spire.presentation.packages.sprdei)(arg0)).spr_u2327__u2018_();
      byte[] recoveredValue9 = com.spire.presentation.packages.sprkoe.spr_u215D__u201D_((java.lang.String)(recoveredValue8));
      byte[] recoveredValue10 = ((com.spire.presentation.packages.sprdei)(arg0)).spr_u222E__u2031_();
      byte[] recoveredValue11 = com.spire.presentation.packages.sproze.spr_u2339__u2021_((byte[])(recoveredValue9), (byte[])(recoveredValue10));
      byte[] recoveredValue12 = recoveredValue11;
      byte[] recoveredValue13 = ((com.spire.presentation.packages.sprdei)(arg0)).spr_u2519__u2013_();
      byte[] recoveredValue14 = recoveredValue13;
      int recoveredValue15 = recoveredValue13.length;
      int recoveredValue16 = (recoveredValue15 + 1);
      int recoveredValue17 = (recoveredValue16 / 2);
      int recoveredValue18 = recoveredValue17;
      byte[] recoveredValue19 = new byte[recoveredValue17];
      byte[] recoveredValue20 = recoveredValue19;
      byte[] recoveredValue21 = new byte[recoveredValue18];
      byte[] recoveredValue22 = recoveredValue21;
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue14), (int)(0), (java.lang.Object)(recoveredValue20), (int)(0), (int)(recoveredValue18));
      int recoveredValue23 = recoveredValue14.length;
      int recoveredValue24 = (recoveredValue23 - recoveredValue18);
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue14), (int)(recoveredValue24), (java.lang.Object)(recoveredValue22), (int)(0), (int)(recoveredValue18));
      int recoveredValue25 = ((com.spire.presentation.packages.sprdei)(arg0)).spr_u2031__u2013_();
      int recoveredValue26 = recoveredValue25;
      byte[] recoveredValue27 = new byte[recoveredValue25];
      byte[] recoveredValue28 = recoveredValue27;
      byte[] recoveredValue29 = new byte[recoveredValue26];
      byte[] recoveredValue30 = recoveredValue29;
      com.spire.presentation.packages.spradi.spr_u00B6__u233E_((com.spire.presentation.packages.spraq)(recoveredValue3), (byte[])(recoveredValue20), (byte[])(recoveredValue12), (byte[])(recoveredValue28));
      com.spire.presentation.packages.spradi.spr_u00B6__u233E_((com.spire.presentation.packages.spraq)(recoveredValue7), (byte[])(recoveredValue22), (byte[])(recoveredValue12), (byte[])(recoveredValue30));
      int recoveredValue31 = 0;
      int recoveredValue32 = (int)(recoveredValue31);
      int recoveredValue33 = (int)(0);
      looprecoveredValue34: while (true) {
         if (recoveredValue33 >= recoveredValue26) {
            return (byte[])(recoveredValue28);
         } else {
            byte recoveredValue35 = recoveredValue28[recoveredValue32];
            byte recoveredValue36 = recoveredValue30[recoveredValue32];
            int recoveredValue37 = (recoveredValue35 ^ recoveredValue36);
            byte recoveredValue38 = (byte)(recoveredValue37);
            int recoveredValue39 = recoveredValue32 + (1);
            recoveredValue28[recoveredValue32] = recoveredValue38;
            int recoveredValue40 = (int)(recoveredValue39);
            int recoveredValue41 = (int)(recoveredValue39);
            recoveredValue32 = recoveredValue40;
            recoveredValue33 = recoveredValue41;
            continue looprecoveredValue34;
         }
      }
   }

   private static void spr_u00B6__u233E_(com.spire.presentation.packages.spraq arg0, byte[] arg1, byte[] arg2, byte[] arg3) {
      com.spire.presentation.packages.sprtpk recoveredValue1 = new com.spire.presentation.packages.sprtpk((byte[])(arg1));
      ((com.spire.presentation.packages.spraq)(arg0)).spr_u2547__u2013_((com.spire.presentation.packages.sprbj)(recoveredValue1));
      byte[] recoveredValue2 = arg2;
      int recoveredValue3 = ((com.spire.presentation.packages.spraq)(arg0)).spr_u2542__uFEFF__u2014_();
      int recoveredValue4 = recoveredValue3;
      int recoveredValue5 = arg3.length;
      int recoveredValue6 = (recoveredValue5 + recoveredValue4);
      int recoveredValue7 = (recoveredValue6 - 1);
      int recoveredValue8 = (recoveredValue7 / recoveredValue4);
      int recoveredValue9 = recoveredValue8;
      int recoveredValue10 = ((com.spire.presentation.packages.spraq)(arg0)).spr_u2542__uFEFF__u2014_();
      byte[] recoveredValue11 = new byte[recoveredValue10];
      byte[] recoveredValue12 = recoveredValue11;
      int recoveredValue13 = ((com.spire.presentation.packages.spraq)(arg0)).spr_u2542__uFEFF__u2014_();
      byte[] recoveredValue14 = new byte[recoveredValue13];
      byte[] recoveredValue15 = recoveredValue14;
      int recoveredValue16 = 0;
      byte[] recoveredValue17 = (byte[])(recoveredValue2);
      int recoveredValue18 = (int)(recoveredValue16);
      int recoveredValue19 = (int)(0);
      looprecoveredValue20: while (true) {
         if (recoveredValue19 >= recoveredValue9) {
            return;
         } else {
            int recoveredValue21 = recoveredValue17.length;
            ((com.spire.presentation.packages.spraq)(arg0)).spr_u2449_((byte[])(recoveredValue17), (int)(0), (int)(recoveredValue21));
            int recoveredValue22 = ((com.spire.presentation.packages.spraq)(arg0)).spr_u257E_((byte[])(recoveredValue12), (int)(0));
            byte[] recoveredValue23 = recoveredValue12;
            int recoveredValue24 = recoveredValue23.length;
            ((com.spire.presentation.packages.spraq)(arg0)).spr_u2449_((byte[])(recoveredValue23), (int)(0), (int)(recoveredValue24));
            int recoveredValue25 = arg2.length;
            ((com.spire.presentation.packages.spraq)(arg0)).spr_u2449_((byte[])(arg2), (int)(0), (int)(recoveredValue25));
            int recoveredValue26 = ((com.spire.presentation.packages.spraq)(arg0)).spr_u257E_((byte[])(recoveredValue15), (int)(0));
            int recoveredValue27 = (recoveredValue4 * recoveredValue18);
            int recoveredValue28 = arg3.length;
            int recoveredValue29 = (recoveredValue4 * recoveredValue18);
            int recoveredValue30 = recoveredValue18 + (1);
            int recoveredValue31 = (recoveredValue28 - recoveredValue29);
            int recoveredValue32 = java.lang.Math.min((int)(recoveredValue4), (int)(recoveredValue31));
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue15), (int)(0), (java.lang.Object)(arg3), (int)(recoveredValue27), (int)(recoveredValue32));
            byte[] recoveredValue33 = (byte[])(recoveredValue23);
            int recoveredValue34 = (int)(recoveredValue30);
            int recoveredValue35 = (int)(recoveredValue30);
            recoveredValue17 = recoveredValue33;
            recoveredValue18 = recoveredValue34;
            recoveredValue19 = recoveredValue35;
            continue looprecoveredValue20;
         }
      }
   }
}
