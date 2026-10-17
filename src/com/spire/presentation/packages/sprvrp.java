package com.spire.presentation.packages;

import java.security.NoSuchAlgorithmException;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.util.Arrays;

public class sprvrp implements Serializable, Comparable<sprvrp> {
   public transient String spr_u2018_;
   public final byte[] spr_u2020_;
   private static final long spr_u2026_ = 1L;
   public static final sprvrp spr_u203C_;
   public static final char[] spr_u201D_;
   public transient int spr_u2031_;

   public sprvrp spr_u21A1__u2536_/* $VF was: spr↡┶ */() {
      int i;
      for (int k = i = 0; k < this.spr_u2020_.length; k = ++i) {
         byte b0;
         if ((b0 = this.spr_u2020_[i]) >= 65 && b0 <= 90) {
            byte[] abyte;
            byte[] abyte1 = abyte = (byte[])this.spr_u2020_.clone();
            int l = i;
            int i1 = b0 - -32;
            i++;
            abyte1[l] = (byte)i1;

            for (int j = i; j < abyte.length; j = ++i) {
               if ((b0 = abyte[i]) >= 65 && b0 <= 90) {
                  abyte[i] = (byte)(b0 - -32);
               }
            }

            return new sprvrp(abyte);
         }
      }

      return this;
   }

   public byte[] spr_u21C7_/* $VF was: spr⇇ */() {
      return (byte[])this.spr_u2020_.clone();
   }

   public sprvrp spr_u215A__u2536_/* $VF was: spr⅚┶ */() {
      return this.spr_u2582__u252B_/* $VF was: spr▂┫ */("SHA-256");
   }

   public String spr_u215C__u2536_/* $VF was: spr⅜┶ */() {
      char[] achar1 = new char[this.spr_u2020_.length * 2];
      char c0 = '\u0001';
      char[] achar = achar1;
      int i = 0;
      byte[] abyte = this.spr_u2020_;
      int j = this.spr_u2020_.length;

      int k;
      for (int l = k = 0; l < j; l = k) {
         byte b0 = abyte[k];
         achar[i++] = spr_u201D_[b0 >> 4 & 15];
         int i1 = i++;
         c0 = spr_u201D_[b0 & 15];
         k++;
         achar[i1] = c0;
      }

      return new String(achar);
   }

   public int spr_u2339_/* $VF was: spr⌹ */() {
      return this.spr_u2020_.length;
   }

   public static sprvrp spr_u2554__u2536_/* $VF was: spr╔┶ */(String s) {
      if (s == null) {
         throw new IllegalArgumentException(sprasy.spr_u2156__u201C_/* $VF was: spr⅖“ */("@0Pu\u0015h\b;]9D"));
      }

      if (s.length() % 2 != 0) {
         throw new IllegalArgumentException(
            new StringBuilder().insert(0, sprayca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003b3t&i5x3hvd3tv\u007f\"~?b16v")).append(s).toString()
         );
      }

      byte[] abyte1 = new byte[s.length() / 2];
      byte b0 = 1;
      byte[] abyte = abyte1;

      int i;
      for (int l = i = 0; l < abyte.length; l = i) {
         int j = spr_u215E__u252B_/* $VF was: spr⅞┫ */(s.charAt(i * 2)) << 4;
         int k = spr_u215E__u252B_/* $VF was: spr⅞┫ */(s.charAt(i * 2 + 1));
         int i1 = i;
         b0 = (byte)(j + k);
         i++;
         abyte[i1] = b0;
      }

      return spr_u2022__u2536_/* $VF was: spr•┶ */(abyte);
   }

   public sprvrp spr_u2026__u2536_/* $VF was: spr…┶ */(int i) {
      return this.spr_u224C__u2536_/* $VF was: spr≌┶ */(i, this.spr_u2020_.length);
   }

   public void spr_u2519__u2536_/* $VF was: spr┙┶ */(sprhrp sprhrp) {
      sprhrp.spr_u215F__u00A9_/* $VF was: spr⅟© */(this.spr_u2020_, 0, this.spr_u2020_.length);
   }

   public sprvrp spr_u215C__u252B_/* $VF was: spr⅜┫ */() {
      return this.spr_u2582__u252B_/* $VF was: spr▂┫ */("MD5");
   }

   public byte spr_u2583__u224C_/* $VF was: spr▃≌ */(int i) {
      return this.spr_u2020_[i];
   }

   public sprvrp spr_u2020__u2535_/* $VF was: spr†┵ */() {
      int i;
      for (int k = i = 0; k < this.spr_u2020_.length; k = ++i) {
         byte b0;
         if ((b0 = this.spr_u2020_[i]) >= 97 && b0 <= 122) {
            byte[] abyte;
            byte[] abyte1 = abyte = (byte[])this.spr_u2020_.clone();
            int l = i;
            int i1 = b0 - 32;
            i++;
            abyte1[l] = (byte)i1;

            for (int j = i; j < abyte.length; j = ++i) {
               if ((b0 = abyte[i]) >= 97 && b0 <= 122) {
                  abyte[i] = (byte)(b0 - 32);
               }
            }

            return new sprvrp(abyte);
         }
      }

      return this;
   }

   @Override
   public int hashCode() {
      int i = this.spr_u2031_;
      return this.spr_u2031_ != 0 ? i : (this.spr_u2031_ = Arrays.hashCode(this.spr_u2020_));
   }

   public boolean spr_u21AE__u2536_/* $VF was: spr↮┶ */(int i, sprvrp sprvrp, int j, int k) {
      return sprvrp.spr_u2449__u2536_/* $VF was: spr⑉┶ */(j, this.spr_u2020_, i, k);
   }

   public String spr_u3020__u252B_/* $VF was: spr〠┫ */() {
      return sprwwp.spr_u2594__u252B_/* $VF was: spr▔┫ */(this.spr_u2020_);
   }

   public String spr_u257F__u2536_/* $VF was: spr╿┶ */() {
      return sprwwp.spr_u251C__u201D_/* $VF was: spr├” */(this.spr_u2020_);
   }

   public static sprvrp spr_u25A6__u252B_/* $VF was: spr▦┫ */(InputStream inputstream, int i) throws IOException {
      if (inputstream == null) {
         throw new IllegalArgumentException(sprasy.spr_u2156__u201C_/* $VF was: spr⅖“ */("<Fu\u0015h\b;]9D"));
      }

      if (i < 0) {
         throw new IllegalArgumentException(new StringBuilder().insert(0, sprayca.spr_u2156__u201C_/* $VF was: spr⅖“ */("4u\"i\u0015c#b\",j,f6v")).append(i).toString());
      }

      byte[] abyte1 = new byte[i];
      boolean flag = true;
      byte[] abyte = abyte1;
      int j;
      int l = j = 0;

      while (l < i) {
         int k;
         if ((k = inputstream.read(abyte, j, i - j)) == -1) {
            throw new EOFException();
         }

         l = j += k;
      }

      return new sprvrp(abyte);
   }

   public static sprvrp spr_u322C__u20DD__u2536_/* $VF was: spr㈬⃝┶ */(String s) {
      if (s == null) {
         throw new IllegalArgumentException(sprayca.spr_u2156__u201C_/* $VF was: spr⅖“ */("n7\u007f3:b,k1vb#`:"));
      }

      byte[] abyte;
      return (abyte = sprwwp.spr_u250A__u201D_/* $VF was: spr┊” */(s)) != null ? new sprvrp(abyte) : null;
   }

   public sprvrp spr_u224C__u2536_/* $VF was: spr≌┶ */(int i, int j) {
      if (i < 0) {
         throw new IllegalArgumentException(sprasy.spr_u2156__u201C_/* $VF was: spr⅖“ */("7M2A;a;L0Pu\u0014u\u0018"));
      }

      if (j > this.spr_u2020_.length) {
         throw new IllegalArgumentException(
            new StringBuilder().insert(0, sprayca.spr_u2156__u201C_/* $VF was: spr⅖“ */("i8h\u001fb2i.,h,:i8k\"d~")).append(this.spr_u2020_.length).append(")").toString()
         );
      }

      int k;
      if ((k = j - i) < 0) {
         throw new IllegalArgumentException(sprasy.spr_u2156__u201C_/* $VF was: spr⅖“ */("M;L\u001cF1M-\bi\b7M2A;a;L0P"));
      }

      if (i == 0 && j == this.spr_u2020_.length) {
         return this;
      }

      byte[] abyte1 = new byte[k];
      boolean flag = true;
      byte[] abyte = abyte1;
      System.arraycopy(this.spr_u2020_, i, abyte, 0, k);
      return new sprvrp(abyte);
   }

   @Override
   public String toString() {
      if (this.spr_u2020_.length == 0) {
         return sprayca.spr_u2156__u201C_/* $VF was: spr⅖“ */("N/x3_\"~?b1W%e,ik<\u000b");
      } else if (this.spr_u2020_.length <= 16) {
         String s = sprasy.spr_u2156__u201C_/* $VF was: spr⅖“ */("j,\\0{!Z<F2s&A/Mh\r&\b1I!Ih\r&u");
         Object[] aobject = new Object[2];
         boolean flag = true;
         aobject[0] = this.spr_u2020_.length;
         aobject[1] = this.spr_u215C__u2536_/* $VF was: spr⅜┶ */();
         return String.format(s, aobject);
      } else {
         String s1 = sprayca.spr_u2156__u201C_/* $VF was: spr⅖“ */("N/x3_\"~?b1W%e,ik)%,;hc1s\u007f\u000b");
         Object[] aobject1 = new Object[2];
         boolean flag1 = true;
         aobject1[0] = this.spr_u2020_.length;
         aobject1[1] = this.spr_u215C__u252B_/* $VF was: spr⅜┫ */().spr_u215C__u2536_/* $VF was: spr⅜┶ */();
         return String.format(s1, aobject1);
      }
   }

   public static sprvrp spr_u2020__u2536_/* $VF was: spr†┶ */(byte[] abyte, int i, int j) {
      if (abyte == null) {
         throw new IllegalArgumentException(sprasy.spr_u2156__u201C_/* $VF was: spr⅖“ */("1I!Iu\u0015h\b;]9D"));
      }

      sprdtp.spr_u232D__u252B_/* $VF was: spr⌭┫ */(abyte.length, i, j);
      byte[] abyte2 = new byte[j];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      System.arraycopy(abyte, i, abyte1, 0, j);
      return new sprvrp(abyte1);
   }

   public String spr_u3180__u252B_/* $VF was: sprㆀ┫ */() {
      String s = this.spr_u2018_;
      return this.spr_u2018_ != null ? s : (this.spr_u2018_ = new String(this.spr_u2020_, sprdtp.spr_u2031_));
   }

   public void spr_u21AE__uFEFF__u2014_/* $VF was: spr↮﻿— */(OutputStream outputstream) throws IOException {
      if (outputstream == null) {
         throw new IllegalArgumentException(sprayca.spr_u2156__u201C_/* $VF was: spr⅖“ */("9y\",k1vb#`:"));
      }

      outputstream.write(this.spr_u2020_);
   }

   @Override
   public boolean equals(Object object) {
      return object == this
         ? true
         : object instanceof sprvrp
            && ((sprvrp)object).spr_u2339_/* $VF was: spr⌹ */() == this.spr_u2020_.length
            && ((sprvrp)object).spr_u2449__u2536_/* $VF was: spr⑉┶ */(0, this.spr_u2020_, 0, this.spr_u2020_.length);
   }

   public static sprvrp spr_u2022__u2536_/* $VF was: spr•┶ */(byte... abyte) {
      if (abyte == null) {
         throw new IllegalArgumentException(sprasy.spr_u2156__u201C_/* $VF was: spr⅖“ */("1I!Iu\u0015h\b;]9D"));
      } else {
         return new sprvrp((byte[])abyte.clone());
      }
   }

   public sprvrp(byte[] abyte) {
      this.spr_u2020_ = abyte;
   }

   public static sprvrp spr_u253C__u2536_/* $VF was: spr┼┶ */(String s) {
      if (s == null) {
         throw new IllegalArgumentException(sprayca.spr_u2156__u201C_/* $VF was: spr⅖“ */("%,k1vb#`:"));
      }

      sprvrp sprvrp = new sprvrp(s.getBytes(sprdtp.spr_u2031_));
      sprvrp.spr_u2018_ = s;
      return sprvrp;
   }

   public int spr_u00AE__u2535_/* $VF was: spr®┵ */(sprvrp sprvrp) {
      int i = this.spr_u2339_/* $VF was: spr⌹ */();
      int j = sprvrp.spr_u2339_/* $VF was: spr⌹ */();
      int k = 0;
      int l = Math.min(i, j);

      for (int k1 = k; k1 < l; k1 = ++k) {
         int i1 = this.spr_u2583__u224C_/* $VF was: spr▃≌ */(k) & 255;
         int j1 = sprvrp.spr_u2583__u224C_/* $VF was: spr▃≌ */(k) & 255;
         if (i1 != j1) {
            if (i1 < j1) {
               return -1;
            }

            return 1;
         }
      }

      if (i == j) {
         return 0;
      } else {
         return i < j ? -1 : 1;
      }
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
      achar[10] = 'a';
      achar[11] = 'b';
      achar[12] = 'c';
      achar[13] = 'd';
      achar[14] = 'e';
      achar[15] = 'f';
      spr_u201D_ = achar;
      byte[] abyte = new byte[0];
      flag = true;
      spr_u203C_ = spr_u2022__u2536_/* $VF was: spr•┶ */(abyte);
   }

   public boolean spr_u2449__u2536_/* $VF was: spr⑉┶ */(int i, byte[] abyte, int j, int k) {
      return i <= this.spr_u2020_.length - k && j <= abyte.length - k && sprdtp.spr_u2504__u2536_/* $VF was: spr┄┶ */(this.spr_u2020_, i, abyte, j, k);
   }

   private static int spr_u215E__u252B_(char arg0) {
      if (arg0 >= 48 && arg0 <= 57) {
         return arg0 - 48;
      } else if (arg0 >= 97 && arg0 <= 102) {
         return arg0 - 97 + 10;
      } else if (arg0 >= 65 && arg0 <= 70) {
         return arg0 - 65 + 10;
      } else {
         throw new IllegalArgumentException((new StringBuilder()).insert(0, sprasy.spr_u2156__u201C_("\u0000F0P%M6\\0Lu@0PuL<O<\\o\b")).append((char)arg0).toString());
      }
   }

   private com.spire.presentation.packages.sprvrp spr_u2582__u252B_(java.lang.String arg0) {
      try {
         java.security.MessageDigest recoveredValue0 = java.security.MessageDigest.getInstance((java.lang.String)(arg0));
         byte[] recoveredValue1 = ((com.spire.presentation.packages.sprvrp)(this)).spr_u2020_;
         byte[] recoveredValue2 = ((java.security.MessageDigest)(recoveredValue0)).digest((byte[])(recoveredValue1));
         com.spire.presentation.packages.sprvrp recoveredValue3 = com.spire.presentation.packages.sprvrp.spr_u2022__u2536_((byte[])(recoveredValue2));
         return (com.spire.presentation.packages.sprvrp)(recoveredValue3);
      } catch (java.security.NoSuchAlgorithmException recoveredValue4) {
         java.lang.AssertionError recoveredValue6 = new java.lang.AssertionError((java.lang.Object)(recoveredValue4));
         throw recoveredValue6;
      }
   }
   @Override
   public int compareTo(sprvrp left) { return this.spr_u00AE__u2535_(left); }
}
