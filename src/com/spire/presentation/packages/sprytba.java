package com.spire.presentation.packages;

import com.spire.presentation.DocumentEditException;
import java.lang.reflect.InvocationTargetException;

public class sprytba extends sprmqba {
   public String spr_u201C_;
   public sprmcca spr_u2018_;
   public sprhfr spr_u2020_;
   public sprlzba spr_u2026_;
   public sprzmba spr_u203C_;
   public static final String spr_u201D_ = "valAx";
   public sprxpba spr_u2031_;

   public void spr_u250E__u3027_/* $VF was: spr┎〧 */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      sprhfr = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("axis", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      this.spr_u222E__u3020_/* $VF was: spr∮〠 */(sprhfr);
      if (this.spr_uFE3B_ != null) {
         sprhfr sprhfrx = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("valScaling", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
         this.spr_uFE3B_.spr_u2590__u3020_/* $VF was: spr▐〠 */(sprhfrx);
      }

      if (this.spr_u201C_ != null) {
         sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */(sprlik.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f5\u0013/\t"), sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */())
            .spr_uFE3C__u253B_/* $VF was: spr︼┻ */(sprqqy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018t\u0004n"), this.spr_u201C_);
      }
   }

   public void spr_u244A__u3020_/* $VF was: spr⑊〠 */(sprhfr sprhfr) throws DocumentEditException {
      this.spr_u215F__u3020_/* $VF was: spr⅟〠 */(sprhfr);
      sprhfr sprhfrx;
      if ((sprhfrx = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("valScaling", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */())) != null) {
         this.spr_uFE3B_ = new sprwlba();
         this.spr_uFE3B_.spr_u233C__u3027_/* $VF was: spr⌼〧 */(sprhfrx);
      }

      if ((sprhfrx = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(sprlik.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f5\u0013/\t"), sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */())) != null) {
         this.spr_u201C_ = sprhfrx.spr_u251B__u253B_/* $VF was: spr┛┻ */(sprqqy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018t\u0004n"));
      }
   }

   @Override
   public void spr_u203B__u253A_/* $VF was: spr※┺ */(sprhfr sprhfr) throws IllegalAccessException, InvocationTargetException, InstantiationException {
      sprhfr = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("valAx", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      this.spr_u2046__u3027_/* $VF was: spr⁆〧 */(sprhfr);
      if (this.spr_u2026_ != null) {
         this.spr_u2026_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }

      if (this.spr_u203C_ != null) {
         this.spr_u203C_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }

      if (this.spr_u2031_ != null) {
         this.spr_u2031_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }

      if (this.spr_u2018_ != null) {
         this.spr_u2018_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }

      if (this.spr_u2020_ != null) {
         sprhfr.spr_u2554__u253B_/* $VF was: spr╔┻ */(this.spr_u2020_);
      }
   }

   @Override
   public void spr_u2527__u2539_/* $VF was: spr┧┹ */(sprhfr sprhfr) {
      this.spr_u2516__u3020_/* $VF was: spr┖〠 */(sprhfr);
      if (sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(sprlzba.spr_u2031_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()) != null) {
         this.spr_u2026_ = new sprlzba();
         this.spr_u2026_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
      }

      sprytba sprytba;
      label31: {
         label30:
         if (sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(sprmcca.spr_u2026_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()) != null) {
            this.spr_u2018_ = new sprmcca();

            try {
               this.spr_u2018_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
            } catch (DocumentEditException documenteditexception) {
               documenteditexception.printStackTrace();
               break label30;
            }

            sprytba = this;
            break label31;
         }

         sprytba = this;
      }

      sprytba.spr_u2020_ = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("extLst", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      if (sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(sprzmba.spr_u2031_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()) != null) {
         this.spr_u203C_ = new sprzmba();
         this.spr_u203C_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
      }

      if (sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(sprxpba.spr_u2031_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()) != null) {
         this.spr_u2031_ = new sprxpba();
         this.spr_u2031_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
      }
   }
}
