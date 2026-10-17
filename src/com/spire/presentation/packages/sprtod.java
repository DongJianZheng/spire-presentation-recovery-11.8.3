package com.spire.presentation.packages;

public class sprtod implements sprre {
   public static final int spr_u2020_ = 0;
   private static final sprtzd spr_u2026_ = sprbf.spr_u2020_;
   public static final int spr_u203C_ = 2;
   public static final int spr_u201D_ = 1;
   private final sprjpe spr_u2031_;

   public sprtod(sprjpe sprjpe) {
      this.spr_u2031_ = sprjpe;
   }

   @Override
   public sprtzd spr_u2583_/* $VF was: spr▃ */() {
      return spr_u2026_;
   }

   public int spr_u233B__u21AE_/* $VF was: spr⌻↮ */() {
      return this.spr_u2031_.spr_u2583_/* $VF was: spr▃ */();
   }

   public boolean spr_u2023__u21C7_/* $VF was: spr‣⇇ */() {
      return !sprjwe.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u2031_.spr_u2540_/* $VF was: spr╀ */()).spr_u2543__u222B_/* $VF was: spr╃∫ */();
   }

   public sprxwd spr_u21A1__u21C7_/* $VF was: spr↡⇇ */() throws sprzod {
      try {
         sprase sprase = com.spire.presentation.packages.sprase.spr_u2531__u201C_/* $VF was: spr┱“ */(sprjwe.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u2031_.spr_u2540_/* $VF was: spr╀ */()).spr_u2540_/* $VF was: spr╀ */());
         return new sprxwd(new sprnte(sprgl.spr_u203C_, sprase));
      } catch (sprlqd sprlqd) {
         throw new sprzod(
            new StringBuilder().insert(0, sprnuc.spr_u2156__u201C_/* $VF was: spr⅖“ */("w[g6DwFe]xS6QdFyF,\u0014")).append(sprlqd.getMessage()).toString(),
            sprlqd.getCause()
         );
      } catch (Exception exception) {
         throw new sprzod(
            new StringBuilder().insert(0, sprxwg.spr_u2156__u201C_/* $VF was: spr⅖“ */("]JS^>h\u007fjmqp\u007f>}ljqj$8")).append(exception.getMessage()).toString(),
            exception
         );
      }
   }

   @Override
   public spra spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2031_;
   }
}
