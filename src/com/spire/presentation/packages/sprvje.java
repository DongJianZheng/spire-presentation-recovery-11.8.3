package com.spire.presentation.packages;

public class sprvje extends sprkra implements sprkj {
   public final int spr_u2020_ = 3;
   public int spr_u2026_;
   public final int spr_u203C_ = 1;
   public spra spr_u201D_;
   public final int spr_u2031_ = 999;

   public sprvje(int i) {
      if (i <= 999 && i >= 1) {
         this.spr_u201D_ = new sprooe(i);
      } else {
         throw new IllegalArgumentException(
            sprsly.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0000\u0000\u0018\u001c\u0010R\u0004\u001b\r\u0017W\u001b\u0019R\u0019\u0007\u001a\u0017\u0005\u001b\u0014R\u0014\u001d\u0013\u0017WHW\u001c\u0018\u0006W\u001b\u0019R_CY\\NKN["
            )
         );
      }
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      return this.spr_u201D_.spr_u201C_/* $VF was: spr“ */();
   }

   public boolean spr_u2509__u21AE_/* $VF was: spr┉↮ */() {
      return this.spr_u201D_ instanceof spraoe;
   }

   public String spr_u201C__u21AE_/* $VF was: spr“↮ */() {
      return ((spraoe)this.spr_u201D_).spr_u2327_/* $VF was: spr⌧ */();
   }

   public sprvje(String s) {
      if (s.length() > 3) {
         throw new IllegalArgumentException(
            sprycga.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0002N\u001aR\u0012\u001c\u0006U\u000fYUU\u001b\u001c\u0014P\u0005T\u0014^\u0010H\u001c_U_\u001aX\u0010\u001cO\u001c\u0018]\r\u001c\u0006U\u000fYUU\u0006\u001cF"
            )
         );
      }

      this.spr_u201D_ = new spraoe(s);
   }

   public int spr_u21A1__u21AE_/* $VF was: spr↡↮ */() {
      return ((sprooe)this.spr_u201D_).spr_u2540_/* $VF was: spr╀ */().intValue();
   }

   public static sprvje spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object == null || object instanceof sprvje) {
         return (sprvje)object;
      } else if (object instanceof sprooe) {
         int i = sprooe.spr_u2531__u201C_/* $VF was: spr┱“ */(object).spr_u2540_/* $VF was: spr╀ */().intValue();
         return new sprvje(i);
      } else if (object instanceof spraoe) {
         spraoe spraoe = com.spire.presentation.packages.spraoe.spr_u2531__u201C_/* $VF was: spr┱“ */(object);
         return new sprvje(spraoe.spr_u2327_/* $VF was: spr⌧ */());
      } else {
         throw new IllegalArgumentException(
            sprsly.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0007\u0019\u0019\u0019\u001d\u0000\u001cW\u001d\u0015\u0018\u0012\u0011\u0003R\u001e\u001cW\u0015\u0012\u0006>\u001c\u0004\u0006\u0016\u001c\u0014\u0017"
            )
         );
      }
   }
}
