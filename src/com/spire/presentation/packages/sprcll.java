package com.spire.presentation.packages;

import java.security.Permission;
import java.util.HashSet;
import java.util.Set;

public class sprcll extends Permission {
   public static final String spr_u2020_ = "globalConfig";
   private final Set<String> spr_u2026_ = new HashSet<>();
   public static final String spr_u203C_ = "threadLocalConfig";
   public static final String spr_u201D_ = "defaultRandomConfig";
   public static final String spr_u2031_ = "constraints";

   public sprcll(String s) {
      super(s);
      this.spr_u2026_.add(s);
   }

   @Override
   public String getActions() {
      return this.spr_u2026_.toString();
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (3 ^ 5) << 4 ^ 4 << 1;
      int l1 = 1 << 3 ^ 4;
      int i2 = (2 ^ 5) << 3 ^ 3;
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

   @Override
   public boolean equals(Object object) {
      if (object instanceof sprcll) {
         sprcll sprcll = (sprcll)object;
         if (this.spr_u2026_.equals(sprcll.spr_u2026_)) {
            return true;
         }
      }

      return false;
   }

   @Override
   public boolean implies(Permission permission) {
      if (permission instanceof sprcll) {
         sprcll sprcll = (sprcll)permission;
         if (this.getName().equals(sprcll.getName())) {
            return true;
         }

         if (this.spr_u2026_.containsAll(sprcll.spr_u2026_)) {
            return true;
         }
      }

      return false;
   }

   @Override
   public int hashCode() {
      return this.spr_u2026_.hashCode();
   }
}
