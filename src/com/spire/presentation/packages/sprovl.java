package com.spire.presentation.packages;

import java.io.ByteArrayInputStream;
import java.io.IOException;

public class sprovl {
   private sprlvm spr_u201D_;
   private sprnnm spr_u2031_;

   public sprhql spr_u2556__u244A_/* $VF was: spr╖⑊ */(sprxg sprxg) throws sprlyl {
      try {
         sprnum sprnum = this.spr_u2031_.spr_u233E__u222B_/* $VF was: spr⌾∫ */();
         sprfj sprfj = sprxg.spr_u2013__u00AC_/* $VF was: spr–¬ */(sprnum.spr_u252A__u21A1_/* $VF was: spr┪↡ */());
         ByteArrayInputStream bytearrayinputstream = new ByteArrayInputStream(sprnum.spr_u2586__u222B_/* $VF was: spr▆∫ */().spr_u222D__u21C6_/* $VF was: spr∭⇆ */());
         return new sprhql(sprnum.spr_u322C__u20DD__uFEFF__u2014_/* $VF was: spr㈬⃝﻿— */(), sprfj.spr_u2508_/* $VF was: spr┈ */(bytearrayinputstream));
      } catch (Exception exception) {
         throw new sprlyl(
            new StringBuilder()
               .insert(0, sprrqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("N\u000fZ\u0003W\u0004\u001b\u0015TAX\u0013^\u0000O\u0004\u001b\u0012O\u0013^\u0000V[\u001b"))
               .append(exception.getMessage())
               .toString(),
            exception
         );
      }
   }

   public sprlvm spr_u2509__u201D_/* $VF was: spr┉” */() {
      return this.spr_u201D_;
   }

   public byte[] spr_u2586__u246B_/* $VF was: spr▆⑫ */(sprxg sprxg) throws sprlyl {
      try {
         return spreul.spr_u2550__u21A1_/* $VF was: spr═↡ */(this.spr_u2556__u244A_/* $VF was: spr╖⑊ */(sprxg).spr_u232D__u21A0_/* $VF was: spr⌭↠ */());
      } catch (IOException ioexception) {
         throw new sprlyl(
            new StringBuilder()
               .insert(
                  0, sprjze.spr_u2156__u201C_/* $VF was: spr⅖“ */("\fM\u0018A\u0015FYW\u0016\u0003\tB\u000bP\u001c\u0003\u0010M\rF\u000bM\u0018OYP\rQ\u001cB\u0014\u0019Y")
               )
               .append(ioexception.getMessage())
               .toString(),
            ioexception
         );
      }
   }

   public sprovl(sprlvm sprlvm) {
      this.spr_u201D_ = sprlvm;
      this.spr_u2031_ = sprnnm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprlvm.spr_uFE34__uFEFF__u2014_/* $VF was: spr︴﻿— */());
   }
}
