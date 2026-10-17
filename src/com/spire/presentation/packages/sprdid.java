package com.spire.presentation.packages;

public class sprdid implements spryn {
   private byte[] spr_u2018_;
   private sprnld spr_u2020_;
   private byte[] spr_u2026_;
   private boolean spr_u203C_;
   private sprff spr_u201D_;
   private byte[] spr_u2031_;

   @Override
   public void spr_u2510_/* $VF was: spr┐ */(boolean i, sprt sprt) {
      this.spr_u203C_ = (boolean)i;
      if (sprt instanceof spraed) {
         sprt = ((spraed)sprt).spr_u25D1_/* $VF was: spr◑ */();
      }

      if (sprt instanceof sprnld) {
         this.spr_u2020_ = (sprnld)sprt;
      } else {
         if (sprt instanceof sprnjd) {
            this.spr_u2026_ = ((sprnjd)sprt).spr_u252A_/* $VF was: spr┪ */();
            this.spr_u2020_ = (sprnld)((sprnjd)sprt).spr_u25D1_/* $VF was: spr◑ */();
            if (this.spr_u2026_.length != 4) {
               throw new IllegalArgumentException(sprdfj.spr_u2156__u201C_/* $VF was: spr⅖“ */("S\u0005:?\u007f=}'rst<ns\u007f\"o2vsn<:g"));
            }
         }
      }
   }

   @Override
   public byte[] spr_u2242__uFEFF__u2014_/* $VF was: spr≂﻿— */(byte[] abyte, int i, int j) throws sprpjd {
      if (this.spr_u203C_) {
         throw new IllegalStateException(sprbfc.spr_u2156__u201C_/* $VF was: spr⅖“ */("s|i3nvi3{|o3h}ja|cmzst"));
      }

      int k;
      if ((k = j / 8) * 8 != j) {
         throw new sprpjd(sprdfj.spr_u2156__u201C_/* $VF was: spr⅖“ */("&t$h2js~2n2:>o nsx6:2:>o?n:j?\u007fsu5:k:1c'\u007f "));
      }

      if (k == 1) {
         throw new sprpjd(sprbfc.spr_u2156__u201C_/* $VF was: spr⅖“ */("fsdorm3yrir=~h`i3\u007fv=ri3qv|`i3,%=qdgx`"));
      }

      byte[] abyte9 = new byte[j];
      boolean flag1 = true;
      byte[] abyte1 = abyte9;
      System.arraycopy(abyte, i, abyte1, 0, j);
      abyte9 = new byte[j];
      flag1 = true;
      byte[] abyte2 = abyte9;
      byte[] abyte3;
      if (k == 2) {
         int i2 = 0;
         this.spr_u201D_.spr_u2510_/* $VF was: spr┐ */(false, this.spr_u2020_);

         for (int l = 0; i2 < abyte1.length; i2 = l) {
            this.spr_u201D_.spr_u2543_/* $VF was: spr╃ */(abyte1, l, abyte2, l);
            l += this.spr_u201D_.spr_u257C_/* $VF was: spr╼ */();
         }

         byte[] abyte10 = new byte[8];
         boolean flag2 = true;
         this.spr_u2031_ = abyte10;
         System.arraycopy(abyte2, 0, this.spr_u2031_, 0, this.spr_u2031_.length);
         abyte9 = new byte[abyte2.length - this.spr_u2031_.length];
         flag1 = true;
         abyte3 = abyte9;
         System.arraycopy(abyte2, this.spr_u2031_.length, abyte3, 0, abyte3.length);
      } else {
         abyte3 = this.spr_u224C__u06E9_/* $VF was: spr≌۩ */(abyte, i, j);
      }

      abyte9 = new byte[4];
      flag1 = true;
      byte[] abyte8 = abyte9;
      abyte9 = new byte[4];
      flag1 = true;
      byte[] abyte4 = abyte9;
      System.arraycopy(this.spr_u2031_, 0, abyte8, 0, abyte8.length);
      System.arraycopy(this.spr_u2031_, abyte8.length, abyte4, 0, abyte4.length);
      int i1 = sprtsa.spr_u246B__u201D_/* $VF was: spr⑫” */(abyte4, 0);
      boolean flag = true;
      if (!sprzra.spr_u233C__u2021_/* $VF was: spr⌼‡ */(abyte8, this.spr_u2026_)) {
         flag = false;
      }

      int j1;
      int k1 = (j1 = abyte3.length) - 8;
      if (i1 <= k1) {
         flag = false;
      }

      if (i1 > j1) {
         flag = false;
      }

      int l1;
      abyte9 = new byte[l1 = j1 - i1];
      flag1 = true;
      byte[] abyte5 = abyte9;
      abyte9 = new byte[l1];
      flag1 = true;
      byte[] abyte6 = abyte9;
      System.arraycopy(abyte3, abyte3.length - l1, abyte6, 0, l1);
      if (!sprzra.spr_u233C__u2021_/* $VF was: spr⌼‡ */(abyte6, abyte5)) {
         flag = false;
      }

      abyte9 = new byte[i1];
      flag1 = true;
      byte[] abyte7 = abyte9;
      System.arraycopy(abyte3, 0, abyte7, 0, abyte7.length);
      if (!flag) {
         throw new sprpjd(sprdfj.spr_u2156__u201C_/* $VF was: spr⅖“ */("0r6y8i&ws|2s?\u007f7"));
      } else {
         return abyte7;
      }
   }

   public sprdid(sprff sprff) {
      byte[] abyte = new byte[4];
      boolean flag = true;
      abyte[0] = -90;
      abyte[1] = 89;
      abyte[2] = 89;
      abyte[3] = -90;
      this.spr_u2018_ = abyte;
      this.spr_u2026_ = this.spr_u2018_;
      this.spr_u2031_ = null;
      this.spr_u201D_ = sprff;
   }

   @Override
   public byte[] spr_u252E__uFEFF__u2014_/* $VF was: spr┮﻿— */(byte[] abyte, int i, int j) {
      if (!this.spr_u203C_) {
         throw new IllegalStateException(sprbfc.spr_u2156__u201C_/* $VF was: spr⅖“ */("s|i3nvi3{|o3ja|cmzst"));
      }

      byte[] abyte6 = new byte[8];
      boolean flag = true;
      byte[] abyte1 = abyte6;
      byte[] abyte2 = sprtsa.spr_u2046__u2021_/* $VF was: spr⁆‡ */(j);
      System.arraycopy(this.spr_u2026_, 0, abyte1, 0, this.spr_u2026_.length);
      System.arraycopy(abyte2, 0, abyte1, this.spr_u2026_.length, abyte2.length);
      abyte6 = new byte[j];
      flag = true;
      byte[] abyte3 = abyte6;
      System.arraycopy(abyte, i, abyte3, 0, j);
      byte[] abyte4;
      if ((abyte4 = this.spr_u253B__u06E9_/* $VF was: spr┻۩ */(abyte3)).length != 8) {
         sprtkd sprtkd = new sprtkd(this.spr_u201D_);
         sprnjd sprnjd = new sprnjd(this.spr_u2020_, abyte1);
         sprtkd.spr_u2510_/* $VF was: spr┐ */(true, sprnjd);
         return sprtkd.spr_u252E__uFEFF__u2014_/* $VF was: spr┮﻿— */(abyte4, i, abyte4.length);
      }

      abyte6 = new byte[abyte4.length + abyte1.length];
      flag = true;
      byte[] abyte5 = abyte6;
      System.arraycopy(abyte1, 0, abyte5, 0, abyte1.length);
      System.arraycopy(abyte4, 0, abyte5, abyte1.length, abyte4.length);
      int l = 0;
      this.spr_u201D_.spr_u2510_/* $VF was: spr┐ */(true, this.spr_u2020_);

      for (int k = 0; l < abyte5.length; l = k) {
         this.spr_u201D_.spr_u2543_/* $VF was: spr╃ */(abyte5, k, abyte5, k);
         k += this.spr_u201D_.spr_u257C_/* $VF was: spr╼ */();
      }

      return abyte5;
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return this.spr_u201D_.spr_u2589_/* $VF was: spr▉ */();
   }

   private byte[] spr_u253B__u06E9_(byte[] arg0) {
      int recoveredValue0 = arg0.length;
      int recoveredValue1 = recoveredValue0;
      int recoveredValue2 = (recoveredValue0 % 8);
      int recoveredValue3 = (8 - recoveredValue2);
      int recoveredValue4 = (recoveredValue3 % 8);
      int recoveredValue5 = recoveredValue4;
      int recoveredValue6 = (recoveredValue1 + recoveredValue5);
      byte[] recoveredValue7 = new byte[recoveredValue6];
      byte[] recoveredValue8 = recoveredValue7;
      java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(0), (java.lang.Object)(recoveredValue8), (int)(0), (int)(recoveredValue1));
      if (recoveredValue5 == 0) {
         return (byte[])(recoveredValue8);
      } else {
         byte[] recoveredValue9 = new byte[recoveredValue5];
         java.lang.System.arraycopy((java.lang.Object)(recoveredValue9), (int)(0), (java.lang.Object)(recoveredValue8), (int)(recoveredValue1), (int)(recoveredValue5));
         return (byte[])(recoveredValue8);
      }
   }

   private byte[] spr_u224C__u06E9_(byte[] arg0, int arg1, int arg2) {
      byte[] recoveredValue0 = new byte[8];
      byte[] recoveredValue1 = recoveredValue0;
      int recoveredValue2 = recoveredValue1.length;
      int recoveredValue3 = (arg2 - recoveredValue2);
      byte[] recoveredValue4 = new byte[recoveredValue3];
      byte[] recoveredValue5 = recoveredValue4;
      int recoveredValue6 = recoveredValue1.length;
      byte[] recoveredValue7 = new byte[recoveredValue6];
      byte[] recoveredValue8 = recoveredValue7;
      int recoveredValue9 = recoveredValue1.length;
      int recoveredValue10 = (8 + recoveredValue9);
      byte[] recoveredValue11 = new byte[recoveredValue10];
      byte[] recoveredValue12 = recoveredValue11;
      int recoveredValue13 = recoveredValue1.length;
      java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(arg1), (java.lang.Object)(recoveredValue8), (int)(0), (int)(recoveredValue13));
      int recoveredValue14 = recoveredValue1.length;
      int recoveredValue15 = (arg1 + recoveredValue14);
      int recoveredValue16 = recoveredValue1.length;
      int recoveredValue17 = (arg2 - recoveredValue16);
      java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(recoveredValue15), (java.lang.Object)(recoveredValue5), (int)(0), (int)(recoveredValue17));
      com.spire.presentation.packages.sprff recoveredValue18 = ((com.spire.presentation.packages.sprdid)(this)).spr_u201D_;
      com.spire.presentation.packages.sprnld recoveredValue19 = ((com.spire.presentation.packages.sprdid)(this)).spr_u2020_;
      ((com.spire.presentation.packages.sprff)(recoveredValue18)).spr_u2510_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue19));
      int recoveredValue20 = (arg2 / 8);
      int recoveredValue21 = recoveredValue20;
      int recoveredValue22 = (recoveredValue20 - 1);
      int recoveredValue23 = recoveredValue22;
      int recoveredValue24 = 5;
      int recoveredValue25 = (int)(recoveredValue24);
      int recoveredValue26 = (int)(5);
      looprecoveredValue27: while (true) {
         if (recoveredValue26 < 0) {
            ((com.spire.presentation.packages.sprdid)(this)).spr_u2031_ = recoveredValue8;
            return (byte[])(recoveredValue5);
         } else {
            int recoveredValue28 = recoveredValue23;
            int recoveredValue29 = (int)(recoveredValue28);
            int recoveredValue30 = (int)(recoveredValue23);
            looprecoveredValue31: while (true) {
               if (recoveredValue30 < 1) {
                  int recoveredValue32 = recoveredValue25 + (-1);
                  int recoveredValue33 = (int)(recoveredValue32);
                  int recoveredValue34 = (int)(recoveredValue32);
                  recoveredValue25 = recoveredValue33;
                  recoveredValue26 = recoveredValue34;
                  continue looprecoveredValue27;
               } else {
                  int recoveredValue35 = recoveredValue1.length;
                  java.lang.System.arraycopy((java.lang.Object)(recoveredValue8), (int)(0), (java.lang.Object)(recoveredValue12), (int)(0), (int)(recoveredValue35));
                  int recoveredValue36 = (recoveredValue29 - 1);
                  int recoveredValue37 = (8 * recoveredValue36);
                  int recoveredValue38 = recoveredValue1.length;
                  java.lang.System.arraycopy((java.lang.Object)(recoveredValue5), (int)(recoveredValue37), (java.lang.Object)(recoveredValue12), (int)(recoveredValue38), (int)(8));
                  int recoveredValue39 = (recoveredValue23 * recoveredValue25);
                  int recoveredValue40 = (recoveredValue39 + recoveredValue29);
                  int recoveredValue41 = recoveredValue40;
                  int recoveredValue42 = 1;
                  int recoveredValue43 = (int)(recoveredValue41);
                  int recoveredValue44 = (int)(recoveredValue42);
                  int recoveredValue45 = (int)(recoveredValue41);
                  looprecoveredValue46: while (true) {
                     if (recoveredValue45 == 0) {
                        com.spire.presentation.packages.sprff recoveredValue47 = ((com.spire.presentation.packages.sprdid)(this)).spr_u201D_;
                        int recoveredValue48 = ((com.spire.presentation.packages.sprff)(recoveredValue47)).spr_u2543_((byte[])(recoveredValue12), (int)(0), (byte[])(recoveredValue12), (int)(0));
                        java.lang.System.arraycopy((java.lang.Object)(recoveredValue12), (int)(0), (java.lang.Object)(recoveredValue8), (int)(0), (int)(8));
                        int recoveredValue49 = (recoveredValue29 - 1);
                        int recoveredValue50 = recoveredValue29 + (-1);
                        int recoveredValue51 = (8 * recoveredValue49);
                        java.lang.System.arraycopy((java.lang.Object)(recoveredValue12), (int)(8), (java.lang.Object)(recoveredValue5), (int)(recoveredValue51), (int)(8));
                        int recoveredValue52 = (int)(recoveredValue50);
                        int recoveredValue53 = (int)(recoveredValue50);
                        recoveredValue29 = recoveredValue52;
                        recoveredValue30 = recoveredValue53;
                        continue looprecoveredValue31;
                     } else {
                        byte recoveredValue54 = (byte)(recoveredValue43);
                        byte recoveredValue55 = recoveredValue54;
                        int recoveredValue56 = recoveredValue1.length;
                        int recoveredValue57 = (recoveredValue56 - recoveredValue44);
                        byte recoveredValue58 = recoveredValue12[recoveredValue57];
                        int recoveredValue59 = (recoveredValue58 ^ recoveredValue55);
                        byte recoveredValue60 = (byte)(recoveredValue59);
                        recoveredValue12[recoveredValue57] = recoveredValue60;
                        int recoveredValue61 = recoveredValue44 + (1);
                        int recoveredValue62 = (recoveredValue43 >>> 8);
                        int recoveredValue63 = recoveredValue62;
                        int recoveredValue64 = (int)(recoveredValue63);
                        int recoveredValue65 = (int)(recoveredValue61);
                        int recoveredValue66 = (int)(recoveredValue63);
                        recoveredValue43 = recoveredValue64;
                        recoveredValue44 = recoveredValue65;
                        recoveredValue45 = recoveredValue66;
                        continue looprecoveredValue46;
                     }
                  }
               }
            }
         }
      }
   }
}
