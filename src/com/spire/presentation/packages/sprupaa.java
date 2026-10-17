package com.spire.presentation.packages;

import java.util.Iterator;

public class sprupaa extends sprwvn {
   public void spr_u2530__u2019_/* $VF was: spr┰’ */(Object object) {
      Iterator a;
      for (Iterator iterator1 = a = this.iterator(); iterator1.hasNext(); iterator1 = a) {
         ((sprvyaa)a.next()).spr_u2530__u2019_/* $VF was: spr┰’ */(object);
      }
   }

   public void spr_u2541__u25A4_/* $VF was: spr╁▤ */(Object object, sprujo sprujo, int i) throws Exception {
      sprujo sprujox = sprujo;
      long a = sprujo.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25A6_/* $VF was: spr▦ */() + i;

      while (sprujox.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25A6_/* $VF was: spr▦ */() < a) {
         sprvyaa ax;
         if ((ax = sprlzaa.spr_u2554__u25A4_/* $VF was: spr╔▤ */(object, sprujo)) instanceof sprmyaa && ((sprmyaa)ax).spr_u2019__u25A2_/* $VF was: spr’▢ */()) {
            sprujox = sprujo;
         } else {
            this.add(ax);
            sprujox = sprujo;
         }
      }
   }

   public int spr_u2122__u25A4_/* $VF was: spr™▤ */(boolean i) {
      int j = 0;
      Iterator iterator = this.iterator();

      label60:
      while (true) {
         Iterator iterator1 = iterator;

         sprvyaa a;
         while (true) {
            if (!iterator1.hasNext()) {
               return j;
            }

            if ((a = (sprvyaa)iterator.next()) instanceof sprjoaa) {
               sprjoaa ax;
               if ((ax = (sprjoaa)a).spr_u251F__u2556_/* $VF was: spr┟╖ */().size() == 0) {
                  iterator1 = iterator;
                  continue;
               }

               if (ax.spr_u251F__u2556_/* $VF was: spr┟╖ */().size() == 1
                  && ax.spr_u251F__u2556_/* $VF was: spr┟╖ */().get(0) instanceof sprusy
                  && ((sprusy)ax.spr_u251F__u2556_/* $VF was: spr┟╖ */().get(0)).spr_u2031_.size() == 0) {
                  iterator1 = iterator;
                  continue;
               }
            }

            sprksaa sprksaa;
            if (!i || !(a instanceof sprksaa) || (sprksaa = (sprksaa)a).spr_u2582__u2520_/* $VF was: spr▂┠ */().spr_u201D__u253C_/* $VF was: spr”┼ */() != sprgvaa.spr_u2026_) {
               break;
            }

            if (sprksaa.spr_u215E__u25A4_/* $VF was: spr⅞▤ */() == null) {
               continue label60;
            }

            if (sprksaa.spr_u215E__u25A4_/* $VF was: spr⅞▤ */().spr_u25A5__u251F_/* $VF was: spr▥┟ */() == null) {
               iterator1 = iterator;
            } else {
               sprotaa ax;
               if ((
                     ax = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(
                        sprksaa.spr_u215E__u25A4_/* $VF was: spr⅞▤ */().spr_u25A5__u251F_/* $VF was: spr▥┟ */().spr_u2447__u00A9_/* $VF was: spr⑇© */(511), sprotaa.class
                     )
                  )
                  == null) {
                  continue label60;
               }

               if ((ax.spr_u2540_/* $VF was: spr╀ */() & 4294967295L & 8L) != 0L) {
                  break;
               }

               iterator1 = iterator;
            }
         }

         try {
            j += a.spr_u222B__u2518_/* $VF was: spr∫┘ */();
         } catch (Exception exception) {
            exception.printStackTrace();
         }
      }
   }

   public int spr_u00A9__u251B_/* $VF was: spr©┛ */(sprfgja sprfgja) throws Exception {
      return this.spr_u2440__u25A2_/* $VF was: spr⑀▢ */(sprfgja, false);
   }

   public int spr_u2440__u25A2_/* $VF was: spr⑀▢ */(sprfgja sprfgja, boolean i) throws Exception {
      long a = sprfgja.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25A6_/* $VF was: spr▦ */();
      Iterator iterator = this.iterator();

      label51:
      while (true) {
         Iterator iterator1 = iterator;

         while (iterator1.hasNext()) {
            sprvyaa ax;
            if ((ax = (sprvyaa)iterator.next()) instanceof sprjoaa) {
               sprjoaa axx;
               if ((axx = (sprjoaa)ax).spr_u251F__u2556_/* $VF was: spr┟╖ */().size() == 0) {
                  iterator1 = iterator;
                  continue;
               }

               if (axx.spr_u251F__u2556_/* $VF was: spr┟╖ */().size() == 1
                  && axx.spr_u251F__u2556_/* $VF was: spr┟╖ */().get(0) instanceof sprusy
                  && ((sprusy)axx.spr_u251F__u2556_/* $VF was: spr┟╖ */().get(0)).spr_u2031_.size() == 0) {
                  iterator1 = iterator;
                  continue;
               }
            }

            sprksaa sprksaa;
            if (i && ax instanceof sprksaa && (sprksaa = (sprksaa)ax).spr_u2582__u2520_/* $VF was: spr▂┠ */().spr_u201D__u253C_/* $VF was: spr”┼ */() == sprgvaa.spr_u2026_) {
               if (sprksaa.spr_u215E__u25A4_/* $VF was: spr⅞▤ */() == null) {
                  continue label51;
               }

               if (sprksaa.spr_u215E__u25A4_/* $VF was: spr⅞▤ */().spr_u25A5__u251F_/* $VF was: spr▥┟ */() == null) {
                  iterator1 = iterator;
                  continue;
               }

               sprotaa axx;
               if ((
                     axx = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(
                        sprksaa.spr_u215E__u25A4_/* $VF was: spr⅞▤ */().spr_u25A5__u251F_/* $VF was: spr▥┟ */().spr_u2447__u00A9_/* $VF was: spr⑇© */(511), sprotaa.class
                     )
                  )
                  == null) {
                  continue label51;
               }

               if ((axx.spr_u2540_/* $VF was: spr╀ */() & 4294967295L & 8L) == 0L) {
                  iterator1 = iterator;
                  continue;
               }
            }

            ax.spr_u00A9__u251B_/* $VF was: spr©┛ */(sprfgja);
            iterator1 = iterator;
         }

         return (int)(sprfgja.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25A6_/* $VF was: spr▦ */() - a);
      }
   }

   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return this.spr_u2122__u25A4_/* $VF was: spr™▤ */(false);
   }
}
