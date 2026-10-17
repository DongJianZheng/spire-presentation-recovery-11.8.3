package com.spire.presentation.packages;

import java.io.IOException;
import java.io.InputStream;

public class sprzgk implements sprgj {
   public final java.lang.Object[] spr_u201D_;
   public final sprpmk spr_u2031_;

   public sprzgk(sprpmk sprpmk, Object[] aobject) {
      this.spr_u2031_ = sprpmk;
      this.spr_u201D_ = aobject;
   }

   @Override
   public void spr_u2582__u2013_/* $VF was: spr▂– */(sprsh sprsh, sprfhh sprfhh, InputStream inputstream) throws IOException {
      if (sprfhh.spr_u322C__u20DD__uFEFF__u2014_/* $VF was: spr㈬⃝﻿— */().contains(sprueaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("h<y `/h8`#gcy'j?1"))) {
         sprrzm sprrzmx = new sprrzm(inputstream);
         this.spr_u201D_[0] = sprcom.spr_u2531__u201C_/* $VF was: spr┱“ */(sprrzmx.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */());
         if (sprrzmx.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */() != null) {
            throw new sprkfk(sprugb.spr_u2156__u201C_/* $VF was: spr⅖“ */("[>k(~5m$k4.\u0011]\u001e?pa2d5m$.1h$k\". |9x1z5.;k).9`6a"));
         }
      } else if (sprfhh.spr_u322C__u20DD__uFEFF__u2014_/* $VF was: spr㈬⃝﻿— */().contains(sprueaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("-y<e%j-}%f\"&<b/z{$!`!l"))) {
         sprrzm sprrzm = new sprrzm(inputstream);

         try {
            boolean flag = true;
            this.spr_u201D_[1] = new sprbpl(sprlvm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprrzm.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */()));
         } catch (spritl spritl) {
            throw new IOException(spritl.getMessage());
         }

         if (sprrzm.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */() != null) {
            throw new sprkfk(sprugb.spr_u2156__u201C_/* $VF was: spr⅖“ */("[>k(~5m$k4.\u0011]\u001e?pa2d5m$.1h$k\".\"k1j9`7.3k\"z9h9m1z5}"));
         }
      }
   }

   @Override
   public spril spr_u2122__u2013_/* $VF was: spr™– */(sprsh sprsh, sprfhh sprfhh) {
      return sprygh.spr_u2031_;
   }
}
