package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public abstract class sprdjp implements spras {
   private float spr_u00B6_;
   private float spr_u201C_;
   private boolean spr_u2018_;
   public sprfzo spr_u2020_;
   private float spr_u2026_;
   private float spr_u203C_;
   private float spr_u201D_;
   private static sprlqp spr_u2031_ = new sprlqp();

   @sprtea
   public sprdjp(sprfzo sprfzo, float f, boolean i, boolean j) {
      this.spr_u2020_ = sprfzo;
      this.spr_u2018_ = i && this.spr_u2582__u251F_/* $VF was: spr▂┟ */(sprfzo.spr_u2543__u250E_/* $VF was: spr╃┎ */());
      this.spr_u203C_ = this.spr_u2018_ ? (float)spr_u2031_.spr_u251A_/* $VF was: spr┚ */(sprfzo.spr_u2543__u250E_/* $VF was: spr╃┎ */()) : 0.0F;
      int k = sprfzo.spr_u252F__u00AC_/* $VF was: spr┯¬ */();
      int l = sprfzo.spr_u258F__u00AC_/* $VF was: spr▏¬ */();
      int i1 = sprfzo.spr_u2542__u00AC_/* $VF was: spr╂¬ */();
      if (j && sprfzo.spr_u222E__u2524_/* $VF was: spr∮┤ */()) {
         this.spr_u322F__u20E0__u251F_/* $VF was: spr㈯⃠┟ */(k, l, i1, f);
      } else {
         this.spr_u2326__u251F_/* $VF was: spr⌦┟ */(k, l, i1, f);
      }
   }

   @Override
   public float spr_u25CF__u00AC_/* $VF was: spr●¬ */(int i, float f) {
      return this.spr_u21AE__u2527_/* $VF was: spr↮┧ */(i, f);
   }

   @Override
   public float spr_u251E__u00AC_/* $VF was: spr┞¬ */(int i, float f) {
      return this.spr_u21AE__u2527_/* $VF was: spr↮┧ */(i, f) + this.spr_u2536__u251F_/* $VF was: spr┶┟ */(f);
   }

   @Override
   public void spr_u3180__u00AC_/* $VF was: sprㆀ¬ */(float f) {
      this.spr_u2026_ = f;
   }

   @Override
   public float spr_u253D__u00A9_/* $VF was: spr┽© */(String s, float f) {
      float f1 = 0.0F;

      Iterator iterator;
      for (Iterator iterator1 = iterator = new sprcop(s).iterator(); iterator1.hasNext(); iterator1 = iterator) {
         int i = (Integer)iterator.next();
         f1 += this.spr_u251E__u00AC_/* $VF was: spr┞¬ */(i, f);
      }

      return f1;
   }

   static {
      spr_u2031_.spr_u2582__u00A9_/* $VF was: spr▂© */(sprfio.spr_u2156__u201C_/* $VF was: spr⅖“ */("JAbG_ObG"), 0.004);
      spr_u2031_.spr_u2582__u00A9_/* $VF was: spr▂© */(sprsvda.spr_u2156__u201C_/* $VF was: spr⅖“ */("aACtC"), 0.004);
      spr_u2031_.spr_u2582__u00A9_/* $VF was: spr▂© */(sprfio.spr_u2156__u201C_/* $VF was: spr⅖“ */("m_\u0000KOxHeC"), 0.004);
      spr_u2031_.spr_u2582__u00A9_/* $VF was: spr▂© */(sprsvda.spr_u2156__u201C_/* $VF was: spr⅖“ */("gs\nmCNIHE"), 0.004);
      spr_u2031_.spr_u2582__u00A9_/* $VF was: spr▂© */("MS PGothic", 0.004);
      spr_u2031_.spr_u2582__u00A9_/* $VF was: spr▂© */(sprfio.spr_u2156__u201C_/* $VF was: spr⅖“ */("As,pAIbCdO"), 0.004);
      spr_u2031_.spr_u2582__u00A9_/* $VF was: spr▂© */(sprsvda.spr_u2156__u201C_/* $VF was: spr⅖“ */("my\u0000\u007fi\ngETBII"), 0.004);
      spr_u2031_.spr_u2582__u00A9_/* $VF was: spr▂© */(sprfio.spr_u2156__u201C_/* $VF was: spr⅖“ */("n_IasyN"), 0.004);
      spr_u2031_.spr_u2582__u00A9_/* $VF was: spr▂© */(sprsvda.spr_u2156__u201C_/* $VF was: spr⅖“ */("sCMbEC"), 0.004);
      spr_u2031_.spr_u2582__u00A9_/* $VF was: spr▂© */(sprfio.spr_u2156__u201C_/* $VF was: spr⅖“ */("_IasyN"), 0.004);
      spr_u2031_.spr_u2582__u00A9_/* $VF was: spr▂© */(sprsvda.spr_u2156__u201C_/* $VF was: spr⅖“ */("yIGs_N\u0007eRTh"), 0.004);
      spr_u2031_.spr_u2582__u00A9_/* $VF was: spr▂© */(sprfio.spr_u2156__u201C_/* $VF was: spr⅖“ */("@UoIhA,ccN\u007fO`E"), 8.0E-4);
   }

   @Override
   public void spr_u00B6__u00A9_/* $VF was: spr¶© */(float f) {
      this.spr_u00B6_ = f;
   }

   @Override
   public void spr_u250D__u00A9_/* $VF was: spr┍© */(float f) {
      this.spr_u201C_ = f;
   }

   @Override
   public float spr_u2535__u00AC_/* $VF was: spr┵¬ */() {
      return this.spr_u201C_;
   }

   @Override
   public float spr_u2583__u00AC_/* $VF was: spr▃¬ */() {
      return this.spr_u2026_;
   }

   @Override
   public float spr_u258E__u00AC_/* $VF was: spr▎¬ */() {
      return this.spr_u00B6_;
   }

   public static float spr_u2103__u2526_/* $VF was: spr℃┦ */(String s) {
      return !spr_u2031_.spr_u252E__u233A_/* $VF was: spr┮⌺ */(s) ? 0.0F : (float)spr_u2031_.spr_u251A_/* $VF was: spr┚ */(s);
   }

   public abstract float spr_u21AE__u2527_/* $VF was: spr↮┧ */(int i, float f);

   @Override
   public void spr_u3004__u00AC_/* $VF was: spr〄¬ */(float f) {
      this.spr_u201D_ = f;
   }

   @Override
   public float spr_u2550__u00AC_/* $VF was: spr═¬ */() {
      return this.spr_u201D_;
   }

   private boolean spr_u2582__u251F_(java.lang.String arg0) {
      com.spire.presentation.packages.sprlqp recoveredValue0 = com.spire.presentation.packages.sprdjp.spr_u2031_;
      boolean recoveredValue1 = ((com.spire.presentation.packages.sprlqp)(recoveredValue0)).spr_u252E__u233A_((java.lang.String)(arg0));
      return recoveredValue1;
   }

   private void spr_u2326__u251F_(int arg0, int arg1, int arg2, float arg3) {
      com.spire.presentation.packages.sprfzo recoveredValue0 = this.spr_u2020_;
      float recoveredValue1 = (float)(arg0);
      float recoveredValue2 = ((com.spire.presentation.packages.sprfzo)(recoveredValue0)).spr_u215A__u251D_((float)(recoveredValue1), (float)(arg3));
      this.spr_u201D_ = recoveredValue2;
      com.spire.presentation.packages.sprfzo recoveredValue4 = this.spr_u2020_;
      float recoveredValue5 = (float)(arg1);
      float recoveredValue6 = ((com.spire.presentation.packages.sprfzo)(recoveredValue4)).spr_u215A__u251D_((float)(recoveredValue5), (float)(arg3));
      this.spr_u00B6_ = recoveredValue6;
      com.spire.presentation.packages.sprfzo recoveredValue8 = this.spr_u2020_;
      int recoveredValue9 = (arg0 + arg1);
      float recoveredValue10 = (float)(recoveredValue9);
      float recoveredValue11 = ((com.spire.presentation.packages.sprfzo)(recoveredValue8)).spr_u215A__u251D_((float)(recoveredValue10), (float)(arg3));
      this.spr_u2026_ = recoveredValue11;
      com.spire.presentation.packages.sprfzo recoveredValue13 = this.spr_u2020_;
      float recoveredValue14 = (float)(arg2);
      float recoveredValue15 = ((com.spire.presentation.packages.sprfzo)(recoveredValue13)).spr_u215A__u251D_((float)(recoveredValue14), (float)(arg3));
      this.spr_u201C_ = recoveredValue15;
      return;
   }

   private float spr_u2536__u251F_(float arg0) {
      boolean recoveredValue0 = this.spr_u2018_;
      if ((recoveredValue0 ? 1 : 0) == 0) {
         return (float)(0.0F);
      } else {
         float recoveredValue1 = this.spr_u203C_;
         float recoveredValue2 = (arg0 * recoveredValue1);
         return (float)(recoveredValue2);
      }
   }

   private void spr_u322F__u20E0__u251F_(int arg0, int arg1, int arg2, float arg3) {
      int recoveredValue0 = (arg0 + arg1);
      com.spire.presentation.packages.sprfzo recoveredValue1 = this.spr_u2020_;
      int recoveredValue2 = ((com.spire.presentation.packages.sprfzo)(recoveredValue1)).spr_u224C__u2524_();
      int recoveredValue3 = (recoveredValue0 - recoveredValue2);
      int recoveredValue4 = recoveredValue3;
      int recoveredValue5 = (recoveredValue3 / 2);
      int recoveredValue6 = recoveredValue5;
      int recoveredValue7 = (recoveredValue4 - recoveredValue6);
      int recoveredValue8 = recoveredValue7;
      int recoveredValue9 = (arg0 + arg1);
      double recoveredValue10 = (double)(recoveredValue9);
      double recoveredValue11 = (0.3D * recoveredValue10);
      int recoveredValue12 = (int)(recoveredValue11);
      int recoveredValue13 = recoveredValue12;
      int recoveredValue14 = (recoveredValue12 - recoveredValue4);
      int recoveredValue15 = recoveredValue14;
      if (recoveredValue14 <= 0) {
         int recoveredValue16 = 0;
         int recoveredValue17 = (arg0 + recoveredValue6);
         int recoveredValue18 = recoveredValue17;
         int recoveredValue19 = (arg1 + recoveredValue8);
         int recoveredValue20 = recoveredValue19;
         int recoveredValue21 = (recoveredValue18 + recoveredValue20);
         int recoveredValue22 = (recoveredValue21 + recoveredValue16);
         int recoveredValue23 = recoveredValue22;
         int recoveredValue24 = (recoveredValue20 * 2);
         int recoveredValue25 = recoveredValue24;
         int recoveredValue26 = (recoveredValue24 + recoveredValue18);
         if (recoveredValue26 > recoveredValue23) {
            this.spr_u2326__u251F_((int)(recoveredValue18), (int)(recoveredValue20), (int)(recoveredValue23), (float)(arg3));
            return;
         } else {
            int recoveredValue27 = recoveredValue25;
            this.spr_u2326__u251F_((int)(recoveredValue18), (int)(recoveredValue27), (int)(recoveredValue23), (float)(arg3));
            return;
         }
      } else {
         int recoveredValue28 = recoveredValue15;
         int recoveredValue29 = (arg0 + recoveredValue6);
         int recoveredValue30 = recoveredValue29;
         int recoveredValue31 = (arg1 + recoveredValue8);
         int recoveredValue32 = recoveredValue31;
         int recoveredValue33 = (recoveredValue30 + recoveredValue32);
         int recoveredValue34 = (recoveredValue33 + recoveredValue28);
         int recoveredValue35 = recoveredValue34;
         int recoveredValue36 = (recoveredValue32 * 2);
         int recoveredValue37 = recoveredValue36;
         int recoveredValue38 = (recoveredValue36 + recoveredValue30);
         if (recoveredValue38 > recoveredValue35) {
            this.spr_u2326__u251F_((int)(recoveredValue30), (int)(recoveredValue32), (int)(recoveredValue35), (float)(arg3));
            return;
         } else {
            int recoveredValue39 = recoveredValue37;
            this.spr_u2326__u251F_((int)(recoveredValue30), (int)(recoveredValue39), (int)(recoveredValue35), (float)(arg3));
            return;
         }
      }
   }
}
