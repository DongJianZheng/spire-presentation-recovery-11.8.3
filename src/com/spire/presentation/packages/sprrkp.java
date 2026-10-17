package com.spire.presentation.packages;

@sprtea
public class sprrkp {
   private static final byte spr_u2020_ = -1;
   private static final byte spr_u2026_ = -2;
   private static final short spr_u203C_ = 250;
   private static final byte spr_u201D_ = -3;
   private static final short spr_u2031_ = 250;

   @sprtea
   public static void spr_u257C__u2526_/* $VF was: spr╼┦ */(short i, sprruo sprruo) {
      if (sprrgga.spr_u2538__u224B_/* $VF was: spr┸≋ */(i) <= 755 && i > -250) {
         if (i < 0) {
            sprruo.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)-6);
            i = (short)(i * -1);
         }

         if (i < 250) {
            sprruo.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)i);
         } else if (i <= 505) {
            sprruo.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)-1);
            sprruo.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)(i - 250));
         } else {
            sprruo.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)-2);
            sprruo.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)(i - 500));
         }
      } else {
         sprruo.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)-3);
         sprruo.spr_u2501__u2517_/* $VF was: spr━┗ */(i);
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int l = (3 ^ 5) << 3 ^ 2;
      int i1 = (2 ^ 5) << 3 ^ 1;
      int k1 = s.length();
      char[] achar1 = new char[k1];
      boolean flag = true;
      int j;
      int j1 = j = k1 - 1;
      char[] achar = achar1;
      byte b0 = 3;
      l = j1;
      int i = i1;

      while (l >= 0) {
         i1 = j;
         int k = s.charAt(j);
         j--;
         achar[i1] = (char)(k ^ i);
         if (j < 0) {
            break;
         }

         k = j--;
         achar[k] = (char)(s.charAt(k) ^ b0);
         l = j;
      }

      return new String(achar);
   }

   @sprtea
   public static short spr_u2530__u251A_/* $VF was: spr┰┚ */(sprmzo sprmzo) {
      short short2;
      if ((short2 = (short)(sprmzo.spr_u2501__u00A9_/* $VF was: spr━© */() & 0xFF)) == 253) {
         return sprmzo.spr_u2592__u2503_/* $VF was: spr▒┃ */();
      }

      byte b0 = 1;
      if (short2 == 250) {
         b0 = -1;
         short2 = (short)(sprmzo.spr_u2501__u00A9_/* $VF was: spr━© */() & 0xFF);
      }

      short short4;
      if (short2 != 255 && short2 != 254) {
         short4 = short2;
      } else {
         short short3 = (short)(sprmzo.spr_u2501__u00A9_/* $VF was: spr━© */() & 0xFF);
         int i = short2 == 255 ? 1 : 2;
         short short1;
         short4 = short1 = (short)(short3 + 250 * i);
      }

      return (short)(short4 * b0);
   }
}
