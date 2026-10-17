package com.spire.presentation.packages;

@sprtea
public class sprsfp {
   public static byte[] spr_u2511__u2528_/* $VF was: spr┑┨ */(byte[] abyte) {
      return spr_u25A4__u2520_/* $VF was: spr▤┠ */(8, abyte, 0, abyte.length);
   }

   public static byte[] spr_u233B__u2528_/* $VF was: spr⌻┨ */(sprgf sprgf, byte[] abyte) {
      return spr_u3181__u2520_/* $VF was: sprㆁ┠ */(new sprqfp(sprgf), abyte, 0, abyte.length);
   }

   public static byte[] spr_u25A4__u2520_/* $VF was: spr▤┠ */(int i, byte[] abyte, int j, int k) {
      return spr_u3181__u2520_/* $VF was: sprㆁ┠ */(sprkgp.spr_u2544__u2528_/* $VF was: spr╄┨ */(i), abyte, j, k);
   }

   public static byte[] spr_u2120__u2520_/* $VF was: spr℠┠ */(spriv spriv, byte[] abyte) {
      return spr_u3181__u2520_/* $VF was: sprㆁ┠ */(spriv, abyte, 0, abyte.length);
   }

   public static byte[] spr_u251F__u2528_/* $VF was: spr┟┨ */(int i, byte[] abyte) {
      return spr_u25A4__u2520_/* $VF was: spr▤┠ */(i, abyte, 0, abyte.length);
   }

   public static int spr_u3020__u2520_/* $VF was: spr〠┠ */(String s) {
      int i = 352654597;
      int j = 352654597;
      byte b0 = 0;
      int k;
      int j1 = k = s.length();

      while (true) {
         if (j1 <= 0) {
            j1 = i;
            break;
         }

         char c0 = s.charAt(b0);
         char c1 = k > 1 ? s.charAt(b0 + 1) : '\u0000';
         char c2 = k > 2 ? s.charAt(b0 + 2) : '\u0000';
         char c3 = k > 3 ? s.charAt(b0 + 3) : '\u0000';
         int l;
         l = (l = c1 << 16) + c0;
         int i1;
         i1 = (i1 = c3 << 16) + c2;
         i = (i << 5) + i + (i >> 27) ^ l;
         if (k <= 2) {
            j1 = i;
            break;
         }

         j1 = (j << 5) + j + (j >> 27);
         b0 += 4;
         j = j1 ^ i1;
         k -= 4;
         j1 = k;
      }

      return j1 + j * 1566083941;
   }

   public static byte[] spr_u3181__u2520_/* $VF was: sprㆁ┠ */(spriv spriv, byte[] abyte, int i, int j) {
      if (abyte == null) {
         throw new NullPointerException(sprzfaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("_\u0006F\u001dB"));
      }

      spriv.spr_u2504_/* $VF was: spr┄ */();
      spriv.spr_u21C7__u00A9_/* $VF was: spr⇇© */(abyte, i, j);
      byte[] abyte2 = new byte[spriv.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      spriv.spr_u257E_/* $VF was: spr╾ */(abyte2, 0);
      return abyte1;
   }

   public static byte[] spr_u2557__u2528_/* $VF was: spr╗┨ */(int i, spreen spreen) {
      spriv spriv = sprkgp.spr_u2544__u2528_/* $VF was: spr╄┨ */(i);
      spriv.spr_u2504_/* $VF was: spr┄ */();
      byte[] abyte2 = new byte[4096];
      boolean flag = true;
      byte[] abyte = abyte2;

      int j;
      do {
         if ((j = spreen.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte, 0, 4096)) > 0) {
            spriv.spr_u21C7__u00A9_/* $VF was: spr⇇© */(abyte, 0, j);
         }
      } while (j > 0);

      byte[] abyte3 = new byte[spriv.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag1 = true;
      byte[] abyte1 = abyte3;
      spriv.spr_u257E_/* $VF was: spr╾ */(abyte3, 0);
      return abyte1;
   }

   public static sprlzia spr_u252C__u2528_/* $VF was: spr┬┨ */(byte[] abyte) {
      return new sprlzia(spr_u2120__u2520_/* $VF was: spr℠┠ */(sprkgp.spr_u2544__u2528_/* $VF was: spr╄┨ */(7), abyte));
   }
}
