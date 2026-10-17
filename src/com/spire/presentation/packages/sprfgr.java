package com.spire.presentation.packages;

public class sprfgr {
   private sprzbr spr_u203C_;
   private sprkdr spr_u201D_;
   private sprjdr spr_u2031_;

   public sprfgr(sprjdr sprjdr, sprzbr sprzbr) {
      this.spr_u203C_ = sprzbr;
      this.spr_u2031_ = sprjdr;
      this.spr_u201D_ = new sprkdr(sprzbr);
   }

   public void spr_u25A5__u2538_/* $VF was: spr▥┸ */(spracr spracr, byte[] abyte, int i, int j) throws Exception {
      sprabr sprabr = new sprabr();
      sprxbr a = new sprxbr(sprabr, spracr.spr_u250D__u2538_/* $VF was: spr┍┸ */(), false);
      sprabr.spr_u2595__u252F_/* $VF was: spr▕┯ */(a);
      sprabr.spr_u25CD__u00A9_/* $VF was: spr◍© */(new sprqdr(abyte, i, j));
      if (spracr.spr_u250D__u2538_/* $VF was: spr┍┸ */().spr_u2031_ > 0L && spracr.spr_u250D__u2538_/* $VF was: spr┍┸ */().spr_u00A7_ > 0L) {
         this.spr_u203C_.spr_u233C__u252D_/* $VF was: spr⌼┭ */(spracr.spr_u250D__u2538_/* $VF was: spr┍┸ */().spr_u2031_);
         byte[] abyte2 = new byte[(int)spracr.spr_u250D__u2538_/* $VF was: spr┍┸ */().spr_u00A7_];
         byte b0 = 1;
         byte[] abyte1 = abyte2;

         int ax;
         for (int l = ax = 0; l < abyte1.length; l = ax) {
            int i1 = ax;
            b0 = this.spr_u203C_.spr_u2532__u251E_/* $VF was: spr┲┞ */();
            ax++;
            abyte1[i1] = b0;
         }

         sprgar sprgar = new sprgar();
         spraer axx = new spraer(sprgar, spracr.spr_u2580__u2538_/* $VF was: spr▀┸ */());
         sprgar.spr_u2595__u252F_/* $VF was: spr▕┯ */(axx);
         sprgar.spr_u25CD__u00A9_/* $VF was: spr◍© */(new sprqdr(abyte1));
         if (spracr.spr_u2580__u2538_/* $VF was: spr▀┸ */().spr_u2031_ != Long.MIN_VALUE) {
            this.spr_u203C_.spr_u233C__u252D_/* $VF was: spr⌼┭ */(spracr.spr_u250D__u2538_/* $VF was: spr┍┸ */().spr_u2031_ + spracr.spr_u2580__u2538_/* $VF was: spr▀┸ */().spr_u2031_);
            this.spr_u201D_.spr_u00A7__u2539_/* $VF was: spr§┹ */(spracr.spr_u257F__u2538_/* $VF was: spr╿┸ */());
         }
      }

      spracr.spr_u2327__u2539_/* $VF was: spr⌧┹ */()
         .spr_u2592__u2538_/* $VF was: spr▒┸ */(this.spr_u2031_.spr_u215B__u2538_/* $VF was: spr⅛┸ */(spracr.spr_u257F__u2538_/* $VF was: spr╿┸ */().spr_u2120__u250D_/* $VF was: spr℠┍ */()));
   }
}
