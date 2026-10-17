package com.spire.presentation.packages;

import java.util.Iterator;

public class sprqjy {
   private sprnty spr_u203C_;
   public sprwvn spr_u201D_ = new sprwvn();
   public sprwoaa spr_u2031_ = new sprwoaa();

   public void spr_u2520__u258F_/* $VF was: spr┠▏ */(sprnty sprnty) {
      this.spr_u203C_ = sprnty;
   }

   public sprnty spr_u222F__u2026_/* $VF was: spr∯… */() {
      return this.spr_u203C_;
   }

   public static String spr_u2242__u2590_/* $VF was: spr≂▐ */(sprjkba sprjkba) {
      StringBuilder stringbuilder = new StringBuilder();
      Iterator iterator = sprjkba.spr_u00A9__u322E__u20DE_/* $VF was: spr©㈮⃞ */().iterator();

      while (iterator.hasNext()) {
         sprsqaa a;
         if ((a = (sprsqaa)iterator.next()).spr_u2580__u2020_/* $VF was: spr▀† */() == null) {
            sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(stringbuilder, a.spr_u2531__u3180_/* $VF was: spr┱ㆀ */());
         } else {
            stringbuilder.append('*');
         }
      }

      return stringbuilder.toString();
   }

   public String spr_u2523__u00AC_/* $VF was: spr┣¬ */() {
      String s = "";

      int a;
      for (int j = a = 0; j < this.spr_u2031_.spr_u2593__u00AC_/* $VF was: spr▓¬ */(); j = a) {
         if (a > 0) {
            s = sprraia.spr_u2501__u222B__uFEFF__u2014_/* $VF was: spr━∫﻿— */(s, '\r');
         }

         sprjkba sprjkba = this.spr_u2031_.spr_u2534_/* $VF was: spr┴ */(a);
         a++;
         s = sprraia.spr_u2519__u222B__uFEFF__u2014_/* $VF was: spr┙∫﻿— */(s, sprjkba.spr_u2531__u3180_/* $VF was: spr┱ㆀ */());
      }

      return s;
   }

   public static String spr_u253D__u258F_/* $VF was: spr┽▏ */(sprsqaa sprsqaa) {
      return sprsqaa.spr_u2580__u2020_/* $VF was: spr▀† */() != null ? "*" : sprsqaa.spr_u2531__u3180_/* $VF was: spr┱ㆀ */();
   }

   public sprtwr spr_u2519__u2590_/* $VF was: spr┙▐ */(Class oclass) {
      Iterator iterator = this.spr_u201D_.iterator();

      while (iterator.hasNext()) {
         sprtwr a;
         if ((a = (sprtwr)iterator.next()).getClass() == oclass) {
            return a;
         }
      }

      return null;
   }

   public int spr_u2449__u2590_/* $VF was: spr⑉▐ */(Class oclass) {
      int a;
      for (int j = a = 0; j < this.spr_u201D_.size(); j = ++a) {
         if (this.spr_u201D_.get(a).getClass() == oclass) {
            return a;
         }
      }

      return -1;
   }

   public sprwvn spr_u2581__u2590_/* $VF was: spr▁▐ */(sprlga sprlga) {
      sprwvn sprwvn = new sprwvn();

      for (Object value : this.spr_u201D_) {
         sprtwr sprtwr = (sprtwr)value;
         if (sprlga.spr_u2516__u00A7_/* $VF was: spr┖§ */(sprtwr)) {
            sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, sprtwr);
         }
      }

      return sprwvn.size() == 0 ? null : sprwvn;
   }

   public void spr_u257E__u2590_/* $VF was: spr╾▐ */() throws sprftaa {
      sprqjy sprqjy;
      label86: {
         if (this.spr_u2519__u2590_/* $VF was: spr┙▐ */(sproky.class) == null
            && this.spr_u2519__u2590_/* $VF was: spr┙▐ */(sprgvy.class) == null
            && this.spr_u2519__u2590_/* $VF was: spr┙▐ */(sprwvy.class) == null
            && this.spr_u2519__u2590_/* $VF was: spr┙▐ */(sprfdz.class) == null
            && this.spr_u2519__u2590_/* $VF was: spr┙▐ */(sprfez.class) == null
            && this.spr_u2519__u2590_/* $VF was: spr┙▐ */(sprnry.class) == null
            && this.spr_u2519__u2590_/* $VF was: spr┙▐ */(sprhdz.class) == null
            && this.spr_u2519__u2590_/* $VF was: spr┙▐ */(sprsqy.class) != null) {
            label76: {
               if (this.spr_u2519__u2590_/* $VF was: spr┙▐ */(sprfoy.class) == null) {
                  if (this.spr_u2519__u2590_/* $VF was: spr┙▐ */(spraky.class) == null) {
                     sprqjy = this;
                     boolean flag1 = false;
                     this.spr_u201D_.add(0, new sprfoy(this));
                     break label76;
                  }

                  this.spr_u201D_.add(1, new sprfoy(this));
               }

               sprqjy = this;
            }

            if (sprqjy.spr_u2519__u2590_/* $VF was: spr┙▐ */(sprdqy.class) == null) {
               this.spr_u201D_.add(this.spr_u2449__u2590_/* $VF was: spr⑉▐ */(sprsqy.class) + 1, new sprdqy(this));
            }

            if (this.spr_u2519__u2590_/* $VF was: spr┙▐ */(spreoy.class) == null) {
               if (this.spr_u2519__u2590_/* $VF was: spr┙▐ */(sprfwy.class) == null) {
                  sprqjy = this;
                  sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u201D_, new spreoy(this));
                  break label86;
               }

               this.spr_u201D_.add(this.spr_u2449__u2590_/* $VF was: spr⑉▐ */(sprfwy.class), new spreoy(this));
            }
         }

         sprqjy = this;
      }

      if (sprqjy.spr_u2523__u00AC_/* $VF was: spr┣¬ */().length() == 0) {
         char[] achar1 = new char[1];
         boolean flag = true;
         achar1[0] = '\r';
         char[] achar = achar1;
         sprsqy a;
         if ((a = (sprsqy)this.spr_u2519__u2590_/* $VF was: spr┙▐ */(sprsqy.class)) == null
            && this.spr_u2519__u2590_/* $VF was: spr┙▐ */(sproky.class) == null
            && this.spr_u2519__u2590_/* $VF was: spr┙▐ */(sprfoy.class) != null
            && this.spr_u203C_ != null
            && ((sprqjy)this.spr_u203C_.spr_u203C_.get(0)).spr_u2519__u2590_/* $VF was: spr┙▐ */(spraky.class) == null) {
            this.spr_u201D_.add(this.spr_u2449__u2590_/* $VF was: spr⑉▐ */(sprfoy.class) + 1, new sprsqy(this));
            a = (sprsqy)this.spr_u2519__u2590_/* $VF was: spr┙▐ */(sprsqy.class);
         }

         sprdqy ax;
         if ((ax = (sprdqy)this.spr_u2519__u2590_/* $VF was: spr┙▐ */(sprdqy.class)) != null) {
            ax.spr_u2555__u258F_/* $VF was: spr╕▏ */();
         }

         spreoy axx;
         if ((axx = (spreoy)this.spr_u2519__u2590_/* $VF was: spr┙▐ */(spreoy.class)) != null) {
            axx.spr_u2555__u258F_/* $VF was: spr╕▏ */();
         }

         if (this.spr_u2031_.spr_u2593__u00AC_/* $VF was: spr▓¬ */() == 0 && a != null && a.spr_u2513__u258F_/* $VF was: spr┓▏ */() != null) {
            int i;
            String axxx;
            for (String s1 = axxx = a.spr_u2513__u258F_/* $VF was: spr┓▏ */(); (i = sprraia.spr_u2521__u222B__uFEFF__u2014_/* $VF was: spr┡∫﻿— */(s1, achar)) > -1; s1 = axxx) {
               sprjkba axxxx;
               (axxxx = new sprjkba(0)).spr_u00A9__u322E__u20DE_/* $VF was: spr©㈮⃞ */().spr_u2532__u3181_/* $VF was: spr┲ㆁ */(new sprsqaa(axxx.substring(0, 0 + i), 0));
               this.spr_u2031_.spr_u252C__u3181_/* $VF was: spr┬ㆁ */(axxxx);
               axxx = axxx.substring(i + 1);
            }

            sprjkba sprjkba;
            (sprjkba = new sprjkba(0)).spr_u00A9__u322E__u20DE_/* $VF was: spr©㈮⃞ */().spr_u2532__u3181_/* $VF was: spr┲ㆁ */(new sprsqaa(axxx, 0));
            this.spr_u2031_.spr_u252C__u3181_/* $VF was: spr┬ㆁ */(sprjkba);
         }
      }
   }

   public String spr_u252B__u2590_/* $VF was: spr┫▐ */() {
      StringBuilder stringbuilder = new StringBuilder();

      int a;
      for (int j = a = 0; j < this.spr_u2031_.spr_u2593__u00AC_/* $VF was: spr▓¬ */(); j = ++a) {
         if (a > 0) {
            stringbuilder.append('\r');
         }

         Iterator iterator = this.spr_u2031_.spr_u2534_/* $VF was: spr┴ */(a).spr_u00A9__u322E__u20DE_/* $VF was: spr©㈮⃞ */().iterator();

         while (iterator.hasNext()) {
            sprsqaa ax;
            if ((ax = (sprsqaa)iterator.next()).spr_u2580__u2020_/* $VF was: spr▀† */() == null) {
               sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(stringbuilder, ax.spr_u2531__u3180_/* $VF was: spr┱ㆀ */());
            } else {
               stringbuilder.append('*');
            }
         }
      }

      return stringbuilder.toString();
   }
}
