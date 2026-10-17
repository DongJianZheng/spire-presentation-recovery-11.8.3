package com.spire.presentation.packages;

import java.util.Iterator;

public class sprumba extends sprisq implements sprzfa {
   private sprwvn[] spr_u00A9_;
   public boolean spr_u2019_ = false;
   public boolean spr_u00B6_ = false;
   private sprwvn spr_u201C_;
   private sprwvn spr_u2018_;
   private sprwvn[] spr_u2020_;
   private sprlsba spr_u2026_;
   private sprlmba spr_u203C_;
   private sprwvn spr_u201D_ = new sprwvn();
   private sprlsba spr_u2031_;

   public void spr_u25D0__u2103_/* $VF was: spr◐℃ */(sprwvn sprwvn) {
      this.spr_u2018_ = sprwvn;
   }

   public void spr_u2508__u2103_/* $VF was: spr┈℃ */(double[] adouble, double[] adouble1) {
      adouble[0] = 0.0;
      adouble1[0] = 0.0;
      new sprwvn();

      int a;
      for (int l = a = 0; l < this.spr_u2593__u00AC_/* $VF was: spr▓¬ */(); l = ++a) {
         sprvuba sprvuba = this.spr_u2519__u2109_/* $VF was: spr┙℉ */(a).spr_u2550__u2109_/* $VF was: spr═℉ */();

         int ax;
         for (int k = ax = 0; k < sprvuba.spr_u2593__u00AC_/* $VF was: spr▓¬ */(); k = ++ax) {
            double axx;
            if ((axx = sprvuba.spr_u2534_/* $VF was: spr┴ */(ax).spr_u215F__u2026_/* $VF was: spr⅟… */()) < adouble[0]) {
               adouble[0] = axx;
            }

            if (axx > adouble1[0]) {
               adouble1[0] = axx;
            }
         }
      }
   }

   public sprwvn spr_u257A__u2103_/* $VF was: spr╺℃ */() {
      sprwvn sprwvn = new sprwvn();

      int a;
      for (int l = a = 0; l < this.spr_u232D__u2506_/* $VF was: spr⌭┆ */().size(); l = ++a) {
         sprqrba ax;
         int axx;
         if ((ax = this.spr_u2519__u2109_/* $VF was: spr┙℉ */(a)).spr_u2528__u00B6_/* $VF was: spr┨¶ */()) {
            for (int k = axx = 0; k < ax.spr_u2535__u2109_/* $VF was: spr┵℉ */().size(); k = axx) {
               sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, ax.spr_u2535__u2109_/* $VF was: spr┵℉ */().spr_u2534_/* $VF was: spr┴ */(axx++));
            }
         }
      }

      return sprwvn;
   }

   public sprvz spr_u250C__u2109_/* $VF was: spr┌℉ */() {
      sprwvn sprwvn = new sprwvn();
      sprwvn.spr_u233A__u2510_/* $VF was: spr⌺┐ */(this.spr_u232D__u2506_/* $VF was: spr⌭┆ */());
      sprwvn.sort(new sprjnba());
      return sprwvn;
   }

   public sprwvn spr_u258B__u2103_/* $VF was: spr▋℃ */() {
      return this.spr_u201C_;
   }

   public sprqrba spr_u2519__u2109_/* $VF was: spr┙℉ */(int i) {
      return (sprqrba)this.spr_u232D__u2506_/* $VF was: spr⌭┆ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(i);
   }

   public int spr_u251A__u2109_/* $VF was: spr┚℉ */() {
      sprwvn sprwvn = new sprwvn();

      int a;
      for (int j = a = 0; j < this.spr_u2593__u00AC_/* $VF was: spr▓¬ */(); j = a) {
         sprrja sprrja = this.spr_u2534_/* $VF was: spr┴ */(a).spr_u2593__u00A7_/* $VF was: spr▓§ */();
         a++;
         sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, sprrja.spr_u2593__u00AC_/* $VF was: spr▓¬ */());
      }

      sprwvn.spr_u2500__u222B_/* $VF was: spr─∫ */();
      return (Integer)sprwvn.get(sprwvn.size() - 1);
   }

   public void spr_u253E__u2109_/* $VF was: spr┾℉ */(sprwvn[] asprwvn) {
      this.spr_u2020_ = asprwvn;
   }

   public boolean spr_u2592__u2103_/* $VF was: spr▒℃ */() {
      Iterator iterator = this.iterator();

      while (iterator.hasNext()) {
         if (((sprqrba)iterator.next()).spr_u2517__u2103_/* $VF was: spr┗℃ */() == sprpiba.spr_u2020_) {
            return true;
         }
      }

      return false;
   }

   public void spr_u2530__u2103_/* $VF was: spr┰℃ */(sprwvn[] asprwvn) {
      this.spr_u00A9_ = asprwvn;
   }

   public sprwvn[] spr_u2020__u2109_/* $VF was: spr†℉ */() {
      return this.spr_u00A9_;
   }

   public sprwvn spr_u203B__u2109_/* $VF was: spr※℉ */() {
      return this.spr_u2018_;
   }

   @Override
   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u2546__u2506_/* $VF was: spr╆┆ */().size();
   }

   public int spr_u252A__u2109_/* $VF was: spr┪℉ */(sprqrba sprqrba, sprpiba sprpiba, sprxaba[] asprxaba, sprvz sprvz) {
      sprwvn sprwvn = new sprwvn();

      for (Object __recoveredObject126 : this) { sprqrba sprqrbax = (sprqrba)__recoveredObject126;
         sprxaba[] a = asprxaba;
         int i = asprxaba.length;

         int ax;
         for (int l1 = ax = 0; l1 < i; l1 = ++ax) {
            sprxaba sprxaba = a[ax];
            if (sprqrbax.spr_u2583_/* $VF was: spr▃ */() == sprxaba
               && sprqrbax.spr_u2517__u2103_/* $VF was: spr┗℃ */() == sprpiba
               && sprqrbax.spr_u2550__u2109_/* $VF was: spr═℉ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */() > 0) {
               if (sprvz != null && sprvz.size() > 1) {
                  int k = 1;

                  int axx;
                  for (int j1 = axx = 0; j1 < sprvz.size(); j1 = ++axx) {
                     if (sprvz.spr_u232C__u00A9_/* $VF was: spr⌬© */(axx).equals(sprqrba)) {
                        k = 0;
                     }
                  }

                  if (k != 0) {
                     sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, sprqrbax);
                  }
                  break;
               }

               sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, sprqrbax);
               break;
            }
         }
      }

      if (sprwvn.size() > 0) {
         sprjnba sprjnba = new sprjnba();
         int k1 = 0;
         sprwvn.sort(sprjnba);

         for (int i1 = 0; k1 < sprwvn.size(); k1 = ++i1) {
            sprqrba sprqrbax = (sprqrba)sprwvn.get(i1);
            if (sprqrba.equals(sprqrbax)) {
               return i1;
            }
         }
      }

      return -1;
   }

   @Override
   public spruba spr_u257C__u00A7_/* $VF was: spr╼§ */() {
      return this.spr_u2031_;
   }

   public sprqrba spr_u2555__u2103_/* $VF was: spr╕℃ */(sprpiba sprpiba) {
      Iterator iterator = this.iterator();

      while (iterator.hasNext()) {
         sprqrba a;
         if ((a = (sprqrba)iterator.next()).spr_u253D__u2109_/* $VF was: spr┽℉ */() && a.spr_u2517__u2103_/* $VF was: spr┗℃ */() == sprpiba) {
            return a;
         }
      }

      return null;
   }

   public int spr_u2545__u2103_/* $VF was: spr╅℃ */() {
      int a = this.spr_u232D__u2506_/* $VF was: spr⌭┆ */().size();
      Iterator iterator = this.spr_u232D__u2506_/* $VF was: spr⌭┆ */().iterator();

      while (iterator.hasNext()) {
         sprqrba ax;
         if ((ax = (sprqrba)iterator.next()).spr_u250D__u00B6_/* $VF was: spr┍¶ */() + 1 > this.spr_u2593__u00AC_/* $VF was: spr▓¬ */()) {
            a = ax.spr_u250D__u00B6_/* $VF was: spr┍¶ */() + 1;
         }
      }

      return a;
   }

   public sprvz spr_u2511__u2109_/* $VF was: spr┑℉ */(sprpiba sprpiba, sprxaba[] asprxaba) {
      sprvz sprvz = this.spr_u250C__u2109_/* $VF was: spr┌℉ */();
      sprwvn sprwvn = new sprwvn();
      Iterator iterator = sprvz.iterator();

      while (iterator.hasNext()) {
         sprqrba a;
         if ((a = (sprqrba)iterator.next()).spr_u25A1__u2103_/* $VF was: spr□℃ */(asprxaba) && a.spr_u2517__u2103_/* $VF was: spr┗℃ */() == sprpiba) {
            sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, a);
         }
      }

      return sprwvn;
   }

   public sprwvn spr_u2522__u2109_/* $VF was: spr┢℉ */() {
      sprwvn sprwvn = new sprwvn();

      int a;
      for (int l = a = 0; l < this.spr_u232D__u2506_/* $VF was: spr⌭┆ */().size(); l = ++a) {
         sprqrba ax;
         int axx;
         if (!(ax = this.spr_u2519__u2109_/* $VF was: spr┙℉ */(a)).spr_u2528__u00B6_/* $VF was: spr┨¶ */()) {
            for (int k = axx = 0; k < ax.spr_u2535__u2109_/* $VF was: spr┵℉ */().size(); k = axx) {
               sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, ax.spr_u2535__u2109_/* $VF was: spr┵℉ */().spr_u2534_/* $VF was: spr┴ */(axx++));
            }
         }
      }

      return sprwvn;
   }

   @Override
   public sprxja spr_u2584__u00A7_/* $VF was: spr▄§ */(sprxaba sprxaba) {
      sprqrba a = new sprqrba(this.spr_u203C_, this, sprxaba);
      a.spr_u222E__u00B6_/* $VF was: spr∮¶ */(this.size());
      a.spr_u203B__u00B6_/* $VF was: spr※¶ */(this.spr_u2593__u00AC_/* $VF was: spr▓¬ */());
      a.spr_u2517__u00B6_/* $VF was: spr┗¶ */(this.size());
      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2546__u2506_/* $VF was: spr╆┆ */(), a);
      return a;
   }

   public sprwvn spr_u25D0__u00B6_/* $VF was: spr◐¶ */() {
      sprwvn sprwvn = new sprwvn();

      int a;
      for (int l = a = 0; l < this.spr_u232D__u2506_/* $VF was: spr⌭┆ */().size(); l = ++a) {
         sprqrba sprqrba = this.spr_u2519__u2109_/* $VF was: spr┙℉ */(a);

         int ax;
         for (int k = ax = 0; k < sprqrba.spr_u2535__u2109_/* $VF was: spr┵℉ */().size(); k = ax) {
            sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, sprqrba.spr_u2535__u2109_/* $VF was: spr┵℉ */().spr_u2534_/* $VF was: spr┴ */(ax++));
         }
      }

      return sprwvn;
   }

   public int spr_u2122__u2103_/* $VF was: spr™℃ */(sprpiba sprpiba) {
      int i = 0;
      Iterator iterator = this.iterator();

      while (iterator.hasNext()) {
         sprqrba a;
         if ((a = (sprqrba)iterator.next()).spr_u253D__u2109_/* $VF was: spr┽℉ */()
            && sprpiba == a.spr_u2517__u2103_/* $VF was: spr┗℃ */()
            && a.spr_u2550__u2109_/* $VF was: spr═℉ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */() > 0) {
            i++;
         }
      }

      return i;
   }

   public int spr_u2046__u2109_/* $VF was: spr⁆℉ */(sprqrba sprqrba, sprpiba sprpiba, sprxaba[] asprxaba) {
      return this.spr_u252A__u2109_/* $VF was: spr┪℉ */(sprqrba, sprpiba, asprxaba, null);
   }

   public sprqrba spr_u25CF__u2103_/* $VF was: spr●℃ */(sprxaba sprxaba) {
      Iterator iterator = this.iterator();

      while (iterator.hasNext()) {
         sprqrba a;
         if ((a = (sprqrba)iterator.next()).spr_u258D__u2103_/* $VF was: spr▍℃ */() == sprxaba) {
            return a;
         }
      }

      return null;
   }

   public sprvz spr_u222C__u2109_/* $VF was: spr∬℉ */() {
      return this.spr_u232D__u2506_/* $VF was: spr⌭┆ */();
   }

   public sprqrba spr_u21AE__u2109_/* $VF was: spr↮℉ */(sprpiba sprpiba, sprxaba sprxaba) {
      Iterator iterator = this.iterator();

      while (iterator.hasNext()) {
         sprqrba a;
         if ((a = (sprqrba)iterator.next()).spr_u2583_/* $VF was: spr▃ */() == sprxaba && sprpiba == a.spr_u2517__u2103_/* $VF was: spr┗℃ */()) {
            return a;
         }
      }

      return null;
   }

   public sprqrba spr_u252D__u2109_/* $VF was: spr┭℉ */(int i, sprpiba sprpiba, sprxaba[] asprxaba) {
      sprvz a;
      return (a = this.spr_u2511__u2109_/* $VF was: spr┑℉ */(sprpiba, asprxaba)).size() > i ? (sprqrba)a.spr_u232C__u00A9_/* $VF was: spr⌬© */(i) : null;
   }

   public sprtca spr_u2154__u258F_/* $VF was: spr⅔▏ */() {
      return null;
   }

   @Override
   public sprxja spr_u2534_/* $VF was: spr┴ */(int i) {
      return (sprxja)this.spr_u232D__u2506_/* $VF was: spr⌭┆ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(i);
   }

   public sprwvn spr_u2536__u2109_/* $VF was: spr┶℉ */() {
      return this.spr_u201D_;
   }

   public void spr_u2534__u2103_/* $VF was: spr┴℃ */(sprqrba sprqrba) {
      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2546__u2506_/* $VF was: spr╆┆ */(), sprqrba);
   }

   public boolean spr_u250B__u2109_/* $VF was: spr┋℉ */() {
      return this.spr_u25D0__u00B6_/* $VF was: spr◐¶ */().size() != 0;
   }

   public int spr_u2534__u2109_/* $VF was: spr┴℉ */(sprpiba sprpiba, sprxaba sprxaba) {
      int i = 0;
      Iterator iterator = this.iterator();

      while (iterator.hasNext()) {
         sprqrba a;
         if ((a = (sprqrba)iterator.next()).spr_u2583_/* $VF was: spr▃ */() == sprxaba && sprpiba == a.spr_u2517__u2103_/* $VF was: spr┗℃ */()) {
            i++;
         }
      }

      return i;
   }

   public void spr_u00A7__u2109_/* $VF was: spr§℉ */(sprwvn sprwvn) {
      this.spr_u201C_ = sprwvn;
   }

   public sprumba(sprlmba sprlmba) {
      this.spr_u203C_ = sprlmba;
      this.spr_u2031_ = new sprlsba(null);
      this.spr_u2026_ = new sprlsba(null);
      this.spr_u201C_ = new sprwvn();
      this.spr_u2018_ = new sprwvn();
   }

   public boolean spr_u2517__u2109_/* $VF was: spr┗℉ */() {
      if (this.spr_u232D__u2506_/* $VF was: spr⌭┆ */() == null) {
         return false;
      }

      Iterator iterator = this.spr_u232D__u2506_/* $VF was: spr⌭┆ */().iterator();

      while (iterator.hasNext()) {
         if (((sprqrba)iterator.next()).spr_u2529__u2103_/* $VF was: spr┩℃ */()) {
            return true;
         }
      }

      return false;
   }

   @Override
   public spruba spr_u25A9__u00B6_/* $VF was: spr▩¶ */() {
      return this.spr_u2026_;
   }

   public sprwvn[] spr_u232E__u2109_/* $VF was: spr⌮℉ */() {
      return this.spr_u2020_;
   }
}
