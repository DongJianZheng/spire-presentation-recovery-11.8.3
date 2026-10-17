package com.spire.presentation.packages;

public class sprwfr extends sprlnq {
   private int spr_u2031_;

   public sprwfr(int i) {
      this.spr_u2031_ = i;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void spr_u2542__u252F_/* $VF was: spr╂┯ */(sprrhq sprrhq) {
      sprcvq sprcvq = (sprcvq)sprrhq;
      switch (sprlwq.spr_u2031_[sprcvq.spr_u257F__u252F_/* $VF was: spr╿┯ */().ordinal()]) {
         case 1:

            String a;
            if ((a = sprcvq.spr_u2547__u252F_/* $VF was: spr╇┯ */()) == null) {
               this.spr_u2583__u2530_/* $VF was: spr▃┰ */(a);
               return;
            }

            this.spr_u250F__u252F_/* $VF was: spr┏┯ */().spr_u251D__u252F_/* $VF was: spr┝┯ */(a);
            if ((sprccb.spr_u2156__u201C_/* $VF was: spr⅖“ */("m>k#h6v<").equals(a) || sprmaaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012k\u0005w\u001cd\u0002n").equals(a))
               && super.spr_u2031_.spr_u2593__u00AC_/* $VF was: spr▓¬ */() > 0) {
               long ax;
               int axx;
               if ((ax = (long)this.spr_uFE3C__u00AE_/* $VF was: spr︼® */().spr_u2153__u2506_/* $VF was: spr⅓┆ */()) != 0L) {
                  for (int k = axx = 0; k < ax; k = axx) {
                     sprcvq.spr_u00A7_/* $VF was: spr§ */();
                     axx++;
                     super.spr_u2031_.spr_u252F__u2522_/* $VF was: spr┯┢ */(sprcvq.spr_u2579__u2538_/* $VF was: spr╹┸ */());
                  }
               }

               this.spr_u250F__u252F_/* $VF was: spr┏┯ */().spr_u251D__u252F_/* $VF was: spr┝┯ */(sprccb.spr_u2156__u201C_/* $VF was: spr⅖“ */("u>f<p'|8p%c%`6n>k0h6v<"));
               return;
            }
            break;
         case 2:
            super.spr_u2031_.spr_u252F__u2522_/* $VF was: spr┯┢ */(sprcvq.spr_u25A9__u2500_/* $VF was: spr▩─ */());
            return;
         case 3:
            super.spr_u2031_.spr_u252F__u2522_/* $VF was: spr┯┢ */(sprcvq.spr_u2592__u2530_/* $VF was: spr▒┰ */());
      }
   }

   public sprwfr(sprksq sprksq, int i) {
      super(sprksq);
      this.spr_u2031_ = i;
   }

   @Override
   public sprrhq spr_u215E__u2530_/* $VF was: spr⅞┰ */(sprqdr sprqdr) {
      return new sprcvq(sprqdr, this.spr_u2031_);
   }
}
