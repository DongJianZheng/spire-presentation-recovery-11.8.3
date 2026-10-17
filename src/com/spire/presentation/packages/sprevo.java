package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public abstract class sprevo {
   private sprrpp spr_u2026_;
   private sprrpp spr_u203C_;
   private sprrpp spr_u201D_;
   private sprrpp spr_u2031_ = new sprrpp();

   public void spr_u251F__u2524_/* $VF was: spr┟┤ */(int i, int j, String s) {
      if (sprznp.spr_u2589__u252A_/* $VF was: spr▉┪ */(s)) {
         sprrpp sprrpp;
         if ((sprrpp = this.spr_u252D__u251C_/* $VF was: spr┭├ */(i)) != null) {
            sprrpp.spr_u222F__u2506_/* $VF was: spr∯┆ */(j, s);
         }
      }
   }

   public sprevo() {
      this.spr_u203C_ = new sprrpp();
      this.spr_u201D_ = new sprrpp();
      this.spr_u2026_ = new sprrpp();
   }

   public sprrpp spr_u252D__u251C_/* $VF was: spr┭├ */(int i) {
      switch (i) {
         case 1:

            return this.spr_u2031_;
         case 2:
            return this.spr_u203C_;
         case 3:
         case 5:
         default:
            return null;
         case 4:
            return this.spr_u201D_;
         case 6:
            return this.spr_u2026_;
      }
   }

   public abstract String spr_u2527__u251C_/* $VF was: spr┧├ */(int i);

   public static String spr_u250A__u251C_/* $VF was: spr┊├ */(sprrpp sprrpp) {
      Iterator iterator;
      return (iterator = sprrpp.spr_u2551__u00AC_/* $VF was: spr║¬ */().iterator()).hasNext() ? (String)iterator.next() : null;
   }

   public String[] spr_u00A7__u2503_/* $VF was: spr§┃ */(int i) {
      sprrpp sprrpp;
      if ((sprrpp = this.spr_u252D__u251C_/* $VF was: spr┭├ */(i)) == null) {
         String[] astring1 = new String[0];
         boolean flag = true;
         return astring1;
      }

      String[] astring2 = new String[sprrpp.spr_u2593__u00AC_/* $VF was: spr▓¬ */()];
      boolean flag1 = true;
      String[] astring = astring2;
      int j = 0;
      Iterator iterator;
      Iterator iterator1 = iterator = sprrpp.spr_u2551__u00AC_/* $VF was: spr║¬ */().iterator();

      while (iterator1.hasNext()) {
         String s = (String)iterator.next();
         iterator1 = iterator;
         astring[j++] = s;
      }

      return astring;
   }
}
