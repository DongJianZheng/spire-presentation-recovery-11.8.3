package com.spire.presentation.packages;

public class sprfol implements spryq {
   public static final int spr_u2020_ = 2;
   private final sprmum spr_u2026_;
   private static final sprlem spr_u203C_ = sprxs.spr_u2020_;
   public static final int spr_u201D_ = 1;
   public static final int spr_u2031_ = 0;

   public boolean spr_u2023__u21C7_/* $VF was: spr‣⇇ */() {
      return !sprdtm.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u2026_.spr_u2540_/* $VF was: spr╀ */()).spr_u2543__u222B_/* $VF was: spr╃∫ */();
   }

   @Override
   public sprlem spr_u2583_/* $VF was: spr▃ */() {
      return spr_u203C_;
   }

   public sprfol(sprmum sprmum) {
      this.spr_u2026_ = sprmum;
   }

   @Override
   public sprco spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2026_;
   }

   public sprkxl spr_u21A1__u21C7_/* $VF was: spr↡⇇ */() throws sprcsl {
      try {
         sprjtm sprjtm = com.spire.presentation.packages.sprjtm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprdtm.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u2026_.spr_u2540_/* $VF was: spr╀ */()).spr_u2540_/* $VF was: spr╀ */());
         return new sprkxl(new sprlvm(sprgz.spr_u00A9_, sprjtm));
      } catch (sprlyl sprlyl) {
         throw new sprcsl(
            new StringBuilder()
               .insert(0, sprtmha.spr_u2156__u201C_/* $VF was: spr⅖“ */("m0}]^\u001c\\\u000eG\u0013I]K\u000f\\\u0012\\G\u000e"))
               .append(sprlyl.getMessage())
               .toString(),
            sprlyl.getCause()
         );
      } catch (Exception exception) {
         throw new sprcsl(
            new StringBuilder()
               .insert(0, sprfym.spr_u2156__u201C_/* $VF was: spr⅖“ */("8h6|[J\u001aH\bS\u0015][_\tH\u0014HA\u001a"))
               .append(exception.getMessage())
               .toString(),
            exception
         );
      }
   }

   public int spr_u233B__u21AE_/* $VF was: spr⌻↮ */() {
      return this.spr_u2026_.spr_u2583_/* $VF was: spr▃ */();
   }
}
