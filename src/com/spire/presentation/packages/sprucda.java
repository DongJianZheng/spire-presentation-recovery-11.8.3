package com.spire.presentation.packages;

import java.util.Iterator;

public abstract class sprucda {
   private sprmy spr_u2031_;

   public sproq spr_u2109_/* $VF was: spr℉ */() {
      return new sprpbda(this.spr_u2031_.spr_u257C__u00AC_/* $VF was: spr╼¬ */());
   }

   public spra spr_u2243__u253B_/* $VF was: spr≃┻ */(String s) {
      return (spra)this.spr_u2031_.spr_u2447__u00A9_/* $VF was: spr⑇© */(s);
   }

   @Deprecated
   public sprtca spr_u2018__u215B_/* $VF was: spr‘⅛ */() {
      return this.spr_u2031_.spr_u257C__u00AC_/* $VF was: spr╼¬ */().iterator();
   }

   public spra spr_u21C6__u215A_/* $VF was: spr⇆⅚ */(sprfte sprfte) {
      return (spra)this.spr_u2031_.spr_u2447__u00A9_/* $VF was: spr⑇© */(sprfte.spr_u2539__u2018_/* $VF was: spr┹‘ */());
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (2 ^ 5) << 3 ^ 5;
      int k1 = 3 << 3 ^ 3;
      int l1 = 3 << 3 ^ 3;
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

   public sprucda(sprmy sprmy) {
      this.spr_u2031_ = sprmy;
      Iterator iterator = sprmy.iterator();

      while (iterator.hasNext()) {
         sprnyja sprnyja;
         if (!spresca.spr_u2533__u2157_/* $VF was: spr┳⅗ */((sprnyja = (sprnyja)iterator.next()).getKey(), String.class)) {
            String[] astring = new String[2];
            boolean flag = true;
            astring[0] = sprjas.spr_u2156__u201C_/* $VF was: spr⅖“ */("BQwWjGvQf\u0005h@zV#HvVw\u0005a@#Je\u0005w\\s@9\u0005");
            astring[1] = spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(String.class).spr_u2551__u250C_/* $VF was: spr║┌ */();
            throw new sprquha(sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring), sprfsz.spr_u2156__u201C_/* $VF was: spr⅖“ */("OMZKG[[MKJ"));
         }

         if (!spresca.spr_u2533__u2157_/* $VF was: spr┳⅗ */(sprnyja.getValue(), spra.class)) {
            String[] astring1 = new String[2];
            boolean flag1 = true;
            astring1[0] = sprjas.spr_u2156__u201C_/* $VF was: spr⅖“ */("BQwWjGvQf\u0005uDoPfV#HvVw\u0005a@#Je\u0005w\\s@9\u0005");
            astring1[1] = spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(spra.class).spr_u2551__u250C_/* $VF was: spr║┌ */();
            throw new sprquha(sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring1), sprfsz.spr_u2156__u201C_/* $VF was: spr⅖“ */("OMZKG[[MKJ"));
         }
      }
   }

   @Deprecated
   public spra spr_u2103__u2159_/* $VF was: spr℃⅙ */(String s) {
      return (spra)this.spr_u2031_.spr_u2447__u00A9_/* $VF was: spr⑇© */(s);
   }

   @Deprecated
   public spra spr_u2539__u215A_/* $VF was: spr┹⅚ */(sprfte sprfte) {
      return (spra)this.spr_u2031_.spr_u2447__u00A9_/* $VF was: spr⑇© */(sprfte.spr_u2539__u2018_/* $VF was: spr┹‘ */());
   }
}
