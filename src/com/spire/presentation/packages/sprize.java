package com.spire.presentation.packages;

import java.util.Vector;

import java.security.SecureRandom;

public class sprize implements sprii {
   public static final String spr_u2046_ = "1.3.6.1.4.1.8301.3.1.3.3";
   private sprnye spr_u2122_;
   private byte[][] spr_u2021_;
   private sprvbf spr_u2022_;
   private int[] spr_u00AE_;
   private spraze spr_u00A9_;
   private sprgf spr_u2019_;
   private int spr_u00B6_;
   private int[] spr_u201C_;
   private spryf spr_u2018_;
   private int[] spr_u2020_;
   private boolean spr_u2026_ = false;
   private byte[][] spr_u203C_;
   private int spr_u201D_;
   private byte[][] spr_u2031_;

   @Override
   public void spr_u253A_/* $VF was: spr┺ */(sprgye sprgye) {
      this.spr_u2440__u222E_/* $VF was: spr⑀∮ */(sprgye);
   }

   @Override
   public sprsil spr_u2503_/* $VF was: spr┃ */() {
      return this.spr_u2504__u2046_/* $VF was: spr┄⁆ */();
   }

   public void spr_u2514__u2042_/* $VF was: spr└⁂ */(int i, SecureRandom securerandom) {
      sprvbf sprvbf;
      sprize sprize;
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
         sprvbf = new sprvbf(securerandom, new sprnye(aint.length, aint, aint1, aint2));
         sprize = this;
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
         sprvbf = new sprvbf(securerandom, new sprnye(aint3.length, aint3, aint5, aint7));
         sprize = this;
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
         sprvbf = new sprvbf(securerandom, new sprnye(aint4.length, aint4, aint6, aint8));
         sprize = this;
      }

      sprize.spr_u2440__u222E_/* $VF was: spr⑀∮ */(sprvbf);
   }

   public void spr_u2440__u222E_/* $VF was: spr⑀∮ */(sprgye sprgye) {
      this.spr_u2022_ = (sprvbf)sprgye;
      this.spr_u2122_ = new sprnye(
         this.spr_u2022_.spr_u25D1_/* $VF was: spr◑ */().spr_u2020__u2042_/* $VF was: spr†⁂ */(),
         this.spr_u2022_.spr_u25D1_/* $VF was: spr◑ */().spr_u250F__u2042_/* $VF was: spr┏⁂ */(),
         this.spr_u2022_.spr_u25D1_/* $VF was: spr◑ */().spr_u3027__u2042_/* $VF was: spr〧⁂ */(),
         this.spr_u2022_.spr_u25D1_/* $VF was: spr◑ */().spr_u2522__u2046_/* $VF was: spr┢⁆ */()
      );
      this.spr_u201D_ = this.spr_u2122_.spr_u2020__u2042_/* $VF was: spr†⁂ */();
      this.spr_u201C_ = this.spr_u2122_.spr_u250F__u2042_/* $VF was: spr┏⁂ */();
      this.spr_u2020_ = this.spr_u2122_.spr_u3027__u2042_/* $VF was: spr〧⁂ */();
      this.spr_u00AE_ = this.spr_u2122_.spr_u2522__u2046_/* $VF was: spr┢⁆ */();
      this.spr_u2031_ = new byte[this.spr_u201D_][this.spr_u00B6_];
      this.spr_u2021_ = new byte[this.spr_u201D_ - 1][this.spr_u00B6_];
      SecureRandom securerandom = sprgye.spr_u257D__u2046_/* $VF was: spr╽⁆ */();

      int i;
      for (int j = i = 0; j < this.spr_u201D_; j = i) {
         securerandom.nextBytes(this.spr_u2031_[i]);
         this.spr_u00A9_.spr_u250A__u203B_/* $VF was: spr┊※ */(this.spr_u2031_[i++]);
      }

      this.spr_u2026_ = true;
   }

   public sprize(spryf spryf) {
      this.spr_u2018_ = spryf;
      this.spr_u2019_ = spryf.spr_u2500_/* $VF was: spr─ */();
      this.spr_u00B6_ = this.spr_u2019_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */();
      this.spr_u00A9_ = new spraze(this.spr_u2019_);
   }


   private /* synthetic */ sprsil spr_u2504__u2046_() {
           int n;
           sprgze sprgze2;
           int n2;
           int n3;
           if (!this.spr_u2026_) {
               this.spr_u252F__u2046_();
           }
           byte[][][] byArrayArray = new byte[this.spr_u201D_][][];
           byte[][][] byArrayArray2 = new byte[this.spr_u201D_ - 1][][];
           sprkff[][] sprkffArrayArray = new sprkff[this.spr_u201D_][];
           sprkff[][] sprkffArrayArray2 = new sprkff[this.spr_u201D_ - 1][];
           Vector[] vectorArray = new Vector[this.spr_u201D_];
           Vector[] vectorArray2 = new Vector[this.spr_u201D_ - 1];
           Vector[][] vectorArray3 = new Vector[this.spr_u201D_][];
           Vector[][] vectorArray4 = new Vector[this.spr_u201D_ - 1][];
           int n4 = n3 = 0;
           while (n4 < this.spr_u201D_) {
               int n5 = n3;
               byArrayArray[n5] = new byte[this.spr_u201C_[n5]][this.spr_u00B6_];
               int n6 = n3;
               sprkffArrayArray[n6] = new sprkff[this.spr_u201C_[n3] - this.spr_u00AE_[n6]];
               if (n3 > 0) {
                   byArrayArray2[n3 - 1] = new byte[this.spr_u201C_[n3]][this.spr_u00B6_];
                   sprkffArrayArray2[n3 - 1] = new sprkff[this.spr_u201C_[n3] - this.spr_u00AE_[n3]];
               }
               vectorArray[n3] = new Vector();
               if (n3 > 0) {
                   vectorArray2[n3 - 1] = new Vector();
               }
               n4 = ++n3;
           }
           sprize sprize2 = this;
           byte[][] byArray = new byte[sprize2.spr_u201D_][sprize2.spr_u00B6_];
           byte[][] byArray2 = new byte[this.spr_u201D_ - 1][this.spr_u00B6_];
           sprize sprize3 = this;
           byte[][] byArray3 = new byte[sprize3.spr_u201D_][sprize3.spr_u00B6_];
           int n7 = n2 = 0;
           while (n7 < this.spr_u201D_) {
               System.arraycopy(this.spr_u2031_[n2], 0, byArray3[++n2], 0, this.spr_u00B6_);
               n7 = n2;
           }
           this.spr_u203C_ = new byte[this.spr_u201D_ - 1][this.spr_u00B6_];
           int n8 = n2 = this.spr_u201D_ - 1;
           while (n8 >= 0) {
               sprgze2 = n2 == this.spr_u201D_ - 1 ? this.spr_u252F__u203B_(null, vectorArray[n2], byArray3[n2], n2) : this.spr_u252F__u203B_(byArray[n2 + 1], vectorArray[n2], byArray3[n2], n2);
               int n9 = n = 0;
               while (n9 < this.spr_u201C_[n2]) {
                   System.arraycopy(sprgze2.spr_u2526__u203B_()[n], 0, byArrayArray[n2][++n], 0, this.spr_u00B6_);
                   n9 = n;
               }
               vectorArray3[n2] = sprgze2.spr_u25A8__u2042_();
               sprgze sprgze3 = sprgze2;
               sprkffArrayArray[n2] = sprgze3.spr_u2520__u203B_();
               System.arraycopy(sprgze3.spr_u2531__u2042_(), 0, byArray[--n2], 0, this.spr_u00B6_);
               n8 = n2;
           }
           int n10 = n2 = this.spr_u201D_ - 2;
           while (n10 >= 0) {
               sprgze2 = this.spr_u252D__u2042_(vectorArray2[n2], byArray3[n2 + 1], n2 + 1);
               int n11 = n = 0;
               while (n11 < this.spr_u201C_[n2 + 1]) {
                   System.arraycopy(sprgze2.spr_u2526__u203B_()[n], 0, byArrayArray2[n2][++n], 0, this.spr_u00B6_);
                   n11 = n;
               }
               vectorArray4[n2] = sprgze2.spr_u25A8__u2042_();
               int n12 = n2;
               sprkffArrayArray2[n12] = sprgze2.spr_u2520__u203B_();
               System.arraycopy(sprgze2.spr_u2531__u2042_(), 0, byArray2[n2], 0, this.spr_u00B6_);
               System.arraycopy(byArray3[n12 + 1], 0, this.spr_u2021_[--n2], 0, this.spr_u00B6_);
               n10 = n2;
           }
           spryxe spryxe2 = new spryxe(byArray[0], this.spr_u2122_);
           sprize sprize4 = this;
           sprize sprize5 = this;
           sprbcf sprbcf2 = new sprbcf(sprize4.spr_u2031_, sprize4.spr_u2021_, (byte[][][])byArrayArray, (byte[][][])byArrayArray2, (sprkff[][])sprkffArrayArray, (sprkff[][])sprkffArrayArray2, vectorArray, vectorArray2, vectorArray3, vectorArray4, byArray2, sprize5.spr_u203C_, sprize5.spr_u2122_, this.spr_u2018_);
           return new sprsil((spryye)spryxe2, (spryye)sprbcf2);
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
           sprvbf sprvbf2 = new sprvbf(null, new sprnye(nArray2.length, nArray2, nArray4, nArray6));
           this.spr_u2440__u222E_((sprgye)sprvbf2);
       }


   private /* synthetic */ sprgze spr_u252D__u2042_(Vector arg0, byte[] arg1, int arg2) {
           int n;
           byte[] byArray = new byte[this.spr_u201D_];
           sprgze sprgze2 = new sprgze(this.spr_u201C_[arg2], this.spr_u00AE_[arg2], this.spr_u2018_);
           sprgze2.spr_u232E__u203B_(arg0);
           int n2 = 3;
           int n3 = 0;
           int n4 = n = 0;
           while (n4 < 1 << this.spr_u201C_[arg2]) {
               if (n == n2 && n3 < this.spr_u201C_[arg2] - this.spr_u00AE_[arg2]) {
                   sprgze2.spr_u2585__u2042_(arg1, n3);
                   ++n3;
                   n2 *= 2;
               }
               byArray = this.spr_u00A9_.spr_u250A__u203B_(arg1);
               sprixe sprixe2 = new sprixe(byArray, this.spr_u2018_.spr_u2500_(), this.spr_u2020_[arg2]);
               sprgze2.spr_u25A2__u2046_(sprixe2.spr_u2157_());
               n4 = ++n;
           }
           if (sprgze2.spr_u2500__u203B_()) {
               return sprgze2;
           }
           System.err.println(spruns.spr_u2156__u201C_((String)"-\uffb2\u0000'\u0010;\u0006=C\r\u0002:\u000eo\r \u0000'C!\n,\u000b;C)\u0006=\u0017&\u0004o\b \r<\u0017=\u0016&\u0006=\u0017nBn"));
           return null;
       }


   private /* synthetic */ sprgze spr_u252F__u203B_(byte[] arg0, Vector arg1, byte[] arg2, int arg3) {
           int n;
           sprgze sprgze2;
           sprixe sprixe2;
           sprize sprize2 = this;
           byte[] byArray = new byte[sprize2.spr_u00B6_];
           byte[] byArray2 = new byte[sprize2.spr_u00B6_];
           byArray2 = sprize2.spr_u00A9_.spr_u250A__u203B_(arg2);
           sprgze sprgze3 = new sprgze(this.spr_u201C_[arg3], this.spr_u00AE_[arg3], this.spr_u2018_);
           sprgze3.spr_u232E__u203B_(arg1);
           if (arg3 == this.spr_u201D_ - 1) {
               sprixe2 = new sprixe(byArray2, this.spr_u2018_.spr_u2500_(), this.spr_u2020_[arg3]);
               byArray = sprixe2.spr_u2157_();
               sprgze2 = sprgze3;
           } else {
               sprixe2 = new sprixe(byArray2, this.spr_u2018_.spr_u2500_(), this.spr_u2020_[arg3]);
               this.spr_u203C_[arg3] = sprixe2.spr_u2030__u203B_(arg0);
               sprhaf sprhaf2 = new sprhaf(this.spr_u2018_.spr_u2500_(), this.spr_u2020_[arg3]);
               byArray = sprhaf2.spr_u2538__u2042_(arg0, this.spr_u203C_[arg3]);
               sprgze2 = sprgze3;
           }
           sprgze2.spr_u25A2__u2046_(byArray);
           int n2 = 3;
           int n3 = 0;
           int n4 = n = 1;
           while (n4 < 1 << this.spr_u201C_[arg3]) {
               if (n == n2 && n3 < this.spr_u201C_[arg3] - this.spr_u00AE_[arg3]) {
                   sprgze3.spr_u2585__u2042_(arg2, n3);
                   ++n3;
                   n2 *= 2;
               }
               byArray2 = this.spr_u00A9_.spr_u250A__u203B_(arg2);
               sprixe2 = new sprixe(byArray2, this.spr_u2018_.spr_u2500_(), this.spr_u2020_[arg3]);
               sprgze3.spr_u25A2__u2046_(sprixe2.spr_u2157_());
               n4 = ++n;
           }
           if (sprgze3.spr_u2500__u203B_()) {
               return sprgze3;
           }
           System.err.println(sprysha.spr_u2156__u201C_((String)"\bV?ZjY%T\"\u0017$^)_>\u0017,R8C#Pj\\%Y9C8B#R8Ck\u0016k"));
           return null;
       }
}
