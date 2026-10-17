package com.spire.presentation.packages;

public class sprrje extends sprkra implements sprkj {
   public static final int spr_u203C_ = 0;
   public static final int spr_u201D_ = 1;
   public spra spr_u2031_;

   public sprrje(int i) {
      if (i != 0 && i != 1) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(
                  0,
                  spriifa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "\u0007\u0013\u0019\u0013\u001d\nR-\u0000\u0018\u0016\u0018\u0014\u0014\u001c\u0018\u0016?\u001b\u0012\u001f\u0018\u0006\u000f\u001b\u001e&\u0004\u0002\u0018RGR"
                  )
               )
               .append(i)
               .toString()
         );
      }

      this.spr_u2031_ = new sprooe(i);
   }

   public boolean spr_u2247__u21C7_/* $VF was: spr≇⇇ */() {
      return this.spr_u2031_ instanceof sprooe;
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      return this.spr_u2031_.spr_u201C_/* $VF was: spr“ */();
   }

   public sprrje(sprtzd sprtzd) {
      this.spr_u2031_ = sprtzd;
   }

   public static sprrje spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object == null || object instanceof sprrje) {
         return (sprrje)object;
      } else if (object instanceof sprooe) {
         int i = sprooe.spr_u2531__u201C_/* $VF was: spr┱“ */(object).spr_u2540_/* $VF was: spr╀ */().intValue();
         return new sprrje(i);
      } else if (object instanceof sprtzd) {
         sprtzd sprtzd = com.spire.presentation.packages.sprtzd.spr_u2531__u201C_/* $VF was: spr┱“ */(object);
         return new sprrje(sprtzd);
      } else {
         throw new IllegalArgumentException(sprkki.spr_u2156__u201C_/* $VF was: spr⅖“ */("&\u00018\u0001<\u0018=O<\r9\n0\u001bs\u0006=O4\n'&=\u001c'\u000e=\f6"));
      }
   }

   public sprtzd spr_u2533__u21AE_/* $VF was: spr┳↮ */() {
      return (sprtzd)this.spr_u2031_;
   }

   public int spr_uFE3B__u21AE_/* $VF was: spr︻↮ */() {
      return ((sprooe)this.spr_u2031_).spr_u2540_/* $VF was: spr╀ */().intValue();
   }
}
