package com.spire.presentation.packages;

import java.util.Iterator;

public class sprfuaa extends spragp {
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      int i = 0;

      Iterator a;
      for (Iterator iterator1 = a = this.iterator(); iterator1.hasNext(); iterator1 = a) {
         sprany sprany = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(((sprnyja)a.next()).getValue(), sprany.class);
         i += sprany.spr_u222B__u2518_/* $VF was: spr∫┘ */();
      }

      return i;
   }

   public void spr_u2122__u258C_/* $VF was: spr™▌ */(sprujo sprujo, int i, int j) throws Exception {
      long k = sprujo.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25A6_/* $VF was: spr▦ */() + i;
      int l = 0;

      int a;
      for (int i3 = a = 0; i3 < j; i3 = ++a) {
         int ax;
         int k1 = (ax = sprujo.spr_u201C__u2514_/* $VF was: spr“└ */() & 65535) & 16383;
         int l1 = (ax & 16384) != 0 ? 1 : 0;
         int i2 = (ax & 32768) != 0 ? 1 : 0;
         long j2 = sprujo.spr_u00AC__u2518_/* $VF was: spr¬┘ */();
         if (i2 != 0) {
            l = 1;
            int k2 = (int)(j2 & 4294967295L);
            long l2;
            switch (k1) {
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

                  this.spr_u2545__u00AC_/* $VF was: spr╅¬ */(k1, new sprsoaa(k1, l1 != 0, k2));
                  l2 = k;
                  break;
               default:
                  this.spr_u2545__u00AC_/* $VF was: spr╅¬ */(k1, new sprtqaa(k1, l1 != 0, k2));
                  l2 = k;
            }

            k = l2 - k2;
         } else if (!this.spr_u215F__u00AC_/* $VF was: spr⅟¬ */(k1)) {
            this.spr_u2545__u00AC_/* $VF was: spr╅¬ */(k1, new sprotaa(k1, l1 != 0, j2));
         }
      }

      if (l != 0) {
         Iterator iterator = this.iterator();

         while (iterator.hasNext()) {
            sprtqaa sprtqaa;
            if ((sprtqaa = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(((sprnyja)iterator.next()).getValue(), sprtqaa.class)) != null) {
               sprtqaa.spr_u00A9__u258B_/* $VF was: spr©▋ */(sprujo);
            }
         }
      }
   }

   public void spr_u2514__u258B_/* $VF was: spr└▋ */(sprany sprany) {
      super.spr_u2545__u00AC_/* $VF was: spr╅¬ */(sprany.spr_u2539__u2018_/* $VF was: spr┹‘ */(), sprany);
   }

   public int spr_u00A9__u251B_/* $VF was: spr©┛ */(sprfgja sprfgja) throws Exception {
      int a = (int)sprfgja.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25A6_/* $VF was: spr▦ */();
      Iterator iterator;
      Iterator iterator1 = iterator = this.iterator();

      while (iterator1.hasNext()) {
         sprany ax = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(((sprnyja)iterator.next()).getValue(), sprany.class);
         iterator1 = iterator;
         ax.spr_u00A9__u251B_/* $VF was: spr©┛ */(sprfgja);
      }

      iterator = this.iterator();

      while (iterator.hasNext()) {
         sprtqaa sprtqaa;
         if ((sprtqaa = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(((sprnyja)iterator.next()).getValue(), sprtqaa.class)) != null) {
            sprtqaa.spr_u3020__u2589_/* $VF was: spr〠▉ */(sprfgja);
         }
      }

      return (int)sprfgja.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25A6_/* $VF was: spr▦ */() - a;
   }

   public sprany spr_u258C__u258B_/* $VF was: spr▌▋ */(int i) {
      return (sprany)this.spr_u2153__u2326_/* $VF was: spr⅓⌦ */(i);
   }
}
