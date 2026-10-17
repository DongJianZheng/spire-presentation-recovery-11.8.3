package com.spire.presentation.packages;

public class sprype extends sprkra {
   private sprooe spr_u2020_;
   private sprxue spr_u2026_;
   private spruve spr_u203C_;
   private sprbne spr_u201D_;
   private sprije spr_u2031_;

   public sprxue spr_u2578__u222B_/* $VF was: spr╸∫ */() {
      return this.spr_u2026_;
   }

   public static sprype spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof sprype) {
         return (sprype)object;
      } else {
         return object != null ? new sprype(sprbne.spr_u2531__u201C_/* $VF was: spr┱“ */(object)) : null;
      }
   }

   public sprbne spr_u322C__u20DD__u222B_/* $VF was: spr㈬⃝∫ */() {
      return this.spr_u201D_;
   }

   public spruve spr_u3004__u222B_/* $VF was: spr〄∫ */() {
      return this.spr_u203C_;
   }

   public sprooe spr_u201D_/* $VF was: spr” */() {
      return this.spr_u2020_;
   }

   /** @deprecated */
   public sprype(sprbne sprbne) {
      int i = 0;
      this.spr_u2020_ = (sprooe)sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(0);
      spryte spryte = (spryte)sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(++i);
      i++;
      this.spr_u203C_ = spruve.spr_u2516__u201C_/* $VF was: spr┖“ */(spryte, true);
      if (sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(i) instanceof spryte) {
         spryte = (spryte)sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(i);
         i++;
         this.spr_u2026_ = sprxue.spr_u2516__u201C_/* $VF was: spr┖“ */(spryte, true);
      }

      this.spr_u2031_ = sprije.spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(i));
      this.spr_u201D_ = (sprbne)sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(++i);
      i++;
   }

   public sprype(spruve spruve, sprxue sprxue, sprije sprije, sprbne sprbne) {
      this.spr_u2020_ = new sprooe(3L);
      this.spr_u203C_ = spruve;
      this.spr_u2026_ = sprxue;
      this.spr_u2031_ = sprije;
      this.spr_u201D_ = sprbne;
   }

   public static sprype spr_u2516__u201C_/* $VF was: spr┖“ */(spryte spryte, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne.spr_u2516__u201C_/* $VF was: spr┖“ */(spryte, (boolean)i));
   }

   public sprije spr_u2586__u21A0_/* $VF was: spr▆↠ */() {
      return this.spr_u2031_;
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlrex;
      sprlre sprlrex__local71_14 = sprlrex = new sprlre();
      sprlrex__local71_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2020_);
      sprlrex__local71_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprhse(true, 0, this.spr_u203C_));
      if (this.spr_u2026_ != null) {
         sprlrex__local71_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprhse(true, 1, this.spr_u2026_));
      }

      sprlrex__local71_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2031_);
      sprlrex__local71_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u201D_);
      return new sprpse(sprlrex__local71_14);
   }
}
