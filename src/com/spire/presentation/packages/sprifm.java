package com.spire.presentation.packages;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Date;

public class sprifm extends sprzcm implements sprtg {
   private int spr_u250B_;
   public static final int spr_u250C_ = 6;
   public static final int spr_u2506_ = 3;
   public static final int spr_u250D_ = 4;
   private long spr_u2511_;
   private sprar spr_u2510_;
   private int spr_u244A_;
   private int spr_u222F_;

   @Override
   public void spr_u2504__u2013_/* $VF was: spr┄– */(sprjah sprjah) throws IOException {
      sprjah.spr_u2515__u232C_/* $VF was: spr┕⌬ */(6, this.spr_uFE3B__u2500_/* $VF was: spr︻─ */());
   }

   public int spr_u2581__u232C_/* $VF was: spr▁⌬ */() {
      return this.spr_u222F_;
   }

   public sprifm(int i, Date date, sprar sprar) {
      this.spr_u250B_ = 4;
      this.spr_u2511_ = date.getTime() / 1000L;
      this.spr_u244A_ = i;
      this.spr_u2510_ = sprar;
   }

   public int spr_u250F_/* $VF was: spr┏ */() {
      return this.spr_u244A_;
   }

   public sprar spr_u2447_/* $VF was: spr⑇ */() {
      return this.spr_u2510_;
   }

   public int spr_u201D_/* $VF was: spr” */() {
      return this.spr_u250B_;
   }

   public Date spr_u215E__u21A0_/* $VF was: spr⅞↠ */() {
      return new Date(this.spr_u2511_ * 1000L);
   }

   public sprifm(sprmam sprmam) throws IOException {
      this.spr_u250B_ = sprmam.read();
      this.spr_u2511_ = (long)sprmam.read() << 24 | sprmam.read() << 16 | sprmam.read() << 8 | sprmam.read();
      if (this.spr_u250B_ <= 3) {
         this.spr_u222F_ = sprmam.read() << 8 | sprmam.read();
      }

      this.spr_u244A_ = (byte)sprmam.read();
      if (this.spr_u250B_ == 6) {
         long i = (long)sprmam.read() << 24 | (long)sprmam.read() << 16 | (long)sprmam.read() << 8 | sprmam.read();
      }

      switch (this.spr_u244A_) {
         case 1:
         case 2:
         case 3:

            this.spr_u2510_ = new sprwcm(sprmam);
            return;
         case 4:
         case 5:
         case 6:
         case 7:
         case 8:
         case 9:
         case 10:
         case 11:
         case 12:
         case 13:
         case 14:
         case 15:
         case 21:
         case 23:
         case 24:
         default:
            throw new IOException(
               new StringBuilder()
                  .insert(0, sprrnl.spr_u2156__u201C_/* $VF was: spr⅖“ */("'c9c=z<-\u0002J\u0002-\"x0a;nrf7trl>j=\u007f;y:`rh<n=x<y7\u007f7ih-"))
                  .append(this.spr_u244A_)
                  .toString()
            );
         case 16:
         case 20:
            this.spr_u2510_ = new sprehm(sprmam);
            return;
         case 17:
            this.spr_u2510_ = new sprfjm(sprmam);
            return;
         case 18:
            this.spr_u2510_ = new sprvdm(sprmam);
            return;
         case 19:
            this.spr_u2510_ = new sprrim(sprmam);
            return;
         case 22:
            this.spr_u2510_ = new sprfcm(sprmam);
            return;
         case 25:
            this.spr_u2510_ = new sprryl(sprmam);
            return;
         case 26:
            this.spr_u2510_ = new sprfgm(sprmam);
            return;
         case 27:
            this.spr_u2510_ = new sprgdm(sprmam);
            return;
         case 28:
            this.spr_u2510_ = new sprgam(sprmam);
      }
   }

   public byte[] spr_uFE3B__u2500_/* $VF was: spr︻─ */() throws IOException {
      ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
      sprjah sprjahx;
      sprjah sprjahx__local123_14 = sprjahx = new sprjah(bytearrayoutputstream);
      sprjahx__local123_14.write(this.spr_u250B_);
      sprjahx__local123_14.write((byte)(this.spr_u2511_ >> 24));
      sprjahx__local123_14.write((byte)(this.spr_u2511_ >> 16));
      sprjahx__local123_14.write((byte)(this.spr_u2511_ >> 8));
      sprjahx__local123_14.write((byte)this.spr_u2511_);
      if (this.spr_u250B_ <= 3) {
         sprjahx__local123_14.write((byte)(this.spr_u222F_ >> 8));
         sprjahx__local123_14.write((byte)this.spr_u222F_);
      }

      sprjahx__local123_14.write(this.spr_u244A_);
      if (this.spr_u250B_ == 6) {
         int i;
         int j = i = this.spr_u2510_.spr_u2018_/* $VF was: spr‘ */().length;
         sprjahx__local123_14.write(i >> 24);
         sprjahx__local123_14.write(i >> 16);
         sprjahx__local123_14.write(i >> 8);
         sprjahx__local123_14.write(j);
      }

      sprjahx__local123_14.spr_u2154__u232B_/* $VF was: spr⅔⌫ */((sprklk)this.spr_u2510_);
      sprjahx__local123_14.close();
      return bytearrayoutputstream.toByteArray();
   }
}
