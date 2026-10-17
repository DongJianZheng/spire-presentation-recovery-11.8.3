package com.spire.presentation.packages;

import java.util.HashMap;

public class sprgnz {
   public String[] spr_u203C_;
   private HashMap spr_u201D_;
   private int spr_u2031_ = 0;

   public int spr_u2503__u2339_/* $VF was: spr┃⌹ */() {
      return this.spr_u2031_ + this.spr_u203C_.length - 1;
   }

   public int spr_u251A_/* $VF was: spr┚ */(String s) {
      return (Integer)this.spr_u201D_.get(s);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (2 ^ 5) << 4 ^ (3 ^ 5) << 1;
      int l1 = 4 << 4 ^ 5;
      int i2 = (2 ^ 5) << 4 ^ 5 << 1;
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

   public String spr_u2534_/* $VF was: spr┴ */(int i) {
      return this.spr_u203C_[i - this.spr_u2031_];
   }

   public boolean spr_u2440__u2516_/* $VF was: spr⑀┖ */(String s) {
      return this.spr_u201D_.containsKey(s);
   }

   public sprgnz(int i, String... astring) {
      this.spr_u2031_ = i;
      this.spr_u203C_ = astring;
      this.spr_u201D_ = new HashMap(astring.length);

      int a;
      for (int k = a = 0; k < astring.length; k = a) {
         this.spr_u201D_.put(astring[a], a++ + i);
      }
   }

   public sprgnz(String... astring) {
      this(0, astring);
   }

   public int spr_u224B__u2339_/* $VF was: spr≋⌹ */() {
      return this.spr_u2031_;
   }
}
