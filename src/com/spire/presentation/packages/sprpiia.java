package com.spire.presentation.packages;

@sprrsa
public class sprpiia {
   private static final int spr_u2018_ = 0;
   private int spr_u2020_;
   private static final int spr_u2026_ = 161803398;
   private static final int spr_u203C_ = Integer.MAX_VALUE;
   private int[] spr_u201D_;
   private int spr_u2031_;

   public double spr_u2532__u2532_/* $VF was: spr┲┲ */() {
      return this.spr_u2551__u2242__uFEFF__u2014_/* $VF was: spr║≂﻿— */();
   }

   public double spr_u2551__u2242__uFEFF__u2014_/* $VF was: spr║≂﻿— */() {
      return this.spr_u2505__u2243__uFEFF__u2014_/* $VF was: spr┅≃﻿— */() * 4.656612875245797E-10;
   }

   public int spr_u250D__u2242__uFEFF__u2014_/* $VF was: spr┍≂﻿— */(int i, int j) {
      if (i > j) {
         throw new sprawja(
            "minValue",
            sprlhs.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "%\u0010\u0006Y\u001e\u0018\u0004\f\rY\u0001\nH\u001e\u001a\u001c\t\r\r\u000bH\r\u0000\u0018\u0006Y\u0005\u0018\u0010Y\u001e\u0018\u0004\f\rW"
            )
         );
      }

      long k;
      return (k = j - i) <= 2147483647L ? (int)(this.spr_u2551__u2242__uFEFF__u2014_/* $VF was: spr║≂﻿— */() * k) + i : (int)((long)(this.spr_u2503__u2242__uFEFF__u2014_/* $VF was: spr┃≂﻿— */() * k)) + i;
   }

   public int spr_u2530__u2242__uFEFF__u2014_/* $VF was: spr┰≂﻿— */(int i) {
      if (i < 0) {
         throw new sprawja("maxValue", spruwf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001N4\u000f:N Z)\u000f%\\lC)\\?\u000f8G-AlB%AlY-C9Jb"));
      } else {
         return (int)(this.spr_u2551__u2242__uFEFF__u2014_/* $VF was: spr║≂﻿— */() * i);
      }
   }

   public sprpiia() {
      this((int)System.currentTimeMillis());
   }

   public void spr_u2120_/* $VF was: spr℠ */(byte[] abyte) {
      if (abyte == null) {
         throw new sprkyja(sprlhs.spr_u2156__u201C_/* $VF was: spr⅖“ */("\n\f\u000e\u001f\r\u000b"));
      }

      int i;
      for (int j = i = 0; j < abyte.length; j = i) {
         int k = i;
         byte b0 = (byte)(this.spr_u2505__u2243__uFEFF__u2014_/* $VF was: spr┅≃﻿— */() % 256);
         i++;
         abyte[k] = b0;
      }
   }

   public int spr_u253A__u2536_/* $VF was: spr┺┶ */() {
      return this.spr_u2505__u2243__uFEFF__u2014_/* $VF was: spr┅≃﻿— */();
   }

   public sprpiia(int i) {
      int[] aint = new int[56];
      boolean flag1 = true;
      this.spr_u201D_ = aint;
      int j = 161803398 - Math.abs(i);
      this.spr_u201D_[55] = j;
      int k = 1;

      int l;
      for (int i2 = l = 1; i2 < 55; i2 = l) {
         int i1 = 21 * l % 55;
         this.spr_u201D_[i1] = k;
         if ((k = j - k) < 0) {
            k += Integer.MAX_VALUE;
         }

         l++;
         j = this.spr_u201D_[i1];
      }

      int j1;
      for (int k1 = l = 1; k1 < 5; k1 = ++l) {
         for (int l1 = j1 = 1; l1 < 56; l1 = ++j1) {
            this.spr_u201D_[j1] = this.spr_u201D_[j1] - this.spr_u201D_[1 + (j1 + 30) % 55];
            if (this.spr_u201D_[j1] < 0) {
               this.spr_u201D_[j1] = this.spr_u201D_[j1] + Integer.MAX_VALUE;
            }
         }
      }

      this.spr_u2020_ = 0;
      this.spr_u2031_ = 21;
      boolean flag = true;
   }

   private int spr_u2505__u2243__uFEFF__u2014_() {
      int var1 = this.spr_u2020_;
      ++var1;
      int var2 = this.spr_u2031_;
      if (var1 >= 56) {
         var1 = 1;
      }

      ++var2;
      if (var2 >= 56) {
         var2 = 1;
      }

      int var3;
      if ((var3 = this.spr_u201D_[var1] - this.spr_u201D_[var2]) < 0) {
         var3 += Integer.MAX_VALUE;
      }

      this.spr_u201D_[var1] = var3;
      this.spr_u2020_ = var1;
      this.spr_u2031_ = var2;
      return var3;
   }

   private double spr_u2503__u2242__uFEFF__u2014_() {
      int recoveredValue0 = this.spr_u2505__u2243__uFEFF__u2014_();
      int recoveredValue1 = recoveredValue0;
      int recoveredValue2 = this.spr_u2505__u2243__uFEFF__u2014_();
      int recoveredValue3 = (recoveredValue2 % 2);
      if (recoveredValue3 != 0) {
         double recoveredValue4 = (double)(recoveredValue1);
         double recoveredValue5 = recoveredValue4;
         double recoveredValue6 = (recoveredValue4 + 2147483646.0D);
         double recoveredValue7 = recoveredValue6;
         double recoveredValue8 = (recoveredValue6 / 4294967293.0D);
         return (double)(recoveredValue8);
      } else {
         int recoveredValue9 = -(recoveredValue1);
         int recoveredValue10 = recoveredValue9;
         double recoveredValue11 = (double)(recoveredValue10);
         double recoveredValue12 = recoveredValue11;
         double recoveredValue13 = (recoveredValue11 + 2147483646.0D);
         double recoveredValue14 = recoveredValue13;
         double recoveredValue15 = (recoveredValue13 / 4294967293.0D);
         return (double)(recoveredValue15);
      }
   }
}
