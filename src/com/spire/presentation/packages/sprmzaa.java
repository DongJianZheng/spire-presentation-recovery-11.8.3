package com.spire.presentation.packages;

public class sprmzaa extends sprrvaa {
   private int spr_u2031_;

   public int spr_u2122__u2589_/* $VF was: spr™▉ */() {
      return this.spr_u253B__u25A2_/* $VF was: spr┻▢ */().spr_u2122__u2589_/* $VF was: spr™▉ */();
   }

   public void spr_u2154__u25A4_/* $VF was: spr⅔▤ */(int i) {
      this.spr_u2031_ = i;
   }

   public int spr_u250C__u00AE_/* $VF was: spr┌® */() {
      return this.spr_u253B__u25A2_/* $VF was: spr┻▢ */().spr_u250C__u00AE_/* $VF was: spr┌® */();
   }

   public void spr_u2532__u25A2_/* $VF was: spr┲▢ */(int i) {
      this.spr_u253B__u25A2_/* $VF was: spr┻▢ */().spr_u2532__u25A2_/* $VF was: spr┲▢ */(i);
   }

   public sprhoaa spr_u253B__u25A2_/* $VF was: spr┻▢ */() {
      return spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u3028__u25A4_/* $VF was: spr〨▤ */(sprhoaa.class), sprhoaa.class);
   }

   public int spr_u2551__u25A4_/* $VF was: spr║▤ */() {
      return this.spr_u2031_;
   }

   public sprpoaa spr_u2529__u25A2_/* $VF was: spr┩▢ */() {
      return spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u3028__u25A4_/* $VF was: spr〨▤ */(sprpoaa.class), sprpoaa.class);
   }

   public void spr_u2476__u258A_/* $VF was: spr⑶▊ */() {
      int a;
      int j = a = 0;

      while (j < this.spr_u21C7__u2018_/* $VF was: spr⇇‘ */().size()) {
         if (this.spr_u21C7__u2018_/* $VF was: spr⇇‘ */().get(a) instanceof sprksaa) {
            if (spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u21C7__u2018_/* $VF was: spr⇇‘ */().get(a), sprksaa.class)
               .spr_u2582__u2520_/* $VF was: spr▂┠ */()
               .spr_u252D__u00A7_/* $VF was: spr┭§ */()) {
               sprupaa sprupaa = this.spr_u21C7__u2018_/* $VF was: spr⇇‘ */();
               j = a;
               sprupaa.remove(a);
               continue;
            }
         } else if (this.spr_u21C7__u2018_/* $VF was: spr⇇‘ */().get(a) instanceof sprpoaa
            && spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u21C7__u2018_/* $VF was: spr⇇‘ */().get(a), sprpoaa.class)
               .spr_u2582__u2520_/* $VF was: spr▂┠ */()
               .spr_u252D__u00A7_/* $VF was: spr┭§ */()) {
            sprupaa sprupaax = this.spr_u21C7__u2018_/* $VF was: spr⇇‘ */();
            j = a;
            sprupaax.remove(a);
            continue;
         }

         j = ++a;
      }
   }

   public sprmzaa() {
      super(sprcyaa.spr_uFE3C_.spr_u2540_/* $VF was: spr╀ */());
   }
}
