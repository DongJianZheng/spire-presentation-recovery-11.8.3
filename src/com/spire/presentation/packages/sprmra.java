package com.spire.presentation.packages;

import java.io.ByteArrayOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

public class sprmra extends sprvva implements sprx {
   public byte[] spr_u203C_;
   private static final char[] spr_u201D_;
   public int spr_u2031_;

   @Override
   public String spr_u2327_/* $VF was: spr⌧ */() {
      StringBuffer stringbuffer = new StringBuffer("#");
      ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
      sprope sprope = new sprope(bytearrayoutputstream);

      try {
         sprope.spr_u2158__u21C6_/* $VF was: spr⅘⇆ */(this);
      } catch (IOException ioexception) {
         throw new RuntimeException(
            sprbtm.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f:\u00111\u0017:\u00048E1\u0017&\n&E1\u000b7\n0\f:\u0002t'=\u0011\u0007\u0011&\f:\u0002")
         );
      }

      byte[] abyte = bytearrayoutputstream.toByteArray();

      int i;
      for (int j = i = 0; j != abyte.length; j = i) {
         stringbuffer.append(spr_u201D_[abyte[i] >>> 4 & 15]);
         int k = abyte[i] & 15;
         i++;
         stringbuffer.append(spr_u201D_[k]);
      }

      return stringbuffer.toString();
   }

   public static sprmra spr_u257C__u201D_/* $VF was: spr╼” */(int i, InputStream inputstream) throws IOException {
      if (i < 1) {
         throw new IllegalArgumentException(spreqy.spr_u2156__u201C_/* $VF was: spr⅖“ */("XHYTO[X_H\u001ansx\u001a\u007fn~sb}\f^INIYX_H"));
      } else {
         int j = inputstream.read();
         byte[] abyte1 = new byte[i - 1];
         boolean flag = true;
         byte[] abyte = abyte1;
         if (abyte1.length != 0 && sprbsa.spr_u222F__u201D_/* $VF was: spr∯” */(inputstream, abyte) != abyte.length) {
            throw new EOFException(
               sprbtm.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  " \u001b#t\u0000:\u0006;\u0010:\u00111\u00171\u0001t\f:E9\f0\u00018\u0000t\n2E\u0016,\u0000E\u00071\u0006,\u001a\""
               )
            );
         } else {
            return new sprmra(abyte, j);
         }
      }
   }

   @Override
   public String toString() {
      return this.spr_u2327_/* $VF was: spr⌧ */();
   }

   public sprmra(byte[] abyte) {
      this(abyte, 0);
   }

   @Override
   public int hashCode() {
      return this.spr_u2031_ ^ sprzra.spr_u06E9__u2021_/* $VF was: spr۩‡ */(this.spr_u203C_);
   }

   public int spr_u25A1__u201C_/* $VF was: spr□“ */() {
      int i = 0;

      int j;
      for (int k = j = 0; k != this.spr_u203C_.length && j != 4; k = j) {
         int l = this.spr_u203C_[j] & 255;
         int i1 = 8 * j;
         j++;
         i |= l << i1;
      }

      return i;
   }

   public static byte[] spr_u2587__u201D_/* $VF was: spr▇” */(int i) {
      int j = 4;
      int k;
      int j1 = k = 3;

      while (true) {
         if (j1 < 1) {
            j1 = j;
            break;
         }

         if ((i & 255 << k * 8) != 0) {
            j1 = j;
            break;
         }

         j--;
         j1 = --k;
      }

      byte[] abyte1 = new byte[j1];
      byte b0 = 1;
      byte[] abyte = abyte1;

      int l;
      for (int i1 = l = 0; i1 < j; i1 = l) {
         int k1 = l;
         b0 = (byte)(i >> l * 8 & 0xFF);
         l++;
         abyte[k1] = b0;
      }

      return abyte;
   }

   @Override
   public void spr_u2588__u201D_/* $VF was: spr█” */(sprope sprope) throws IOException {
      byte[] abyte1 = new byte[this.spr_u00A7__u00AC_/* $VF was: spr§¬ */().length + 1];
      boolean flag = true;
      byte[] abyte = abyte1;
      abyte1[0] = (byte)this.spr_u258C__uFEFF__u2014_/* $VF was: spr▌﻿— */();
      System.arraycopy(this.spr_u00A7__u00AC_/* $VF was: spr§¬ */(), 0, abyte, 1, abyte.length - 1);
      sprope.spr_u2506__u222B_/* $VF was: spr┆∫ */(3, abyte);
   }

   @Override
   public boolean spr_u252F__u201D_/* $VF was: spr┯” */() {
      return false;
   }

   public int spr_u258C__uFEFF__u2014_/* $VF was: spr▌﻿— */() {
      return this.spr_u2031_;
   }

   @Override
   public boolean spr_u2502__u2021_/* $VF was: spr│‡ */(sprvva sprvva) {
      if (!(sprvva instanceof sprmra)) {
         return false;
      }

      sprmra sprmra = (sprmra)sprvva;
      return this.spr_u2031_ == sprmra.spr_u2031_ && sprzra.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u203C_, sprmra.spr_u203C_);
   }

   public static sprmra spr_u2516__u201C_/* $VF was: spr┖“ */(spryte spryte, boolean i) {
      sprvva sprvva = spryte.spr_u2514__u2022_/* $VF was: spr└• */();
      return !i && !(sprvva instanceof sprmra) ? spr_u224B__u201D_/* $VF was: spr≋” */(((sprxue)sprvva).spr_u222D__u21C6_/* $VF was: spr∭⇆ */()) : spr_u2531__u201C_/* $VF was: spr┱“ */(sprvva);
   }

   public byte[] spr_u00A7__u00AC_/* $VF was: spr§¬ */() {
      return this.spr_u203C_;
   }

   public static int spr_u2476__u201D_/* $VF was: spr⑶” */(int i) {
      int j = 0;
      int k;
      int i1 = k = 3;

      while (true) {
         if (i1 < 0) {
            i1 = j;
            break;
         }

         if (k != 0) {
            if (i >> k * 8 != 0) {
               i1 = j = i >> k * 8 & 0xFF;
               break;
            }
         } else if (i != 0) {
            i1 = j = i & 0xFF;
            break;
         }

         i1 = --k;
      }

      if (i1 == 0) {
         return 7;
      }

      k = 1;

      for (int l = j; ((j = l << 1) & 0xFF) != 0; k++) {
         l = j;
      }

      return 8 - k;
   }

   static {
      char[] achar = new char[16];
      boolean flag = true;
      achar[0] = '0';
      achar[1] = '1';
      achar[2] = '2';
      achar[3] = '3';
      achar[4] = '4';
      achar[5] = '5';
      achar[6] = '6';
      achar[7] = '7';
      achar[8] = '8';
      achar[9] = '9';
      achar[10] = 'A';
      achar[11] = 'B';
      achar[12] = 'C';
      achar[13] = 'D';
      achar[14] = 'E';
      achar[15] = 'F';
      spr_u201D_ = achar;
   }

   public sprmra(byte i, int j) {
      byte[] abyte = new byte[1];
      boolean flag = true;
      this.spr_u203C_ = abyte;
      this.spr_u203C_[0] = (byte)i;
      this.spr_u2031_ = j;
   }

   public sprmra(int i) {
      this.spr_u203C_ = spr_u2587__u201D_/* $VF was: spr▇” */(i);
      this.spr_u2031_ = spr_u2476__u201D_/* $VF was: spr⑶” */(i);
   }

   public static sprmra spr_u224B__u201D_/* $VF was: spr≋” */(byte[] abyte) {
      if (abyte.length < 1) {
         throw new IllegalArgumentException(spreqy.spr_u2156__u201C_/* $VF was: spr⅖“ */("XHYTO[X_H\u001ansx\u001a\u007fn~sb}\f^INIYX_H"));
      }

      byte b0 = abyte[0];
      byte[] abyte2 = new byte[abyte.length - 1];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      if (abyte2.length != 0) {
         System.arraycopy(abyte, 1, abyte1, 0, abyte.length - 1);
      }

      return new sprmra(abyte1, b0);
   }

   public sprmra(byte[] abyte, int i) {
      this.spr_u203C_ = abyte;
      this.spr_u2031_ = i;
   }

   @Override
   public int spr_u201D__u2021_/* $VF was: spr”‡ */() {
      return 1 + sprcme.spr_u252C__u222B_/* $VF was: spr┬∫ */(this.spr_u203C_.length + 1) + this.spr_u203C_.length + 1;
   }

   public sprmra(spra spra) throws IOException {
      this.spr_u203C_ = spra.spr_u201C_/* $VF was: spr“ */().spr_u2339__u201C_/* $VF was: spr⌹“ */("DER");
      this.spr_u2031_ = 0;
   }

   public static sprmra spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object != null && !(object instanceof sprmra)) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprbtm.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f8\t1\u00025\tt\n6\u000f1\u0006 E=\u000bt\u00021\u0011\u001d\u000b'\u00115\u000b7\u0000nE"))
               .append(object.getClass().getName())
               .toString()
         );
      } else {
         return (sprmra)object;
      }
   }
}
