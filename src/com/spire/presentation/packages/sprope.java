package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;

public class sprope {
   private OutputStream spr_u2031_;

   public void spr_u250C__u222B_/* $VF was: spr┌∫ */(sprvva sprvva) throws IOException {
      if (sprvva != null) {
         sprvva.spr_u2588__u201D_/* $VF was: spr█” */(new sprdle(this, this.spr_u2031_));
      } else {
         throw new IOException(sprvco.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005%\u0007<K?\t:\u000e3\u001fp\u000f5\u001f5\b$\u000e4"));
      }
   }

   public void spr_u25A6__u222B_/* $VF was: spr▦∫ */(int i, int j, byte[] abyte) throws IOException {
      this.spr_u06E9__u222B_/* $VF was: spr۩∫ */(i, j);
      this.spr_u224B__u222B_/* $VF was: spr≋∫ */(abyte.length);
      this.spr_u25A1__u00A9_/* $VF was: spr□© */(abyte);
   }

   public void spr_u222D__u00AE_/* $VF was: spr∭® */() throws IOException {
      this.spr_u2031_.flush();
   }

   public sprope spr_u00A9__u222B_/* $VF was: spr©∫ */() {
      return new sprrqe(this.spr_u2031_);
   }

   public sprope spr_u2582__u222B_/* $VF was: spr▂∫ */() {
      return new sprpve(this.spr_u2031_);
   }

   public void spr_u25A1__u00A9_/* $VF was: spr□© */(byte[] abyte) throws IOException {
      this.spr_u2031_.write(abyte);
   }

   public void spr_u06E9__u222B_/* $VF was: spr۩∫ */(int i, int j) throws IOException {
      if (j < 31) {
         this.spr_u2502__u222B_/* $VF was: spr│∫ */(i | j);
      } else {
         this.spr_u2502__u222B_/* $VF was: spr│∫ */(i | 31);
         if (j < 128) {
            this.spr_u2502__u222B_/* $VF was: spr│∫ */(j);
         } else {
            byte[] abyte1 = new byte[5];
            boolean flag = true;
            byte[] abyte = abyte1;
            int k = abyte1.length;
            abyte[--k] = (byte)(j & 127);

            do {
               k--;
               j >>= 7;
               abyte[k] = (byte)(j & 127 | 128);
            } while (j > 127);

            this.spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte, k, abyte.length - k);
         }
      }
   }

   public void spr_u2449__u222B_/* $VF was: spr⑉∫ */() throws IOException {
      this.spr_u2031_.write(5);
      this.spr_u2031_.write(0);
   }

   public void spr_u2502__u222B_/* $VF was: spr│∫ */(int i) throws IOException {
      this.spr_u2031_.write(i);
   }

   public void spr_u224B__u222B_/* $VF was: spr≋∫ */(int i) throws IOException {
      if (i > 127) {
         int j = 1;

         int k;
         for (int j1 = i; (k = j1 >>> 8) != 0; j++) {
            j1 = k;
         }

         this.spr_u2502__u222B_/* $VF was: spr│∫ */((byte)(j | 128));

         int l;
         for (int i1 = l = (j - 1) * 8; i1 >= 0; i1 = l) {
            int k1 = l;
            l -= 8;
            this.spr_u2502__u222B_/* $VF was: spr│∫ */((byte)(i >> k1));
         }
      } else {
         this.spr_u2502__u222B_/* $VF was: spr│∫ */((byte)i);
      }
   }

   public void spr_u2158__u21C6_/* $VF was: spr⅘⇆ */(spra spra) throws IOException {
      if (spra != null) {
         spra.spr_u201C_/* $VF was: spr“ */().spr_u2588__u201D_/* $VF was: spr█” */(this);
      } else {
         throw new IOException(sprksa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b_\tFEE\u0007@\u0000I\u0011\n\u0001O\u0011O\u0006^\u0000N"));
      }
   }

   public void spr_u215F__u00A9_/* $VF was: spr⅟© */(byte[] abyte, int i, int j) throws IOException {
      this.spr_u2031_.write(abyte, i, j);
   }

   public void spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */() throws IOException {
      this.spr_u2031_.close();
   }

   public void spr_u2506__u222B_/* $VF was: spr┆∫ */(int i, byte[] abyte) throws IOException {
      this.spr_u2502__u222B_/* $VF was: spr│∫ */(i);
      this.spr_u224B__u222B_/* $VF was: spr≋∫ */(abyte.length);
      this.spr_u25A1__u00A9_/* $VF was: spr□© */(abyte);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (2 ^ 5) << 4 ^ 5;
      int l1 = 5 << 4 ^ 5 << 1;
      int i2 = 4 << 4;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   public sprope(OutputStream outputstream) {
      this.spr_u2031_ = outputstream;
   }
}
