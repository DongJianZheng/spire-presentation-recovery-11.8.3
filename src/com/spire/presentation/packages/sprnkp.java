package com.spire.presentation.packages;

@sprtea
public class sprnkp {
   @sprtea
   public static sprmcp spr_u2509__u251F_/* $VF was: spr┉┟ */(spreen spreen, int i, long j, int k) {
      sprpdja sprpdja = new sprpdja();
      byte[] abyte1 = new byte[512];
      int i2 = 1;
      byte[] abyte = abyte1;
      spreen.spr_u25CF__u2501_/* $VF was: spr●━ */(76L);
      int l = sprrgga.spr_u2023__u2042__uFEFF__u2014_/* $VF was: spr‣⁂﻿— */(i, 109) * 4;
      spreen.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte1, 0, l);
      sprpdja.spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte, 0, l);
      long i1 = j;
      int j1 = 0;

      for (int k1 = j1; k1 < k; k1 = j1) {
         spreen.spr_u25CF__u2501_/* $VF was: spr●━ */(sprvcp.spr_u222B__u251F_/* $VF was: spr∫┟ */(i1, true));
         spreen.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte, 0, 512);
         short short1 = 508;
         sprpdja.spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte, 0, short1);
         int l1 = abyte[508] & 255 | (abyte[short1 + 1] & 255) << 8 | (abyte[short1 + 2] & 255) << 16;
         i2 = (abyte[short1 + 3] & 255) << 24;
         j1++;
         i1 = l1 | i2;
      }

      return new sprmcp(sprpdja);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int l1 = (3 ^ 5) << 4 ^ 2 << 1;
      int i2 = (3 ^ 5) << 4 ^ (3 ^ 5) << 1;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int j1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int k1 = 5;
      int l = j1;
      int i = l1;

      while (l >= 0) {
         int i1 = j;
         char c0 = s.charAt(j);
         j--;
         achar[i1] = (char)(c0 ^ i);
         if (j < 0) {
            break;
         }

         k1 = j--;
         achar[k1] = (char)(s.charAt(k1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   @sprtea
   public static void spr_u2155__u2526_/* $VF was: spr⅕┦ */(spreen spreen, long i, int j, sprfep sprfep) {
      long k = i;
      sprfgja sprfgja = new sprfgja(spreen, sprszca.spr_u2542__u00A9_/* $VF was: spr╂© */());
      long l = spreen.spr_u25A6_/* $VF was: spr▦ */();
      spreen.spr_u25CF__u2501_/* $VF was: spr●━ */(76L);
      int i1 = sprrgga.spr_u2023__u2042__uFEFF__u2014_/* $VF was: spr‣⁂﻿— */(j, 109);

      int j1;
      for (int k2 = j1 = 0; k2 < i1; k2 = j1) {
         sprfgja.spr_u2121__u251A_/* $VF was: spr℡┚ */(k & 4294967295L);
         j1++;
         k++;
      }

      sprvcp.spr_u2586__u251F_/* $VF was: spr▆┟ */(sprfgja);
      spreen.spr_u25CF__u2501_/* $VF was: spr●━ */(l);
      if ((j1 = j - i1) > 0) {
         sprfep.spr_u2122_ = sprvcp.spr_u2500__u251F_/* $VF was: spr─┟ */(spreen.spr_u25A6_/* $VF was: spr▦ */(), true);
         sprfep.spr_u00A9_ = 0;

         while (j1 > 0) {
            int k1 = sprrgga.spr_u2023__u2042__uFEFF__u2014_/* $VF was: spr‣⁂﻿— */(j1, 127);

            int l1;
            for (int i2 = l1 = 0; i2 < k1; i2 = l1) {
               sprfgja.spr_u2121__u251A_/* $VF was: spr℡┚ */(k & 4294967295L);
               l1++;
               k++;
            }

            sprvcp.spr_u2586__u251F_/* $VF was: spr▆┟ */(sprfgja);
            int j2 = j1 -= k1;
            sprfep.spr_u00A9_++;
            spreen.spr_u25CF__u2501_/* $VF was: spr●━ */(spreen.spr_u25A6_/* $VF was: spr▦ */() - 4L);
            if (j2 > 0) {
               sprfgja.spr_u2121__u251A_/* $VF was: spr℡┚ */((sprvcp.spr_u2500__u251F_/* $VF was: spr─┟ */(spreen.spr_u25A6_/* $VF was: spr▦ */(), true) & 4294967295L) + 1L & 4294967295L);
            } else {
               sprfgja.spr_u2121__u251A_/* $VF was: spr℡┚ */(4294967294L);
            }
         }
      } else {
         sprfep.spr_u2122_ = 4294967294L;
         sprfep.spr_u00A9_ = 0;
      }
   }
}
