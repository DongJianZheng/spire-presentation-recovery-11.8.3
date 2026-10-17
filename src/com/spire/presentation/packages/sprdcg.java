package com.spire.presentation.packages;

import java.security.SecureRandom;

public class sprdcg extends SecureRandom {
   private byte[] spr_u2026_;
   private sprgf spr_u203C_;
   private byte[] spr_u201D_;
   private byte[] spr_u2031_;

   public sprdcg(byte[] abyte, sprgf sprgf) {
      this.spr_u2026_ = abyte;
      this.spr_u203C_ = sprgf;
      this.spr_u2122__u06E9_/* $VF was: spr™۩ */(256);
   }

   @Override
   public void nextBytes(byte[] abyte) {
      byte[] abyte2 = new byte[16];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      byte b0 = 0;
      int i;
      int k = i = abyte.length;

      while (k > 0) {
         int j;
         int l = j = 15;

         while (true) {
            if (l < 0) {
               break;
            }

            if ((this.spr_u2031_[j] & 255) != 255) {
               this.spr_u2031_[j]++;
               break;
            }

            this.spr_u2031_[j] = 0;
            l = --j;
         }

         this.spr_u2042__u2243_/* $VF was: spr⁂≃ */(this.spr_u201D_, this.spr_u2031_, abyte1, 0);
         if (i > 15) {
            byte b1 = b0;
            b0 += 16;
            System.arraycopy(abyte1, 0, abyte, b1, abyte1.length);
            i -= 16;
            k = i;
         } else {
            System.arraycopy(abyte1, 0, abyte, b0, i);
            k = i = 0;
         }
      }

      this.spr_u232E__u2242_/* $VF was: spr⌮≂ */(null, this.spr_u201D_, this.spr_u2031_);
   }


    private  void spr_u2042__u2243_(byte[] arg0, byte[] arg1, byte[] arg2, int arg3) {
        try {
            sprael sprael2 = new sprael();
            sprael2.spr_u25A8__uFEFF__u2014_(true, new sprtpk(arg0));
            for (int i = 0; i != arg1.length; i += 16) {
                int n = i;
                sprael2.spr_u2543_(arg1, n, arg2, arg3 + n);
            }
            return;
        }
        catch (Throwable throwable) {
            throw new IllegalStateException(new StringBuilder().insert(0, sprxbaa.spr_u2156__u201C_("\u00073\u0001&C'\u0002(\u000f4\u0011$Ya")).append(throwable.getMessage()).toString(), throwable);
        }
    }

   private void spr_u2122__u06E9_(int arg0) {
      byte[] recoveredValue0 = this.spr_u2026_;
      int recoveredValue1 = recoveredValue0.length;
      if (recoveredValue1 < 48) {
         com.spire.presentation.packages.sprgf recoveredValue2 = this.spr_u203C_;
         byte[] recoveredValue3 = this.spr_u2026_;
         byte[] recoveredValue4 = this.spr_u2026_;
         int recoveredValue5 = recoveredValue4.length;
         int recoveredValue6 = (48 - recoveredValue5);
         byte[] recoveredValue7 = com.spire.presentation.packages.sprluf.spr_u2588__u2242_((com.spire.presentation.packages.sprgf)(recoveredValue2), (byte[])(recoveredValue3), (int)(recoveredValue6));
         byte[] recoveredValue8 = recoveredValue7;
         byte[] recoveredValue9 = this.spr_u2026_;
         byte[] recoveredValue10 = com.spire.presentation.packages.sproze.spr_u2339__u2021_((byte[])(recoveredValue9), (byte[])(recoveredValue8));
         this.spr_u2556__u2242_((byte[])(recoveredValue10), (int)(arg0));
         return;
      } else {
         byte[] recoveredValue11 = this.spr_u2026_;
         this.spr_u2556__u2242_((byte[])(recoveredValue11), (int)(arg0));
         return;
      }
   }

   private void spr_u2556__u2242_(byte[] arg0, int arg1) {
      byte[] recoveredValue0 = new byte[48];
      byte[] recoveredValue1 = recoveredValue0;
      int recoveredValue2 = recoveredValue1.length;
      java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(0), (java.lang.Object)(recoveredValue1), (int)(0), (int)(recoveredValue2));
      byte[] recoveredValue3 = new byte[32];
      this.spr_u201D_ = recoveredValue3;
      byte[] recoveredValue4 = new byte[16];
      this.spr_u2031_ = recoveredValue4;
      byte[] recoveredValue5 = this.spr_u201D_;
      byte[] recoveredValue6 = this.spr_u2031_;
      this.spr_u232E__u2242_((byte[])(recoveredValue1), (byte[])(recoveredValue5), (byte[])(recoveredValue6));
      return;
   }

   private void spr_u232E__u2242_(byte[] arg0, byte[] arg1, byte[] arg2) {
      byte[] recoveredValue0 = new byte[48];
      byte[] recoveredValue1 = recoveredValue0;
      int recoveredValue2 = 0;
      int recoveredValue3 = (int)(recoveredValue2);
      int recoveredValue4 = (int)(0);
      looprecoveredValue5: while (true) {
         if (recoveredValue4 >= 3) {
            if (arg0 == null) {
               int recoveredValue6 = arg1.length;
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue1), (int)(0), (java.lang.Object)(arg1), (int)(0), (int)(recoveredValue6));
               int recoveredValue7 = arg2.length;
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue1), (int)(32), (java.lang.Object)(arg2), (int)(0), (int)(recoveredValue7));
               return;
            } else {
               int recoveredValue8 = 0;
               int recoveredValue9 = (int)(recoveredValue8);
               int recoveredValue10 = (int)(0);
               looprecoveredValue11: while (true) {
                  if (recoveredValue10 >= 48) {
                     int recoveredValue12 = arg1.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue1), (int)(0), (java.lang.Object)(arg1), (int)(0), (int)(recoveredValue12));
                     int recoveredValue13 = arg2.length;
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue1), (int)(32), (java.lang.Object)(arg2), (int)(0), (int)(recoveredValue13));
                     return;
                  } else {
                     byte recoveredValue14 = recoveredValue1[recoveredValue9];
                     byte recoveredValue15 = arg0[recoveredValue9];
                     int recoveredValue16 = (recoveredValue14 ^ recoveredValue15);
                     byte recoveredValue17 = (byte)(recoveredValue16);
                     int recoveredValue18 = recoveredValue9 + (1);
                     recoveredValue1[recoveredValue9] = recoveredValue17;
                     int recoveredValue19 = (int)(recoveredValue18);
                     int recoveredValue20 = (int)(recoveredValue18);
                     recoveredValue9 = recoveredValue19;
                     recoveredValue10 = recoveredValue20;
                     continue looprecoveredValue11;
                  }
               }
            }
         } else {
            int recoveredValue21 = 15;
            int recoveredValue22 = (int)(recoveredValue21);
            int recoveredValue23 = (int)(15);
            looprecoveredValue24: while (true) {
               if (recoveredValue23 < 0) {
                  int recoveredValue25 = recoveredValue3 + (1);
                  int recoveredValue26 = (16 * recoveredValue3);
                  this.spr_u2042__u2243_((byte[])(arg1), (byte[])(arg2), (byte[])(recoveredValue1), (int)(recoveredValue26));
                  int recoveredValue27 = (int)(recoveredValue25);
                  int recoveredValue28 = (int)(recoveredValue25);
                  recoveredValue3 = recoveredValue27;
                  recoveredValue4 = recoveredValue28;
                  continue looprecoveredValue5;
               } else {
                  byte recoveredValue29 = arg2[recoveredValue22];
                  int recoveredValue30 = (recoveredValue29 & 255);
                  if (recoveredValue30 != 255) {
                     byte recoveredValue31 = arg2[recoveredValue22];
                     int recoveredValue32 = (recoveredValue31 + 1);
                     byte recoveredValue33 = (byte)(recoveredValue32);
                     arg2[recoveredValue22] = recoveredValue33;
                     int recoveredValue34 = recoveredValue3 + (1);
                     int recoveredValue35 = (16 * recoveredValue3);
                     this.spr_u2042__u2243_((byte[])(arg1), (byte[])(arg2), (byte[])(recoveredValue1), (int)(recoveredValue35));
                     int recoveredValue36 = (int)(recoveredValue34);
                     int recoveredValue37 = (int)(recoveredValue34);
                     recoveredValue3 = recoveredValue36;
                     recoveredValue4 = recoveredValue37;
                     continue looprecoveredValue5;
                  } else {
                     arg2[recoveredValue22] = (byte)(0);
                     int recoveredValue38 = recoveredValue22 + (-1);
                     int recoveredValue39 = (int)(recoveredValue38);
                     int recoveredValue40 = (int)(recoveredValue38);
                     recoveredValue22 = recoveredValue39;
                     recoveredValue23 = recoveredValue40;
                     continue looprecoveredValue24;
                  }
               }
            }
         }
      }
   }
}
