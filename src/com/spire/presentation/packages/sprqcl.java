package com.spire.presentation.packages;

public class sprqcl implements spryy {
   private sprmr spr_u2018_;
   private byte[] spr_u2020_;
   private boolean spr_u2026_;
   private byte[] spr_u203C_;
   private byte[] spr_u201D_;
   private sprtpk spr_u2031_;

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return this.spr_u2018_.spr_u2589_/* $VF was: spr▉ */();
   }

   @Override
   public void spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(boolean i, sprbj sprbj) {
      this.spr_u2026_ = (boolean)i;
      if (sprbj instanceof sprbgk) {
         sprbj = ((sprbgk)sprbj).spr_u25D1_/* $VF was: spr◑ */();
      }

      if (sprbj instanceof sprtpk) {
         this.spr_u2031_ = (sprtpk)sprbj;
         this.spr_u201D_ = this.spr_u2020_;
      } else {
         if (sprbj instanceof sprkpk) {
            this.spr_u201D_ = ((sprkpk)sprbj).spr_u252A_/* $VF was: spr┪ */();
            this.spr_u2031_ = (sprtpk)((sprkpk)sprbj).spr_u25D1_/* $VF was: spr◑ */();
            if (this.spr_u201D_.length != 4) {
               throw new IllegalArgumentException(sprbqy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001a\u0010s*6(42;f=)'f67&'?f')sr"));
            }
         }
      }
   }

   @Override
   public byte[] spr_u252E__uFEFF__u2014_/* $VF was: spr┮﻿— */(byte[] abyte, int i, int j) {
      if (!this.spr_u2026_) {
         throw new IllegalStateException(sprldha.spr_u2156__u201C_/* $VF was: spr⅖“ */("\rj\u0017%\u0010`\u0017%\u0005j\u0011%\u0014w\u0002u\u0013l\rb"));
      }

      byte[] abyte6 = new byte[8];
      boolean flag = true;
      byte[] abyte1 = abyte6;
      byte[] abyte2 = sprpxe.spr_u2046__u2021_/* $VF was: spr⁆‡ */(j);
      System.arraycopy(this.spr_u201D_, 0, abyte1, 0, this.spr_u201D_.length);
      System.arraycopy(abyte2, 0, abyte1, this.spr_u201D_.length, abyte2.length);
      abyte6 = new byte[j];
      flag = true;
      byte[] abyte3 = abyte6;
      System.arraycopy(abyte, i, abyte3, 0, j);
      byte[] abyte4;
      if ((abyte4 = this.spr_u253B__u06E9_/* $VF was: spr┻۩ */(abyte3)).length != 8) {
         sprfxk sprfxk = new sprfxk(this.spr_u2018_);
         sprkpk sprkpk = new sprkpk(this.spr_u2031_, abyte1);
         sprfxk.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, sprkpk);
         return sprfxk.spr_u252E__uFEFF__u2014_/* $VF was: spr┮﻿— */(abyte4, 0, abyte4.length);
      }

      abyte6 = new byte[abyte4.length + abyte1.length];
      flag = true;
      byte[] abyte5 = abyte6;
      System.arraycopy(abyte1, 0, abyte5, 0, abyte1.length);
      System.arraycopy(abyte4, 0, abyte5, abyte1.length, abyte4.length);
      int l = 0;
      this.spr_u2018_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, this.spr_u2031_);

      for (int k = 0; l < abyte5.length; l = k) {
         this.spr_u2018_.spr_u2543_/* $VF was: spr╃ */(abyte5, k, abyte5, k);
         k += this.spr_u2018_.spr_u257C_/* $VF was: spr╼ */();
      }

      return abyte5;
   }

   @Override
   public byte[] spr_u2242__uFEFF__u2014_/* $VF was: spr≂﻿— */(byte[] abyte, int i, int j) throws sprull {
      if (this.spr_u2026_) {
         throw new IllegalStateException(sprbqy.spr_u2156__u201C_/* $VF was: spr⅖“ */("=)'f #'f5)!f&($426#/=!"));
      }

      int k;
      if ((k = j / 8) * 8 != j) {
         throw new sprull(
            sprldha.spr_u2156__u201C_/* $VF was: spr⅖“ */("p\rr\u0011d\u0013%\u0007d\u0017dCh\u0016v\u0017%\u0001`CdCh\u0016i\u0017l\u0013i\u0006%\fcC=Cg\u001aq\u0006v")
         );
      }

      if (k <= 1) {
         throw new sprull(sprbqy.spr_u2156__u201C_/* $VF was: spr⅖“ */("3=1!'#f7'''s+&5'f1#s''f?#25'fbps$*265"));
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
         this.spr_u2018_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(false, this.spr_u2031_);

         for (int l = 0; i2 < abyte1.length; i2 = l) {
            this.spr_u2018_.spr_u2543_/* $VF was: spr╃ */(abyte1, l, abyte2, l);
            l += this.spr_u2018_.spr_u257C_/* $VF was: spr╼ */();
         }

         byte[] abyte10 = new byte[8];
         boolean flag2 = true;
         this.spr_u203C_ = abyte10;
         System.arraycopy(abyte2, 0, this.spr_u203C_, 0, this.spr_u203C_.length);
         abyte9 = new byte[abyte2.length - this.spr_u203C_.length];
         flag1 = true;
         abyte3 = abyte9;
         System.arraycopy(abyte2, this.spr_u203C_.length, abyte3, 0, abyte3.length);
      } else {
         abyte3 = this.spr_u224C__u06E9_/* $VF was: spr≌۩ */(abyte, i, j);
      }

      abyte9 = new byte[4];
      flag1 = true;
      byte[] abyte8 = abyte9;
      abyte9 = new byte[4];
      flag1 = true;
      byte[] abyte4 = abyte9;
      System.arraycopy(this.spr_u203C_, 0, abyte8, 0, abyte8.length);
      System.arraycopy(this.spr_u203C_, abyte8.length, abyte4, 0, abyte4.length);
      int i1 = sprpxe.spr_u246B__u201D_/* $VF was: spr⑫” */(abyte4, 0);
      boolean flag = true;
      if (!sproze.spr_u233C__u2021_/* $VF was: spr⌼‡ */(abyte8, this.spr_u201D_)) {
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
      if ((l1 = j1 - i1) >= 8 || l1 < 0) {
         flag = false;
         l1 = 4;
      }

      abyte9 = new byte[l1];
      flag1 = true;
      byte[] abyte5 = abyte9;
      abyte9 = new byte[l1];
      flag1 = true;
      byte[] abyte6 = abyte9;
      System.arraycopy(abyte3, abyte3.length - l1, abyte6, 0, l1);
      if (!sproze.spr_u233C__u2021_/* $VF was: spr⌼‡ */(abyte6, abyte5)) {
         flag = false;
      }

      if (!flag) {
         throw new sprull(sprldha.spr_u2156__u201C_/* $VF was: spr⅖“ */("f\u000b`\u0000n\u0010p\u000e%\u0005d\ni\u0006a"));
      }

      abyte9 = new byte[i1];
      flag1 = true;
      byte[] abyte7 = abyte9;
      System.arraycopy(abyte3, 0, abyte7, 0, abyte7.length);
      return abyte7;
   }

   public sprqcl(sprmr sprmr) {
      byte[] abyte = new byte[4];
      boolean flag = true;
      abyte[0] = -90;
      abyte[1] = 89;
      abyte[2] = 89;
      abyte[3] = -90;
      this.spr_u2020_ = abyte;
      this.spr_u201D_ = this.spr_u2020_;
      this.spr_u203C_ = null;
      this.spr_u2018_ = sprmr;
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
      com.spire.presentation.packages.sprmr recoveredValue18 = ((com.spire.presentation.packages.sprqcl)(this)).spr_u2018_;
      com.spire.presentation.packages.sprtpk recoveredValue19 = ((com.spire.presentation.packages.sprqcl)(this)).spr_u2031_;
      ((com.spire.presentation.packages.sprmr)(recoveredValue18)).spr_u25A8__uFEFF__u2014_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprbj)(recoveredValue19));
      int recoveredValue20 = (arg2 / 8);
      int recoveredValue21 = recoveredValue20;
      int recoveredValue22 = (recoveredValue20 - 1);
      int recoveredValue23 = recoveredValue22;
      int recoveredValue24 = 5;
      int recoveredValue25 = (int)(recoveredValue24);
      int recoveredValue26 = (int)(5);
      looprecoveredValue27: while (true) {
         if (recoveredValue26 < 0) {
            ((com.spire.presentation.packages.sprqcl)(this)).spr_u203C_ = recoveredValue8;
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
                        com.spire.presentation.packages.sprmr recoveredValue47 = ((com.spire.presentation.packages.sprqcl)(this)).spr_u2018_;
                        int recoveredValue48 = ((com.spire.presentation.packages.sprmr)(recoveredValue47)).spr_u2543_((byte[])(recoveredValue12), (int)(0), (byte[])(recoveredValue12), (int)(0));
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
