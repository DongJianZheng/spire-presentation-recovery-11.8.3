package com.spire.presentation.packages;

import java.util.Iterator;

public class sprfly implements Iterable {
   private spragp spr_u2031_ = new spragp();

   public void spr_u252D__u258B_/* $VF was: spr┭▋ */(int i, sprany sprany) {
      this.spr_u2031_.spr_u257A__u00AC_/* $VF was: spr╺¬ */(i, sprany);
   }

   @Override
   public Iterator iterator() {
      return this.spr_u2031_.spr_u2551__u00AC_/* $VF was: spr║¬ */().iterator();
   }

   public void spr_u258B__u2514_/* $VF was: spr▋└ */(int i) {
      this.spr_u2031_.spr_u2527__u00AC_/* $VF was: spr┧¬ */(i);
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u2031_.size();
   }

   public int spr_u00A9__u251B_/* $VF was: spr©┛ */(sprfgja sprfgja) throws Exception {
      int a = (int)sprfgja.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25A6_/* $VF was: spr▦ */();
      Iterator iterator;
      Iterator iterator1 = iterator = this.spr_u2031_.iterator();

      while (iterator1.hasNext()) {
         sprany ax = (sprany)((sprnyja)iterator.next()).getValue();
         iterator1 = iterator;
         ax.spr_u00A9__u251B_/* $VF was: spr©┛ */(sprfgja);
      }

      iterator = this.spr_u2031_.iterator();

      while (iterator.hasNext()) {
         sprjqy sprjqy;
         if ((sprjqy = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(((sprnyja)iterator.next()).getValue(), sprjqy.class)) != null) {
            sprjqy.spr_u3020__u2589_/* $VF was: spr〠▉ */(sprfgja);
         }
      }

      return (int)sprfgja.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25A6_/* $VF was: spr▦ */() - a;
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      this.spr_u2031_.clear();
   }

   public boolean spr_u2534__u2522_/* $VF was: spr┴┢ */(int i) {
      return this.spr_u2031_.spr_u215F__u00AC_/* $VF was: spr⅟¬ */(i);
   }

   public static boolean spr_u2589__u258B_/* $VF was: spr▉▋ */(int i) {
      switch (i) {
         case 192:
         case 197:
         case 198:
         case 260:
         case 261:
         case 271:
         case 272:
         case 274:
         case 325:
         case 326:
         case 337:
         case 338:
         case 341:
         case 342:
         case 343:
         case 390:
         case 391:
         case 407:
         case 453:
         case 454:
         case 463:
         case 780:
         case 896:
         case 897:
         case 898:
         case 899:
         case 909:
         case 910:
         case 919:
         case 922:
         case 928:
         case 933:
         case 937:
         case 1026:
         case 1027:
         case 1028:
         case 1029:
         case 1030:
         case 1031:
         case 1032:
         case 1033:
         case 1034:
         case 1035:
         case 1036:
         case 1037:
         case 1038:
         case 1284:
         case 1288:
         case 1349:
         case 1350:
         case 1359:
         case 1413:
         case 1414:
         case 1423:
         case 1477:
         case 1478:
         case 1487:
         case 1541:
         case 1542:
         case 1551:
         case 1664:
         case 1665:
         case 1666:
         case 1792:
         case 1921:
         case 1922:
         case 1923:
         case 1924:
         case 1925:
         case 1926:
         case 1927:
         case 1928:

            return true;
         default:
            return false;
      }
   }

   public void spr_u2514__u258B_/* $VF was: spr└▋ */(sprany sprany) {
      this.spr_u2031_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(sprany.spr_u2539__u2018_/* $VF was: spr┹‘ */(), sprany);
   }

   public void spr_u2505__u258C_/* $VF was: spr┅▌ */(sprany sprany) {
      if (!this.spr_u2031_.spr_u215F__u00AC_/* $VF was: spr⅟¬ */(sprany.spr_u2539__u2018_/* $VF was: spr┹‘ */())) {
         this.spr_u2514__u258B_/* $VF was: spr└▋ */(sprany);
      } else {
         this.spr_u2031_.spr_u257A__u00AC_/* $VF was: spr╺¬ */(sprany.spr_u2539__u2018_/* $VF was: spr┹‘ */(), sprany);
      }
   }

   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      int i = 0;

      Iterator a;
      for (Iterator iterator1 = a = this.spr_u2031_.iterator(); iterator1.hasNext(); iterator1 = a) {
         sprany sprany = (sprany)((sprnyja)a.next()).getValue();
         i += sprany.spr_u222B__u2518_/* $VF was: spr∫┘ */();
      }

      return i;
   }

   public sprany spr_u258C__u258B_/* $VF was: spr▌▋ */(int i) {
      return !this.spr_u2031_.spr_u215F__u00AC_/* $VF was: spr⅟¬ */(i) ? null : (sprany)this.spr_u2031_.spr_u2447__u00A9_/* $VF was: spr⑇© */(i);
   }

   public void spr_u2122__u258C_/* $VF was: spr™▌ */(sprujo sprujo, int i, int j) throws Exception {
      long k = sprujo.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25A6_/* $VF was: spr▦ */() + i;
      int l = 0;
      int i1 = 0;

      int a;
      for (int j3 = a = 0; j3 < j; j3 = ++a) {
         int ax;
         int l1 = (ax = sprujo.spr_u201C__u2514_/* $VF was: spr“└ */() & 65535) & 16383;
         int i2 = (ax & 16384) != 0 ? 1 : 0;
         int j2 = (ax & 32768) != 0 ? 1 : 0;
         long k2 = sprujo.spr_u00AC__u2518_/* $VF was: spr¬┘ */() & 4294967295L;
         if (j2 != 0) {
            l = 1;
            int l2 = (int)(k2 & 4294967295L);
            long i3;
            switch (l1) {
               case 192:

                  this.spr_u2514__u258B_/* $VF was: spr└▋ */(new sprsiy(l1, l2));
                  i3 = k;
                  break;
               case 197:
                  this.spr_u2514__u258B_/* $VF was: spr└▋ */(new sprgmy(l1, l2));
                  i3 = k;
                  break;
               case 325:
               case 326:
               case 337:
               case 338:
               case 341:
               case 342:
               case 343:
               case 407:
               case 463:
               case 899:
               case 928:
               case 1284:
               case 1288:
               case 1359:
               case 1423:
               case 1487:
               case 1551:
                  this.spr_u2514__u258B_/* $VF was: spr└▋ */(new sprhly(l1, l2));
                  i3 = k;
                  break;
               case 896:
                  this.spr_u2514__u258B_/* $VF was: spr└▋ */(new sprgoy(l1, l2));
                  i3 = k;
                  break;
               case 937:
                  this.spr_u2514__u258B_/* $VF was: spr└▋ */(new sprloy(l1, l2));
                  i3 = k;
                  break;
               default:
                  boolean flag = true;
                  i3 = k;
                  this.spr_u2514__u258B_/* $VF was: spr└▋ */(new sprjqy(l1, l2));
            }

            k = i3 - l2;
         } else if (!this.spr_u2031_.spr_u215F__u00AC_/* $VF was: spr⅟¬ */(l1)) {
            switch (l1) {
               case 127:

                  this.spr_u2514__u258B_/* $VF was: spr└▋ */(new sprxty(k2));
                  break;
               case 133:
                  this.spr_u2514__u258B_/* $VF was: spr└▋ */(new sprisy(k2));
                  break;
               case 191:
                  this.spr_u2514__u258B_/* $VF was: spr└▋ */(new sprnpy(k2));
                  break;
               case 195:
                  this.spr_u2514__u258B_/* $VF was: spr└▋ */(new sprhqy(k2));
                  break;
               case 196:
                  this.spr_u2514__u258B_/* $VF was: spr└▋ */(new sprnoy(k2));
                  break;
               case 255:
                  this.spr_u2514__u258B_/* $VF was: spr└▋ */(new sprtpy(k2));
                  break;
               case 319:
                  this.spr_u2514__u258B_/* $VF was: spr└▋ */(new spruqy(k2));
                  break;
               case 383:
                  this.spr_u2514__u258B_/* $VF was: spr└▋ */(new sprmsy(k2));
                  break;
               case 385:
                  this.spr_u2514__u258B_/* $VF was: spr└▋ */(new sprfpy(k2));
                  break;
               case 447:
                  this.spr_u2514__u258B_/* $VF was: spr└▋ */(new sprqly(k2));
                  break;
               case 511:
                  this.spr_u2514__u258B_/* $VF was: spr└▋ */(new sprysy(k2));
                  break;
               case 575:
                  this.spr_u2514__u258B_/* $VF was: spr└▋ */(new sprbmy(k2));
                  break;
               case 703:
                  this.spr_u2514__u258B_/* $VF was: spr└▋ */(new sprbky(k2));
                  break;
               case 767:
                  this.spr_u2514__u258B_/* $VF was: spr└▋ */(new sprdoy(k2));
                  break;
               case 831:
                  this.spr_u2514__u258B_/* $VF was: spr└▋ */(new spryly(k2));
                  break;
               case 927:
                  this.spr_u2514__u258B_/* $VF was: spr└▋ */(new sprjpy(k2));
                  break;
               case 959:
                  this.spr_u2514__u258B_/* $VF was: spr└▋ */(new sprkjy(k2));
                  break;
               default:
                  boolean flag1 = true;
                  this.spr_u2514__u258B_/* $VF was: spr└▋ */(new sprnqy(l1, i2 != 0, k2));
            }
         }
      }

      if (l != 0) {
         Iterator iterator = this.spr_u2031_.iterator();

         while (iterator.hasNext()) {
            sprjqy sprjqy;
            if ((sprjqy = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(((sprnyja)iterator.next()).getValue(), sprjqy.class)) != null) {
               sprjqy.spr_u00A9__u258B_/* $VF was: spr©▋ */(sprujo);
            }
         }
      }
   }
}
