package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;

public class sprwqe implements sprtf {
   public final byte[] spr_u201D_;
   public final byte[] spr_u2031_;

   @Override
   public int spr_u2555__uFEFF__u2014_/* $VF was: spr╕﻿— */(int i) {
      return i * 2;
   }

   public sprwqe() {
      byte[] abyte1 = new byte[16];
      boolean flag1 = true;
      abyte1[0] = 48;
      abyte1[1] = 49;
      abyte1[2] = 50;
      abyte1[3] = 51;
      abyte1[4] = 52;
      abyte1[5] = 53;
      abyte1[6] = 54;
      abyte1[7] = 55;
      abyte1[8] = 56;
      abyte1[9] = 57;
      abyte1[10] = 97;
      abyte1[11] = 98;
      abyte1[12] = 99;
      abyte1[13] = 100;
      abyte1[14] = 101;
      abyte1[15] = 102;
      this.spr_u2031_ = abyte1;
      byte[] abyte = new byte[128];
      boolean flag = true;
      this.spr_u201D_ = abyte;
      this.spr_u2030__u2021_/* $VF was: spr‰‡ */();
   }

   @Override
   public int spr_u2013_/* $VF was: spr– */(byte[] abyte, int i, int j, OutputStream outputstream) throws IOException {
      int l1;
      int k = 0;
      byte[] abyte2 = new byte[36];
      int i3 = 1;
      byte[] abyte1 = abyte2;
      int l = 0;
      int i1;
      int k1 = i1 = i + j;

      while (true) {
         if (k1 <= i) {
            l1 = i;
            break;
         }

         if (!spr_u25CD__u201D_/* $VF was: spr◍” */((char)abyte[i1 - 1])) {
            l1 = i;
            break;
         }

         k1 = --i1;
      }

      int j1 = l1;

      for (int i2 = j1; i2 < i1; i2 = j1) {
         int j2 = j1;

         while (j2 < i1 && spr_u25CD__u201D_/* $VF was: spr◍” */((char)abyte[j1])) {
            j2 = ++j1;
         }

         int l2 = abyte[j1];
         j1++;
         byte b0 = this.spr_u201D_[l2];
         int k2 = j1;

         while (k2 < i1 && spr_u25CD__u201D_/* $VF was: spr◍” */((char)abyte[j1])) {
            k2 = ++j1;
         }

         l2 = abyte[j1];
         j1++;
         byte b1 = this.spr_u201D_[l2];
         if ((b0 | b1) < 0) {
            throw new IOException(
               sprlhs.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "\u0001\u0017\u001e\u0018\u0004\u0010\fY\u000b\u0011\t\u000b\t\u001a\u001c\u001c\u001a\nH\u001c\u0006\u001a\u0007\f\u0006\r\r\u000b\r\u001dH\u0010\u0006Y \u001c\u0010Y\f\u0018\u001c\u0018"
               )
            );
         }

         l2 = l;
         i3 = b0 << 4;
         l++;
         abyte1[l2] = (byte)(i3 | b1);
         if (l == abyte1.length) {
            outputstream.write(abyte1);
            l = 0;
         }

         k++;
      }

      if (l > 0) {
         outputstream.write(abyte1, 0, l);
      }

      return k;
   }

   public void spr_u2030__u2021_/* $VF was: spr‰‡ */() {
      int i;
      for (int k = i = 0; k < this.spr_u201D_.length; k = i) {
         this.spr_u201D_[i++] = -1;
      }

      for (int j = i = 0; j < this.spr_u2031_.length; j = i) {
         byte b0 = this.spr_u2031_[i];
         byte b1 = (byte)i;
         i++;
         this.spr_u201D_[b0] = b1;
      }

      this.spr_u201D_[65] = this.spr_u201D_[97];
      this.spr_u201D_[66] = this.spr_u201D_[98];
      this.spr_u201D_[67] = this.spr_u201D_[99];
      this.spr_u201D_[68] = this.spr_u201D_[100];
      this.spr_u201D_[69] = this.spr_u201D_[101];
      this.spr_u201D_[70] = this.spr_u201D_[102];
   }

   @Override
   public int spr_u2026_/* $VF was: spr… */(String s, OutputStream outputstream) throws IOException {
      int i = 0;
      byte[] abyte1 = new byte[36];
      int j2 = 1;
      byte[] abyte = abyte1;
      int j = 0;
      int k;
      int i1 = k = s.length();

      while (i1 > 0 && spr_u25CD__u201D_/* $VF was: spr◍” */(s.charAt(k - 1))) {
         i1 = --k;
      }

      int l;
      for (int j1 = l = 0; j1 < k; j1 = l) {
         int k1 = l;

         while (k1 < k && spr_u25CD__u201D_/* $VF was: spr◍” */(s.charAt(l))) {
            k1 = ++l;
         }

         abyte1 = this.spr_u201D_;
         int i2 = s.charAt(l);
         l++;
         byte b0 = abyte1[i2];
         int l1 = l;

         while (l1 < k && spr_u25CD__u201D_/* $VF was: spr◍” */(s.charAt(l))) {
            l1 = ++l;
         }

         abyte1 = this.spr_u201D_;
         i2 = s.charAt(l);
         l++;
         byte b1 = abyte1[i2];
         if ((b0 | b1) < 0) {
            throw new IOException(sprhmy.spr_u2156__u201C_/* $VF was: spr⅖“ */("6W)X3P;\u0019<Q>K>Z+\\-J\u007f\\1Z0L1M:K:]\u007fP1\u0019\u0017\\'\u0019,M-P1^"));
         }

         i2 = j;
         j2 = b0 << 4;
         j++;
         abyte[i2] = (byte)(j2 | b1);
         if (j == abyte.length) {
            outputstream.write(abyte);
            j = 0;
         }

         i++;
      }

      if (j > 0) {
         outputstream.write(abyte, 0, j);
      }

      return i;
   }

   @Override
   public int spr_u3004_/* $VF was: spr〄 */(int i) {
      return i / 2;
   }

   @Override
   public int spr_u2030_/* $VF was: spr‰ */(byte[] abyte, int i, int j, OutputStream outputstream) throws IOException {
      if (j < 0) {
         return 0;
      }

      byte[] abyte2 = new byte[72];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      int k;
      int j1 = k = j;

      while (j1 > 0) {
         int l = Math.min(36, k);
         int i1 = this.spr_u222B_/* $VF was: spr∫ */(abyte, i, l, abyte1, 0);
         outputstream.write(abyte1, 0, i1);
         i += l;
         j1 = k -= l;
      }

      return j * 2;
   }

   public int spr_u222B_/* $VF was: spr∫ */(byte[] abyte, int i, int j, byte[] abyte1, int k) throws IOException {
      int l = i;
      int i1 = i + j;
      int j1 = k;

      for (int l1 = l; l1 < i1; l1 = l) {
         int i2 = abyte[l] & 255;
         l++;
         int k1 = i2;
         abyte1[j1++] = this.spr_u2031_[k1 >>> 4];
         abyte1[j1++] = this.spr_u2031_[k1 & 15];
      }

      return j1 - k;
   }

   public byte[] spr_u2242__u222D_/* $VF was: spr≂∭ */(String s, int i, int j) throws IOException {
      if (null == s) {
         throw new NullPointerException(sprlhs.spr_u2156__u201C_/* $VF was: spr⅖“ */("O\n\u001c\u000bOY\u000b\u0018\u0006\u0017\u0007\rH\u001b\rY\u0006\f\u0004\u0015"));
      }

      if (i >= 0 && j >= 0 && i <= s.length() - j) {
         if (0 != (j & 1)) {
            throw new IOException(
               sprlhs.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "\u0018H\u0011\r\u0001\t\u001d\r\u001a\u0001\u0014\t\u0015H\u001c\u0006\u001a\u0007\u001d\u0001\u0017\u000fY\u0005\f\u001b\rH\u0011\t\u000f\rY\t\u0017H\u001c\u001e\u001c\u0006Y\u0006\f\u0005\u001b\r\u000bH\u0016\u000eY\u000b\u0011\t\u000b\t\u001a\u001c\u001c\u001a\n"
               )
            );
         }

         int k;
         byte[] abyte1 = new byte[k = j >>> 1];
         char c1 = '\u0001';
         byte[] abyte = abyte1;
         int l = i;

         int i1;
         for (int k1 = i1 = 0; k1 < k; k1 = i1) {
            byte[] abyte2 = this.spr_u201D_;
            c1 = s.charAt(l);
            l++;
            byte b0 = abyte2[c1];
            abyte1 = this.spr_u201D_;
            char c0 = s.charAt(l);
            l++;
            byte b1 = abyte1[c0];
            int j1;
            if ((j1 = b0 << 4 | b1) < 0) {
               throw new IOException(sprhmy.spr_u2156__u201C_/* $VF was: spr⅖“ */("6W)X3P;\u0019<Q>K>Z+\\-J\u007f\\1Z0L1M:K:]\u007fP1\u0019\u0017\\'\u0019,M-P1^"));
            }

            int l1 = i1;
            byte b2 = (byte)j1;
            i1++;
            abyte[l1] = b2;
         }

         return abyte;
      } else {
         throw new IndexOutOfBoundsException(sprhmy.spr_u2156__u201C_/* $VF was: spr⅖“ */("6W)X3P;\u00190_9J:M\u007fX1]pV-\u00193\\1^+Q\u007fJ/\\<P9P:]"));
      }
   }

   private static boolean spr_u25CD__u201D_(char arg0) {
      return arg0 == 10 || arg0 == 13 || arg0 == 9 || arg0 == 32;
   }
}
