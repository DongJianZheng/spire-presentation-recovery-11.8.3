package com.spire.presentation.packages;

import java.io.IOException;

public class sprxul implements sprtr {
   private sprddm spr_u2026_;
   private sprus spr_u203C_;
   private sprnbm spr_u201D_;
   private sprvhm spr_u2031_;

   @Override
   public void spr_u224C__u00AC_/* $VF was: spr≌¬ */(sprhx sprhx) {
      sprxul sprxulx;
      sprxul sprxulx__local14_14 = sprxulx = (sprxul)sprhx;
      this.spr_u203C_ = sprxulx__local14_14.spr_u203C_;
      this.spr_u2026_ = sprxulx__local14_14.spr_u2026_;
      this.spr_u201D_ = sprxulx__local14_14.spr_u201D_;
      this.spr_u2031_ = sprxulx__local14_14.spr_u2031_;
   }

   public sprxul(sprus sprus) {
      this.spr_u203C_ = sprus;
   }

   @Override
   public sprhx spr_u2030__uFEFF__u2014_/* $VF was: spr‰﻿— */() {
      sprxul sprxul = new sprxul(this.spr_u203C_);
      sprxul.spr_u2026_ = this.spr_u2026_;
      sprxul.spr_u201D_ = this.spr_u201D_;
      sprxul.spr_u2031_ = this.spr_u2031_;
      return sprxul;
   }

   @Override
   public void spr_u2527__u2013_/* $VF was: spr┧– */(sprxwl sprxwl, sprtpl sprtpl) throws spreyl {
      if (this.spr_u201D_ != null && !this.spr_u201D_.equals(sprtpl.spr_u2022_/* $VF was: spr• */())) {
         throw new spreyl(sprgep.spr_u2156__u201C_/* $VF was: spr⅖“ */("/}\u001el\u0005~\u0005{\rl\t8\u0005k\u001fm\t8\bw\tkLv\u0003lLu\rl\u000fpLh\rj\tv\u0018"));
      }

      if (this.spr_u2031_ != null) {
         try {
            sprvhm sprvhm;
            sprtpl sprtplx;
            if (this.spr_u2031_.spr_u250F_/* $VF was: spr┏ */().equals(this.spr_u2026_)) {
               sprvhm = this.spr_u2031_;
               sprtplx = sprtpl;
            } else {
               sprvhm = new sprvhm(this.spr_u2026_, this.spr_u2031_.spr_u2156__u21A0_/* $VF was: spr⅖↠ */());
               sprtplx = sprtpl;
            }

            if (!sprtplx.spr_u233C__u2327_/* $VF was: spr⌼⌧ */(this.spr_u203C_.spr_u252A__u2013_/* $VF was: spr┪– */(sprvhm))) {
               throw new spreyl(spryhs.spr_u2156__u201C_/* $VF was: spr⅖“ */("LJ}[fIfLn[j\u000f|FhAn[z]j\u000fa@{\u000fi@}\u000f\u007fZmCfL/DjV/Fa\u000f\u007fN}Ja["));
            }
         } catch (sprhjg sprhjg) {
            throw new spreyl(
               new StringBuilder()
                  .insert(0, sprgep.spr_u2156__u201C_/* $VF was: spr⅖“ */("9v\rz\u0000}Ll\u00038\u000fj\ty\u0018}Ln\tj\u0005~\u0005}\u001e\"L"))
                  .append(sprhjg.getMessage())
                  .toString(),
               sprhjg
            );
         } catch (sprunl sprunl) {
            throw new spreyl(
               new StringBuilder()
                  .insert(0, spryhs.spr_u2156__u201C_/* $VF was: spr⅖“ */("ZAnMcJ/[`\u000fyNcFkN{J/\\fHaN{Z}J5\u000f"))
                  .append(sprunl.getMessage())
                  .toString(),
               sprunl
            );
         } catch (IOException ioexception) {
            throw new spreyl(
               new StringBuilder()
                  .insert(0, sprgep.spr_u2156__u201C_/* $VF was: spr⅖“ */("M\u0002y\u000et\t8\u0018wLz\u0019q\u0000|Lh\u0019z\u0000q\u000f8\u0007}\u0015\"L"))
                  .append(ioexception.getMessage())
                  .toString(),
               ioexception
            );
         }
      }

      this.spr_u201D_ = sprtpl.spr_u2019__u203B_/* $VF was: spr’※ */();
      this.spr_u2031_ = sprtpl.spr_u2503__u203B_/* $VF was: spr┃※ */();
      if (this.spr_u2026_ != null) {
         if (!this.spr_u2031_.spr_u250F_/* $VF was: spr┏ */().spr_u250F_/* $VF was: spr┏ */().spr_u2327__u222E_/* $VF was: spr⌧∮ */(this.spr_u2026_.spr_u250F_/* $VF was: spr┏ */())) {
            this.spr_u2026_ = this.spr_u2031_.spr_u250F_/* $VF was: spr┏ */();
            return;
         }

         if (!this.spr_u252E__u2476_/* $VF was: spr┮⑶ */(this.spr_u2031_.spr_u250F_/* $VF was: spr┏ */().spr_u25D1_/* $VF was: spr◑ */())) {
            this.spr_u2026_ = this.spr_u2031_.spr_u250F_/* $VF was: spr┏ */();
            return;
         }
      } else {
         this.spr_u2026_ = this.spr_u2031_.spr_u250F_/* $VF was: spr┏ */();
      }
   }

   private boolean spr_u252E__u2476_(com.spire.presentation.packages.sprco arg0) {
      if (arg0 == null) {
         return ((1 & 1) != 0);
      } else {
         boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprfan);
         if ((recoveredValue0 ? 1 : 0) == 0) {
            return ((0 & 1) != 0);
         } else {
            return ((1 & 1) != 0);
         }
      }
   }
}
