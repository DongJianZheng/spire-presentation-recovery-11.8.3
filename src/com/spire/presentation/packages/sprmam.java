package com.spire.presentation.packages;

import com.spire.presentation.data.table.DataColumn;
import java.io.BufferedInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

public class sprmam extends InputStream implements sprxm {
   public int spr_u2020_;
   public boolean spr_u2026_ = false;
   public InputStream spr_u203C_;
   public int spr_u201D_;
   public boolean spr_u2031_ = false;

   @Override
   public int available() throws IOException {
      return this.spr_u203C_.available();
   }

   public void spr_u21A0__u00A9_/* $VF was: spr↠© */(byte[] abyte) throws IOException {
      this.spr_u2026__u2500_/* $VF was: spr…─ */(abyte, 0, abyte.length);
   }

   public byte[] spr_uFEFF__u2014_/* $VF was: spr﻿— */() throws IOException {
      return sprkqe.spr_u203C__u201D_/* $VF was: spr‼” */(this);
   }

   @Override
   public synchronized void mark(int i) {
      this.spr_u2031_ = this.spr_u2026_;
      this.spr_u201D_ = this.spr_u2020_;
      this.spr_u203C_.mark(i);
   }

   public void spr_u2026__u2500_/* $VF was: spr…─ */(byte[] abyte, int i, int j) throws IOException {
      if (sprkqe.spr_u2542__u201D_/* $VF was: spr╂” */(this, abyte, i, j) < j) {
         throw new EOFException();
      }
   }

   /** @deprecated */
   public int spr_u251D__u2476_/* $VF was: spr┝⑶ */() throws IOException {
      return this.spr_u257A__u2476_/* $VF was: spr╺⑶ */();
   }

   public static sprmam spr_uFE3C__u2476_/* $VF was: spr︼⑶ */(InputStream inputstream) {
      return inputstream instanceof sprmam ? (sprmam)inputstream : new sprmam(inputstream);
   }

   @Override
   public void close() throws IOException {
      this.spr_u203C_.close();
   }

   public sprtzl spr_u2446__u2476_/* $VF was: spr⑆⑶ */() throws IOException {
      int i;
      if ((i = this.read()) < 0) {
         return null;
      }

      if ((i & 128) == 0) {
         throw new IOException(
            DataColumn.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0018\u001c\u0007\u0013\u001d\u001b\u0015R\u0019\u0017\u0010\u0016\u0014\u0000Q\u0017\u001f\u0011\u001e\u0007\u001f\u0006\u0014\u0000\u0014\u0016"
            )
         );
      }

      boolean flag = (i & 64) != 0;
      int j = 0;
      int k = 0;
      boolean flag1 = false;
      int k1;
      if (flag) {
         j = i & 63;
         int l;
         if ((l = this.read()) < 192) {
            k = l;
         } else if (l <= 223) {
            int i1 = this.read();
            k = (l - 192 << 8) + i1 + 192;
         } else if (l == 255) {
            k = this.read() << 24 | this.read() << 16 | this.read() << 8 | this.read();
         } else {
            flag1 = true;
            k = 1 << (l & 31);
         }

         k1 = k;
      } else {
         int j1 = i & 3;
         j = (i & 63) >> 2;
         switch (j1) {
            case 0:

               k1 = k = this.read();
               break;
            case 1:
               k1 = k = this.read() << 8 | this.read();
               break;
            case 2:
               k1 = k = this.read() << 24 | this.read() << 16 | this.read() << 8 | this.read();
               break;
            case 3:
               flag1 = true;
               k1 = k;
               break;
            default:
               throw new IOException(sprywh.spr_u2156__u201C_/* $VF was: spr⅖“ */("o)q)u0tgv\"t n/:3c7\u007fg\u007f)y(o)n\"h\"~"));
         }
      }

      sprmam sprmam;
      if (k1 == 0 && flag1) {
         sprmam = this;
         k1 = j;
      } else {
         sprmam = new sprmam(new BufferedInputStream(new sprafm(this, flag1, k)));
         k1 = j;
      }

      switch (k1) {
         case 0:
            return new sprxam(sprmam);
         case 1:
            return new sprmim(sprmam);
         case 2:
            return new sprxcm(sprmam);
         case 3:
            return new sprjem(sprmam);
         case 4:
            return new sprfdm(sprmam);
         case 5:
            return new sprkfm(sprmam);
         case 6:
            return new sprifm(sprmam);
         case 7:
            return new sprwem(sprmam);
         case 8:
            return new sprjdm(sprmam);
         case 9:
            return new sprwdm(sprmam);
         case 10:
            return new sprpyl(sprmam);
         case 11:
            return new sprucm(sprmam);
         case 12:
            return new sprmhm(sprmam);
         case 13:
            return new sprdbm(sprmam);
         case 14:
            return new sprpam(sprmam);
         case 15:
         case 16:
         case 22:
         case 23:
         case 24:
         case 25:
         case 26:
         case 27:
         case 28:
         case 29:
         case 30:
         case 31:
         case 32:
         case 33:
         case 34:
         case 35:
         case 36:
         case 37:
         case 38:
         case 39:
         case 40:
         case 41:
         case 42:
         case 43:
         case 44:
         case 45:
         case 46:
         case 47:
         case 48:
         case 49:
         case 50:
         case 51:
         case 52:
         case 53:
         case 54:
         case 55:
         case 56:
         case 57:
         case 58:
         case 59:
         default:
            throw new IOException(
               new StringBuilder()
                  .insert(
                     0,
                     DataColumn.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "\u0007\u001f\u0019\u001f\u001d\u0006\u001cQ\u0002\u0010\u0011\u001a\u0017\u0005R\u0005\u000b\u0001\u0017Q\u0017\u001f\u0011\u001e\u0007\u001f\u0006\u0014\u0000\u0014\u0016KR"
                     )
                  )
                  .append(j)
                  .toString()
            );
         case 17:
            return new sprnzl(sprmam);
         case 18:
            return new sproam(sprmam);
         case 19:
            return new sprnem(sprmam);
         case 20:
            return new sprojm(sprmam);
         case 21:
            return new spruim(sprmam);
         case 60:
         case 61:
         case 62:
         case 63:
            return new sprvgm(j, sprmam);
      }
   }

   @Override
   public synchronized void reset() throws IOException {
      this.spr_u2026_ = this.spr_u2031_;
      this.spr_u2020_ = this.spr_u201D_;
      this.spr_u203C_.reset();
   }

   @Override
   public int read(byte[] abyte, int i, int j) throws IOException {
      if (j == 0) {
         return 0;
      }

      if (!this.spr_u2026_) {
         return this.spr_u203C_.read(abyte, i, j);
      }

      if (this.spr_u2020_ < 0) {
         return -1;
      }

      abyte[i] = (byte)this.spr_u2020_;
      this.spr_u2026_ = false;
      return 1;
   }

   @Override
   public boolean markSupported() {
      return this.spr_u203C_.markSupported();
   }

   public sprmam(InputStream inputstream) {
      this.spr_u203C_ = inputstream;
   }

   public int spr_u257A__u2476_/* $VF was: spr╺⑶ */() throws IOException {
      sprmam sprmam = this;

      int i;
      while ((i = sprmam.spr_u2121__u246B_/* $VF was: spr℡⑫ */()) == 10 || i == 21) {
         sprmam = this;
         this.spr_u2446__u2476_/* $VF was: spr⑆⑶ */();
      }

      return i;
   }

   @Override
   public int read() throws IOException {
      if (this.spr_u2026_) {
         this.spr_u2026_ = false;
         return this.spr_u2020_;
      } else {
         return this.spr_u203C_.read();
      }
   }

   public int spr_u2121__u246B_/* $VF was: spr℡⑫ */() throws IOException {
      if (!this.spr_u2026_) {
         sprmam sprmam;
         label24: {
            try {
               this.spr_u2020_ = this.spr_u203C_.read();
            } catch (EOFException eofexception) {
               sprmam = this;
               this.spr_u2020_ = -1;
               break label24;
            }

            sprmam = this;
         }

         sprmam.spr_u2026_ = true;
      }

      if (this.spr_u2020_ < 0) {
         return this.spr_u2020_;
      }

      int i = this.spr_u2020_ & 63;
      if ((this.spr_u2020_ & 64) == 0) {
         i >>= 2;
      }

      return i;
   }
}
