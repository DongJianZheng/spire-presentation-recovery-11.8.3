package com.spire.presentation.packages;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

public class sprkfm extends sprzcm implements sprtg {
   public static final int spr_u250B_ = 253;
   private int spr_u250C_;
   public static final int spr_u2506_ = 255;
   private sprpik spr_u250D_;
   private sprifm spr_u2511_;
   public static final int spr_u2510_ = 254;
   private int spr_u244A_;
   public static final int spr_u222F_ = 0;
   private byte[] spr_u201D_;
   private byte[] spr_u2031_;

   public byte[] spr_u252A_/* $VF was: spr┪ */() {
      return this.spr_u201D_;
   }

   public byte[] spr_u215E__u246B_/* $VF was: spr⅞⑫ */() {
      return this.spr_u2031_;
   }

   public int spr_u21AE__u232C_/* $VF was: spr↮⌬ */() {
      return this.spr_u244A_;
   }

   public sprkfm(sprifm sprifm, int i, int j, sprpik sprpik, byte[] abyte, byte[] abyte1) {
      this.spr_u2511_ = sprifm;
      this.spr_u250C_ = i;
      this.spr_u244A_ = j;
      this.spr_u250D_ = sprpik;
      this.spr_u201D_ = abyte;
      this.spr_u2031_ = abyte1;
   }

   public byte[] spr_uFE3B__u2500_/* $VF was: spr︻─ */() throws IOException {
      ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
      sprjah sprjahx;
      sprjah sprjahx__local42_14 = sprjahx = new sprjah(bytearrayoutputstream);
      sprjahx__local42_14.write(this.spr_u2511_.spr_uFE3B__u2500_/* $VF was: spr︻─ */());
      sprjahx__local42_14.write(this.spr_u244A_);
      if (this.spr_u244A_ == 255 || this.spr_u244A_ == 254) {
         sprjahx__local42_14.write(this.spr_u250C_);
         sprjahx__local42_14.spr_u2154__u232B_/* $VF was: spr⅔⌫ */(this.spr_u250D_);
      }

      if (this.spr_u201D_ != null) {
         sprjahx__local42_14.write(this.spr_u201D_);
      }

      if (this.spr_u2031_ != null && this.spr_u2031_.length > 0) {
         sprjahx__local42_14.write(this.spr_u2031_);
      }

      sprjahx__local42_14.close();
      return bytearrayoutputstream.toByteArray();
   }

   @Override
   public void spr_u2504__u2013_/* $VF was: spr┄– */(sprjah sprjah) throws IOException {
      sprjah.spr_u2515__u232C_/* $VF was: spr┕⌬ */(5, this.spr_uFE3B__u2500_/* $VF was: spr︻─ */());
   }

   public sprkfm(sprifm sprifm, int i, sprpik sprpik, byte[] abyte, byte[] abyte1) {
      this.spr_u2511_ = sprifm;
      this.spr_u250C_ = i;
      sprkfm sprkfm;
      if (i != 0) {
         sprkfm = this;
         this.spr_u244A_ = 255;
      } else {
         sprkfm = this;
         this.spr_u244A_ = 0;
      }

      sprkfm.spr_u250D_ = sprpik;
      this.spr_u201D_ = abyte;
      this.spr_u2031_ = abyte1;
   }

   public int spr_u2502__u2500_/* $VF was: spr│─ */() {
      return this.spr_u250C_;
   }

   public sprkfm(sprmam sprmam) throws IOException {
      sprkfm sprkfm;
      if (this instanceof sprwem) {
         sprkfm = this;
         this.spr_u2511_ = new sprpam(sprmam);
      } else {
         sprkfm = this;
         this.spr_u2511_ = new sprifm(sprmam);
      }

      sprkfm.spr_u244A_ = sprmam.read();
      if (this.spr_u244A_ != 255 && this.spr_u244A_ != 254) {
         sprkfm = this;
         this.spr_u250C_ = this.spr_u244A_;
      } else {
         sprkfm = this;
         this.spr_u250C_ = sprmam.read();
         this.spr_u250D_ = new sprpik(sprmam);
      }

      if ((sprkfm.spr_u250D_ == null || this.spr_u250D_.spr_u2583_/* $VF was: spr▃ */() != 101 || this.spr_u250D_.spr_u2122__u2440_/* $VF was: spr™⑀ */() != 1) && this.spr_u244A_ != 0) {
         sprmam sprmamx;
         if (this.spr_u250C_ < 7) {
            sprmamx = sprmam;
            byte[] abyte1 = new byte[8];
            boolean flag1 = true;
            this.spr_u201D_ = abyte1;
         } else {
            byte[] abyte = new byte[16];
            boolean flag = true;
            this.spr_u201D_ = abyte;
            sprmamx = sprmam;
         }

         sprmamx.spr_u2026__u2500_/* $VF was: spr…─ */(this.spr_u201D_, 0, this.spr_u201D_.length);
      }

      this.spr_u2031_ = sprmam.spr_uFEFF__u2014_/* $VF was: spr﻿— */();
   }

   public sprifm spr_u2504__u2326_/* $VF was: spr┄⌦ */() {
      return this.spr_u2511_;
   }

   public sprpik spr_u3181__u2326_/* $VF was: sprㆁ⌦ */() {
      return this.spr_u250D_;
   }
}
