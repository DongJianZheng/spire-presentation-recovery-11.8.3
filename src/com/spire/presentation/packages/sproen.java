package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;

public class sproen {
   private OutputStream spr_u2031_;

   public static int spr_u25A4__u2502_/* $VF was: spr▤│ */(boolean i, int j) {
      byte b0;
      int k;
      if (i) {
         b0 = 1;
         k = j;
      } else {
         b0 = 0;
         k = j;
      }

      return b0 + spr_u215F__u2501_/* $VF was: spr⅟━ */(k) + j;
   }

   public final void spr_u215D__u2502_/* $VF was: spr⅝│ */(boolean i, int j, int k, byte[] abyte) throws IOException {
      this.spr_u2154__u2502_/* $VF was: spr⅔│ */((boolean)i, j, k);
      this.spr_u2531__u2502_/* $VF was: spr┱│ */(abyte.length);
      this.spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte, 0, abyte.length);
   }

   public final void spr_u2159__u2501_/* $VF was: spr⅙━ */(boolean i, int j, byte k, byte[] abyte, int l, int i1) throws IOException {
      this.spr_u2031__u2503_/* $VF was: spr‱┃ */((boolean)i, j);
      this.spr_u2531__u2502_/* $VF was: spr┱│ */(1 + i1);
      this.spr_u2502__u222B_/* $VF was: spr│∫ */(k);
      this.spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte, l, i1);
   }

   public final void spr_u2339__u2502_/* $VF was: spr⌹│ */(sprxgf sprxgf) throws IOException {
      if (null == sprxgf) {
         throw new IOException(sprkop.spr_u2156__u201C_/* $VF was: spr⅖“ */("<Y>@rC0F7O&\f6I&I1X7H"));
      }

      this.spr_u3180__u2501_/* $VF was: sprㆀ━ */(sprxgf, true);
      this.spr_u25D1__u2501_/* $VF was: spr◑━ */();
   }

   public final void spr_u2502__u222B_/* $VF was: spr│∫ */(int i) throws IOException {
      this.spr_u2031_.write(i);
   }

   public sprhfn spr_u00A9__u222B_/* $VF was: spr©∫ */() {
      return new sprhfn(this.spr_u2031_);
   }

   public final void spr_u2156__u2501_/* $VF was: spr⅖━ */(sprco sprco) throws IOException {
      if (null == sprco) {
         throw new IOException(sprceaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("@\u001cB\u0005\u000e\u0006L\u0003K\nZIJ\fZ\fM\u001dK\r"));
      }

      this.spr_u3180__u2501_/* $VF was: sprㆀ━ */(sprco.spr_u201C_/* $VF was: spr“ */(), true);
      this.spr_u25D1__u2501_/* $VF was: spr◑━ */();
   }

   public static int spr_u252F__u2502_/* $VF was: spr┯│ */(int i) {
      if (i < 31) {
         return 1;
      }

      int j = 2;

      for (int k = i; (i = k >>> 7) != 0; j++) {
         k = i;
      }

      return j;
   }

   public final void spr_u2531__u2502_/* $VF was: spr┱│ */(int i) throws IOException {
      if (i < 128) {
         this.spr_u2502__u222B_/* $VF was: spr│∫ */(i);
      } else {
         byte[] abyte1 = new byte[5];
         boolean flag = true;
         byte[] abyte = abyte1;
         int j = abyte1.length;

         do {
            abyte[--j] = (byte)i;
         } while ((i >>>= 8) != 0);

         int l = abyte.length - j;
         j--;
         int k = l;
         abyte[j] = (byte)(128 | k);
         this.spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte, j, k + 1);
      }
   }

   public void spr_u25D1__u2501_/* $VF was: spr◑━ */() throws IOException {
   }

   public final void spr_u2031__u2503_/* $VF was: spr‱┃ */(boolean i, int j) throws IOException {
      if (i) {
         this.spr_u2502__u222B_/* $VF was: spr│∫ */(j);
      }
   }

   public final void spr_u25A1__u2502_/* $VF was: spr□│ */(boolean i, int j, sprco[] asprco) throws IOException {
      this.spr_u2031__u2503_/* $VF was: spr‱┃ */((boolean)i, j);
      this.spr_u2502__u222B_/* $VF was: spr│∫ */(128);
      this.spr_u2543__u2502_/* $VF was: spr╃│ */(asprco);
      this.spr_u2502__u222B_/* $VF was: spr│∫ */(0);
      this.spr_u2502__u222B_/* $VF was: spr│∫ */(0);
   }

   public final void spr_u3027__u2502_/* $VF was: spr〧│ */(boolean i, int j, byte[] abyte, int k, int l, byte i1) throws IOException {
      this.spr_u2031__u2503_/* $VF was: spr‱┃ */((boolean)i, j);
      this.spr_u2531__u2502_/* $VF was: spr┱│ */(l + 1);
      this.spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte, k, l);
      this.spr_u2502__u222B_/* $VF was: spr│∫ */(i1);
   }

   public final void spr_u215F__u00A9_/* $VF was: spr⅟© */(byte[] abyte, int i, int j) throws IOException {
      this.spr_u2031_.write(abyte, i, j);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 5 << 3 ^ 2;
      int k1 = (3 ^ 5) << 3;
      int l1 = 2 << 3 ^ 2;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   public static sproen spr_u2504__u2502_/* $VF was: spr┄│ */(OutputStream outputstream, String s) {
      if (s.equals("DER")) {
         return new sprubn(outputstream);
      } else {
         return s.equals("DL") ? new sprhfn(outputstream) : new sproen(outputstream);
      }
   }

   public static int spr_u215F__u2501_/* $VF was: spr⅟━ */(int i) {
      if (i < 128) {
         return 1;
      }

      int j = 2;

      for (int k = i; (i = k >>> 8) != 0; j++) {
         k = i;
      }

      return j;
   }

   public static sproen spr_u25D0__u2501_/* $VF was: spr◐━ */(OutputStream outputstream) {
      return new sproen(outputstream);
   }

   public final void spr_u00AC__u2502_/* $VF was: spr¬│ */(boolean i, int j, byte k) throws IOException {
      this.spr_u2031__u2503_/* $VF was: spr‱┃ */((boolean)i, j);
      this.spr_u2531__u2502_/* $VF was: spr┱│ */(1);
      this.spr_u2502__u222B_/* $VF was: spr│∫ */(k);
   }

   public final void spr_u2154__u2502_/* $VF was: spr⅔│ */(boolean i, int j, int k) throws IOException {
      if (i) {
         if (k < 31) {
            this.spr_u2502__u222B_/* $VF was: spr│∫ */(j | k);
         } else {
            byte[] abyte1 = new byte[6];
            boolean flag = true;
            byte[] abyte = abyte1;
            int l = abyte1.length;
            abyte[--l] = (byte)(k & 127);

            for (int i1 = k; i1 > 127; i1 = k) {
               l--;
               k >>>= 7;
               abyte[l] = (byte)(k & 127 | 128);
            }

            abyte[--l] = (byte)(j | 31);
            this.spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte, l, abyte.length - l);
         }
      }
   }

   public sproen(OutputStream outputstream) {
      this.spr_u2031_ = outputstream;
   }

   public void spr_u2503__u2502_/* $VF was: spr┃│ */(sprxgf[] asprxgf) throws IOException {
      int i = 0;
      int j = asprxgf.length;

      for (int k = i; k < j; k = i) {
         sprxgf sprxgf = asprxgf[i];
         i++;
         sprxgf.spr_u25A2__u222D_/* $VF was: spr▢∭ */(this, true);
      }
   }

   public void spr_u2543__u2502_/* $VF was: spr╃│ */(sprco[] asprco) throws IOException {
      int i = 0;
      int j = asprco.length;

      for (int k = i; k < j; k = i) {
         sprxgf sprxgf = asprco[i].spr_u201C_/* $VF was: spr“ */();
         i++;
         sprxgf.spr_u25A2__u222D_/* $VF was: spr▢∭ */(this, true);
      }
   }

   public sprubn spr_u2582__u222B_/* $VF was: spr▂∫ */() {
      return new sprubn(this.spr_u2031_);
   }

   public final void spr_u2510__u2502_/* $VF was: spr┐│ */(boolean i, int j, byte[] abyte) throws IOException {
      this.spr_u2031__u2503_/* $VF was: spr‱┃ */((boolean)i, j);
      this.spr_u2531__u2502_/* $VF was: spr┱│ */(abyte.length);
      this.spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte, 0, abyte.length);
   }

   public void spr_u222D__u00AE_/* $VF was: spr∭® */() throws IOException {
      this.spr_u2031_.flush();
   }

   public void spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */() throws IOException {
      this.spr_u2031_.close();
   }

   public void spr_u3180__u2501_/* $VF was: sprㆀ━ */(sprxgf sprxgf, boolean i) throws IOException {
      sprxgf.spr_u25A2__u222D_/* $VF was: spr▢∭ */(this, (boolean)i);
   }

   public final void spr_u2020__u2502_/* $VF was: spr†│ */(boolean i, int j, byte[] abyte, int k, int l) throws IOException {
      this.spr_u2031__u2503_/* $VF was: spr‱┃ */((boolean)i, j);
      this.spr_u2531__u2502_/* $VF was: spr┱│ */(l);
      this.spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte, k, l);
   }
}
