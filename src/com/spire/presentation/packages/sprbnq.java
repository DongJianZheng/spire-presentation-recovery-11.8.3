package com.spire.presentation.packages;

public class sprbnq {
   private sprtpq[] spr_u00B6_;
   private int[] spr_u201C_;
   private double[] spr_u2018_;
   private int spr_u2020_;
   private String[] spr_u2026_;
   private int spr_u203C_;
   private int spr_u201D_;
   private int spr_u2031_;

   public sprtpq spr_u2157__u252D_/* $VF was: spr⅗┭ */(int i) {
      if (this.spr_u2031_ - i > 0) {
         return this.spr_u00B6_[this.spr_u2031_ - i];
      } else {
         throw new IndexOutOfBoundsException();
      }
   }

   public sprbnq() {
      String[] astring = new String[10];
      boolean flag1 = true;
      this.spr_u2026_ = astring;
      double[] adouble = new double[100];
      boolean flag2 = true;
      this.spr_u2018_ = adouble;
      int[] aint = new int[100];
      boolean flag = true;
      this.spr_u201C_ = aint;
      sprtpq[] asprtpq = new sprtpq[100];
      flag1 = true;
      this.spr_u00B6_ = asprtpq;
      this.spr_u222D_/* $VF was: spr∭ */();
   }

   public int spr_u2579__u252D_/* $VF was: spr╹┭ */() {
      this.spr_u2031_--;
      return this.spr_u201C_[this.spr_u201D_--];
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u2031_ + 1;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int l = 5 << 4 ^ 2 << 2 ^ 1;
      int i1 = 3 << 3 ^ 4;
      int k1 = s.length();
      char[] achar1 = new char[k1];
      boolean flag = true;
      int j;
      int j1 = j = k1 - 1;
      char[] achar = achar1;
      byte b0 = 3;
      l = j1;
      int i = i1;

      while (l >= 0) {
         i1 = j;
         int k = s.charAt(j);
         j--;
         achar[i1] = (char)(k ^ i);
         if (j < 0) {
            break;
         }

         k = j--;
         achar[k] = (char)(s.charAt(k) ^ b0);
         l = j;
      }

      return new String(achar);
   }

   public sprtpq spr_u2446__u252C_/* $VF was: spr⑆┬ */() {
      return this.spr_u00B6_[this.spr_u2031_];
   }

   public double spr_u2584__u252C_/* $VF was: spr▄┬ */() {
      this.spr_u2031_--;
      return this.spr_u2018_[this.spr_u203C_--];
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      this.spr_u203C_ = -1;
      this.spr_u2020_ = -1;
      this.spr_u201D_ = -1;
      this.spr_u2031_ = -1;
   }

   public String spr_u2102__u252D_/* $VF was: sprℂ┭ */() {
      this.spr_u2031_--;
      return this.spr_u2026_[this.spr_u201D_--];
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public double spr_u2153__u2506_/* $VF was: spr⅓┆ */() {
      switch (sprfqq.spr_u2031_[this.spr_u2446__u252C_/* $VF was: spr⑆┬ */().ordinal()]) {
         case 1:

            return this.spr_u2579__u252D_/* $VF was: spr╹┭ */();
         case 2:
            return this.spr_u2584__u252C_/* $VF was: spr▄┬ */();
         case 3:
         default:
            throw new sprslq("Unkown object type in program.");
      }
   }

   public void spr_u252F__u2522_/* $VF was: spr┯┢ */(double d0) {
      this.spr_u2538__u252D_/* $VF was: spr┸┭ */();
      this.spr_u2031_++;
      this.spr_u203C_++;
      this.spr_u2018_[this.spr_u203C_] = d0;
      this.spr_u00B6_[this.spr_u2031_] = sprtpq.spr_u2020_;
   }

   private void spr_u2538__u252D_() {
      int recoveredValue0 = ((com.spire.presentation.packages.sprbnq)(this)).spr_u203C_;
      int recoveredValue1 = (recoveredValue0 + 1);
      double[] recoveredValue2 = ((com.spire.presentation.packages.sprbnq)(this)).spr_u2018_;
      int recoveredValue3 = recoveredValue2.length;
      if (recoveredValue1 < recoveredValue3) {
         return;
      } else {
         double[] recoveredValue4 = ((com.spire.presentation.packages.sprbnq)(this)).spr_u2018_;
         int recoveredValue5 = recoveredValue4.length;
         int recoveredValue6 = (recoveredValue5 * 2);
         double[] recoveredValue7 = new double[recoveredValue6];
         double[] recoveredValue8 = recoveredValue7;
         int recoveredValue9 = 0;
         int recoveredValue10 = (int)(recoveredValue9);
         int recoveredValue11 = (int)(0);
         looprecoveredValue12: while (true) {
            double[] recoveredValue13 = ((com.spire.presentation.packages.sprbnq)(this)).spr_u2018_;
            int recoveredValue14 = recoveredValue13.length;
            if (recoveredValue11 >= recoveredValue14) {
               ((com.spire.presentation.packages.sprbnq)(this)).spr_u2018_ = recoveredValue8;
               double[] recoveredValue15 = ((com.spire.presentation.packages.sprbnq)(this)).spr_u2018_;
               int recoveredValue16 = recoveredValue15.length;
               this.spr_u2551__u252C_((int)(recoveredValue16));
               return;
            } else {
               double[] recoveredValue17 = ((com.spire.presentation.packages.sprbnq)(this)).spr_u2018_;
               double recoveredValue18 = recoveredValue17[recoveredValue10];
               int recoveredValue19 = recoveredValue10 + (1);
               recoveredValue8[recoveredValue10] = recoveredValue18;
               int recoveredValue20 = (int)(recoveredValue19);
               int recoveredValue21 = (int)(recoveredValue19);
               recoveredValue10 = recoveredValue20;
               recoveredValue11 = recoveredValue21;
               continue looprecoveredValue12;
            }
         }
      }
   }

   private void spr_u2551__u252C_(int arg0) {
      com.spire.presentation.packages.sprtpq[] recoveredValue0 = ((com.spire.presentation.packages.sprbnq)(this)).spr_u00B6_;
      int recoveredValue1 = recoveredValue0.length;
      if (arg0 <= recoveredValue1) {
         return;
      } else {
         com.spire.presentation.packages.sprtpq[] recoveredValue2 = new com.spire.presentation.packages.sprtpq[arg0];
         com.spire.presentation.packages.sprtpq[] recoveredValue3 = recoveredValue2;
         int recoveredValue4 = 0;
         int recoveredValue5 = (int)(recoveredValue4);
         int recoveredValue6 = (int)(0);
         looprecoveredValue7: while (true) {
            com.spire.presentation.packages.sprtpq[] recoveredValue8 = ((com.spire.presentation.packages.sprbnq)(this)).spr_u00B6_;
            int recoveredValue9 = recoveredValue8.length;
            if (recoveredValue6 >= recoveredValue9) {
               ((com.spire.presentation.packages.sprbnq)(this)).spr_u00B6_ = recoveredValue3;
               return;
            } else {
               com.spire.presentation.packages.sprtpq[] recoveredValue10 = ((com.spire.presentation.packages.sprbnq)(this)).spr_u00B6_;
               com.spire.presentation.packages.sprtpq recoveredValue11 = recoveredValue10[recoveredValue5];
               int recoveredValue12 = recoveredValue5 + (1);
               ((java.lang.Object[])(recoveredValue3))[recoveredValue5] = recoveredValue11;
               int recoveredValue13 = (int)(recoveredValue12);
               int recoveredValue14 = (int)(recoveredValue12);
               recoveredValue5 = recoveredValue13;
               recoveredValue6 = recoveredValue14;
               continue looprecoveredValue7;
            }
         }
      }
   }
}
