package com.spire.presentation.packages;

import java.io.ByteArrayInputStream;
import java.io.IOException;

public class sprayd {
   private sprbwe spr_u201D_;
   private sprnte spr_u2031_;

   public sprayd(sprnte sprnte) {
      this.spr_u2031_ = sprnte;
      this.spr_u201D_ = sprbwe.spr_u2531__u201C_/* $VF was: spr┱“ */(sprnte.spr_uFE34__uFEFF__u2014_/* $VF was: spr︴﻿— */());
   }

   public sprnte spr_u2509__u201D_/* $VF was: spr┉” */() {
      return this.spr_u2031_;
   }

   public sprhvd spr_u2444__u21A0_/* $VF was: spr⑄↠ */(sprua sprua) throws sprlqd {
      try {
         spreoe spreoe = this.spr_u201D_.spr_u233E__u222B_/* $VF was: spr⌾∫ */();
         sprfa sprfa = sprua.spr_u2446_/* $VF was: spr⑆ */(spreoe.spr_u252A__u21A1_/* $VF was: spr┪↡ */());
         ByteArrayInputStream bytearrayinputstream = new ByteArrayInputStream(spreoe.spr_u2586__u222B_/* $VF was: spr▆∫ */().spr_u222D__u21C6_/* $VF was: spr∭⇆ */());
         return new sprhvd(spreoe.spr_u322C__u20DD__uFEFF__u2014_/* $VF was: spr㈬⃝﻿— */(), sprfa.spr_u2508_/* $VF was: spr┈ */(bytearrayinputstream));
      } catch (Exception exception) {
         throw new sprlqd(
            new StringBuilder().insert(0, sprtoba.spr_u2156__u201C_/* $VF was: spr⅖“ */("!a5m8jt{;/7}1n jt| }1n95t")).append(exception.getMessage()).toString(), exception
         );
      }
   }

   public byte[] spr_u2528__u21A1_/* $VF was: spr┨↡ */(sprua sprua) throws sprlqd {
      try {
         return sprerd.spr_u2550__u21A1_/* $VF was: spr═↡ */(this.spr_u2444__u21A0_/* $VF was: spr⑄↠ */(sprua).spr_u232D__u21A0_/* $VF was: spr⌭↠ */());
      } catch (IOException ioexception) {
         throw new sprlqd(
            new StringBuilder()
               .insert(0, sprpjc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\rK\u0019G\u0014@XQ\u0017\u0005\bD\nV\u001d\u0005\u0011K\f@\nK\u0019IXV\fW\u001dD\u0015\u001fX"))
               .append(ioexception.getMessage())
               .toString(),
            ioexception
         );
      }
   }
}
