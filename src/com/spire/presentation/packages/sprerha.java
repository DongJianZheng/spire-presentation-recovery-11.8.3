package com.spire.presentation.packages;

@sprrsa
public final class sprerha extends sprwko {
   private String spr_u2031_;

   @Override
   public int spr_u2155__u2515_/* $VF was: spr⅕┕ */() {
      return this.spr_u2031_.length();
   }

   public sprerha(String s) {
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
         throw new sprquha(sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f\".?21|538(758/v58*70?8v\t855329v?983|&3?2\"/x"));
      }

      this.spr_u2031_ = s;
   }

   public sprerha() {
      this(sprwtf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002"));
   }

   @Override
   public int hashCode() {
      return this.spr_u2031_.hashCode();
   }

   @Override
   public boolean equals(Object object) {
      sprerha sprerha = object instanceof sprerha ? (sprerha)object : null;
      return sprerha != null && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(this.spr_u2031_, sprerha.spr_u2031_);
   }

   public String spr_u3181__u21C6__uFEFF__u2014_/* $VF was: sprㆁ⇆﻿— */() {
      return this.spr_u2031_;
   }

   @Override
   public sprpjo spr_u2018__u2519_/* $VF was: spr‘┙ */() {
      return new sprrvha(this);
   }
}
