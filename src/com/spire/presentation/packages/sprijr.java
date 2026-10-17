package com.spire.presentation.packages;

public class sprijr {
   public sprgor[] spr_u2026_;
   public int spr_u203C_;
   private int spr_u201D_;
   public short spr_u2031_;

   public sprijr(sprmzo sprmzo, sprwor sprwor, int i) {
      if (sprwor != null) {
         sprmzo.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25CF__u2501_/* $VF was: spr●━ */(sprwor.spr_u2020_);
         this.spr_u203C_ = sprmzo.spr_u201C__u2514_/* $VF was: spr“└ */();
         this.spr_u2031_ = sprmzo.spr_u2592__u2503_/* $VF was: spr▒┃ */();
         this.spr_u201D_ = sprmzo.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
         sprgor[] asprgor = new sprgor[this.spr_u2031_];
         boolean flag = true;
         this.spr_u2026_ = asprgor;

         int a;
         for (int k = a = 0; k < this.spr_u2031_; k = a) {
            sprmzo.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25CF__u2501_/* $VF was: spr●━ */(sprwor.spr_u2020_ + 8 + a * this.spr_u201D_);
            sprgor ax = new sprgor();
            ax.spr_u203C_ = sprmzo.spr_u2501__u00A9_/* $VF was: spr━© */();
            ax.spr_u201D_ = sprmzo.spr_u2501__u00A9_/* $VF was: spr━© */();
            ax.spr_u2031_ = sprmzo.spr_u2046__u2514_/* $VF was: spr⁆└ */(i);
            this.spr_u2026_[a++] = ax;
         }
      }
   }
}
