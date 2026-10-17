package com.spire.presentation.packages;


import com.spire.presentation.packages.sprgf;
import com.spire.presentation.packages.sprjhf;
import com.spire.presentation.packages.sprugf;
public class sprdze {
   private sprgf spr_u00AE_;
   private int spr_u00A9_;
   private byte[] spr_u2019_;
   private int spr_u00B6_;
   private int spr_u201C_;
   private int spr_u2018_;
   private sprjhf spr_u2020_;
   private int spr_u2026_;
   private boolean spr_u203C_;
   private int spr_u201D_;
   private int spr_u2031_;

   public sprdze(byte[] abyte, sprugf sprugf) {
      this.spr_u2019_ = abyte;
      this.spr_u00A9_ = sprugf.spr_u201C_;
      this.spr_u2026_ = sprugf.spr_u2026_;
      this.spr_u2031_ = sprugf.spr_u203B_;
      this.spr_u00B6_ = 0;
      this.spr_u201D_ = 0;
      this.spr_u2018_ = 0;
      this.spr_u00AE_ = sprugf.spr_u203C_;
      this.spr_u201C_ = this.spr_u00AE_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */();
      this.spr_u203C_ = false;
   }

   public int spr_u2155__u2042_/* $VF was: spr⅕⁂ */() {
      if (!this.spr_u203C_) {
         sprdze sprdze = this;
         this.spr_u2020_ = new sprjhf();
         byte[] abyte3 = new byte[this.spr_u00AE_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
         boolean flag1 = true;
         byte[] abyte = abyte3;

         while (sprdze.spr_u2018_ < this.spr_u2031_) {
            sprdze = this;
            this.spr_uFE3C__u222E_/* $VF was: spr︼∮ */(this.spr_u2020_, abyte);
            this.spr_u2018_++;
         }

         this.spr_u00B6_ = this.spr_u2031_ * 8 * this.spr_u201C_;
         this.spr_u201D_ = this.spr_u00B6_;
         this.spr_u203C_ = true;
      }

      int j;
      sprjhf sprjhf;
      do {
         this.spr_u00B6_ = this.spr_u00B6_ + this.spr_u2026_;
         sprjhf sprjhfx = this.spr_u2020_.spr_u2590__u2042_/* $VF was: spr▐⁂ */(this.spr_u201D_);
         if (this.spr_u201D_ >= this.spr_u2026_) {
            this.spr_u201D_ = this.spr_u201D_ - this.spr_u2026_;
            sprjhf = sprjhfx;
         } else {
            j = this.spr_u2026_ - this.spr_u201D_;
            int i = this.spr_u2018_ + (j + this.spr_u201C_ - 1) / this.spr_u201C_;
            byte[] abyte2 = new byte[this.spr_u00AE_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
            boolean flag = true;
            byte[] abyte1 = abyte2;

            label32:
            while (true) {
               for (sprdze sprdzex = this; sprdzex.spr_u2018_ < i; sprdzex = this) {
                  this.spr_uFE3C__u222E_/* $VF was: spr︼∮ */(sprjhfx, abyte1);
                  this.spr_u2018_++;
                  if (j <= 8 * this.spr_u201C_) {
                     continue label32;
                  }

                  j -= 8 * this.spr_u201C_;
               }

               this.spr_u201D_ = 8 * this.spr_u201C_ - j;
               this.spr_u2020_ = new sprjhf();
               this.spr_u2020_.spr_u2121__u2042_/* $VF was: spr℡⁂ */(abyte1);
               sprjhf = sprjhfx;
               break;
            }
         }
      } while ((j = sprjhf.spr_u2515__u2042_/* $VF was: spr┕⁂ */(this.spr_u2026_)) >= (1 << this.spr_u2026_) - (1 << this.spr_u2026_) % this.spr_u00A9_);

      return j % this.spr_u00A9_;
   }

   private /* synthetic */ void spr_uFE3C__u222E_(sprjhf arg0, byte[] arg1) {
        sprdze sprdze2 = this;
        sprdze2.spr_u00AE_.spr_u2449_(sprdze2.spr_u2019_, 0, this.spr_u2019_.length);
        sprdze sprdze3 = this;
        sprdze sprdze4 = this;
        sprdze3.spr_u25A7__u222D_(sprdze3.spr_u00AE_, sprdze4.spr_u2018_);
        sprdze4.spr_u00AE_.spr_u257E_(arg1, 0);
        arg0.spr_u2121__u2042_(arg1);
    }


    public static  byte[] spr_u257A__u2042_(byte[] arg0, int arg1) {
        return sprdze.spr_u2023__u201D_(arg0, arg1);
    }


    private static  byte[] spr_u2023__u201D_(byte[] arg0, int arg1) {
        byte[] byArray = new byte[arg1];
        System.arraycopy(arg0, 0, byArray, 0, arg1 < arg0.length ? arg1 : arg0.length);
        return byArray;
    }

   private void spr_u25A7__u222D_(com.spire.presentation.packages.sprgf arg0, int arg1) {
      int recoveredValue0 = (arg1 >> 24);
      byte recoveredValue1 = (byte)(recoveredValue0);
      ((com.spire.presentation.packages.sprgf)(arg0)).spr_u244A_((byte)(recoveredValue1));
      int recoveredValue3 = (arg1 >> 16);
      byte recoveredValue4 = (byte)(recoveredValue3);
      ((com.spire.presentation.packages.sprgf)(arg0)).spr_u244A_((byte)(recoveredValue4));
      int recoveredValue6 = (arg1 >> 8);
      byte recoveredValue7 = (byte)(recoveredValue6);
      ((com.spire.presentation.packages.sprgf)(arg0)).spr_u244A_((byte)(recoveredValue7));
      byte recoveredValue9 = (byte)(arg1);
      ((com.spire.presentation.packages.sprgf)(arg0)).spr_u244A_((byte)(recoveredValue9));
      return;
   }
}
