package com.spire.presentation.packages;

public class sprlxg {
   public static sprzu spr_u2529__u2326_/* $VF was: spr┩⌦ */(int i, int j) throws sprtqg {
      if (i != 7 && i != 8 && i != 9) {
         throw new sprtqg(spruxy.spr_u2156__u201C_/* $VF was: spr⅖“ */("Q^Q_0t~wi;cn`k\u007fid~t;vtb;Q^C;rzc~t;qwwtbrds}h"));
      }

      switch (j) {
         case 1:
            return new sproqk(new sprael());
         case 2:
            return new sprkuk(new sprael(), new sprael());
         case 3:
            return new sprgqk(new sprael());
         default:
            throw new sprtqg(
               new StringBuilder()
                  .insert(
                     0,
                     sprnxe.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "\b\u0017\u000f\u001c\u001e\u0016\u001a\u0017\u0014\n\u0018\u001d]8889Y\u001c\u0015\u001a\u0016\u000f\u0010\t\u0011\u0010C]"
                     )
                  )
                  .append(j)
                  .toString()
            );
      }
   }

   public static long spr_u00AE__u232B_/* $VF was: spr®⌫ */(int i) {
      return 1L << i + 6;
   }

   public static sprbg spr_u2018__u232B_/* $VF was: spr‘⌫ */(sproam sproam, spraxg spraxg) throws sprtqg {
      if (sproam.spr_u201D_/* $VF was: spr” */() == 1) {
         throw new sprtqg(spruxy.spr_u2156__u201C_/* $VF was: spr⅖“ */("HUR@_0kqx{~d;]NCO0yu;\u007f}0muicr\u007fu0)0tb;wiuzd~b5"));
      }

      int i = sproam.spr_u2018__u2500_/* $VF was: spr‘─ */();
      int j = sproam.spr_u2247__u2013_/* $VF was: spr≇– */();
      int k = sproam.spr_u233E__u00AC_/* $VF was: spr⌾¬ */();
      byte[] abyte = sproam.spr_u2533__u2476_/* $VF was: spr┳⑶ */();
      byte[][] abyte3 = spr_u253C__u232B_/* $VF was: spr┼⌫ */(j, i, spraxg.spr_u2447_/* $VF was: spr⑇ */(), sproam.spr_u2501__u2031_/* $VF was: spr━‱ */(), abyte);
      byte[] abyte1 = abyte3[0];
      byte[] abyte2 = abyte3[1];
      sprtpk sprtpk = new sprtpk(abyte1);
      sprzu sprzu = spr_u2529__u2326_/* $VF was: spr┩⌦ */(i, j);
      return new sprhtg(sprzu, sprtpk, abyte2, i, j, k, abyte);
   }

   public static byte[] spr_uFE34__u232B_/* $VF was: spr︴⌫ */(byte[] abyte, long i) {
      byte[] abyte1 = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte);
      spr_u2515__u232B_/* $VF was: spr┕⌫ */(abyte1, i);
      return abyte1;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 4 << 4;
      int l1 = 4 << 4 ^ 2 << 1;
      int i2 = (2 ^ 5) << 3 ^ 2;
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

   public static sprbg spr_u2031__u232B_/* $VF was: spr‱⌫ */(sprojm sprojm, spraxg spraxg) throws sprtqg {
      byte b0 = sprojm.spr_u21AE__u00AC_/* $VF was: spr↮¬ */();
      byte[] abyte = sprojm.spr_u252A_/* $VF was: spr┪ */();
      int i = sprojm.spr_u233E__u00AC_/* $VF was: spr⌾¬ */();
      int j = spraxg.spr_u250F_/* $VF was: spr┏ */();
      byte[] abyte1 = spraxg.spr_u2447_/* $VF was: spr⑇ */();
      byte[] abyte2 = sprojm.spr_u2533__u2476_/* $VF was: spr┳⑶ */();
      sprtpk sprtpk = new sprtpk(abyte1);
      sprzu sprzu = spr_u2529__u2326_/* $VF was: spr┩⌦ */(j, b0);
      return new sprjyg(sprzu, sprtpk, abyte, j, b0, i, abyte2);
   }

   public static void spr_u2515__u232B_/* $VF was: spr┕⌫ */(byte[] abyte, long i) {
      int j = abyte.length - 8;
      abyte[j] = (byte)(abyte[j++] ^ (byte)(i >> 56));
      abyte[j] = (byte)(abyte[j++] ^ (byte)(i >> 48));
      abyte[j] = (byte)(abyte[j++] ^ (byte)(i >> 40));
      abyte[j] = (byte)(abyte[j++] ^ (byte)(i >> 32));
      abyte[j] = (byte)(abyte[j++] ^ (byte)(i >> 24));
      abyte[j] = (byte)(abyte[j++] ^ (byte)(i >> 16));
      abyte[j] = (byte)(abyte[j++] ^ (byte)(i >> 8));
      abyte[j] ^= (byte)i;
   }

   public static byte[][] spr_u253C__u232B_/* $VF was: spr┼⌫ */(int i, int j, byte[] abyte, byte[] abyte1, byte[] abyte2) throws sprtqg {
      sprivk sprivk = new sprivk(abyte, abyte1, abyte2);
      sprjzk sprjzk = new sprjzk(new sprohl());
      sprjzk.spr_u2590__u2013_/* $VF was: spr▐– */(sprivk);
      int k = sprycm.spr_u232D__u2476_/* $VF was: spr⌭⑶ */(j);
      int l = sprsgm.spr_u2591__u2476_/* $VF was: spr░⑶ */(i);
      byte[] abyte5 = new byte[k + l - 8];
      boolean flag1 = true;
      byte[] abyte3 = abyte5;
      sprjzk.spr_u2507__uFEFF__u2014_/* $VF was: spr┇﻿— */(abyte3, 0, abyte3.length);
      byte[][] abyte4 = new byte[2][];
      boolean flag = true;
      abyte4[0] = sproze.spr_u25A7__u201D_/* $VF was: spr▧” */(abyte3, 0, k);
      abyte4[1] = sproze.spr_u25A7__u201D_/* $VF was: spr▧” */(abyte3, k, k + l);
      return abyte4;
   }
}
