package com.spire.presentation.packages;


import com.spire.presentation.packages.sprbj;
import com.spire.presentation.packages.sprddl;
import com.spire.presentation.packages.sprkpk;
import com.spire.presentation.packages.sprkyca;
import com.spire.presentation.packages.sprmr;
import com.spire.presentation.packages.sproze;
import com.spire.presentation.packages.sprsrk;
import com.spire.presentation.packages.spryrk;
import com.spire.presentation.packages.sprzro;
public class sprvvk extends sprsrk {
   private byte[] spr_u00B6_;
   private final int spr_u201C_;
   private byte[] spr_u2018_;
   private final sprmr spr_u2020_;
   private int spr_u2026_ = 0;
   private byte[] spr_u203C_;
   private boolean spr_u201D_;
   private final int spr_u2031_;

   @Override
   public int spr_u257C_/* $VF was: spr╼ */() {
      return this.spr_u201C_;
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return new StringBuilder().insert(0, this.spr_u2020_.spr_u2589_/* $VF was: spr▉ */()).append(sprkyca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011J}Yl")).toString();
   }

   @Override
   public void spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(boolean i, sprbj sprbj) throws IllegalArgumentException {
      if (sprbj instanceof sprkpk) {
         sprkpk sprkpkx;
         sprkpk sprkpkx__local27_17 = sprkpkx = (sprkpk)sprbj;
         this.spr_u2023__u2449_/* $VF was: spr‣⑉ */();
         this.spr_u00B6_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(sprkpkx__local27_17.spr_u252A_/* $VF was: spr┪ */());
         if (this.spr_u00B6_.length != this.spr_u2031_ / 2) {
            throw new IllegalArgumentException(
               sprzro.spr_u2156__u201C_/* $VF was: spr⅖“ */("8h\u001ah\u0005l\u001cl\u001a)!_He\rg\u000f}\u0000)\u0005|\u001b}Hk\r)U4Hk\u0004f\u000bb;`\u0012lG;")
            );
         }

         System.arraycopy(this.spr_u00B6_, 0, this.spr_u2018_, 0, this.spr_u00B6_.length);

         int j;
         for (int k = j = this.spr_u00B6_.length; k < this.spr_u2031_; k = j) {
            this.spr_u2018_[j++] = 0;
         }

         if (sprkpkx__local27_17.spr_u25D1_/* $VF was: spr◑ */() != null) {
            this.spr_u2020_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, sprkpkx__local27_17.spr_u25D1_/* $VF was: spr◑ */());
         }
      } else {
         this.spr_u2023__u2449_/* $VF was: spr‣⑉ */();
         if (sprbj != null) {
            this.spr_u2020_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, sprbj);
         }
      }

      this.spr_u201D_ = true;
   }

   @Override
   public int spr_u2543_/* $VF was: spr╃ */(byte[] abyte, int i, byte[] abyte1, int j) throws sprddl, IllegalStateException {
      this.spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(abyte, i, this.spr_u201C_, abyte1, j);
      return this.spr_u201C_;
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      if (this.spr_u201D_) {
         System.arraycopy(this.spr_u00B6_, 0, this.spr_u2018_, 0, this.spr_u00B6_.length);

         int i;
         for (int j = i = this.spr_u00B6_.length; j < this.spr_u2031_; j = i) {
            this.spr_u2018_[i++] = 0;
         }

         this.spr_u2026_ = 0;
         this.spr_u2020_.spr_u2504_/* $VF was: spr┄ */();
      }
   }

   public sprvvk(sprmr sprmr) {
      this(sprmr, sprmr.spr_u257C_/* $VF was: spr╼ */() * 8);
   }

   @Override
   public byte spr_u00A7__u06E9_/* $VF was: spr§۩ */(byte i) {
      if (this.spr_u2026_ == 0) {
         this.spr_u203C_ = this.spr_u2449__u2447_/* $VF was: spr⑉⑇ */();
      }

      byte b0 = (byte)(this.spr_u203C_[this.spr_u2026_] ^ i);
      this.spr_u2026_++;
      if (this.spr_u2026_ == this.spr_u201C_) {
         this.spr_u2026_ = 0;
         this.spr_u257D__u2447_/* $VF was: spr╽⑇ */();
      }

      return b0;
   }

   public sprvvk(sprmr sprmr, int i) {
      super(sprmr);
      if (i >= 0 && i <= sprmr.spr_u257C_/* $VF was: spr╼ */() * 8) {
         this.spr_u2031_ = (this.spr_u2020_ = sprmr).spr_u257C_/* $VF was: spr╼ */();
         this.spr_u201C_ = i / 8;
         byte[] abyte = new byte[this.spr_u2031_];
         boolean flag = true;
         this.spr_u2018_ = abyte;
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(
                  0,
                  sprkyca.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "]_\u007f_`[y[\u007f\u001eoWy|aQnU^Ww[-SxMy\u001eo[-Wc\u001e\u007f_cYh\u001e=\u001e1\u001eoWy|aQnU^Ww[-\u00020\u001e"
                  )
               )
               .append(sprmr.spr_u257C_/* $VF was: spr╼ */() * 8)
               .toString()
         );
      }
   }

   private /* synthetic */ void spr_u2023__u2449_() {
        sprvvk sprvvk2 = this;
        sprvvk2.spr_u00B6_ = new byte[sprvvk2.spr_u2031_ / 2];
        sprvvk2.spr_u2018_ = new byte[sprvvk2.spr_u2031_];
        sprvvk2.spr_u203C_ = new byte[sprvvk2.spr_u201C_];
    }

   private void spr_u257D__u2447_() {
      byte[] recoveredValue0 = this.spr_u2018_;
      byte[] recoveredValue1 = this.spr_u2018_;
      int recoveredValue2 = recoveredValue1.length;
      int recoveredValue3 = (recoveredValue2 - 1);
      byte recoveredValue4 = recoveredValue0[recoveredValue3];
      int recoveredValue5 = (recoveredValue4 + 1);
      byte recoveredValue6 = (byte)(recoveredValue5);
      recoveredValue0[recoveredValue3] = recoveredValue6;
      return;
   }

   private byte[] spr_u2449__u2447_() {
      byte[] recoveredValue0 = this.spr_u2018_;
      int recoveredValue1 = recoveredValue0.length;
      byte[] recoveredValue2 = new byte[recoveredValue1];
      byte[] recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprmr recoveredValue4 = this.spr_u2020_;
      byte[] recoveredValue5 = this.spr_u2018_;
      int recoveredValue6 = ((com.spire.presentation.packages.sprmr)(recoveredValue4)).spr_u2543_((byte[])(recoveredValue5), (int)(0), (byte[])(recoveredValue3), (int)(0));
      int recoveredValue7 = this.spr_u201C_;
      byte[] recoveredValue8 = com.spire.presentation.packages.spryrk.spr_u252F__u2447_((byte[])(recoveredValue2), (int)(recoveredValue7));
      return (byte[])(recoveredValue8);
   }
}
