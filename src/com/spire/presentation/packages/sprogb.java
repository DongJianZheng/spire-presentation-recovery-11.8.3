package com.spire.presentation.packages;


import com.spire.presentation.packages.sprheb;
import com.spire.presentation.packages.sprlc;
import com.spire.presentation.packages.spryfb;
public class sprogb {
   private int spr_u00AE_;
   private int spr_u00A9_;
   private boolean spr_u2019_;
   private int spr_u00B6_;
   private int spr_u201C_;
   private int spr_u2018_;
   private spryfb spr_u2020_;
   private byte[] spr_u2026_;
   private int spr_u203C_;
   private sprlc spr_u201D_;
   private int spr_u2031_;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 2 << 3 ^ 5;
      int l1 = (2 ^ 5) << 3 ^ 5;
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

   public sprogb(byte[] abyte, sprheb sprheb) {
      this.spr_u2026_ = abyte;
      this.spr_u00AE_ = sprheb.spr_u201C_;
      this.spr_u00B6_ = sprheb.spr_u00A9_;
      this.spr_u2031_ = sprheb.spr_u00B6_;
      this.spr_u203C_ = 0;
      this.spr_u2018_ = 0;
      this.spr_u00A9_ = 0;
      this.spr_u201D_ = sprheb.spr_uFEFF__u2014_;
      this.spr_u201C_ = this.spr_u201D_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */();
      this.spr_u2019_ = false;
   }

   public int spr_u2155__u2042_/* $VF was: spr⅕⁂ */() {
      if (!this.spr_u2019_) {
         sprogb sprogb = this;
         this.spr_u2020_ = new spryfb();
         byte[] abyte3 = new byte[this.spr_u201D_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
         boolean flag1 = true;
         byte[] abyte = abyte3;

         while (sprogb.spr_u00A9_ < this.spr_u2031_) {
            sprogb = this;
            this.spr_u252B__u203B_/* $VF was: spr┫※ */(this.spr_u2020_, abyte);
            this.spr_u00A9_++;
         }

         this.spr_u203C_ = this.spr_u2031_ * 8 * this.spr_u201C_;
         this.spr_u2018_ = this.spr_u203C_;
         this.spr_u2019_ = true;
      }

      int j;
      spryfb spryfb;
      do {
         this.spr_u203C_ = this.spr_u203C_ + this.spr_u00B6_;
         spryfb spryfbx = this.spr_u2020_.spr_u2590__u2042_/* $VF was: spr▐⁂ */(this.spr_u2018_);
         if (this.spr_u2018_ >= this.spr_u00B6_) {
            this.spr_u2018_ = this.spr_u2018_ - this.spr_u00B6_;
            spryfb = spryfbx;
         } else {
            j = this.spr_u00B6_ - this.spr_u2018_;
            int i = this.spr_u00A9_ + (j + this.spr_u201C_ - 1) / this.spr_u201C_;
            byte[] abyte2 = new byte[this.spr_u201D_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
            boolean flag = true;
            byte[] abyte1 = abyte2;

            label32:
            while (true) {
               for (sprogb sprogbx = this; sprogbx.spr_u00A9_ < i; sprogbx = this) {
                  this.spr_u252B__u203B_/* $VF was: spr┫※ */(spryfbx, abyte1);
                  this.spr_u00A9_++;
                  if (j <= 8 * this.spr_u201C_) {
                     continue label32;
                  }

                  j -= 8 * this.spr_u201C_;
               }

               this.spr_u2018_ = 8 * this.spr_u201C_ - j;
               this.spr_u2020_ = new spryfb();
               this.spr_u2020_.spr_u2121__u2042_/* $VF was: spr℡⁂ */(abyte1);
               spryfb = spryfbx;
               break;
            }
         }
      } while ((j = spryfb.spr_u2515__u2042_/* $VF was: spr┕⁂ */(this.spr_u00B6_)) >= (1 << this.spr_u00B6_) - (1 << this.spr_u00B6_) % this.spr_u00AE_);

      return j % this.spr_u00AE_;
   }

   private /* synthetic */ void spr_u252B__u203B_(spryfb arg0, byte[] arg1) {
        sprogb sprogb2 = this;
        sprogb2.spr_u201D_.spr_u2449_(sprogb2.spr_u2026_, 0, this.spr_u2026_.length);
        sprogb sprogb3 = this;
        sprogb sprogb4 = this;
        sprogb3.spr_u2446__u2046_(sprogb3.spr_u201D_, sprogb4.spr_u00A9_);
        sprogb4.spr_u201D_.spr_u257E_(arg1, 0);
        arg0.spr_u2121__u2042_(arg1);
    }

   public static byte[] spr_u257A__u2042_(byte[] arg0, int arg1) {
      byte[] recoveredValue0 = com.spire.presentation.packages.sprogb.spr_u2023__u201D_((byte[])(arg0), (int)(arg1));
      return recoveredValue0;
   }

   private void spr_u2446__u2046_(com.spire.presentation.packages.sprlc arg0, int arg1) {
      int recoveredValue0 = (arg1 >> 24);
      byte recoveredValue1 = (byte)(recoveredValue0);
      ((com.spire.presentation.packages.sprlc)(arg0)).spr_u244A_((byte)(recoveredValue1));
      int recoveredValue3 = (arg1 >> 16);
      byte recoveredValue4 = (byte)(recoveredValue3);
      ((com.spire.presentation.packages.sprlc)(arg0)).spr_u244A_((byte)(recoveredValue4));
      int recoveredValue6 = (arg1 >> 8);
      byte recoveredValue7 = (byte)(recoveredValue6);
      ((com.spire.presentation.packages.sprlc)(arg0)).spr_u244A_((byte)(recoveredValue7));
      byte recoveredValue9 = (byte)(arg1);
      ((com.spire.presentation.packages.sprlc)(arg0)).spr_u244A_((byte)(recoveredValue9));
      return;
   }

   private static byte[] spr_u2023__u201D_(byte[] arg0, int arg1) {
      byte[] recoveredValue0 = new byte[arg1];
      byte[] recoveredValue1 = recoveredValue0;
      int recoveredValue2 = arg0.length;
      if (arg1 >= recoveredValue2) {
         int recoveredValue3 = arg0.length;
         java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(0), (java.lang.Object)(recoveredValue1), (int)(0), (int)(recoveredValue3));
         return (byte[])(recoveredValue1);
      } else {
         java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(0), (java.lang.Object)(recoveredValue1), (int)(0), (int)(arg1));
         return (byte[])(recoveredValue1);
      }
   }
}
