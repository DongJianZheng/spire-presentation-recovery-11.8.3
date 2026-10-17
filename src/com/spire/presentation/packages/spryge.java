package com.spire.presentation.packages;

import com.spire.presentation.TextHighLightingOptions;

public class spryge extends sprkra {
   public sprere spr_u2026_;
   public spruhe spr_u203C_;
   public sprooe spr_u201D_ = new sprooe(0L);
   public sprdce spr_u2031_;

   public spryge(spruhe spruhe, sprdce sprdce, sprere sprere) {
      this.spr_u2026_ = null;
      this.spr_u203C_ = spruhe;
      this.spr_u2031_ = sprdce;
      this.spr_u2026_ = sprere;
      if (spruhe == null || this.spr_u201D_ == null || this.spr_u2031_ == null) {
         throw new IllegalArgumentException(
            sprffb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010_*\u0010?\\2\u00103Q0T?D1B'\u00108Y;\\:C~C;D~Y0\u0010\u001dU,D7V7S?D7_0b;A+U-D\u0017^8_~W;^;B?D1Bp")
         );
      }
   }

   public spruhe spr_u2019__u203B_/* $VF was: spr’※ */() {
      return this.spr_u203C_;
   }

   public sprdce spr_u2503__u203B_/* $VF was: spr┃※ */() {
      return this.spr_u2031_;
   }

   /** @deprecated */
   public spryge(sprbne sprbne) {
      this.spr_u2026_ = null;
      this.spr_u201D_ = (sprooe)sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(0);
      this.spr_u203C_ = spruhe.spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(1));
      this.spr_u2031_ = sprdce.spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(2));
      if (sprbne.spr_u2339_/* $VF was: spr⌹ */() > 3) {
         sprhse sprhse = (sprhse)sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(3);
         this.spr_u2026_ = sprere.spr_u2516__u201C_/* $VF was: spr┖“ */(sprhse, false);
      }

      if (this.spr_u203C_ == null || this.spr_u201D_ == null || this.spr_u2031_ == null) {
         throw new IllegalArgumentException(
            TextHighLightingOptions.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               ")\b\u0013G\u0006\u000b\u000bG\n\u0006\t\u0003\u0006\u0013\b\u0015\u001eG\u0001\u000e\u0002\u000b\u0003\u0014G\u0014\u0002\u0013G\u000e\tG$\u0002\u0015\u0013\u000e\u0001\u000e\u0004\u0006\u0013\u000e\b\t5\u0002\u0016\u0012\u0002\u0014\u0013.\t\u0001\bG\u0000\u0002\t\u0002\u0015\u0006\u0013\b\u0015I"
            )
         );
      }
   }

   public sprooe spr_u201D_/* $VF was: spr” */() {
      return this.spr_u201D_;
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlrex;
      sprlre sprlrex__local58_14 = sprlrex = new sprlre();
      sprlrex__local58_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u201D_);
      sprlrex__local58_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u203C_);
      sprlrex__local58_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2031_);
      if (this.spr_u2026_ != null) {
         sprlrex__local58_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprhse(false, 0, this.spr_u2026_));
      }

      return new sprpse(sprlrex__local58_14);
   }

   public sprere spr_u2042_/* $VF was: spr⁂ */() {
      return this.spr_u2026_;
   }

   /** @deprecated */
   public spryge(spruib spruib, sprdce sprdce, sprere sprere) {
      this.spr_u2026_ = null;
      this.spr_u203C_ = spruhe.spr_u2531__u201C_/* $VF was: spr┱“ */(spruib.spr_u201C_/* $VF was: spr“ */());
      this.spr_u2031_ = sprdce;
      this.spr_u2026_ = sprere;
      if (spruib == null || this.spr_u201D_ == null || this.spr_u2031_ == null) {
         throw new IllegalArgumentException(
            sprffb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010_*\u0010?\\2\u00103Q0T?D1B'\u00108Y;\\:C~C;D~Y0\u0010\u001dU,D7V7S?D7_0b;A+U-D\u0017^8_~W;^;B?D1Bp")
         );
      }
   }

   public static spryge spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof spryge) {
         return (spryge)object;
      } else {
         return object != null ? new spryge(sprbne.spr_u2531__u201C_/* $VF was: spr┱“ */(object)) : null;
      }
   }
}
