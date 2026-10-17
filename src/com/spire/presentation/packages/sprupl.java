package com.spire.presentation.packages;


import com.spire.presentation.packages.sprcql;
import com.spire.presentation.packages.spreyl;
import com.spire.presentation.packages.sprmxl;
import com.spire.presentation.packages.sprtpl;
import com.spire.presentation.packages.sprtr;
import com.spire.presentation.packages.sprwwl;
import com.spire.presentation.packages.sprxwl;
public class sprupl {
   private final sprtpl[] spr_u2031_;

   public sprtpl[] spr_u233B__u2021_/* $VF was: spr⌻‡ */() {
      return this.spr_u2030__u2500_/* $VF was: spr‰─ */(this.spr_u2031_);
   }

   public sprupl(sprtpl[] asprtpl) {
      this.spr_u2031_ = this.spr_u2030__u2500_/* $VF was: spr‰─ */(asprtpl);
   }

   public sprmxl spr_u25A2__u2476_/* $VF was: spr▢⑶ */(sprtr[] asprtr) {
      sprxwl sprxwl = new sprxwl(sprcql.spr_u2557__u2476_/* $VF was: spr╗⑶ */(this.spr_u2031_));
      sprwwl sprwwl = new sprwwl(sprxwl);

      int i;
      int j;
      for (int l = i = 0; l != asprtr.length; l = ++i) {
         for (int k = j = this.spr_u2031_.length - 1; k >= 0; k = --j) {
            try {
               sprxwl.spr_u2542__u21A0_/* $VF was: spr╂↠ */(j == 0);
               asprtr[i].spr_u2527__u2013_/* $VF was: spr┧– */(sprxwl, this.spr_u2031_[j]);
            } catch (spreyl spreyl) {
               sprwwl.spr_u2543__u2476_/* $VF was: spr╃⑶ */(j, i, spreyl);
            }
         }
      }

      return sprwwl.spr_u2535__u2013_/* $VF was: spr┵– */();
   }

   public int spr_u2026__u21A0_/* $VF was: spr…↠ */() {
      return this.spr_u2031_.length;
   }

   public sprmxl spr_u222F__u2476_/* $VF was: spr∯⑶ */(sprtr[] asprtr) {
      sprxwl sprxwl = new sprxwl(sprcql.spr_u2557__u2476_/* $VF was: spr╗⑶ */(this.spr_u2031_));

      int i;
      int j;
      for (int l = i = 0; l != asprtr.length; l = ++i) {
         for (int k = j = this.spr_u2031_.length - 1; k >= 0; k = --j) {
            try {
               sprxwl.spr_u2542__u21A0_/* $VF was: spr╂↠ */(j == 0);
               asprtr[i].spr_u2527__u2013_/* $VF was: spr┧– */(sprxwl, this.spr_u2031_[j]);
            } catch (spreyl spreyl) {
               return new sprmxl(sprxwl, j, i, spreyl);
            }
         }
      }

      return new sprmxl(sprxwl);
   }

   private /* synthetic */ sprtpl[] spr_u2030__u2500_(sprtpl[] arg0) {
        sprtpl[] sprtplArray = new sprtpl[arg0.length];
        System.arraycopy(arg0, 0, sprtplArray, 0, sprtplArray.length);
        return sprtplArray;
    }
}
