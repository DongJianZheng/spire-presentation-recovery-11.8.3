package com.spire.presentation.packages;


import com.spire.presentation.packages.sprbj;
import com.spire.presentation.packages.sprddl;
import com.spire.presentation.packages.sprfdl;
import com.spire.presentation.packages.spriw;
import com.spire.presentation.packages.sprjbl;
import com.spire.presentation.packages.sprkpk;
import com.spire.presentation.packages.sprlrk;
import com.spire.presentation.packages.sprmsk;
import com.spire.presentation.packages.sprseo;
import com.spire.presentation.packages.sprtpk;
import com.spire.presentation.packages.sprull;
import com.spire.presentation.packages.sprvzca;
import com.spire.presentation.packages.sprwjl;
import com.spire.presentation.packages.sprxq;
import com.spire.presentation.packages.sprybl;
import java.io.ByteArrayOutputStream;

public class sprhuk implements spriw {
   private byte[] spr_u222E_;
   private final int spr_u232C_;
   private final byte[][] spr_u224B_;
   private final ByteArrayOutputStream spr_uFE34_ = new ByteArrayOutputStream();
   private final int spr_u2042_;
   private final int spr_u2030_;
   private final int spr_uFE3C_;
   private final byte[][] spr_u2023_;
   private boolean spr_u2013_;
   private boolean spr_uFEFF__u2014_;
   private byte[] spr_u00AC_;
   private final int spr_uFE3B_;
   private final int spr_u203B_;
   private boolean spr_u00A7_;
   private byte[] spr_u2046_;
   private final int spr_u2122_;
   private final int spr_u2021_;
   private byte[][] spr_u2022_;
   private final int spr_u00AE_;
   private byte[] spr_u00A9_;
   private final byte[] spr_u2019_;
   private final int spr_u00B6_;
   private final int spr_u201C_;
   private final int spr_u2018_;
   private final int spr_u2020_;
   private final ByteArrayOutputStream spr_u2026_ = new ByteArrayOutputStream();
   private boolean spr_u203C_;
   private final int spr_u201D_;
   private byte[] spr_u2031_;

   @Override
   public int spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(byte[] abyte, int i, int j, byte[] abyte1, int k) throws sprddl {
      if (i + j > abyte.length) {
         throw new sprddl(sprseo.spr_u2156__u201C_/* $VF was: spr⅖“ */(";;\" &u0 437'r!=:r&:: !"));
      }

      this.spr_u2026_.write(abyte, i, j);
      return 0;
   }

   public int spr_u257C_/* $VF was: spr╼ */() {
      return this.spr_u2122_;
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return sprvzca.spr_u2156__u201C_/* $VF was: spr⅖“ */("0\u0010\u000f\f\u000f\u0016M:\u0005\u001d\u0014\u0014\u0005X!=!<");
   }

   @Override
   public void spr_u2555_/* $VF was: spr╕ */(byte i) {
      this.spr_uFE34_.write(i);
   }

   @Override
   public int spr_u2584__uFEFF__u2014_/* $VF was: spr▄﻿— */(int i) {
      return i + 16;
   }

   @Override
   public byte[] spr_u2444_/* $VF was: spr⑄ */() {
      return this.spr_u2031_;
   }

   @Override
   public int spr_u00A9__uFEFF__u2014_/* $VF was: spr©﻿— */(byte i, byte[] abyte, int j) throws sprddl {
      byte[] abyte1 = new byte[1];
      boolean flag = true;
      abyte1[0] = (byte)i;
      return this.spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(abyte1, 0, 1, abyte, j);
   }

   @Override
   public void spr_u233B__uFEFF__u2014_/* $VF was: spr⌻﻿— */(byte[] abyte, int i, int j) {
      if (i + j > abyte.length) {
         throw new sprddl(sprseo.spr_u2156__u201C_/* $VF was: spr⅖“ */(";;\" &u0 437'r!=:r&:: !"));
      }

      this.spr_uFE34_.write(abyte, i, j);
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) throws IllegalStateException, sprull {
      if (!this.spr_uFEFF__u2014_) {
         throw new IllegalArgumentException(
            sprvzca.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               ".\u001d\u0005\u001c@\u001b\u0001\u0014\fX\t\u0016\t\f@\u001e\u0015\u0016\u0003\f\t\u0017\u000eX\u0002\u001d\u0006\u0017\u0012\u001d@\u001d\u000e\u001b\u0012\u0001\u0010\f\t\u0017\u000eW\u0004\u001d\u0003\n\u0019\b\u0014\u0011\u000f\u0016"
            )
         );
      }

      int j = this.spr_u2026_.size() - (this.spr_u2013_ ? 0 : 16);
      if ((!this.spr_u2013_ || j + 16 + i <= abyte.length) && (this.spr_u2013_ || j + i <= abyte.length)) {
         byte[] abyte1 = this.spr_u2026_.toByteArray();
         byte b0 = 0;
         this.spr_u00A9_ = this.spr_uFE34_.toByteArray();
         int k;
         if ((k = this.spr_u00A9_.length) != 0 || j != 0) {
            this.spr_u203C_ = false;
         }

         boolean flag;
         int j3;
         if (j != 0) {
            flag = true;
            j3 = k;
         } else {
            flag = false;
            j3 = k;
         }

         byte b1 = this.spr_u2447__u244A_/* $VF was: spr⑇⑊ */(flag, j3 % this.spr_u2122_ == 0, (byte)3, (byte)4);
         if (k != 0) {
            flag = true;
            j3 = j;
         } else {
            flag = false;
            j3 = j;
         }

         byte b2 = this.spr_u2447__u244A_/* $VF was: spr⑇⑊ */(flag, j3 % this.spr_u2122_ == 0, (byte)5, (byte)6);
         if (k != 0) {
            int i1 = (k + this.spr_u2122_ - 1) / this.spr_u2122_;

            int l;
            for (int i3 = l = 0; i3 < i1 - 1; i3 = l) {
               this.spr_u2327__u2449_/* $VF was: spr⌧⑉ */();
               j3 = l * this.spr_u2122_;
               l++;
               this.spr_u2523__u2449_/* $VF was: spr┣⑉ */(this.spr_u00A9_, j3, this.spr_u2122_);
            }

            this.spr_u2327__u2449_/* $VF was: spr⌧⑉ */();
            int j1 = k - l * this.spr_u2122_;
            this.spr_u2523__u2449_/* $VF was: spr┣⑉ */(this.spr_u00A9_, l * this.spr_u2122_, j1);
            if (j1 < this.spr_u2122_) {
               this.spr_u00AC_[j1] = (byte)(this.spr_u00AC_[j1] ^ 1);
            }

            this.spr_u00AC_[this.spr_u00B6_ - 1] = (byte)(this.spr_u00AC_[this.spr_u00B6_ - 1] ^ b1 << this.spr_u2030_);
         }

         if (j != 0) {
            int i2 = (j + this.spr_u2122_ - 1) / this.spr_u2122_;

            int k1;
            for (int k2 = k1 = 0; k2 < i2 - 1; k2 = k1) {
               this.spr_u2327__u2449_/* $VF was: spr⌧⑉ */();
               j3 = i + k1 * this.spr_u2122_;
               int k3 = b0 + k1 * this.spr_u2122_;
               k1++;
               this.spr_u2542__u2449_/* $VF was: spr╂⑉ */(abyte, j3, abyte1, k3, this.spr_u2122_);
            }

            this.spr_u2327__u2449_/* $VF was: spr⌧⑉ */();
            int j2 = j - k1 * this.spr_u2122_;
            this.spr_u2542__u2449_/* $VF was: spr╂⑉ */(abyte, i + k1 * this.spr_u2122_, abyte1, b0 + k1 * this.spr_u2122_, j2);
            if (j2 < this.spr_u2122_) {
               this.spr_u00AC_[j2] = (byte)(this.spr_u00AC_[j2] ^ 1);
            }

            this.spr_u00AC_[this.spr_u00B6_ - 1] = (byte)(this.spr_u00AC_[this.spr_u00B6_ - 1] ^ b2 << this.spr_u2030_);
         }

         i += j;
         if (this.spr_u203C_) {
            this.spr_u00AC_[this.spr_u00B6_ - 1] = (byte)(this.spr_u00AC_[this.spr_u00B6_ - 1] ^ 1 << this.spr_u2030_);
         }

         this.spr_u2327__u2449_/* $VF was: spr⌧⑉ */();
         byte[] abyte2 = new byte[16];
         boolean flag1 = true;
         this.spr_u2031_ = abyte2;
         System.arraycopy(this.spr_u00AC_, 0, this.spr_u2031_, 0, 16);
         sprhuk sprhuk;
         if (this.spr_u2013_) {
            sprhuk = this;
            j += 16;
            System.arraycopy(this.spr_u2031_, 0, abyte, i, 16);
         } else {
            int l1;
            for (int l2 = l1 = 0; l2 < 16; l2 = ++l1) {
               if (this.spr_u2031_[l1] != abyte1[j + l1]) {
                  throw new IllegalArgumentException(
                     sprvzca.spr_u2156__u201C_/* $VF was: spr⅖“ */("-\u0019\u0003X\u0004\u0017\u0005\u000b@\u0016\u000f\f@\u0015\u0001\f\u0003\u0010")
                  );
               }
            }

            sprhuk = this;
         }

         sprhuk.spr_uFEFF__u2014__u06E9_/* $VF was: spr﻿—۩ */(false);
         return j;
      } else {
         throw new sprwjl(sprseo.spr_u2156__u201C_/* $VF was: spr⅖“ */(":'!\" &u0 437'r!=:r&:: !"));
      }
   }

   @Override
   public int spr_u2538__uFEFF__u2014_/* $VF was: spr┸﻿— */(int i) {
      return i;
   }

   public int spr_u3180__u2449_/* $VF was: sprㆀ⑉ */() {
      return 16;
   }

   @Override
   public void spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(boolean i, sprbj sprbj) throws IllegalArgumentException {
      this.spr_u2013_ = (boolean)i;
      if (!(sprbj instanceof sprkpk)) {
         throw new IllegalArgumentException(
            sprseo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005::&:<x\u001007!>0r\u0014\u0017\u0014\u0016u;;;!r%3'387!7'!u? !!r<<6> 60r4<u\u001b\u0003")
         );
      }

      sprkpk sprkpk = (sprkpk)sprbj;
      this.spr_u2046_ = sprkpk.spr_u252A_/* $VF was: spr┪ */();
      if (this.spr_u2046_ == null || this.spr_u2046_.length != 16) {
         throw new IllegalArgumentException(
            sprvzca.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "0\u0010\u000f\f\u000f\u0016M:\u0005\u001d\u0014\u0014\u0005X!=!<@\n\u0005\t\u0015\u0011\u0012\u001d\u0013X\u0005\u0000\u0001\u001b\u0014\u0014\u0019XQN@\u001a\u0019\f\u0005\u000b@\u0017\u0006X)."
            )
         );
      }

      if (!(sprkpk.spr_u25D1_/* $VF was: spr◑ */() instanceof sprtpk)) {
         throw new IllegalArgumentException(
            sprseo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005::&:<x\u001007!>0r\u0014\u0017\u0014\u0016u;;;!r%3'387!7'!u? !!r<<6> 60r4r>7,")
         );
      }

      sprtpk sprtpk = (sprtpk)sprkpk.spr_u25D1_/* $VF was: spr◑ */();
      this.spr_u222E_ = sprtpk.spr_u2447_/* $VF was: spr⑇ */();
      if (this.spr_u222E_.length != 16) {
         throw new IllegalArgumentException(
            sprvzca.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "0\u0010\u000f\f\u000f\u0016M:\u0005\u001d\u0014\u0014\u0005X!=!<@\u0013\u0005\u0001@\u0015\u0015\u000b\u0014X\u0002\u001d@IR@@\u001a\t\f\u0013X\f\u0017\u000e\u001f"
            )
         );
      }

      sprybl.spr_u322C__u20DD__u246B_/* $VF was: spr㈬⃝⑫ */(new sprfdl(this.spr_u2589_/* $VF was: spr▉ */(), 128, sprbj, sprlrk.spr_u251C__u2446_/* $VF was: spr├⑆ */((boolean)i)));
      byte[] abyte1 = new byte[this.spr_u00B6_];
      boolean flag = true;
      this.spr_u00AC_ = abyte1;
      this.spr_u2022_ = new byte[8][8];
      byte[] abyte = new byte[16];
      boolean flag1 = true;
      this.spr_u2031_ = abyte;
      this.spr_uFEFF__u2014_ = true;
      this.spr_uFEFF__u2014__u06E9_/* $VF was: spr﻿—۩ */(false);
   }

   public int spr_u25A0__u2449_/* $VF was: spr■⑉ */() {
      return 16;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public sprhuk(sprjbl sprjbl) {
      this.spr_u232C_ = 16;
      this.spr_u2042_ = 16;
      this.spr_uFE3B_ = 16;
      this.spr_u00AE_ = 12;
      this.spr_u201D_ = 8;
      this.spr_uFE3C_ = 3;
      this.spr_u203B_ = 7;
      this.spr_u201C_ = 64;
      this.spr_u2018_ = 4;
      this.spr_u2021_ = 3;
      byte[][] abyte14 = new byte[8][];
      boolean flag = true;
      abyte14[0] = new byte[]{1, 3, 7, 14, 13, 11, 6, 12, 9, 2, 5, 10};
      byte[] abyte = new byte[12];
      boolean flag2 = true;
      abyte[0] = 0;
      abyte[1] = 2;
      abyte[2] = 6;
      abyte[3] = 15;
      abyte[4] = 12;
      abyte[5] = 10;
      abyte[6] = 7;
      abyte[7] = 13;
      abyte[8] = 8;
      abyte[9] = 3;
      abyte[10] = 4;
      abyte[11] = 11;
      abyte14[1] = abyte;
      byte[] abyte1 = new byte[12];
      flag2 = true;
      abyte1[0] = 2;
      abyte1[1] = 0;
      abyte1[2] = 4;
      abyte1[3] = 13;
      abyte1[4] = 14;
      abyte1[5] = 8;
      abyte1[6] = 5;
      abyte1[7] = 15;
      abyte1[8] = 10;
      abyte1[9] = 1;
      abyte1[10] = 6;
      abyte1[11] = 9;
      abyte14[2] = abyte1;
      byte[] abyte2 = new byte[12];
      flag2 = true;
      abyte2[0] = 6;
      abyte2[1] = 4;
      abyte2[2] = 0;
      abyte2[3] = 9;
      abyte2[4] = 10;
      abyte2[5] = 12;
      abyte2[6] = 1;
      abyte2[7] = 11;
      abyte2[8] = 14;
      abyte2[9] = 5;
      abyte2[10] = 2;
      abyte2[11] = 13;
      abyte14[3] = abyte2;
      byte[] abyte3 = new byte[12];
      flag2 = true;
      abyte3[0] = 14;
      abyte3[1] = 12;
      abyte3[2] = 8;
      abyte3[3] = 1;
      abyte3[4] = 2;
      abyte3[5] = 4;
      abyte3[6] = 9;
      abyte3[7] = 3;
      abyte3[8] = 6;
      abyte3[9] = 13;
      abyte3[10] = 10;
      abyte3[11] = 5;
      abyte14[4] = abyte3;
      byte[] abyte4 = new byte[12];
      flag2 = true;
      abyte4[0] = 15;
      abyte4[1] = 13;
      abyte4[2] = 9;
      abyte4[3] = 0;
      abyte4[4] = 3;
      abyte4[5] = 5;
      abyte4[6] = 8;
      abyte4[7] = 2;
      abyte4[8] = 7;
      abyte4[9] = 12;
      abyte4[10] = 11;
      abyte4[11] = 4;
      abyte14[5] = abyte4;
      byte[] abyte5 = new byte[12];
      flag2 = true;
      abyte5[0] = 13;
      abyte5[1] = 15;
      abyte5[2] = 11;
      abyte5[3] = 2;
      abyte5[4] = 1;
      abyte5[5] = 7;
      abyte5[6] = 10;
      abyte5[7] = 0;
      abyte5[8] = 5;
      abyte5[9] = 14;
      abyte5[10] = 9;
      abyte5[11] = 6;
      abyte14[6] = abyte5;
      byte[] abyte6 = new byte[12];
      flag2 = true;
      abyte6[0] = 9;
      abyte6[1] = 11;
      abyte6[2] = 15;
      abyte6[3] = 6;
      abyte6[4] = 5;
      abyte6[5] = 3;
      abyte6[6] = 14;
      abyte6[7] = 4;
      abyte6[8] = 1;
      abyte6[9] = 10;
      abyte6[10] = 13;
      abyte6[11] = 2;
      abyte14[7] = abyte6;
      this.spr_u2023_ = abyte14;
      abyte14 = new byte[8][];
      flag = true;
      byte[] abyte7 = new byte[8];
      flag2 = true;
      abyte7[0] = 2;
      abyte7[1] = 4;
      abyte7[2] = 2;
      abyte7[3] = 11;
      abyte7[4] = 2;
      abyte7[5] = 8;
      abyte7[6] = 5;
      abyte7[7] = 6;
      abyte14[0] = abyte7;
      byte[] abyte8 = new byte[8];
      flag2 = true;
      abyte8[0] = 12;
      abyte8[1] = 9;
      abyte8[2] = 8;
      abyte8[3] = 13;
      abyte8[4] = 7;
      abyte8[5] = 7;
      abyte8[6] = 5;
      abyte8[7] = 2;
      abyte14[1] = abyte8;
      byte[] abyte9 = new byte[8];
      flag2 = true;
      abyte9[0] = 4;
      abyte9[1] = 4;
      abyte9[2] = 13;
      abyte9[3] = 13;
      abyte9[4] = 9;
      abyte9[5] = 4;
      abyte9[6] = 13;
      abyte9[7] = 9;
      abyte14[2] = abyte9;
      abyte14[3] = new byte[]{1, 6, 5, 1, 12, 13, 15, 14};
      byte[] abyte10 = new byte[8];
      flag2 = true;
      abyte10[0] = 15;
      abyte10[1] = 12;
      abyte10[2] = 9;
      abyte10[3] = 13;
      abyte10[4] = 14;
      abyte10[5] = 5;
      abyte10[6] = 14;
      abyte10[7] = 13;
      abyte14[4] = abyte10;
      byte[] abyte11 = new byte[8];
      flag2 = true;
      abyte11[0] = 9;
      abyte11[1] = 14;
      abyte11[2] = 5;
      abyte11[3] = 15;
      abyte11[4] = 4;
      abyte11[5] = 12;
      abyte11[6] = 9;
      abyte11[7] = 6;
      abyte14[5] = abyte11;
      byte[] abyte12 = new byte[8];
      flag2 = true;
      abyte12[0] = 12;
      abyte12[1] = 2;
      abyte12[2] = 2;
      abyte12[3] = 10;
      abyte12[4] = 3;
      abyte12[5] = 1;
      abyte12[6] = 1;
      abyte12[7] = 14;
      abyte14[6] = abyte12;
      byte[] abyte13 = new byte[8];
      flag2 = true;
      abyte13[0] = 15;
      abyte13[1] = 1;
      abyte13[2] = 13;
      abyte13[3] = 10;
      abyte13[4] = 5;
      abyte13[5] = 10;
      abyte13[6] = 2;
      abyte13[7] = 3;
      abyte14[7] = abyte13;
      this.spr_u224B_ = abyte14;
      byte[] abyte15 = new byte[16];
      boolean flag1 = true;
      abyte15[0] = 12;
      abyte15[1] = 5;
      abyte15[2] = 6;
      abyte15[3] = 11;
      abyte15[4] = 9;
      abyte15[5] = 0;
      abyte15[6] = 10;
      abyte15[7] = 13;
      abyte15[8] = 3;
      abyte15[9] = 14;
      abyte15[10] = 15;
      abyte15[11] = 8;
      abyte15[12] = 4;
      abyte15[13] = 7;
      abyte15[14] = 1;
      abyte15[15] = 2;
      this.spr_u2019_ = abyte15;
      short short1 = 0;
      short short2 = 0;
      sprhuk sprhuk;
      switch (sprmsk.spr_u2031_[sprjbl.ordinal()]) {
         case 1:

            short2 = 32;
            short1 = 224;
            sprhuk = this;
            break;
         case 2:
            short2 = 128;
            short1 = 128;
         default:
            sprhuk = this;
      }

      this.spr_u2122_ = short2 + 7 >>> 3;
      this.spr_u2020_ = this.spr_u2122_ >>> 1;
      int i;
      this.spr_u00B6_ = (i = short2 + short1) + 7 >>> 3;
      this.spr_u2030_ = i - (this.spr_u00B6_ - 1 << 3) - 3;
      this.spr_uFEFF__u2014_ = false;
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      if (!this.spr_uFEFF__u2014_) {
         throw new IllegalArgumentException(sprseo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001c071r639>u;;;!r3';1!;:<u004: 0r0<6 ,\"!;:<z601'+%&<=;"));
      }

      this.spr_uFEFF__u2014__u06E9_/* $VF was: spr﻿—۩ */(true);
   }

   private void spr_uFEFF__u2014__u06E9_(boolean arg0) {
      if (arg0) {
         this.spr_u2031_ = null;
      }

      this.spr_u203C_ = true;
      this.spr_uFE34_.reset();
      this.spr_u2026_.reset();
      System.arraycopy(this.spr_u222E_, 0, this.spr_u00AC_, 0, this.spr_u222E_.length);
      System.arraycopy(this.spr_u2046_, 0, this.spr_u00AC_, this.spr_u222E_.length, this.spr_u2046_.length);
      this.spr_u00A7_ = false;
   }

   private void spr_u2327__u2449_() {
      int var1;
      for(int var10000 = var1 = 0; var10000 < 64; var10000 = var1) {
         byte[] var18 = this.spr_u2022_[var1 >>> 3];
         int var10001 = var1 & 7;
         byte var10002 = (byte)((this.spr_u00AC_[var1 >> 1] & 255) >>> 4 * (var1 & 1) & 15);
         ++var1;
         var18[var10001] = var10002;
      }

      int var5;
      for(int var19 = var5 = 0; var19 < 12; var19 = var5) {
         for(int var20 = var1 = 0; var20 < 8; var20 = var1) {
            byte[] var21 = this.spr_u2022_[var1];
            byte var37 = (byte)(var21[0] ^ this.spr_u2023_[var1][var5]);
            ++var1;
            var21[0] = var37;
         }

         for(int var22 = var1 = 0; var22 < 8; var22 = var1) {
            int var2;
            for(int var23 = var2 = 0; var23 < 8; var23 = var2) {
               byte[] var24 = this.spr_u2022_[var1];
               byte[] var10003 = this.spr_u2022_[var1];
               int var33 = var2;
               byte var38 = this.spr_u2019_[var10003[var2]];
               ++var2;
               var24[var33] = var38;
            }

            ++var1;
         }

         for(int var25 = var1 = 1; var25 < 8; var25 = var1) {
            System.arraycopy(this.spr_u2022_[var1], 0, this.spr_u00AC_, 0, 8);
            System.arraycopy(this.spr_u00AC_, var1, this.spr_u2022_[var1], 0, 8 - var1);
            System.arraycopy(this.spr_u00AC_, 0, this.spr_u2022_[var1], 8 - var1, var1++);
         }

         int var16;
         for(int var26 = var16 = 0; var26 < 8; var26 = var16) {
            for(int var27 = var1 = 0; var27 < 8; var27 = var1) {
               byte var6 = 0;

               int var3;
               for(int var28 = var3 = 0; var28 < 8; var28 = var3) {
                  int var7 = this.spr_u224B_[var1][var3];
                  int var8 = 0;
                  byte var9 = this.spr_u2022_[var3][var16];

                  int var4;
                  for(int var29 = var4 = 0; var29 < 4; var29 = var4) {
                     if ((var9 >>> var4 & 1) != 0) {
                        var8 ^= var7;
                     }

                     if ((var7 >>> 3 & 1) != 0) {
                        int var17;
                        var7 = (var17 = var7 << 1) ^ 3;
                     } else {
                        var7 <<= 1;
                     }

                     ++var4;
                  }

                  int var34 = var8 & 15;
                  ++var3;
                  var6 = (byte)(var6 ^ var34);
               }

               this.spr_u00AC_[var1++] = var6;
            }

            for(int var30 = var1 = 0; var30 < 8; var30 = var1) {
               byte[] var31 = this.spr_u2022_[var1];
               byte var40 = this.spr_u00AC_[var1];
               ++var1;
               var31[var16] = var40;
            }

            ++var16;
         }

         ++var5;
      }

      for(int var32 = var1 = 0; var32 < 64; var32 = var1) {
         int var36 = var1 >>> 1;
         byte var41 = (byte)(this.spr_u2022_[var1 >>> 3][var1 & 7] & 15 | (this.spr_u2022_[var1 >>> 3][var1 + 1 & 7] & 15) << 4);
         var1 += 2;
         this.spr_u00AC_[var36] = var41;
      }

   }

   private /* synthetic */ byte spr_u2447__u244A_(boolean arg0, boolean arg1, byte arg2, byte arg3) {
        if (arg0 && arg1) {
            return 1;
        }
        if (arg0) {
            return 2;
        }
        if (arg1) {
            return arg2;
        }
        return arg3;
    }

   private /* synthetic */ void spr_u2523__u2449_(byte[] arg0, int arg1, int arg2) {
        int n;
        int n2 = n = 0;
        while (n2 < arg2) {
            int n3 = n++;
            byte by = (byte)(this.spr_u00AC_[n3] ^ arg0[arg1]);
            ++arg1;
            this.spr_u00AC_[n3] = by;
            n2 = n;
        }
    }

   private /* synthetic */ void spr_u2542__u2449_(byte[] arg0, int arg1, byte[] arg2, int arg3, int arg4) {
        int n;
        byte[] byArray = this.spr_u2022_[0];
        int n2 = Math.min(arg4, this.spr_u2020_);
        int n3 = n = 0;
        while (n3 < this.spr_u2020_ - 1) {
            int n4 = n;
            byte by = (byte)((this.spr_u00AC_[n] & 0xFF) >>> 1 | (this.spr_u00AC_[n4 + 1] & 1) << 7);
            byArray[n4] = by;
            n3 = ++n;
        }
        byArray[this.spr_u2020_ - 1] = (byte)((this.spr_u00AC_[n] & 0xFF) >>> 1 | (this.spr_u00AC_[0] & 1) << 7);
        int n5 = n = 0;
        while (n5 < n2) {
            int n6 = n + arg1;
            byte by = this.spr_u00AC_[n + this.spr_u2020_];
            int n7 = n + arg3;
            arg0[n6] = (byte)(by ^ arg2[n7]);
            n5 = ++n;
        }
        int n8 = n;
        while (n8 < arg4) {
            int n9 = n + arg1;
            byte by = byArray[n - this.spr_u2020_];
            int n10 = n + arg3;
            arg0[n9] = (byte)(by ^ arg2[n10]);
            n8 = ++n;
        }
        sprhuk sprhuk2 = this;
        if (this.spr_u2013_) {
            sprhuk2.spr_u2523__u2449_(arg2, arg3, arg4);
            return;
        }
        sprhuk2.spr_u2523__u2449_(arg0, arg3, arg4);
    }
}
