package com.spire.presentation.packages;

@sprtea
public class spripp {
   public byte spr_u00B6_;
   public int spr_u201C_ = 0;
   private int spr_u2018_ = 0;
   public byte[] spr_u2020_;
   private int spr_u2026_;
   private int spr_u203C_;
   private int[] spr_u201D_;
   private static int spr_u2031_ = 16777215;

   public void spr_u2159__u252A_/* $VF was: spr⅙┪ */(int i) {
      this.spr_u2018_ = (this.spr_u2018_ << 8) + (i & 0xFF) & spr_u2031_;
      this.spr_u2501__u2013_/* $VF was: spr━– */(this.spr_u2018_);
   }

   public int spr_u2595__u252A_/* $VF was: spr▕┪ */(spronp spronp) {
      return this.spr_u322F__u20E0__u2522_/* $VF was: spr㈯⃠┢ */(spronp, (byte)32);
   }

   public void spr_u2242__u252A_/* $VF was: spr≂┪ */(spronp spronp) {
      boolean flag = false;

      int i;
      while ((i = this.spr_u222F__u252A_/* $VF was: spr∯┪ */(spronp)) >= 0) {
         byte b0;
         if ((b0 = this.spr_u2020_[i]) != 0) {
            if (b0 != this.spr_u00B6_ || !flag) {
               this.spr_u2159__u252A_/* $VF was: spr⅙┪ */(b0 & 255);
            }

            flag = b0 == this.spr_u00B6_;
         }
      }
   }

   public int spr_u322F__u20E0__u2522_/* $VF was: spr㈯⃠┢ */(spronp spronp, byte i) {
      this.spr_u00B6_ = (byte)i;
      this.spr_u2242__u252A_/* $VF was: spr≂┪ */(spronp);
      this.spr_u2159__u252A_/* $VF was: spr⅙┪ */(this.spr_u00B6_ & 255);
      double d0;
      return (d0 = (double)this.spr_u2026_ / this.spr_u203C_) > 0.33 ? 98 : (int)(d0 * 300.0);
   }

   public spripp(int[] aint, byte[] abyte) {
      this.spr_u201D_ = aint;
      this.spr_u2020_ = abyte;
      this.spr_u2018_ = 0;
      this.spr_u203C_ = this.spr_u2026_ = 0;
   }

   private void spr_u2501__u2013_(int arg0) {
      int recoveredValue0 = this.spr_u203C_;
      int recoveredValue1 = (recoveredValue0 + 1);
      this.spr_u203C_ = recoveredValue1;
      int[] recoveredValue2 = this.spr_u201D_;
      int recoveredValue3 = com.spire.presentation.packages.spripp.spr_u2476__u252A_((int[])(recoveredValue2), (int)(arg0));
      if (recoveredValue3 < 0) {
         return;
      } else {
         int recoveredValue4 = this.spr_u2026_;
         int recoveredValue5 = (recoveredValue4 + 1);
         this.spr_u2026_ = recoveredValue5;
         return;
      }
   }

   private int spr_u222F__u252A_(com.spire.presentation.packages.spronp arg0) {
      int recoveredValue0 = this.spr_u201C_;
      int recoveredValue1 = ((com.spire.presentation.packages.spronp)(arg0)).spr_u2514__u252A_();
      if (recoveredValue0 < recoveredValue1) {
         byte[] recoveredValue2 = ((com.spire.presentation.packages.spronp)(arg0)).spr_u257C__u252A_();
         int recoveredValue3 = this.spr_u201C_;
         int recoveredValue4 = (recoveredValue3 + 1);
         this.spr_u201C_ = recoveredValue4;
         byte recoveredValue5 = recoveredValue2[recoveredValue3];
         int recoveredValue6 = (recoveredValue5 & 255);
         int recoveredValue7 = (recoveredValue6 & 255);
         return (int)(recoveredValue7);
      } else {
         return (int)(-1);
      }
   }

   private static int spr_u2476__u252A_(int[] arg0, int arg1) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (recoveredValue0 + 32);
      int recoveredValue2 = arg0[recoveredValue1];
      int recoveredValue7;
      joinrecoveredValue3: {
if (recoveredValue2 > arg1) {
         recoveredValue7 = (int)(recoveredValue0);
         break joinrecoveredValue3;
      } else {
         int recoveredValue5 = recoveredValue0 + (32);
         recoveredValue7 = (int)(recoveredValue5);
         break joinrecoveredValue3;
      }
      }
      int recoveredValue8 = (recoveredValue7 + 16);
      int recoveredValue9 = arg0[recoveredValue8];
      int recoveredValue14;
      joinrecoveredValue10: {
if (recoveredValue9 > arg1) {
         recoveredValue14 = (int)(recoveredValue7);
         break joinrecoveredValue10;
      } else {
         int recoveredValue12 = recoveredValue7 + (16);
         recoveredValue14 = (int)(recoveredValue12);
         break joinrecoveredValue10;
      }
      }
      int recoveredValue15 = (recoveredValue14 + 8);
      int recoveredValue16 = arg0[recoveredValue15];
      int recoveredValue21;
      joinrecoveredValue17: {
if (recoveredValue16 > arg1) {
         recoveredValue21 = (int)(recoveredValue14);
         break joinrecoveredValue17;
      } else {
         int recoveredValue19 = recoveredValue14 + (8);
         recoveredValue21 = (int)(recoveredValue19);
         break joinrecoveredValue17;
      }
      }
      int recoveredValue22 = (recoveredValue21 + 4);
      int recoveredValue23 = arg0[recoveredValue22];
      int recoveredValue28;
      joinrecoveredValue24: {
if (recoveredValue23 > arg1) {
         recoveredValue28 = (int)(recoveredValue21);
         break joinrecoveredValue24;
      } else {
         int recoveredValue26 = recoveredValue21 + (4);
         recoveredValue28 = (int)(recoveredValue26);
         break joinrecoveredValue24;
      }
      }
      int recoveredValue29 = (recoveredValue28 + 2);
      int recoveredValue30 = arg0[recoveredValue29];
      int recoveredValue35;
      joinrecoveredValue31: {
if (recoveredValue30 > arg1) {
         recoveredValue35 = (int)(recoveredValue28);
         break joinrecoveredValue31;
      } else {
         int recoveredValue33 = recoveredValue28 + (2);
         recoveredValue35 = (int)(recoveredValue33);
         break joinrecoveredValue31;
      }
      }
      int recoveredValue36 = (recoveredValue35 + 1);
      int recoveredValue37 = arg0[recoveredValue36];
      int recoveredValue42;
      joinrecoveredValue38: {
if (recoveredValue37 > arg1) {
         recoveredValue42 = (int)(recoveredValue35);
         break joinrecoveredValue38;
      } else {
         int recoveredValue40 = recoveredValue35 + (1);
         recoveredValue42 = (int)(recoveredValue40);
         break joinrecoveredValue38;
      }
      }
      int recoveredValue43 = arg0[recoveredValue42];
      int recoveredValue48;
      joinrecoveredValue44: {
if (recoveredValue43 <= arg1) {
         recoveredValue48 = (int)(recoveredValue42);
         break joinrecoveredValue44;
      } else {
         int recoveredValue46 = recoveredValue42 + (-1);
         recoveredValue48 = (int)(recoveredValue46);
         break joinrecoveredValue44;
      }
      }
      if (recoveredValue48 < 0) {
         return (int)(-1);
      } else {
         int recoveredValue49 = arg0[recoveredValue48];
         if (!(recoveredValue49 == arg1)) {
            return (int)(-1);
         }
         return (int)(recoveredValue48);
      }
   }
}
