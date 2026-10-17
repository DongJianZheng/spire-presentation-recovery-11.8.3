package com.spire.presentation.packages;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Vector;

public class sprxcm extends sprzcm implements sprtg {
   private byte[] spr_u2505_;
   private int spr_u2504_;
   private byte[] spr_u250A_;
   private int spr_u250B_;
   private sprghm[] spr_u250C_;
   private int spr_u2506_;
   private long spr_u250D_;
   private long spr_u2511_;
   private sprpnl[] spr_u2510_;
   private sprpnl[] spr_u244A_;
   private int spr_u222F_;

   public sprpnl[] spr_u2339__u232C_/* $VF was: spr⌹⌬ */() {
      return this.spr_u2510_;
   }

   public sprxcm(int i, long j, int k, int l, sprpnl[] asprpnl, sprpnl[] asprpnl1, byte[] abyte, sprghm[] asprghm) {
      this(4, i, j, k, l, asprpnl, asprpnl1, abyte, asprghm);
   }

   public byte[] spr_u250C__u2476_/* $VF was: spr┌⑶ */() {
      if (this.spr_u2505_ != null) {
         return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2505_);
      }

      ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();

      try {
         sprjah sprjah = new sprjah(bytearrayoutputstream);

         int i;
         for (int j = i = 0; j != this.spr_u250C_.length; j = i) {
            sprjah.spr_u2154__u232B_/* $VF was: spr⅔⌫ */(this.spr_u250C_[i++]);
         }

         sprjah.close();
      } catch (IOException ioexception) {
         throw new RuntimeException(
            new StringBuilder()
               .insert(0, sprbcq.spr_u2156__u201C_/* $VF was: spr⅖“ */("9\u0019$\u0012\"\u00191\u001bp\u0012\"\u0005?\u0005jW"))
               .append(ioexception)
               .toString()
         );
      }

      return bytearrayoutputstream.toByteArray();
   }

   public long spr_u232D__u232C_/* $VF was: spr⌭⌬ */() {
      return this.spr_u2511_;
   }

   public long spr_u2595__u2013_/* $VF was: spr▕– */() {
      return this.spr_u250D_;
   }

   public sprxcm(sprmam sprmam) throws IOException {
      this.spr_u2506_ = sprmam.read();
      sprxcm sprxcm;
      if (this.spr_u2506_ != 3 && this.spr_u2506_ != 2) {
         if (this.spr_u2506_ != 4) {
            sprkqe.spr_u252D__u201D_/* $VF was: spr┭” */(sprmam);
            throw new sprwhm(new StringBuilder().insert(0, sprsvda.spr_u2156__u201C_/* $VF was: spr⅖“ */("_NYUZPER^EN\u0000\\EXSCOD\u001a\n")).append(this.spr_u2506_).toString());
         }

         this.spr_u250B_ = sprmam.read();
         this.spr_u222F_ = sprmam.read();
         this.spr_u2504_ = sprmam.read();
         byte[] abyte3 = new byte[sprmam.read() << 8 | sprmam.read()];
         boolean flag1 = true;
         byte[] abyte = abyte3;
         sprmam.spr_u21A0__u00A9_/* $VF was: spr↠© */(abyte3);
         sprtcm sprtcm = new sprtcm(new ByteArrayInputStream(abyte));
         Vector vector = new Vector();
         sprtcm sprtcmx = sprtcm;

         sprpnl sprpnlxx;
         while ((sprpnlxx = sprtcmx.spr_u2446__u2476_/* $VF was: spr⑆⑶ */()) != null) {
            sprtcmx = sprtcm;
            vector.addElement(sprpnlxx);
         }

         sprpnl[] asprpnl = new sprpnl[vector.size()];
         flag1 = true;
         this.spr_u2510_ = asprpnl;

         int j;
         for (int l = j = 0; l != this.spr_u2510_.length; l = j) {
            sprpnl sprpnlx;
            if ((sprpnlx = (sprpnl)vector.elementAt(j)) instanceof sprxyl) {
               this.spr_u250D_ = ((sprxyl)sprpnlx).spr_u2595__u2013_/* $VF was: spr▕– */();
               sprxcm = this;
            } else {
               if (sprpnlx instanceof sprmpl) {
                  this.spr_u2511_ = ((sprmpl)sprpnlx).spr_u215E__u21A0_/* $VF was: spr⅞↠ */().getTime();
               }

               sprxcm = this;
            }

            sprxcm.spr_u2510_[j++] = sprpnlx;
         }

         abyte3 = new byte[sprmam.read() << 8 | sprmam.read()];
         flag1 = true;
         byte[] abyte1 = abyte3;
         sprmam.spr_u21A0__u00A9_/* $VF was: spr↠© */(abyte3);
         sprtcm sprtcmxx = sprtcm = new sprtcm(new ByteArrayInputStream(abyte1));
         vector.removeAllElements();

         while ((sprpnlxx = sprtcmxx.spr_u2446__u2476_/* $VF was: spr⑆⑶ */()) != null) {
            sprtcmxx = sprtcm;
            vector.addElement(sprpnlxx);
         }

         sprpnl[] asprpnl1 = new sprpnl[vector.size()];
         flag1 = true;
         this.spr_u244A_ = asprpnl1;

         int k;
         for (int i1 = k = 0; i1 != this.spr_u244A_.length; i1 = k) {
            sprpnl sprpnlx;
            if ((sprpnlx = (sprpnl)vector.elementAt(k)) instanceof sprxyl) {
               this.spr_u250D_ = ((sprxyl)sprpnlx).spr_u2595__u2013_/* $VF was: spr▕– */();
            }

            this.spr_u244A_[k++] = sprpnlx;
         }

         sprxcm = this;
      } else {
         int i = sprmam.read();
         sprxcm = this;
         this.spr_u250B_ = sprmam.read();
         this.spr_u2511_ = ((long)sprmam.read() << 24 | sprmam.read() << 16 | sprmam.read() << 8 | sprmam.read()) * 1000L;
         this.spr_u250D_ = this.spr_u250D_ | (long)sprmam.read() << 56;
         this.spr_u250D_ = this.spr_u250D_ | (long)sprmam.read() << 48;
         this.spr_u250D_ = this.spr_u250D_ | (long)sprmam.read() << 40;
         this.spr_u250D_ = this.spr_u250D_ | (long)sprmam.read() << 32;
         this.spr_u250D_ = this.spr_u250D_ | (long)sprmam.read() << 24;
         this.spr_u250D_ = this.spr_u250D_ | (long)sprmam.read() << 16;
         this.spr_u250D_ = this.spr_u250D_ | (long)sprmam.read() << 8;
         this.spr_u250D_ = this.spr_u250D_ | sprmam.read();
         this.spr_u222F_ = sprmam.read();
         this.spr_u2504_ = sprmam.read();
      }

      byte[] abyte2 = new byte[2];
      boolean flag = true;
      sprxcm.spr_u250A_ = abyte2;
      sprmam.spr_u21A0__u00A9_/* $VF was: spr↠© */(this.spr_u250A_);
      switch (this.spr_u222F_) {
         case 1:
         case 3: {
            sprghm sprghmxx = new sprghm(sprmam);
            sprghm[] asprghm3 = new sprghm[1];
            flag = true;
            this.spr_u250C_ = asprghm3;
            this.spr_u250C_[0] = sprghmxx;
            return;
         }
         case 2:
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
         case 18:
         case 21:
         default:
            if (this.spr_u222F_ >= 100 && this.spr_u222F_ <= 110) {
               this.spr_u250C_ = null;
               this.spr_u2505_ = sprkqe.spr_u203C__u201D_/* $VF was: spr‼” */(sprmam);
               return;
            }

            throw new IOException(
               new StringBuilder()
                  .insert(
                     0,
                     sprbcq.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "\u0002>\u001c>\u0018'\u0019p\u00049\u0010>\u0016$\u0002\"\u0012p\u001c5\u000ep\u0016<\u0010?\u00059\u00038\u001ajW"
                     )
                  )
                  .append(this.spr_u222F_)
                  .toString()
            );
         case 16:
         case 20: {
            sprghm sprghmxxxxx = new sprghm(sprmam);
            sprghm sprghmx = new sprghm(sprmam);
            sprghm sprghmxxxx = new sprghm(sprmam);
            sprghm[] asprghm2 = new sprghm[3];
            flag = true;
            this.spr_u250C_ = asprghm2;
            this.spr_u250C_[0] = sprghmxxxxx;
            this.spr_u250C_[1] = sprghmx;
            this.spr_u250C_[2] = sprghmxxxx;
            return;
         }
         case 17: {
            sprghm sprghmxxxxxxx = new sprghm(sprmam);
            sprghm sprghmxxxxxx = new sprghm(sprmam);
            sprghm[] asprghm1 = new sprghm[2];
            flag = true;
            this.spr_u250C_ = asprghm1;
            this.spr_u250C_[0] = sprghmxxxxxxx;
            this.spr_u250C_[1] = sprghmxxxxxx;
            return;
         }
         case 19:
         case 22: {
            sprghm sprghmxxx = new sprghm(sprmam);
            sprghm sprghm = new sprghm(sprmam);
            sprghm[] asprghm = new sprghm[2];
            flag = true;
            this.spr_u250C_ = asprghm;
            this.spr_u250C_[0] = sprghmxxx;
            this.spr_u250C_[1] = sprghm;
         }
      }
   }

   public static sprxcm spr_u25D1__u2019_/* $VF was: spr◑’ */(byte[] abyte) throws IOException {
      sprmam sprmam = new sprmam(new ByteArrayInputStream(abyte));
      return new sprxcm(sprmam);
   }

   public sprghm[] spr_u2046_/* $VF was: spr⁆ */() {
      return this.spr_u250C_;
   }

   public byte[] spr_u233E__u2476_/* $VF was: spr⌾⑶ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u250A_);
   }

   public byte[] spr_u2022__u232C_/* $VF was: spr•⌬ */() {
      byte[] b = null;
      if (this.spr_u2506_ != 3 && this.spr_u2506_ != 2) {
         ByteArrayOutputStream bytearrayoutputstream1 = new ByteArrayOutputStream();

         try {
            bytearrayoutputstream1.write((byte)this.spr_u201D_/* $VF was: spr” */());
            bytearrayoutputstream1.write((byte)this.spr_u2447__u2013_/* $VF was: spr⑇– */());
            bytearrayoutputstream1.write((byte)this.spr_u2446__u2013_/* $VF was: spr⑆– */());
            bytearrayoutputstream1.write((byte)this.spr_u2541__u2013_/* $VF was: spr╁– */());
            ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
            sprpnl[] asprpnl = this.spr_u2339__u232C_/* $VF was: spr⌹⌬ */();

            int j;
            for (int k = j = 0; k != asprpnl.length; k = j) {
               asprpnl[j++].spr_u251C__u2023_/* $VF was: spr├‣ */(bytearrayoutputstream);
            }

            byte[] abyte1 = bytearrayoutputstream.toByteArray();
            bytearrayoutputstream1.write((byte)(abyte1.length >> 8));
            bytearrayoutputstream1.write((byte)abyte1.length);
            bytearrayoutputstream1.write(abyte1);
            byte[] abyte = bytearrayoutputstream1.toByteArray();
            bytearrayoutputstream1.write((byte)this.spr_u201D_/* $VF was: spr” */());
            bytearrayoutputstream1.write(-1);
            bytearrayoutputstream1.write((byte)(abyte.length >> 24));
            bytearrayoutputstream1.write((byte)(abyte.length >> 16));
            bytearrayoutputstream1.write((byte)(abyte.length >> 8));
            bytearrayoutputstream1.write((byte)abyte.length);
         } catch (IOException ioexception) {
            throw new RuntimeException(
               new StringBuilder().insert(0, sprsvda.spr_u2156__u201C_/* $VF was: spr⅖“ */("ERCOP^IEN\nGONORKTCNM\u0000^RKIFEX\u001a\n")).append(ioexception).toString()
            );
         }

         return bytearrayoutputstream1.toByteArray();
      } else {
         byte[] abyte2 = new byte[5];
         boolean flag = true;
         b = abyte2;
         long i = this.spr_u2511_ / 1000L;
         b[0] = (byte)this.spr_u250B_;
         b[1] = (byte)(i >> 24);
         b[2] = (byte)(i >> 16);
         b[3] = (byte)(i >> 8);
         b[4] = (byte)i;
         return (byte[])b;
      }
   }

   public int spr_u2446__u2013_/* $VF was: spr⑆– */() {
      return this.spr_u222F_;
   }

   public sprxcm(int i, int j, long k, int l, int i1, long j1, byte[] abyte, sprghm[] asprghm) {
      this(i, j, k, l, i1, null, null, abyte, asprghm);
      this.spr_u2511_ = j1;
   }

   public sprxcm(int i, int j, long k, int l, int i1, sprpnl[] asprpnl, sprpnl[] asprpnl1, byte[] abyte, sprghm[] asprghm) {
      this.spr_u2506_ = i;
      this.spr_u250B_ = j;
      this.spr_u250D_ = k;
      this.spr_u222F_ = l;
      this.spr_u2504_ = i1;
      this.spr_u2510_ = asprpnl;
      this.spr_u244A_ = asprpnl1;
      this.spr_u250A_ = abyte;
      this.spr_u250C_ = asprghm;
      if (asprpnl != null) {
         this.spr_u222B__u2500_/* $VF was: spr∫─ */();
      }
   }

   public int spr_u2541__u2013_/* $VF was: spr╁– */() {
      return this.spr_u2504_;
   }

   public sprpnl[] spr_u2589__u232B_/* $VF was: spr▉⌫ */() {
      return this.spr_u244A_;
   }

   public int spr_u2447__u2013_/* $VF was: spr⑇– */() {
      return this.spr_u250B_;
   }

   public int spr_u201D_/* $VF was: spr” */() {
      return this.spr_u2506_;
   }

   @Override
   public void spr_u2504__u2013_/* $VF was: spr┄– */(sprjah sprjah) throws IOException {
      ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
      sprjah sprjahx;
      (sprjahx = new sprjah(bytearrayoutputstream)).write(this.spr_u2506_);
      sprjah sprjahxx;
      if (this.spr_u2506_ != 3 && this.spr_u2506_ != 2) {
         if (this.spr_u2506_ != 4) {
            throw new IOException(
               new StringBuilder()
                  .insert(0, sprbcq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002>\u001c>\u0018'\u0019p\u00015\u0005#\u001e?\u0019jW"))
                  .append(this.spr_u2506_)
                  .toString()
            );
         }

         sprjahx.write(this.spr_u250B_);
         sprjahx.write(this.spr_u222F_);
         sprjahx.write(this.spr_u2504_);
         ByteArrayOutputStream bytearrayoutputstream1 = new ByteArrayOutputStream();

         int j;
         for (int i1 = j = 0; i1 != this.spr_u2510_.length; i1 = j) {
            this.spr_u2510_[j++].spr_u251C__u2023_/* $VF was: spr├‣ */(bytearrayoutputstream1);
         }

         byte[] abyte = bytearrayoutputstream1.toByteArray();
         sprjahx.write(abyte.length >> 8);
         sprjahx.write(abyte.length);
         int j1 = 0;
         sprjahx.write(abyte);
         bytearrayoutputstream1.reset();

         for (int k = 0; j1 != this.spr_u244A_.length; j1 = k) {
            this.spr_u244A_[k++].spr_u251C__u2023_/* $VF was: spr├‣ */(bytearrayoutputstream1);
         }

         byte[] abyte1 = bytearrayoutputstream1.toByteArray();
         sprjahx.write(abyte1.length >> 8);
         sprjahx.write(abyte1.length);
         sprjahxx = sprjahx;
         sprjahx.write(abyte1);
      } else {
         sprjahxx = sprjahx;
         sprjahx.write(5);
         long i = this.spr_u2511_ / 1000L;
         sprjahx.write(this.spr_u250B_);
         sprjahx.write((byte)(i >> 24));
         sprjahx.write((byte)(i >> 16));
         sprjahx.write((byte)(i >> 8));
         sprjahx.write((byte)i);
         sprjahx.write((byte)(this.spr_u250D_ >> 56));
         sprjahx.write((byte)(this.spr_u250D_ >> 48));
         sprjahx.write((byte)(this.spr_u250D_ >> 40));
         sprjahx.write((byte)(this.spr_u250D_ >> 32));
         sprjahx.write((byte)(this.spr_u250D_ >> 24));
         sprjahx.write((byte)(this.spr_u250D_ >> 16));
         sprjahx.write((byte)(this.spr_u250D_ >> 8));
         sprjahx.write((byte)this.spr_u250D_);
         sprjahx.write(this.spr_u222F_);
         sprjahx.write(this.spr_u2504_);
      }

      sprjahxx.write(this.spr_u250A_);
      int l;
      if (this.spr_u250C_ != null) {
         for (int k1 = l = 0; k1 != this.spr_u250C_.length; k1 = l) {
            sprjahx.spr_u2154__u232B_/* $VF was: spr⅔⌫ */(this.spr_u250C_[l++]);
         }
      } else {
         sprjahx.write(this.spr_u2505_);
      }

      sprjahx.close();
      sprjah.spr_u2515__u232C_/* $VF was: spr┕⌬ */(2, bytearrayoutputstream.toByteArray());
   }

   private void spr_u222B__u2500_() {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         com.spire.presentation.packages.sprpnl[] recoveredValue4 = ((com.spire.presentation.packages.sprxcm)(this)).spr_u2510_;
         int recoveredValue5 = recoveredValue4.length;
         if (recoveredValue2 == recoveredValue5) {
            return;
         } else {
            com.spire.presentation.packages.sprpnl[] recoveredValue6 = ((com.spire.presentation.packages.sprxcm)(this)).spr_u2510_;
            com.spire.presentation.packages.sprpnl recoveredValue7 = recoveredValue6[recoveredValue1];
            boolean recoveredValue8 = (recoveredValue7 instanceof com.spire.presentation.packages.sprmpl);
            if ((recoveredValue8 ? 1 : 0) == 0) {
               int recoveredValue9 = recoveredValue1 + (1);
               int recoveredValue10 = (int)(recoveredValue9);
               int recoveredValue11 = (int)(recoveredValue9);
               recoveredValue1 = recoveredValue10;
               recoveredValue2 = recoveredValue11;
               continue looprecoveredValue3;
            } else {
               com.spire.presentation.packages.sprpnl[] recoveredValue12 = ((com.spire.presentation.packages.sprxcm)(this)).spr_u2510_;
               com.spire.presentation.packages.sprpnl recoveredValue13 = recoveredValue12[recoveredValue1];
               com.spire.presentation.packages.sprmpl recoveredValue14 = (com.spire.presentation.packages.sprmpl)(recoveredValue13);
               java.util.Date recoveredValue15 = ((com.spire.presentation.packages.sprmpl)(recoveredValue14)).spr_u215E__u21A0_();
               long recoveredValue16 = ((java.util.Date)(recoveredValue15)).getTime();
               ((com.spire.presentation.packages.sprxcm)(this)).spr_u2511_ = recoveredValue16;
               return;
            }
         }
      }
   }
}
