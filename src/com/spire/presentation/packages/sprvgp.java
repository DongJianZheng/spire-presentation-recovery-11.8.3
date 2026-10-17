package com.spire.presentation.packages;

@sprtea
public class sprvgp {
   public static byte[] spr_u25A9__uFEFF__u2014_/* $VF was: spr▩﻿— */(byte[] abyte) {
      sprpdja sprpdja = new sprpdja(abyte);

      try {
         sprmzo sprmzo;
         if ((short)((sprmzo = new sprmzo(sprpdja)).spr_u2501__u00A9_/* $VF was: spr━© */() & 0xFF) != 3) {
            throw new IllegalStateException(sprmkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("O>i%j u\"n5~pW\u0004Bpl5h#s?t~"));
         } else {
            sprmzo.spr_u250C__u2517_/* $VF was: spr┌┗ */();
            int i = sprmzo.spr_u250C__u2517_/* $VF was: spr┌┗ */();
            int j = sprmzo.spr_u250C__u2517_/* $VF was: spr┌┗ */();
            if (i <= j && j < abyte.length) {
               byte[] abyte1 = sprmzo.spr_u2046__u2514_/* $VF was: spr⁆└ */(i - (int)sprpdja.spr_u25A6_/* $VF was: spr▦ */());
               byte[] abyte2 = sprmzo.spr_u2046__u2514_/* $VF was: spr⁆└ */(j - (int)sprpdja.spr_u25A6_/* $VF was: spr▦ */());
               byte[] abyte3 = sprmzo.spr_u2046__u2514_/* $VF was: spr⁆└ */(abyte.length - (int)sprpdja.spr_u25A6_/* $VF was: spr▦ */());
               byte[] abyte4 = sprykp.spr_u2590__u251E_/* $VF was: spr▐┞ */(abyte1);
               byte[] abyte5 = sprykp.spr_u2590__u251E_/* $VF was: spr▐┞ */(abyte2);
               byte[] abyte6 = sprykp.spr_u2590__u251E_/* $VF was: spr▐┞ */(abyte3);
               return spruhp.spr_u322B__u20E1__u251E_/* $VF was: spr㈫⃡┞ */(abyte4, abyte5, abyte6);
            } else {
               throw new IllegalStateException(sprppy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\rm<%\u0014Q\u0001%=d-dyl*%7j-%/d5l=+"));
            }
         }
      } finally {
         if (sprpdja != null) {
            sprpdja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         }
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (3 ^ 5) << 4 ^ 5 << 1;
      int l1 = 2 ^ 5;
      int i2 = (3 ^ 5) << 4 ^ (2 ^ 5) << 1;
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

   public static byte[] spr_u251C__u201D_/* $VF was: spr├” */(byte[] abyte) {
      sprpdja sprpdja = new sprpdja();

      try {
         sprruo sprruo = new sprruo(sprpdja);
         sprruo.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)3);
         sprruo.spr_u2527__u2517_/* $VF was: spr┧┗ */(16777215);
         sprmep sprmep;
         if ((sprmep = sprlgp.spr_u251C__u201D_/* $VF was: spr├” */(abyte)) == null) {
            return null;
         }

         byte[] abyte1 = sprmbp.spr_u21A1__u251E_/* $VF was: spr↡┞ */(sprmep.spr_u2583__u251E_/* $VF was: spr▃┞ */());
         byte[] abyte2 = sprmbp.spr_u21A1__u251E_/* $VF was: spr↡┞ */(sprmep.spr_u224C__u2526_/* $VF was: spr≌┦ */());
         byte[] abyte3 = sprmbp.spr_u21A1__u251E_/* $VF was: spr↡┞ */(sprmep.spr_u25D1__u251E_/* $VF was: spr◑┞ */());
         int i = 10 + abyte1.length;
         int j = abyte2.length + i;
         sprruo.spr_u2527__u2517_/* $VF was: spr┧┗ */(i);
         sprruo.spr_u2527__u2517_/* $VF was: spr┧┗ */(j);
         sprruo.spr_u2551__u2444_/* $VF was: spr║⑄ */(abyte1);
         sprruo.spr_u2551__u2444_/* $VF was: spr║⑄ */(abyte2);
         sprruo.spr_u2551__u2444_/* $VF was: spr║⑄ */(abyte3);
         return sprpdja.spr_u2584__u222B_/* $VF was: spr▄∫ */();
      } finally {
         if (sprpdja != null) {
            sprpdja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         }
      }
   }
}
