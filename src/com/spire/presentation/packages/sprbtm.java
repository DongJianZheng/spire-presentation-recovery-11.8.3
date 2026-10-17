package com.spire.presentation.packages;

import java.util.Hashtable;

public class sprbtm extends Hashtable {
   private static final long spr_u201D_ = -7457289971962812909L;
   public Hashtable spr_u2031_ = new Hashtable();

   public Object spr_u2528__u21C6_/* $VF was: spr┨⇆ */(Object object) {
      return this.spr_u2031_.get(object);
   }

   @Override
   public Object put(Object object, Object object1) {
      this.spr_u2031_.put(object1, object);
      return super.put(object, object1);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (2 ^ 5) << 4 ^ 2 << 1;
      int k1 = (3 ^ 5) << 4 ^ 5;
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
}
