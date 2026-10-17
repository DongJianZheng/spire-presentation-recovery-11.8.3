package com.spire.presentation.packages;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

public class sprmim extends sprzcm implements sprtg {
   private byte[][] spr_u250B_;
   public static final int spr_u250C_ = 6;
   private int spr_u2506_;
   private int spr_u250D_;
   private long spr_u2511_;
   public static final int spr_u2510_ = 3;
   private byte[] spr_u244A_;
   private int spr_u222F_;

   public long spr_u2595__u2013_/* $VF was: spr▕– */() {
      return this.spr_u2511_;
   }

   public static sprmim spr_u21A1__u2476_/* $VF was: spr↡⑶ */(long i, int j, byte[][] abyte) {
      return new sprmim(i, j, abyte);
   }

   public int spr_u215B__u246B_/* $VF was: spr⅛⑫ */() {
      return this.spr_u222F_;
   }

   public int spr_u250F_/* $VF was: spr┏ */() {
      return this.spr_u250D_;
   }

   public byte[] spr_u2449__u2500_/* $VF was: spr⑉─ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u244A_);
   }

   public sprmim(long i, int j, byte[][] abyte) {
      this.spr_u2506_ = 3;
      this.spr_u2511_ = i;
      this.spr_u250D_ = j;
      byte[][] abyte2 = new byte[abyte.length][];
      boolean flag = true;
      this.spr_u250B_ = abyte2;

      int k;
      for (int i1 = k = 0; i1 != abyte.length; i1 = k) {
         byte[][] abyte1 = this.spr_u250B_;
         int l = k;
         byte[] abyte3 = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte[k]);
         k++;
         abyte1[l] = abyte3;
      }
   }

   public sprmim(int i, byte[] abyte, int j, byte[][] abyte1) {
      this.spr_u2506_ = 6;
      this.spr_u222F_ = i;
      this.spr_u244A_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte);
      this.spr_u250D_ = j;
      byte[][] abyte3 = new byte[abyte1.length][];
      boolean flag = true;
      this.spr_u250B_ = abyte3;

      int k;
      for (int i1 = k = 0; i1 < abyte1.length; i1 = k) {
         byte[][] abyte2 = this.spr_u250B_;
         int l = k;
         byte[] abyte4 = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte1[k]);
         k++;
         abyte2[l] = abyte4;
      }
   }

   @Override
   public void spr_u2504__u2013_/* $VF was: spr┄– */(sprjah sprjah) throws IOException {
      ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
      sprjah sprjahx;
      (sprjahx = new sprjah(bytearrayoutputstream)).write(this.spr_u2506_);
      sprjah sprjahxx;
      if (this.spr_u2506_ == 3) {
         sprjahxx = sprjahx;
         sprjahx.write((byte)(this.spr_u2511_ >> 56));
         sprjahx.write((byte)(this.spr_u2511_ >> 48));
         sprjahx.write((byte)(this.spr_u2511_ >> 40));
         sprjahx.write((byte)(this.spr_u2511_ >> 32));
         sprjahx.write((byte)(this.spr_u2511_ >> 24));
         sprjahx.write((byte)(this.spr_u2511_ >> 16));
         sprjahx.write((byte)(this.spr_u2511_ >> 8));
         sprjahx.write((byte)this.spr_u2511_);
      } else {
         if (this.spr_u2506_ == 6) {
            sprjahx.write(this.spr_u244A_.length + 1);
            sprjahx.write(this.spr_u222F_);
            sprjahx.write(this.spr_u244A_);
         }

         sprjahxx = sprjahx;
      }

      sprjahxx.write(this.spr_u250D_);

      int i;
      for (int j = i = 0; j != this.spr_u250B_.length; j = i) {
         sprjahx.write(this.spr_u250B_[i++]);
      }

      sprjahx.close();
      sprjah.spr_u2515__u232C_/* $VF was: spr┕⌬ */(1, bytearrayoutputstream.toByteArray());
   }

   public sprmim(sprmam sprmam) throws IOException {
      this.spr_u2506_ = sprmam.read();
      sprmim sprmim;
      if (this.spr_u2506_ == 3) {
         sprmim = this;
         this.spr_u2511_ = this.spr_u2511_ | (long)sprmam.read() << 56;
         this.spr_u2511_ = this.spr_u2511_ | (long)sprmam.read() << 48;
         this.spr_u2511_ = this.spr_u2511_ | (long)sprmam.read() << 40;
         this.spr_u2511_ = this.spr_u2511_ | (long)sprmam.read() << 32;
         this.spr_u2511_ = this.spr_u2511_ | (long)sprmam.read() << 24;
         this.spr_u2511_ = this.spr_u2511_ | (long)sprmam.read() << 16;
         this.spr_u2511_ = this.spr_u2511_ | (long)sprmam.read() << 8;
         this.spr_u2511_ = this.spr_u2511_ | sprmam.read();
      } else {
         if (this.spr_u2506_ != 6) {
            throw new sprwhm(
               new StringBuilder()
                  .insert(
                     0,
                     sprvsr.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "0d\u0016\u007f\u0015z\nx\u0011o\u0001*5M5*\u0015\u007f\u0007f\fiEa\u0000sEo\u000bi\u0017s\u0015~\u0000nEy\u0000y\u0016c\ndEa\u0000sEz\u0004i\u000eo\u0011*\u0013o\u0017y\fe\u000b*\u0000d\u0006e\u0010d\u0011o\u0017o\u00010E"
                     )
                  )
                  .append(this.spr_u2506_)
                  .toString()
            );
         }

         int i;
         if ((i = sprmam.read()) == 0) {
            this.spr_u222F_ = 0;
            byte[] abyte4 = new byte[0];
            boolean flag4 = true;
            this.spr_u244A_ = abyte4;
         } else {
            this.spr_u222F_ = sprmam.read();
            byte[] abyte = new byte[i - 1];
            boolean flag = true;
            this.spr_u244A_ = abyte;
            sprmam.spr_u21A0__u00A9_/* $VF was: spr↠© */(this.spr_u244A_);
         }

         sprmim = this;
      }

      sprmim.spr_u250D_ = sprmam.read();
      switch (this.spr_u250D_) {
         case 1:
         case 2:

            byte[][] abyte3 = new byte[1][];
            boolean flag3 = true;
            this.spr_u250B_ = abyte3;
            boolean flag5 = false;
            this.spr_u250B_[0] = new sprghm(sprmam).spr_u2018_/* $VF was: spr‘ */();
            return;
         case 16:
         case 20:
            byte[][] abyte2 = new byte[2][];
            boolean flag2 = true;
            this.spr_u250B_ = abyte2;
            this.spr_u250B_[0] = new sprghm(sprmam).spr_u2018_/* $VF was: spr‘ */();
            this.spr_u250B_[1] = new sprghm(sprmam).spr_u2018_/* $VF was: spr‘ */();
            return;
         case 18:
            byte[][] abyte1 = new byte[1][];
            boolean flag1 = true;
            this.spr_u250B_ = abyte1;
            this.spr_u250B_[0] = sprkqe.spr_u203C__u201D_/* $VF was: spr‼” */(sprmam);
            return;
         default:
            throw new IOException(
               sprdus.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  ",\u00152\u00156\f7[\t<\t[)\u000e;\u00170\u0018y\u0010<\u0002y\u001a5\u001c6\t0\u000f1\u0016y\u001e7\u00186\u000e7\u000f<\t<\u001f"
               )
            );
      }
   }

   public static sprmim spr_u2534__u2476_/* $VF was: spr┴⑶ */(int i, byte[] abyte, int j, byte[][] abyte1) {
      return new sprmim(i, abyte, j, abyte1);
   }

   public byte[][] spr_u215C__u2476_/* $VF was: spr⅜⑶ */() {
      return this.spr_u250B_;
   }

   public int spr_u201D_/* $VF was: spr” */() {
      return this.spr_u2506_;
   }
}
