package com.spire.presentation.packages;

public class sprrtaa extends sprvyaa {
   private sprnty spr_u201D_ = null;
   private int spr_u2031_;

   public int spr_u2019__u258A_/* $VF was: spr’▊ */() {
      return this.spr_u2031_;
   }

   public sprnty spr_u21C7__u2018_/* $VF was: spr⇇‘ */() {
      return this.spr_u201D_;
   }

   @Override
   public void spr_u232C__u2585_/* $VF was: spr⌬▅ */(sprfgja sprfgja) throws Exception {
      if (this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u250F__u2543_/* $VF was: spr┏╃ */()) {
         byte[] abyte1 = new byte[this.spr_u201D_.spr_u222B__u2518_/* $VF was: spr∫┘ */()];
         boolean flag = true;
         byte[] a = abyte1;
         this.spr_u201D_.spr_u2449__u2543_/* $VF was: spr⑉╃ */(0, a);
         sprfgja.spr_u2551__u2444_/* $VF was: spr║⑄ */(a);
      } else {
         sprfgja.spr_u2536__u2517_/* $VF was: spr┶┗ */(this.spr_u2031_);
      }
   }

   public void spr_u2532__u258A_/* $VF was: spr┲▊ */(int i) {
      this.spr_u2031_ = i;
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() throws Exception {
      return this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u250F__u2543_/* $VF was: spr┏╃ */() ? 8 + this.spr_u201D_.spr_u222B__u2518_/* $VF was: spr∫┘ */() : 12;
   }

   @Override
   public void spr_u2590__u2584_/* $VF was: spr▐▄ */(sprujo sprujo) throws Exception {
      if (this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u250F__u2543_/* $VF was: spr┏╃ */()) {
         byte[] a = sprujo.spr_u2046__u2514_/* $VF was: spr⁆└ */(this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2031__u2013_/* $VF was: spr‱– */());
         this.spr_u201D_ = new sprnty(this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2031_, 4080, 0, this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2031__u2013_/* $VF was: spr‱– */(), a);
         this.spr_u201D_.spr_u244A__u2544_/* $VF was: spr⑊╄ */((short)15);
      } else {
         this.spr_u2031_ = sprujo.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
      }
   }
}
