package com.spire.presentation.packages;


import com.spire.presentation.packages.sprcnd;
import com.spire.presentation.packages.sprff;
import com.spire.presentation.packages.sprjkd;
import com.spire.presentation.packages.sprlpb;
import com.spire.presentation.packages.sprlyy;
import com.spire.presentation.packages.sprnjd;
import com.spire.presentation.packages.sprt;
public class sprncd extends sprcnd {
   public int spr_u00AE_;
   private final sprff spr_u00A9_;
   public static final int spr_u2019_ = 16843009;
   public boolean spr_u00B6_ = true;
   public int spr_u201C_;
   private byte[] spr_u2018_;
   private byte[] spr_u2020_;
   private final int spr_u2026_;
   private int spr_u203C_;
   public static final int spr_u201D_ = 16843012;
   private byte[] spr_u2031_;

   @Override
   public int spr_u2543_/* $VF was: spr╃ */(byte[] abyte, int i, byte[] abyte1, int j) throws sprjkd, IllegalStateException {
      this.spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(abyte, i, this.spr_u2026_, abyte1, j);
      return this.spr_u2026_;
   }

   @Override
   public byte spr_u00A7__u06E9_/* $VF was: spr§۩ */(byte i) {
      if (this.spr_u203C_ == 0) {
         if (this.spr_u00B6_) {
            this.spr_u00B6_ = false;
            this.spr_u00A9_.spr_u2543_/* $VF was: spr╃ */(this.spr_u2031_, 0, this.spr_u2020_, 0);
            this.spr_u201C_ = this.spr_u258C__uFE3B_/* $VF was: spr▌︻ */(this.spr_u2020_, 0);
            this.spr_u00AE_ = this.spr_u258C__uFE3B_/* $VF was: spr▌︻ */(this.spr_u2020_, 4);
         }

         this.spr_u201C_ += 16843009;
         this.spr_u00AE_ += 16843012;
         this.spr_u2517__uFE3C_/* $VF was: spr┗︼ */(this.spr_u201C_, this.spr_u2031_, 0);
         this.spr_u2517__uFE3C_/* $VF was: spr┗︼ */(this.spr_u00AE_, this.spr_u2031_, 4);
         this.spr_u00A9_.spr_u2543_/* $VF was: spr╃ */(this.spr_u2031_, 0, this.spr_u2020_, 0);
      }

      byte b0 = (byte)(this.spr_u2020_[this.spr_u203C_++] ^ i);
      if (this.spr_u203C_ == this.spr_u2026_) {
         this.spr_u203C_ = 0;
         System.arraycopy(this.spr_u2031_, this.spr_u2026_, this.spr_u2031_, 0, this.spr_u2031_.length - this.spr_u2026_);
         System.arraycopy(this.spr_u2020_, 0, this.spr_u2031_, this.spr_u2031_.length - this.spr_u2026_, this.spr_u2026_);
      }

      return b0;
   }

   @Override
   public int spr_u257C_/* $VF was: spr╼ */() {
      return this.spr_u2026_;
   }

   public sprncd(sprff sprff) {
      super(sprff);
      this.spr_u00A9_ = sprff;
      this.spr_u2026_ = sprff.spr_u257C_/* $VF was: spr╼ */();
      if (this.spr_u2026_ != 8) {
         throw new IllegalArgumentException(
            sprlpb.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "=9.(Z\u0015\u0014\u0016\u0003Z\u001c\u0015\bZLNZ\u0018\u0013\u000eZ\u0018\u0016\u0015\u0019\u0011Z\u0019\u0013\n\u0012\u001f\b\t"
            )
         );
      }

      byte[] abyte2 = new byte[sprff.spr_u257C_/* $VF was: spr╼ */()];
      boolean flag2 = true;
      this.spr_u2018_ = abyte2;
      byte[] abyte1 = new byte[sprff.spr_u257C_/* $VF was: spr╼ */()];
      boolean flag1 = true;
      this.spr_u2031_ = abyte1;
      byte[] abyte = new byte[sprff.spr_u257C_/* $VF was: spr╼ */()];
      boolean flag = true;
      this.spr_u2020_ = abyte;
   }

   @Override
   public void spr_u2510_/* $VF was: spr┐ */(boolean i, sprt sprt) throws IllegalArgumentException {
      this.spr_u00B6_ = true;
      this.spr_u201C_ = 0;
      this.spr_u00AE_ = 0;
      if (sprt instanceof sprnjd) {
         sprnjd sprnjd;
         byte[] abyte;
         if ((abyte = (sprnjd = (sprnjd)sprt).spr_u252A_/* $VF was: spr┪ */()).length < this.spr_u2018_.length) {
            System.arraycopy(abyte, 0, this.spr_u2018_, this.spr_u2018_.length - abyte.length, abyte.length);

            int j;
            for (int k = j = 0; k < this.spr_u2018_.length - abyte.length; k = j) {
               this.spr_u2018_[j++] = 0;
            }
         } else {
            System.arraycopy(abyte, 0, this.spr_u2018_, 0, this.spr_u2018_.length);
         }

         this.spr_u2504_/* $VF was: spr┄ */();
         if (sprnjd.spr_u25D1_/* $VF was: spr◑ */() != null) {
            this.spr_u00A9_.spr_u2510_/* $VF was: spr┐ */(true, sprnjd.spr_u25D1_/* $VF was: spr◑ */());
            return;
         }
      } else {
         this.spr_u2504_/* $VF was: spr┄ */();
         if (sprt != null) {
            this.spr_u00A9_.spr_u2510_/* $VF was: spr┐ */(true, sprt);
         }
      }
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u00B6_ = true;
      this.spr_u201C_ = 0;
      this.spr_u00AE_ = 0;
      System.arraycopy(this.spr_u2018_, 0, this.spr_u2031_, 0, this.spr_u2018_.length);
      this.spr_u203C_ = 0;
      this.spr_u00A9_.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return new StringBuilder().insert(0, this.spr_u00A9_.spr_u2589_/* $VF was: spr▉ */()).append(sprlyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("&\u000eJ\u001d[")).toString();
   }



       private /* synthetic */ int spr_u258C__uFE3B_(byte[] arg0, int arg1) {
        return (arg0[arg1 + 3] << 24 & 0xFF000000) + (arg0[arg1 + 2] << 16 & 0xFF0000) + (arg0[arg1 + 1] << 8 & 0xFF00) + (arg0[arg1] & 0xFF);
    }

   private void spr_u2517__uFE3C_(int arg0, byte[] arg1, int arg2) {
      int recoveredValue0 = (arg2 + 3);
      int recoveredValue1 = (arg0 >>> 24);
      byte recoveredValue2 = (byte)(recoveredValue1);
      arg1[recoveredValue0] = recoveredValue2;
      int recoveredValue4 = (arg2 + 2);
      int recoveredValue5 = (arg0 >>> 16);
      byte recoveredValue6 = (byte)(recoveredValue5);
      arg1[recoveredValue4] = recoveredValue6;
      int recoveredValue8 = (arg2 + 1);
      int recoveredValue9 = (arg0 >>> 8);
      byte recoveredValue10 = (byte)(recoveredValue9);
      arg1[recoveredValue8] = recoveredValue10;
      byte recoveredValue12 = (byte)(arg0);
      arg1[arg2] = recoveredValue12;
      return;
   }
}
