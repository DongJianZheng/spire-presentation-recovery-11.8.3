package com.spire.presentation.packages;

@sprtea
public class sprepy {
   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 5 << 4 ^ 5 << 1;
      int k1 = 4 << 3 ^ 3 ^ 5;
      int l1 = 5 << 4 ^ 2 << 1;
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

   public static void spr_u2153__u258D_/* $VF was: spr⅓▍ */(sprgst sprgst, sprphy sprphy, spryvx spryvx) {
      if (sprgst != null) {
         if (sprgst.spr_u21C6__u2555_/* $VF was: spr⇆╕ */().spr_u250A__u2555_/* $VF was: spr┊╕ */() == null
            || sprgst.spr_u21C6__u2555_/* $VF was: spr⇆╕ */().spr_u250A__u2555_/* $VF was: spr┊╕ */().length != 1) {
            throw new IllegalStateException();
         }

         sprtjt a;
         if ((
               a = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(
                  sprgst.spr_u21C6__u2555_/* $VF was: spr⇆╕ */().spr_u250A__u2555_/* $VF was: spr┊╕ */()[0].spr_u2514__u2022_/* $VF was: spr└• */(), sprtjt.class
               )
            )
            == null) {
            throw new IllegalStateException();
         }

         if (a.spr_u2541__u2555_/* $VF was: spr╁╕ */().spr_u2586__u2122_/* $VF was: spr▆™ */() != sprtfr.spr_u203C_) {
            throw new IllegalStateException();
         }

         spryoy.spr_u232C__u258D_/* $VF was: spr⌬▍ */(a.spr_u2541__u2555_/* $VF was: spr╁╕ */(), sprphy, 0);
         spryoy.spr_u322B__u20E1__u258D_/* $VF was: spr㈫⃡▍ */(a.spr_u2541__u2555_/* $VF was: spr╁╕ */(), sprphy);
         sprajy.spr_u3181__u258D_/* $VF was: sprㆁ▍ */(a.spr_u2541__u2555_/* $VF was: spr╁╕ */().spr_u2523__u2554_/* $VF was: spr┣╔ */(), sprphy, spryvx);
      }
   }
}
