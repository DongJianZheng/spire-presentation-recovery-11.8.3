package com.spire.presentation.packages;

import java.security.spec.AlgorithmParameterSpec;

public class sproai implements AlgorithmParameterSpec {
   public static final String spr_u203C_ = "Ed448";
   public static final String spr_u201D_ = "Ed25519";
   private final String spr_u2031_;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 5 << 4 ^ (3 ^ 5) << 1;
      int l1 = (3 ^ 5) << 4 ^ 2 ^ 5;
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

   public String spr_u00AE__u233E_/* $VF was: spr®⌾ */() {
      return this.spr_u2031_;
   }

   public sproai(String s) {
      if (s.equalsIgnoreCase("Ed25519")) {
         this.spr_u2031_ = "Ed25519";
      } else if (s.equalsIgnoreCase("Ed448")) {
         this.spr_u2031_ = "Ed448";
      } else if (s.equals(sprtu.spr_u2020_.spr_u2539__u2018_/* $VF was: spr┹‘ */())) {
         this.spr_u2031_ = "Ed25519";
      } else if (s.equals(sprtu.spr_u203C_.spr_u2539__u2018_/* $VF was: spr┹‘ */())) {
         this.spr_u2031_ = "Ed448";
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprbad.spr_u2156__u201C_/* $VF was: spr⅖“ */(")\u001e.\u0015?\u001f;\u001e5\n9\u0014|\u0013)\u0002*\u0015|\u001e=\u001d9J|"))
               .append(s)
               .toString()
         );
      }
   }
}
