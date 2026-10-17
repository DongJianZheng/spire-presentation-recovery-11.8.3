package com.spire.presentation.packages;

@sprtea
public class sprhun extends sprcrn {
   private sproxn spr_u2031_;

   public void spr_u253C__u2510_/* $VF was: spr┼┐ */() {
      sprdsp sprdspx = this.spr_u2031_.spr_u232B__u2510_/* $VF was: spr⌫┐ */();
      sprdsp sprdspx__local9_14 = new sprdsp(sprdspx.spr_u2593__u00AC_/* $VF was: spr▓¬ */());

      int i;
      for (int i1 = i = 0; i1 < sprdspx__local9_14.spr_u2593__u00AC_/* $VF was: spr▓¬ */(); i1 = i) {
         int j = (Integer)sprdspx__local9_14.spr_u253C__u250D_/* $VF was: spr┼┍ */(i);
         i++;
         sprdspx__local9_14.spr_u222F__u2506_/* $VF was: spr∯┆ */(j, 0);
      }

      byte[] abyte1 = new byte[spryxp.spr_u25A6__u2523_/* $VF was: spr▦┣ */((i = sprdspx__local9_14.spr_u2153__u2326_/* $VF was: spr⅓⌦ */(sprdspx__local9_14.spr_u2593__u00AC_/* $VF was: spr▓¬ */() - 1)) + 1, 8)];
      boolean flag = true;
      byte[] abyte = abyte1;
      sprlqo sprlqo = new sprlqo(abyte);

      int k;
      for (int l = k = 0; l <= i; l = k) {
         if (sprdspx__local9_14.spr_u252B__u2529_/* $VF was: spr┫┩ */(k)) {
            sprlqo.spr_u252D__u2516_/* $VF was: spr┭┖ */();
         }

         k++;
         sprlqo.spr_u222C__u2516_/* $VF was: spr∬┖ */();
      }

      sprlqo.spr_u222D__u00AE_/* $VF was: spr∭® */();
      super.spr_u25A1__u00A9_/* $VF was: spr□© */(abyte);
   }

   public sprhun(sprgdo sprgdo, sproxn sproxn) {
      super(sprgdo);
      this.spr_u2031_ = sproxn;
   }
}
