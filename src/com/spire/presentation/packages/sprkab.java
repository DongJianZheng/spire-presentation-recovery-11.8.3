package com.spire.presentation.packages;

import java.util.Vector;

import java.security.SecureRandom;

public class sprkab implements spry {
   private sprlc spr_u2046_;
   private int spr_u2122_;
   private int[] spr_u2021_;
   private boolean spr_u2022_ = false;
   private sprl spr_u00AE_;
   private int spr_u00A9_;
   public static final String spr_u2019_ = "1.3.6.1.4.1.8301.3.1.3.3";
   private sprbhb spr_u00B6_;
   private spruab spr_u201C_;
   private sprehb spr_u2018_;
   private int[] spr_u2020_;
   private int[] spr_u2026_;
   private byte[][] spr_u203C_;
   private byte[][] spr_u201D_;
   private byte[][] spr_u2031_;

   @Override
   public sprwnd spr_u2503_/* $VF was: spr┃ */() {
      return this.spr_u2504__u2046_/* $VF was: spr┄⁆ */();
   }

   @Override
   public void spr_u250D_/* $VF was: spr┍ */(sprccb sprccb) {
      this.spr_u2510__u2046_/* $VF was: spr┐⁆ */(sprccb);
   }

   public void spr_u2510__u2046_/* $VF was: spr┐⁆ */(sprccb sprccb) {
      this.spr_u2018_ = (sprehb)sprccb;
      this.spr_u00B6_ = new sprbhb(
         this.spr_u2018_.spr_u25D1_/* $VF was: spr◑ */().spr_u2020__u2042_/* $VF was: spr†⁂ */(),
         this.spr_u2018_.spr_u25D1_/* $VF was: spr◑ */().spr_u250F__u2042_/* $VF was: spr┏⁂ */(),
         this.spr_u2018_.spr_u25D1_/* $VF was: spr◑ */().spr_u3027__u2042_/* $VF was: spr〧⁂ */(),
         this.spr_u2018_.spr_u25D1_/* $VF was: spr◑ */().spr_u2522__u2046_/* $VF was: spr┢⁆ */()
      );
      this.spr_u2122_ = this.spr_u00B6_.spr_u2020__u2042_/* $VF was: spr†⁂ */();
      this.spr_u2026_ = this.spr_u00B6_.spr_u250F__u2042_/* $VF was: spr┏⁂ */();
      this.spr_u2021_ = this.spr_u00B6_.spr_u3027__u2042_/* $VF was: spr〧⁂ */();
      this.spr_u2020_ = this.spr_u00B6_.spr_u2522__u2046_/* $VF was: spr┢⁆ */();
      this.spr_u201D_ = new byte[this.spr_u2122_][this.spr_u00A9_];
      this.spr_u203C_ = new byte[this.spr_u2122_ - 1][this.spr_u00A9_];
      SecureRandom securerandom = new SecureRandom();

      int i;
      for (int j = i = 0; j < this.spr_u2122_; j = i) {
         securerandom.nextBytes(this.spr_u201D_[i]);
         this.spr_u201C_.spr_u250A__u203B_/* $VF was: spr┊※ */(this.spr_u201D_[i++]);
      }

      this.spr_u2022_ = true;
   }

   public void spr_u2514__u2042_/* $VF was: spr└⁂ */(int i, SecureRandom securerandom) {
      sprehb sprehb;
      sprkab sprkab;
      if (i <= 10) {
         int[] aint17 = new int[1];
         boolean flag2 = true;
         aint17[0] = 10;
         int[] aint = aint17;
         int[] aint9 = new int[1];
         flag2 = true;
         aint9[0] = 3;
         int[] aint1 = aint9;
         int[] aint10 = new int[1];
         flag2 = true;
         aint10[0] = 2;
         int[] aint2 = aint10;
         sprehb = new sprehb(securerandom, new sprbhb(aint.length, aint, aint1, aint2));
         sprkab = this;
      } else if (i <= 20) {
         int[] aint11 = new int[2];
         boolean flag = true;
         aint11[0] = 10;
         aint11[1] = 10;
         int[] aint3 = aint11;
         int[] aint12 = new int[2];
         flag = true;
         aint12[0] = 5;
         aint12[1] = 4;
         int[] aint5 = aint12;
         int[] aint13 = new int[2];
         flag = true;
         aint13[0] = 2;
         aint13[1] = 2;
         int[] aint7 = aint13;
         sprehb = new sprehb(securerandom, new sprbhb(aint3.length, aint3, aint5, aint7));
         sprkab = this;
      } else {
         int[] aint14 = new int[4];
         boolean flag1 = true;
         aint14[0] = 10;
         aint14[1] = 10;
         aint14[2] = 10;
         aint14[3] = 10;
         int[] aint4 = aint14;
         int[] aint15 = new int[4];
         flag1 = true;
         aint15[0] = 9;
         aint15[1] = 9;
         aint15[2] = 9;
         aint15[3] = 3;
         int[] aint6 = aint15;
         int[] aint16 = new int[4];
         flag1 = true;
         aint16[0] = 2;
         aint16[1] = 2;
         aint16[2] = 2;
         aint16[3] = 2;
         int[] aint8 = aint16;
         sprehb = new sprehb(securerandom, new sprbhb(aint4.length, aint4, aint6, aint8));
         sprkab = this;
      }

      sprkab.spr_u2510__u2046_/* $VF was: spr┐⁆ */(sprehb);
   }

   public sprkab(sprl sprl) {
      this.spr_u00AE_ = sprl;
      this.spr_u2046_ = sprl.spr_u2500_/* $VF was: spr─ */();
      this.spr_u00A9_ = this.spr_u2046_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */();
      this.spr_u201C_ = new spruab(this.spr_u2046_);
   }


   private /* synthetic */ sprwnd spr_u2504__u2046_() {
           int n;
           sprtdb sprtdb2;
           int n2;
           int n3;
           if (!this.spr_u2022_) {
               this.spr_u252F__u2046_();
           }
           byte[][][] byArrayArray = new byte[this.spr_u2122_][][];
           byte[][][] byArrayArray2 = new byte[this.spr_u2122_ - 1][][];
           sprhxa[][] sprhxaArrayArray = new sprhxa[this.spr_u2122_][];
           sprhxa[][] sprhxaArrayArray2 = new sprhxa[this.spr_u2122_ - 1][];
           Vector[] vectorArray = new Vector[this.spr_u2122_];
           Vector[] vectorArray2 = new Vector[this.spr_u2122_ - 1];
           Vector[][] vectorArray3 = new Vector[this.spr_u2122_][];
           Vector[][] vectorArray4 = new Vector[this.spr_u2122_ - 1][];
           int n4 = n3 = 0;
           while (n4 < this.spr_u2122_) {
               int n5 = n3;
               byArrayArray[n5] = new byte[this.spr_u2026_[n5]][this.spr_u00A9_];
               int n6 = n3;
               sprhxaArrayArray[n6] = new sprhxa[this.spr_u2026_[n3] - this.spr_u2020_[n6]];
               if (n3 > 0) {
                   byArrayArray2[n3 - 1] = new byte[this.spr_u2026_[n3]][this.spr_u00A9_];
                   sprhxaArrayArray2[n3 - 1] = new sprhxa[this.spr_u2026_[n3] - this.spr_u2020_[n3]];
               }
               vectorArray[n3] = new Vector();
               if (n3 > 0) {
                   vectorArray2[n3 - 1] = new Vector();
               }
               n4 = ++n3;
           }
           sprkab sprkab2 = this;
           byte[][] byArray = new byte[sprkab2.spr_u2122_][sprkab2.spr_u00A9_];
           byte[][] byArray2 = new byte[this.spr_u2122_ - 1][this.spr_u00A9_];
           sprkab sprkab3 = this;
           byte[][] byArray3 = new byte[sprkab3.spr_u2122_][sprkab3.spr_u00A9_];
           int n7 = n2 = 0;
           while (n7 < this.spr_u2122_) {
               System.arraycopy(this.spr_u201D_[n2], 0, byArray3[++n2], 0, this.spr_u00A9_);
               n7 = n2;
           }
           this.spr_u2031_ = new byte[this.spr_u2122_ - 1][this.spr_u00A9_];
           int n8 = n2 = this.spr_u2122_ - 1;
           while (n8 >= 0) {
               sprtdb2 = new sprtdb(this.spr_u2026_[n2], this.spr_u2020_[n2], this.spr_u00AE_);
               try {
                   sprtdb2 = n2 == this.spr_u2122_ - 1 ? this.spr_u252F__u203B_(null, vectorArray[n2], byArray3[n2], n2) : this.spr_u252F__u203B_(byArray[n2 + 1], vectorArray[n2], byArray3[n2], n2);
               }
               catch (Exception exception) {
                   exception.printStackTrace();
               }
               int n9 = n = 0;
               while (n9 < this.spr_u2026_[n2]) {
                   System.arraycopy(sprtdb2.spr_u2526__u203B_()[n], 0, byArrayArray[n2][++n], 0, this.spr_u00A9_);
                   n9 = n;
               }
               vectorArray3[n2] = sprtdb2.spr_u25A8__u2042_();
               sprtdb sprtdb3 = sprtdb2;
               sprhxaArrayArray[n2] = sprtdb3.spr_u2520__u203B_();
               System.arraycopy(sprtdb3.spr_u2531__u2042_(), 0, byArray[--n2], 0, this.spr_u00A9_);
               n8 = n2;
           }
           int n10 = n2 = this.spr_u2122_ - 2;
           while (n10 >= 0) {
               sprtdb2 = this.spr_u252D__u2042_(vectorArray2[n2], byArray3[n2 + 1], n2 + 1);
               int n11 = n = 0;
               while (n11 < this.spr_u2026_[n2 + 1]) {
                   System.arraycopy(sprtdb2.spr_u2526__u203B_()[n], 0, byArrayArray2[n2][++n], 0, this.spr_u00A9_);
                   n11 = n;
               }
               vectorArray4[n2] = sprtdb2.spr_u25A8__u2042_();
               int n12 = n2;
               sprhxaArrayArray2[n12] = sprtdb2.spr_u2520__u203B_();
               System.arraycopy(sprtdb2.spr_u2531__u2042_(), 0, byArray2[n2], 0, this.spr_u00A9_);
               System.arraycopy(byArray3[n12 + 1], 0, this.spr_u203C_[--n2], 0, this.spr_u00A9_);
               n10 = n2;
           }
           spryxa spryxa2 = new spryxa(byArray[0], this.spr_u00B6_);
           sprkab sprkab4 = this;
           sprkab sprkab5 = this;
           sprihb sprihb2 = new sprihb(sprkab4.spr_u201D_, sprkab4.spr_u203C_, (byte[][][])byArrayArray, (byte[][][])byArrayArray2, (sprhxa[][])sprhxaArrayArray, (sprhxa[][])sprhxaArrayArray2, vectorArray, vectorArray2, vectorArray3, vectorArray4, byArray2, sprkab5.spr_u2031_, sprkab5.spr_u00B6_, this.spr_u00AE_);
           return new sprwnd((sprhgb)spryxa2, (sprhgb)sprihb2);
       }


   private /* synthetic */ void spr_u252F__u2046_() {
           int[] nArray = new int[4];
           nArray[0] = 10;
           nArray[1] = 10;
           nArray[2] = 10;
           nArray[3] = 10;
           int[] nArray2 = nArray;
           int[] nArray3 = new int[4];
           nArray3[0] = 3;
           nArray3[1] = 3;
           nArray3[2] = 3;
           nArray3[3] = 3;
           int[] nArray4 = nArray3;
           int[] nArray5 = new int[4];
           nArray5[0] = 2;
           nArray5[1] = 2;
           nArray5[2] = 2;
           nArray5[3] = 2;
           int[] nArray6 = nArray5;
           sprehb sprehb2 = new sprehb(new SecureRandom(), new sprbhb(nArray2.length, nArray2, nArray4, nArray6));
           this.spr_u2510__u2046_((sprccb)sprehb2);
       }


   private /* synthetic */ sprtdb spr_u252D__u2042_(Vector arg0, byte[] arg1, int arg2) {
           int n;
           byte[] byArray = new byte[this.spr_u2122_];
           sprtdb sprtdb2 = new sprtdb(this.spr_u2026_[arg2], this.spr_u2020_[arg2], this.spr_u00AE_);
           sprtdb2.spr_u232E__u203B_(arg0);
           int n2 = 3;
           int n3 = 0;
           int n4 = n = 0;
           while (n4 < 1 << this.spr_u2026_[arg2]) {
               if (n == n2 && n3 < this.spr_u2026_[arg2] - this.spr_u2020_[arg2]) {
                   sprtdb2.spr_u2585__u2042_(arg1, n3);
                   ++n3;
                   n2 *= 2;
               }
               byArray = this.spr_u201C_.spr_u250A__u203B_(arg1);
               sprmbb sprmbb2 = new sprmbb(byArray, this.spr_u00AE_.spr_u2500_(), this.spr_u2021_[arg2]);
               sprtdb2.spr_u25A2__u2046_(sprmbb2.spr_u2157_());
               n4 = ++n;
           }
           if (sprtdb2.spr_u2500__u203B_()) {
               return sprtdb2;
           }
           System.err.println(spragj.spr_u2156__u201C_((String)"\u001d\uffd90L P6Vsf2Q>\u0004=K0LsJ:G;PsB6V'M4\u00048K=W'V&M6V'\u0005r\u0005"));
           return null;
       }


   private /* synthetic */ sprtdb spr_u252F__u203B_(byte[] arg0, Vector arg1, byte[] arg2, int arg3) {
           int n;
           sprtdb sprtdb2;
           sprmbb sprmbb2;
           sprkab sprkab2 = this;
           byte[] byArray = new byte[sprkab2.spr_u00A9_];
           byte[] byArray2 = new byte[sprkab2.spr_u00A9_];
           byArray2 = sprkab2.spr_u201C_.spr_u250A__u203B_(arg2);
           sprtdb sprtdb3 = new sprtdb(this.spr_u2026_[arg3], this.spr_u2020_[arg3], this.spr_u00AE_);
           sprtdb3.spr_u232E__u203B_(arg1);
           if (arg3 == this.spr_u2122_ - 1) {
               sprmbb2 = new sprmbb(byArray2, this.spr_u00AE_.spr_u2500_(), this.spr_u2021_[arg3]);
               byArray = sprmbb2.spr_u2157_();
               sprtdb2 = sprtdb3;
           } else {
               sprmbb2 = new sprmbb(byArray2, this.spr_u00AE_.spr_u2500_(), this.spr_u2021_[arg3]);
               this.spr_u2031_[arg3] = sprmbb2.spr_u2030__u203B_(arg0);
               sprzgb sprzgb2 = new sprzgb(this.spr_u00AE_.spr_u2500_(), this.spr_u2021_[arg3]);
               byArray = sprzgb2.spr_u2538__u2042_(arg0, this.spr_u2031_[arg3]);
               sprtdb2 = sprtdb3;
           }
           sprtdb2.spr_u25A2__u2046_(byArray);
           int n2 = 3;
           int n3 = 0;
           int n4 = n = 1;
           while (n4 < 1 << this.spr_u2026_[arg3]) {
               if (n == n2 && n3 < this.spr_u2026_[arg3] - this.spr_u2020_[arg3]) {
                   sprtdb3.spr_u2585__u2042_(arg2, n3);
                   ++n3;
                   n2 *= 2;
               }
               byArray2 = this.spr_u201C_.spr_u250A__u203B_(arg2);
               sprmbb2 = new sprmbb(byArray2, this.spr_u00AE_.spr_u2500_(), this.spr_u2021_[arg3]);
               sprtdb3.spr_u25A2__u2046_(sprmbb2.spr_u2157_());
               n4 = ++n;
           }
           if (sprtdb3.spr_u2500__u203B_()) {
               return sprtdb3;
           }
           System.err.println(sprlfk.spr_u2156__u201C_((String)"\u001eB)N|M3@4\u00032J?K(\u0003:F.W5D|H3M/W.V5F.W}\u0002}"));
           return null;
       }
}
