package com.spire.presentation.packages;

import java.io.IOException;

public class spraaf {
   private final sprqkm spr_u2031_;

   public void spr_u203B__u222C_/* $VF was: spr※∬ */(sprjj sprjj) throws sprlyl {
      if (this.spr_u2031_ != null && this.spr_u2031_.spr_u252A__u222B_/* $VF was: spr┪∫ */()) {
         try {
            sprjj.spr_u233C_/* $VF was: spr⌼ */().write(this.spr_u2031_.spr_u2339__u201C_/* $VF was: spr⌹“ */("DER"));
         } catch (IOException ioexception) {
            throw new sprlyl(
               new StringBuilder()
                  .insert(
                     0,
                     sprckz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "\u0019R\r^\u0000YLH\u0003\u001c\u0005R\u0005H\u0005]\u0000U\u001fYL_\rP\u000fI\u0000]\u0018S\u001e\u001c\nN\u0003QLQ\tH\rx\rH\r\u0006L"
                     )
                  )
                  .append(ioexception.getMessage())
                  .toString(),
               ioexception
            );
         }
      }
   }

   public sprypm spr_u2159__u201D_/* $VF was: spr⅙” */() {
      return this.spr_u2031_ != null ? this.spr_u2031_.spr_u2159__u201D_/* $VF was: spr⅙” */() : null;
   }

   public spraaf(sprqkm sprqkm) {
      this.spr_u2031_ = sprqkm;
   }

   public String spr_u257F__u201D_/* $VF was: spr╿” */() {
      return this.spr_u2031_ != null ? this.spr_u2021__u222E_/* $VF was: spr‡∮ */(this.spr_u2031_.spr_u322F__u20E0__u2500_/* $VF was: spr㈯⃠─ */()) : null;
   }

   public String spr_u2509__u2021_/* $VF was: spr┉‡ */() {
      return this.spr_u2031_ != null ? this.spr_u2021__u222E_/* $VF was: spr‡∮ */(this.spr_u2031_.spr_u00AC__u2501_/* $VF was: spr¬━ */()) : null;
   }

   private String spr_u2021__u222E_(sprml arg0) {
      return arg0 != null ? arg0.toString() : null;
   }
}
