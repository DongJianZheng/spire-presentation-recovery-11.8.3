package com.spire.presentation.packages;

import com.spire.presentation.ActiveSlide;
import com.spire.presentation.INoteMasterSlide;
import com.spire.presentation.MasterTheme;
import com.spire.presentation.SlideColorScheme;
import com.spire.presentation.Theme;
import com.spire.presentation.TriState;

public class sprmica extends ActiveSlide implements INoteMasterSlide {
   private sprpyq spr_u203C_;
   private MasterTheme spr_u201D_;
   public static spralq spr_u2031_;

   static {
      String[] astring = new String[13];
      boolean flag = true;
      astring[0] = "audio";
      astring[1] = "chart";
      astring[2] = sprver.spr_u2156__u201C_/* $VF was: spr⅖“ */("4M1C\"E=g?H?V#");
      astring[3] = sprtmca.spr_u2156__u201C_/* $VF was: spr⅖“ */("(\u001f-\u0011>\u0017!2-\u0002-");
      astring[4] = sprver.spr_u2156__u201C_/* $VF was: spr⅖“ */("4M1C\"E=h1]?Q$");
      astring[5] = sprtmca.spr_u2156__u201C_/* $VF was: spr⅖“ */("(\u001f-\u0011>\u0017!'9\u001f/\u001d\u001f\u00025\u001a)");
      astring[6] = "control";
      astring[7] = "oleObject";
      astring[8] = sprver.spr_u2156__u201C_/* $VF was: spr⅖“ */(" E3O1C5");
      astring[9] = "hyperlink";
      astring[10] = "image";
      astring[11] = "video";
      astring[12] = "vmlDrawing";
      spr_u2031_ = sprpcz.spr_u2326__u2590_/* $VF was: spr⌦▐ */(astring);
   }

   @Override
   public void spr_u232C__u2153_/* $VF was: spr⌬⅓ */(sprdpz sprdpz) throws Exception {
      super.spr_u232C__u2153_/* $VF was: spr⌬⅓ */(sprdpz);
      if (this.spr_u201D_ != null) {
         if (this.spr_u201D_ == this.getPresentation().getMasters().get(0).getTheme()) {
            sprfmca a = this.spr_u201D_.spr_u2026_;
            this.spr_u201D_ = new MasterTheme(this.getPresentation().spr_u2547__u2154_/* $VF was: spr╇⅔ */());
            this.spr_u201D_.spr_u2026_ = a;
         }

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
   public Theme getTheme() {
      return this.spr_u201D_;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public sprmica(sprnwba sprnwba) {
      super(sprnwba.spr_u222F__u2026_/* $VF was: spr∯… */());
      this.spr_u201D_ = new MasterTheme(sprnwba.getPresentation().spr_u2547__u2154_/* $VF was: spr╇⅔ */());
      sprmica sprmica;
      if (sprnwba.getPresentation().spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u251F_ != null) {
         sprmica = this;
         this.spr_u201D_.spr_u2026_ = sprnwba.getPresentation().spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u251F_.spr_u2026_;
      } else {
         if (sprnwba.getTheme() != null) {
            this.spr_u201D_.spr_u2026_ = ((MasterTheme)sprnwba.getTheme()).spr_u2026_;
         }

         try {
            sprmica = this;
         } catch (Exception exception1) {
            exception1.printStackTrace();
            return;
         }
      }

      try {
         sprmica.spr_u2505__u2153_/* $VF was: spr┅⅓ */(
            sprtmca.spr_u2156__u201C_/* $VF was: spr⅖“ */("c\u0006<\u0002c\u0018#\u0002)\u0005\u0001\u0017?\u0002)\u0004?Y\"\u00198\u0013?;-\u00058\u0013>X4\u001b "),
            false
         );
         this.spr_u322D__u20DF__u2153_/* $VF was: spr㈭⃟⅓ */((sprbez)this.spr_u203B__u2591_/* $VF was: spr※░ */().spr_u252F__u253B_/* $VF was: spr┯┻ */(), null);
         this.spr_u2502__u2153_/* $VF was: spr│⅓ */(null);
      } catch (Exception exception) {
         exception.printStackTrace();
      }
   }

   public sprmica(sprrbca sprrbca, sprbez sprbez, sprtyba sprtyba) throws Exception {
      super(sprrbca, sprbez, sprtyba);
      this.spr_u2505__u2156_/* $VF was: spr┅⅖ */(sprbez);
   }

   @Override
   public void applyTheme(SlideColorScheme slidecolorscheme) {
      this.spr_u201D_.getColorScheme().spr_u2507__u253B_/* $VF was: spr┇┻ */(slidecolorscheme.getColorScheme());
      this.spr_u203C_.spr_u2578__u253A_/* $VF was: spr╸┺ */(slidecolorscheme.spr_u2528__u2587_/* $VF was: spr┨▇ */());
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

   private void spr_u2505__u2156_(sprbez source) throws Exception {
      this.spr_u203B__u2591_().spr_u322F__u20E0__u253B_().spr_u258E__u258F_(spr_u2031_);
      this.spr_u203C_ = new sprpyq(source);
   }
}
