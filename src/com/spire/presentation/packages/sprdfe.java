package com.spire.presentation.packages;

import java.util.Enumeration;

/** @deprecated */
public class sprdfe extends sprije implements sprm {
   private sprzje spr_u21AE_;
   private sprlfe spr_u2247_;
   private sprtzd spr_u222D_;

   public sprdfe(sprbne sprbne) {
      super(sprbne);
      Enumeration enumeration;
      this.spr_u222D_ = (sprtzd)(enumeration = sprbne.spr_u2532__u222B_/* $VF was: spr┲∫ */()).nextElement();
      sprbne sprbnex;
      sprdfe sprdfe;
      if ((sprbnex = (sprbne)(enumeration = ((sprbne)enumeration.nextElement()).spr_u2532__u222B_/* $VF was: spr┲∫ */()).nextElement())
         .spr_u2026__u222B_/* $VF was: spr…∫ */(0)
         .equals(spr_u2510_)) {
         sprdfe = this;
         this.spr_u21AE_ = new sprzje(spr_u2510_, sprkee.spr_u2531__u201C_/* $VF was: spr┱“ */(sprbnex.spr_u2026__u222B_/* $VF was: spr…∫ */(1)));
      } else {
         sprdfe = this;
         this.spr_u21AE_ = sprzje.spr_u2531__u201C_/* $VF was: spr┱“ */(sprbnex);
      }

      sprdfe.spr_u2247_ = sprlfe.spr_u2531__u201C_/* $VF was: spr┱“ */(enumeration.nextElement());
   }

   public sprvva spr_u232D__u21C6_/* $VF was: spr⌭⇆ */() {
      sprlre sprlrexx = new sprlre();
      sprlre sprlrex;
      sprlre sprlrexx__local33_14 = sprlrex = new sprlre();
      sprlrexx__local33_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u222D_);
      sprlrex.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u21AE_);
      sprlrexx__local33_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2247_);
      sprlrexx__local33_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprpse(sprlrex));
      return new sprpse(sprlrexx__local33_14);
   }

   @Override
   public sprtzd spr_u2517__u21C6_/* $VF was: spr┗⇆ */() {
      return this.spr_u222D_;
   }

   public sprlfe spr_u258F__u21C7_/* $VF was: spr▏⇇ */() {
      return this.spr_u2247_;
   }

   public sprzje spr_u2540__u21C7_/* $VF was: spr╀⇇ */() {
      return this.spr_u21AE_;
   }
}
