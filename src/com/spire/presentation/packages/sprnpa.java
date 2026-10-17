package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;

public class sprnpa implements sprg {
   public final byte[] spr_u201D_;
   public final byte[] spr_u2031_;

   @Override
   public int spr_u2030_/* $VF was: spr‰ */(byte[] abyte, int i, int j, OutputStream outputstream) throws IOException {
      int k;
      for (int i1 = k = i; i1 < i + j; i1 = k) {
         int l = abyte[k] & 255;
         outputstream.write(this.spr_u201D_[l >>> 4]);
         int j1 = l & 15;
         k++;
         outputstream.write(this.spr_u201D_[j1]);
      }

      return j * 2;
   }

   public sprnpa() {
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
      this.spr_u201D_ = abyte1;
      byte[] abyte = new byte[128];
      boolean flag = true;
      this.spr_u2031_ = abyte;
      this.spr_u2030__u2021_/* $VF was: spr‰‡ */();
   }

   @Override
   public int spr_u2013_/* $VF was: spr– */(byte[] abyte, int i, int j, OutputStream outputstream) throws IOException {
      int k = 0;
      int l;
      int j1 = l = i + j;

      while (true) {
         if (j1 <= i) {
            j1 = i;
            break;
         }

         if (!spr_u25CD__u201D_/* $VF was: spr◍” */((char)abyte[l - 1])) {
            j1 = i;
            break;
         }

         j1 = --l;
      }

      int i1 = j1;

      for (j1 = i1; j1 < l; j1 = i1) {
         j1 = i1;

         while (j1 < l && spr_u25CD__u201D_/* $VF was: spr◍” */((char)abyte[i1])) {
            j1 = ++i1;
         }

         int k1 = abyte[i1];
         i1++;
         byte b0 = this.spr_u2031_[k1];
         j1 = i1;

         while (j1 < l && spr_u25CD__u201D_/* $VF was: spr◍” */((char)abyte[i1])) {
            j1 = ++i1;
         }

         k1 = abyte[i1];
         i1++;
         byte b1 = this.spr_u2031_[k1];
         if ((b0 | b1) < 0) {
            throw new IOException(
               sprtsa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "\u0015F\nI\u0010A\u0018\b\u001f@\u001dZ\u001dK\bM\u000e[\\M\u0012K\u0013]\u0012\\\u0019Z\u0019L\\A\u0012\b4M\u0004\b\u0018I\bI"
               )
            );
         }

         k1 = b0 << 4;
         k++;
         outputstream.write(k1 | b1);
      }

      return k;
   }

   @Override
   public int spr_u2026_/* $VF was: spr… */(String s, OutputStream outputstream) throws IOException {
      int i = 0;
      int j;
      int l = j = s.length();

      while (l > 0 && spr_u25CD__u201D_/* $VF was: spr◍” */(s.charAt(j - 1))) {
         l = --j;
      }

      int k;
      for (l = k = 0; l < j; l = k) {
         l = k;

         while (l < j && spr_u25CD__u201D_/* $VF was: spr◍” */(s.charAt(k))) {
            l = ++k;
         }

         byte[] abyte = this.spr_u2031_;
         int i1 = s.charAt(k);
         k++;
         byte b0 = abyte[i1];
         l = k;

         while (l < j && spr_u25CD__u201D_/* $VF was: spr◍” */(s.charAt(k))) {
            l = ++k;
         }

         byte[] abyte1 = this.spr_u2031_;
         i1 = s.charAt(k);
         k++;
         byte b1 = abyte1[i1];
         if ((b0 | b1) < 0) {
            throw new IOException(sprign.spr_u2156__u201C_/* $VF was: spr⅖“ */("M'R(H @iG!E;E*P,V:\u0004,J*K<J=A;A-\u0004 Jil,\\iW=V J."));
         }

         i1 = b0 << 4;
         i++;
         outputstream.write(i1 | b1);
      }

      return i;
   }

   public void spr_u2030__u2021_/* $VF was: spr‰‡ */() {
      int i;
      for (int k = i = 0; k < this.spr_u2031_.length; k = i) {
         this.spr_u2031_[i++] = -1;
      }

      for (int j = i = 0; j < this.spr_u201D_.length; j = i) {
         byte b0 = this.spr_u201D_[i];
         byte b1 = (byte)i;
         i++;
         this.spr_u2031_[b0] = b1;
      }

      this.spr_u2031_[65] = this.spr_u2031_[97];
      this.spr_u2031_[66] = this.spr_u2031_[98];
      this.spr_u2031_[67] = this.spr_u2031_[99];
      this.spr_u2031_[68] = this.spr_u2031_[100];
      this.spr_u2031_[69] = this.spr_u2031_[101];
      this.spr_u2031_[70] = this.spr_u2031_[102];
   }

   private static boolean spr_u25CD__u201D_(char arg0) {
      return arg0 == 10 || arg0 == 13 || arg0 == 9 || arg0 == 32;
   }
}
