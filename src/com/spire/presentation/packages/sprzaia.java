package com.spire.presentation.packages;

@sprrsa
public final class sprzaia extends sprukha {
   private String spr_u2031_;

   @Override
   public int hashCode() {
      return this.spr_u2031_.hashCode();
   }

   public String spr_u3181__u21C6__uFEFF__u2014_/* $VF was: sprㆁ⇆﻿— */() {
      return this.spr_u2031_;
   }

   @Override
   public int spr_u2155__u2515_/* $VF was: spr⅕┕ */() {
      return this.spr_u2031_.length();
   }

   @Override
   public sprgoha spr_u2018__u2519_/* $VF was: spr‘┙ */() {
      return new sprwsha(this);
   }

   public sprzaia() {
      this(sprvzaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\n"));
   }

   @Override
   public boolean equals(Object object) {
      sprzaia sprzaia = object instanceof sprzaia ? (sprzaia)object : null;
      return sprzaia != null && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(this.spr_u2031_, sprzaia.spr_u2031_);
   }

   public sprzaia(String s) {
      if (s == null) {
         throw new sprkyja();
      }

      boolean flag = false;
      int i;
      int j = i = 0;

      while (true) {
         if (j >= s.length()) {
            
            break;
         }

         if (s.charAt(i) >= '\ud800' && s.charAt(i) <= '\udfff') {
            if (s.charAt(i) >= '\ud800' && s.charAt(i) <= '\udbff') {
               if (flag) {
                  
                  break;
               }

               flag = true;
            } else {
               if (!flag) {
                  flag = true;
                  break;
               }

               flag = false;
            }
         } else if (flag) {
            
            break;
         }

         j = ++i;
      }

      if (flag) {
         throw new sprquha(
            sprbao.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "U\tt\u0014h\u001a&\u001ei\u0013r\u001co\u0013u]o\u0013p\u001cj\u0014b]S\u0013o\u001ei\u0019c]e\u0012b\u0018&\ri\u0014h\tuS"
            )
         );
      }

      this.spr_u2031_ = s;
   }
}
