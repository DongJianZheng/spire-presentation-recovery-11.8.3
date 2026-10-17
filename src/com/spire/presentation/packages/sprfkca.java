package com.spire.presentation.packages;

import com.spire.presentation.ActiveSlide;
import com.spire.presentation.INoteMasterSlide;
import com.spire.presentation.MasterTheme;
import com.spire.presentation.SlideColorScheme;
import com.spire.presentation.Theme;
import com.spire.presentation.TriState;

public class sprfkca extends ActiveSlide implements INoteMasterSlide {
   private MasterTheme spr_u201D_;
   private sprpyq spr_u2031_;

   public sprfkca(sprrbca sprrbca, sprbez sprbez, sprtyba sprtyba) throws Exception {
      super(sprrbca, sprbez, sprtyba);
      this.spr_u2505__u2156_/* $VF was: spr┅⅖ */(sprbez);
   }

   @Override
   public void spr_u2502__u2153_/* $VF was: spr│⅓ */(sprtyba sprtyba) throws Exception {
      super.spr_u2502__u2153_/* $VF was: spr│⅓ */(sprtyba);
      spredz[] a;
      if ((
            a = this.spr_u203B__u2591_/* $VF was: spr※░ */()
               .spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */()
               .spr_u253B__u2590_/* $VF was: spr┻▐ */("http://schemas.openxmlformats.org/officeDocument/2006/relationships/theme")
         ).length
         > 0) {
         spryfz ax;
         if ((ax = this.spr_u203B__u2591_/* $VF was: spr※░ */().spr_u2046_.spr_u257B__u2591_/* $VF was: spr╻░ */(a[0].spr_u2504__u21C7_/* $VF was: spr┄⇇ */())).spr_u201D_ == null) {
            this.spr_u201D_ = new MasterTheme(this.spr_u222F__u2026_/* $VF was: spr∯… */(), ax.spr_u00B6_);
            ax.spr_u201D_ = this.spr_u201D_;
            return;
         }

         this.spr_u201D_ = (MasterTheme)ax.spr_u201D_;
      }
   }

   @Override
   public void spr_u232C__u2153_/* $VF was: spr⌬⅓ */(sprdpz sprdpz) throws Exception {
      super.spr_u232C__u2153_/* $VF was: spr⌬⅓ */(sprdpz);
      if (this.spr_u201D_ != null) {
         this.spr_u201D_.spr_u232C__u2156_/* $VF was: spr⌬⅖ */();
         this.spr_u203B__u2591_/* $VF was: spr※░ */()
            .spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */()
            .spr_u250A__u2590_/* $VF was: spr┊▐ */(
               "http://schemas.openxmlformats.org/officeDocument/2006/relationships/theme", this.spr_u201D_.spr_u252C__u2516_/* $VF was: spr┬┖ */(), TriState.NULL
            );
      } else {
         this.spr_u203B__u2591_/* $VF was: spr※░ */()
            .spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */()
            .spr_u2444__u2590_/* $VF was: spr⑄▐ */("http://schemas.openxmlformats.org/officeDocument/2006/relationships/theme");
      }
   }

   @Override
   public void applyTheme(SlideColorScheme slidecolorscheme) {
      this.spr_u201D_.getColorScheme().spr_u2507__u253B_/* $VF was: spr┇┻ */(slidecolorscheme.getColorScheme());
      this.spr_u2031_.spr_u2578__u253A_/* $VF was: spr╸┺ */(slidecolorscheme.spr_u2528__u2587_/* $VF was: spr┨▇ */());
   }

   @Override
   public Theme getTheme() {
      return this.spr_u201D_;
   }
   private void spr_u2505__u2156_(sprbez source) {
      this.spr_u2031_ = new sprpyq(source);
   }
}
