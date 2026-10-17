package com.spire.presentation.packages;

public class sprovaa {
   public spragp spr_u2031_ = new spragp(8);

   public void spr_u2581__u322E__u20DE_/* $VF was: spr▁㈮⃞ */(int i, sprcpaa sprcpaa) {
      sprcpaa sprcpaax;
      label39: {
         if (i == -1) {
            for (int j = i = 0; j < 8; j = ++i) {
               if (this.spr_u2031_.spr_u2447__u00A9_/* $VF was: spr⑇© */(i) == null) {
                  sprcpaax = sprcpaa;
                  break label39;
               }
            }
         }

         sprcpaax = sprcpaa;
      }

      sprvzaa a;
      if (!((a = sprcpaax.spr_u25A6__u25A2_/* $VF was: spr▦▢ */()) instanceof sprccba) || i >= 0 && i <= 7) {
         this.spr_u2031_.spr_u257A__u00AC_/* $VF was: spr╺¬ */(i, sprcpaa);
         if (a instanceof sprccba) {
            sprcpaa.spr_u2031_ = spruuaa.spr_u2588__u3181_/* $VF was: spr█ㆁ */(((sprccba)a).spr_u2026_.spr_u2556__u258F_/* $VF was: spr╖▏ */(i));
         }
      } else {
         throw new IndexOutOfBoundsException(
            sprljaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("5U\u000fA\u0006\u0014\u000eA\u0010@CV\u0006\u0014\u0001Q\u0017C\u0006Q\r\u0014S\u0014\u0002Z\u0007\u0014T\u001a")
         );
      }
   }

   public void spr_u233B__u00A9_/* $VF was: spr⌻© */(int i) {
      this.spr_u2031_.spr_u233B__u00A9_/* $VF was: spr⌻© */(i);
   }

   public spryra spr_u222D__u00AC_/* $VF was: spr∭¬ */() {
      return this.spr_u2031_.spr_u222D__u00AC_/* $VF was: spr∭¬ */();
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      this.spr_u2031_.clear();
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u2031_.size();
   }

   public sprcpaa spr_u2534_/* $VF was: spr┴ */(int i) {
      return (sprcpaa)this.spr_u2031_.spr_u2447__u00A9_/* $VF was: spr⑇© */(i);
   }
}
