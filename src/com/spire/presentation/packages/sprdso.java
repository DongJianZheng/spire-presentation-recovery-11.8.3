package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public class sprdso implements Iterable {
   private spravp spr_u203C_;
   private spravp spr_u201D_;
   private String spr_u2031_;

   public String spr_u252C__u2516_/* $VF was: spr┬┖ */() {
      return this.spr_u2031_;
   }

   public sprwro spr_u232C__u251A_/* $VF was: spr⌬┚ */(String s) {
      Iterator iterator = this.spr_u203C_.spr_u2517__u251F_/* $VF was: spr┗┟ */().iterator();

      while (iterator.hasNext()) {
         sprwro sprwro;
         if ((sprwro = (sprwro)iterator.next()).spr_u2583_/* $VF was: spr▃ */().endsWith(s)) {
            return sprwro;
         }
      }

      return null;
   }

   public sprwro spr_u2509__u2516_/* $VF was: spr┉┖ */(String s) {
      return (sprwro)this.spr_u203C_.spr_u2447__u00A9_/* $VF was: spr⑇© */(s);
   }

   @Override
   public Iterator iterator() {
      return this.spr_u203C_.spr_u2517__u251F_/* $VF was: spr┗┟ */().iterator();
   }

   public void spr_u252A__u00A9_/* $VF was: spr┪© */(String s) {
      sprwro sprwro = this.spr_u2509__u2516_/* $VF was: spr┉┖ */(s);
      this.spr_u203C_.spr_u2527__u00AC_/* $VF was: spr┧¬ */(sprwro.spr_u2539__u2018_/* $VF was: spr┹‘ */());
      this.spr_u201D_.spr_u2527__u00AC_/* $VF was: spr┧¬ */(sprwro.spr_u2504__u21C7_/* $VF was: spr┄⇇ */());
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 1 << 3 ^ 4;
      int k1 = (3 ^ 5) << 4 ^ (3 ^ 5) << 1;
      int l1 = 2 << 3 ^ 3 ^ 5;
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

   public String spr_u224B__u2516_/* $VF was: spr≋┖ */(String s, String s1, boolean i) {
      sprdso sprdso;
      label19: {
         if (i) {
            if (sprrup.spr_u222D__u2523_/* $VF was: spr∭┣ */(s1)) {
               s1 = sprrup.spr_u3028__u252A_/* $VF was: spr〨┪ */(new StringBuilder().insert(0, "file:///").append(s1).toString());
               sprdso = this;
               break label19;
            }
         } else {
            s1 = sprhxo.spr_u2510__u251A_/* $VF was: spr┐┚ */(this.spr_u2031_, s1);
         }

         sprdso = this;
      }

      sprwro sprwro;
      if ((sprwro = (sprwro)sprdso.spr_u201D_.spr_u2447__u00A9_/* $VF was: spr⑇© */(this.spr_u2122__u2519_/* $VF was: spr™┙ */(s1, s))) != null) {
         return sprwro.spr_u2539__u2018_/* $VF was: spr┹‘ */();
      }

      String s3 = sprjdda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001Y\u0017kCm");
      Object[] aobject = new Object[1];
      boolean flag = true;
      aobject[0] = this.spr_u201D_.size() + 1;
      String s2 = sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s3, aobject);
      this.spr_u2595__u2519_/* $VF was: spr▕┙ */(s2, s, s1, (boolean)i);
      return s2;
   }

   public sprwro spr_u2589__u2515_/* $VF was: spr▉┕ */(String s) {
      Iterator iterator = this.spr_u203C_.spr_u2517__u251F_/* $VF was: spr┗┟ */().iterator();

      while (iterator.hasNext()) {
         sprwro sprwro;
         if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */((sprwro = (sprwro)iterator.next()).spr_u2583_/* $VF was: spr▃ */(), s)) {
            return sprwro;
         }
      }

      return null;
   }

   public String spr_u21A0__u2519_/* $VF was: spr↠┙ */(String s) {
      Iterator iterator = this.spr_u203C_.spr_u2517__u251F_/* $VF was: spr┗┟ */().iterator();

      while (iterator.hasNext()) {
         sprwro sprwro;
         if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */((sprwro = (sprwro)iterator.next()).spr_u2504__u21C7_/* $VF was: spr┄⇇ */(), s)) {
            return sprwro.spr_u2539__u2018_/* $VF was: spr┹‘ */();
         }
      }

      return null;
   }

   public sprdso(String s) {
      this.spr_u2031_ = s;
      this.spr_u203C_ = new spravp(true);
      this.spr_u201D_ = new spravp(false);
   }

   public void spr_u2595__u2519_/* $VF was: spr▕┙ */(String s, String s1, String s2, boolean i) {
      if (!i) {
         s2 = s2.replace("\\", "/");
      }

      sprwro sprwro = new sprwro(s, s1, s2, (boolean)i);
      this.spr_u203C_.spr_u257A__u00AC_/* $VF was: spr╺¬ */(s, sprwro);
      this.spr_u201D_.spr_u257A__u00AC_/* $VF was: spr╺¬ */(this.spr_u2122__u2519_/* $VF was: spr™┙ */(s2, s1), sprwro);
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u203C_.size();
   }

   private String spr_u2122__u2519_(String arg0, String arg1) {
      String var10000 = sprrbaa.spr_u2156__u201C_(".\u0004(OdI");
      Object[] var10001 = new Object[2];
      boolean var10003 = true;
      var10001[0] = arg0;
      var10001[1] = arg1;
      return sprraia.spr_u215C__u2031__uFEFF__u2014_(var10000, var10001);
   }
}
