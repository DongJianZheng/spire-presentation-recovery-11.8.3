package com.spire.presentation.packages;

import java.util.Iterator;

public final class spriuba implements sprww {
   public spragp spr_u203C_ ;
   private static final String spr_u201D_ = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
   private sprkpba spr_u2031_;

   public sprolba spr_u251A_/* $VF was: spr┚ */(String s) {
      char[] achar = new char[10];
      boolean flag = true;
      achar[0] = '1';
      achar[1] = '2';
      achar[2] = '3';
      achar[3] = '4';
      achar[4] = '5';
      achar[5] = '6';
      achar[6] = '7';
      achar[7] = '8';
      achar[8] = '9';
      achar[9] = '0';
      int a = sprraia.spr_u2521__u222B__uFEFF__u2014_/* $VF was: spr┡∫﻿— */(s, achar);
      String ax = s.substring(0, 0 + a);
      String s2 = s.substring(a);
      spragp axx;
      sprolba axxx;
      return (axx = (spragp)this.spr_u203C_.spr_u2447__u00A9_/* $VF was: spr⑇© */(ax)) != null && (axxx = (sprolba)axx.spr_u2447__u00A9_/* $VF was: spr⑇© */(s2)) != null
         ? axxx
         : new sprolba(this.spr_u2031_, s);
   }

   @Override
   public sprtca iterator() {
      return this.spr_u203C_.spr_u222D__u00AC_/* $VF was: spr∭¬ */();
   }

   

   @Override
   public boolean isSynchronized() {
      return false;
   }

   public sprolba spr_u21AE__u2013_/* $VF was: spr↮– */(int i, int j) {
      double d0 = Math.floor((double)j / "ABCDEFGHIJKLMNOPQRSTUVWXYZ".length());

      String s;
      try {
         if (d0 > 0.0) {
            s = new StringBuilder()
               .insert(0, Character.toString("ABCDEFGHIJKLMNOPQRSTUVWXYZ".charAt((int)d0 - 1)))
               .append("ABCDEFGHIJKLMNOPQRSTUVWXYZ".charAt((int)(j - d0 * "ABCDEFGHIJKLMNOPQRSTUVWXYZ".length())))
               .toString();
         } else {
            s = Character.toString("ABCDEFGHIJKLMNOPQRSTUVWXYZ".charAt(j));
         }
      } catch (Exception exception) {
         s = "";
      }

      return this.spr_u251A_/* $VF was: spr┚ */(new StringBuilder().insert(0, s).append(i + 1).toString());
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      this.spr_u203C_.clear();
   }

   public int spr_u215B__u257A_/* $VF was: spr⅛╺ */() {
      int i = 0;
      Iterator iterator = this.spr_u203C_.iterator();

      while (iterator.hasNext()) {
         sprolba a;
         if ((a = (sprolba)iterator.next()).spr_u21AE__u2541_/* $VF was: spr↮╁ */() > i) {
            i = a.spr_u21AE__u2541_/* $VF was: spr↮╁ */();
         }
      }

      return i;
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u203C_.size();
   }

   public void spr_u215C__u2505_/* $VF was: spr⅜┅ */(Object[] aobject, int i) {
      this.spr_u203C_.copyTo(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(aobject), i);
   }

   @Override
   public int size() {
      return this.spr_u2593__u00AC_/* $VF was: spr▓¬ */();
   }

   @Override
   public Object getSyncRoot() {
      return this;
   }

   public void spr_u2242__u3004_/* $VF was: spr≂〄 */(sprhfr sprhfr, sprwvn sprwvn, int i) {
      sprhfr[] asprhfr = sprhfr.spr_u2122__u253C_/* $VF was: spr™┼ */("row", sprtjba.spr_u201D_);
      int j = 0;
      int k = 0;
      sprhfr[] a = asprhfr;
      int l = asprhfr.length;

      int ax;
      for (int j3 = ax = 0; j3 < l; j3 = ++ax) {
         j++;
         sprhfr axx = a[ax];
         if (asprhfr.length > 100 && asprhfr.length > i && j > i && i > 0) {
            return;
         }

         sprhfr[] axxx;
         if ((axxx = axx.spr_u2122__u253C_/* $VF was: spr™┼ */("c", sprtjba.spr_u201D_)).length > k) {
            k = axxx.length;
         }

         sprhfr[] axxxx = axxx;
         int j1 = axxx.length;

         int axxxxx;
         for (int k2 = axxxxx = 0; k2 < j1; k2 = ++axxxxx) {
            sprhfr sprhfrxx = axxxx[axxxxx];
            sprolba axxxxxx = new sprolba(this.spr_u2031_, (sprvdba)sprhfrxx);
            this.spr_u2159__u3004_/* $VF was: spr⅙〄 */(axxxxxx);
            axxxxxx.spr_u222E__u2516_/* $VF was: spr∮┖ */(axx.spr_u253F__u2516_/* $VF was: spr┿┖ */());

            for (Object __recoveredObject151 : sprwvn) { sprrfba sprrfba = (sprrfba)__recoveredObject151;
               if (axxxxxx.spr_u250E__u2540_/* $VF was: spr┎╀ */() + 1 >= sprrfba.spr_u252E__u253D_/* $VF was: spr┮┽ */()
                  && axxxxxx.spr_u250E__u2540_/* $VF was: spr┎╀ */() + 1 <= sprrfba.spr_u25D0__u253E_/* $VF was: spr◐┾ */()
                  && sprrfba.spr_u2526__u257D_/* $VF was: spr┦╽ */()) {
                  axxxxxx.spr_u222E__u2516_/* $VF was: spr∮┖ */(true);
               }
            }
         }

         if (k > 0 && axxx.length < k && axx.spr_u253F__u2516_/* $VF was: spr┿┖ */()) {
            String s = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";

            for (int l2 = j1 = 0; l2 < k; l2 = ++j1) {
               StringBuilder stringbuilder = new StringBuilder();
               if (j1 == 0) {
                  stringbuilder.append('A');
               }

               int l1;
               for (int i3 = l1 = j1; i3 > 0; i3 = l1) {
                  int i2 = l1 % 26;
                  if (l1 != j1) {
                     i2--;
                  }

                  int j2 = (char)(65 + i2);
                  stringbuilder.insert(0, (char)j2);
                  l1 /= 26;
               }

               sprolba sprolba = new sprolba(this.spr_u2031_, stringbuilder.toString());
               if (this.spr_u21AE__u2013_/* $VF was: spr↮– */(j, j1).spr_u2583_/* $VF was: spr▃ */() == sprigba.spr_u2019_) {
                  this.spr_u2159__u3004_/* $VF was: spr⅙〄 */(sprolba);
                  sprolba.spr_u222E__u2516_/* $VF was: spr∮┖ */(true);
               }
            }
         }
      }
   }

   public void spr_u2159__u3004_/* $VF was: spr⅙〄 */(sprolba sprolba) {
      String s2 = sprolba.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */();
      char[] achar = new char[10];
      boolean flag = true;
      achar[0] = '1';
      achar[1] = '2';
      achar[2] = '3';
      achar[3] = '4';
      achar[4] = '5';
      achar[5] = '6';
      achar[6] = '7';
      achar[7] = '8';
      achar[8] = '9';
      achar[9] = '0';
      int a;
      String s;
      String s1;
      spriuba spriuba;
      if ((a = sprraia.spr_u2521__u222B__uFEFF__u2014_/* $VF was: spr┡∫﻿— */(s2, achar)) < 0) {
         s = sprvzaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("7\u0004");
         s1 = spryym.spr_u2156__u201C_/* $VF was: spr⅖“ */("*D");
         spriuba = this;
      } else {
         s = sprolba.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */().substring(0, 0 + a);
         s1 = sprolba.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */().substring(a);
         spriuba = this;
      }

      spragp ax;
      if ((ax = (spragp)spriuba.spr_u203C_.spr_u2447__u00A9_/* $VF was: spr⑇© */(s)) != null) {
         ax.spr_u2545__u00AC_/* $VF was: spr╅¬ */(s1, sprolba);
      } else {
         spragp axx = new spragp();
         axx.spr_u2545__u00AC_/* $VF was: spr╅¬ */(s1, sprolba);
         this.spr_u203C_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(s, axx);
      }
   }

   public int spr_u21C7__u257B_/* $VF was: spr⇇╻ */() {
      int i = 0;
      Iterator iterator = this.spr_u203C_.iterator();

      while (iterator.hasNext()) {
         sprolba a;
         if ((a = (sprolba)iterator.next()).spr_u250E__u2540_/* $VF was: spr┎╀ */() > i) {
            i = a.spr_u250E__u2540_/* $VF was: spr┎╀ */();
         }
      }

      return i;
   }

   @Override
   public void copyTo(sprvvja sprvvja, int i) {
   }


   public spriuba(com.spire.presentation.packages.sprkpba arg0) {
      super();
      com.spire.presentation.packages.spragp recoveredValue3 = new com.spire.presentation.packages.spragp((java.util.Comparator)((new com.spire.presentation.packages.sprisba((com.spire.presentation.packages.sprxqba)(null)))));
      this.spr_u203C_ = recoveredValue3;
      this.spr_u2031_ = arg0;
      return;
   }
}
