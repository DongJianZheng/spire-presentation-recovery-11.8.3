package com.spire.presentation.packages;

import com.spire.presentation.collections.TagCollection;
import java.util.Iterator;

@sprtea
public class spryky {
   @sprtea
   public static void spr_u00AE__u258D_/* $VF was: spr®▍ */(TagCollection tagcollection, sprmhy sprmhy) {
      if (tagcollection != null) {
         Iterator a;
         for (Iterator iterator1 = a = tagcollection.iterator(); iterator1.hasNext(); iterator1 = a) {
            sprnyja sprnyja = (sprnyja)a.next();
            sprhzx sprhzx = new sprhzx();
            sprmhy.spr_u251F__u2556_/* $VF was: spr┟╖ */().add(sprhzx);
            sprcby sprcby = new sprcby(sprnyja.getKey().toString(), (short)0);
            sprhzx.spr_u251F__u2556_/* $VF was: spr┟╖ */().add(sprcby);
            sprcby sprcbyx = new sprcby(sprnyja.getValue().toString(), (short)1);
            sprhzx.spr_u251F__u2556_/* $VF was: spr┟╖ */().add(sprcbyx);
         }
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 4 << 3 ^ 3 ^ 5;
      int k1 = 5 << 4 ^ 1 << 1;
      int l1 = (2 ^ 5) << 4 ^ 3 << 2 ^ 1;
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
}
