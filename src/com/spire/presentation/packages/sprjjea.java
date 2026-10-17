package com.spire.presentation.packages;

public final class sprjjea {
   private static final int spr_u2026_ = 16;
   private static final int spr_u203C_ = 128;
   private static final int spr_u201D_ = 255;
   private static final int spr_u2031_ = 32768;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 4 << 4 ^ (2 ^ 5) << 1;
      int l1 = 4 << 4 ^ 2 << 2 ^ 3;
      int i2 = 5 << 4 ^ 1;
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

   public static void spr_u254B__u2120_(byte[] arg0, byte[] arg1, int arg2) {
      byte recoveredValue0 = arg0[arg2];
      int recoveredValue1 = (recoveredValue0 & 255);
      int recoveredValue2 = recoveredValue1;
      int recoveredValue3 = (arg2 + 1);
      byte recoveredValue4 = arg0[recoveredValue3];
      int recoveredValue5 = (recoveredValue4 & 255);
      int recoveredValue6 = recoveredValue5;
      int recoveredValue7 = (arg2 + 2);
      byte recoveredValue8 = arg0[recoveredValue7];
      int recoveredValue9 = (recoveredValue8 & 255);
      int recoveredValue10 = recoveredValue9;
      int[] recoveredValue11 = com.spire.presentation.packages.sprdnea.spr_u2584__u2022_();
      int recoveredValue12 = recoveredValue11[recoveredValue2];
      int[] recoveredValue13 = com.spire.presentation.packages.sprdnea.spr_u2587__uFE3B_();
      int recoveredValue14 = recoveredValue13[recoveredValue10];
      int recoveredValue15 = (recoveredValue12 + recoveredValue14);
      byte recoveredValue16 = com.spire.presentation.packages.sprjjea.spr_u2579__u2120_((int)(recoveredValue15));
      arg1[arg2] = recoveredValue16;
      int recoveredValue17 = (arg2 + 1);
      int[] recoveredValue18 = com.spire.presentation.packages.sprdnea.spr_u2584__u2022_();
      int recoveredValue19 = recoveredValue18[recoveredValue2];
      int[] recoveredValue20 = com.spire.presentation.packages.sprdnea.spr_u258A__u2031_();
      int recoveredValue21 = recoveredValue20[recoveredValue10];
      int[] recoveredValue22 = com.spire.presentation.packages.sprdnea.spr_u2519__uFE3C_();
      int recoveredValue23 = recoveredValue22[recoveredValue6];
      int recoveredValue24 = (recoveredValue21 + recoveredValue23);
      int recoveredValue25 = (recoveredValue24 >> 16);
      int recoveredValue26 = (recoveredValue19 + recoveredValue25);
      byte recoveredValue27 = com.spire.presentation.packages.sprjjea.spr_u2579__u2120_((int)(recoveredValue26));
      arg1[recoveredValue17] = recoveredValue27;
      int recoveredValue28 = (arg2 + 2);
      int[] recoveredValue29 = com.spire.presentation.packages.sprdnea.spr_u2584__u2022_();
      int recoveredValue30 = recoveredValue29[recoveredValue2];
      int[] recoveredValue31 = com.spire.presentation.packages.sprdnea.spr_u2503__uFEFF__u2014__uFEFF__u2014_();
      int recoveredValue32 = recoveredValue31[recoveredValue6];
      int recoveredValue33 = (recoveredValue30 + recoveredValue32);
      byte recoveredValue34 = com.spire.presentation.packages.sprjjea.spr_u2579__u2120_((int)(recoveredValue33));
      arg1[recoveredValue28] = recoveredValue34;
      return;
   }

   private static byte spr_u2579__u2120_(int arg0) {
      int recoveredValue0 = java.lang.Math.min((int)(255), (int)(arg0));
      int recoveredValue1 = java.lang.Math.max((int)(0), (int)(recoveredValue0));
      byte recoveredValue2 = (byte)(recoveredValue1);
      return (byte)(recoveredValue2);
   }
}
