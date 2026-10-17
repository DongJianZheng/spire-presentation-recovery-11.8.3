package com.spire.presentation.packages;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class sprjwl implements spret {
   public static final Map spr_u201D_ = new HashMap();
   public static final Set spr_u2031_ = new HashSet();

   static {
      spr_u2031_.add(sprdl.spr_u2518_);
      spr_u2031_.add(sprdl.spr_u2243_);
      spr_u2031_.add(sprdl.spr_u2514_);
      spr_u2031_.add(sprdl.spr_u2538_);
      spr_u2031_.add(sprgt.spr_u201D_);
      spr_u2031_.add(sprgt.spr_u201C_);
      spr_u2031_.add(sprgt.spr_u00A9_);
      spr_u2031_.add(sprgt.spr_u2031_);
      spr_u2031_.add(spris.spr_u00A9_);
      spr_u2031_.add(spris.spr_u232C_);
      spr_u2031_.add(spris.spr_u00B6_);
      spr_u201D_.put(sprqo.spr_uFE3B_, new sprddm(sprqo.spr_u00AE_, sprpen.spr_u2031_));
      spr_u201D_.put(sprdt.spr_u2026_, new sprddm(sprdt.spr_uFE3B_, sprpen.spr_u2031_));
      spr_u201D_.put(sprdt.spr_u2122_, new sprddm(sprdt.spr_u2018_, sprpen.spr_u2031_));
   }

   @Override
   public sprddm spr_u201C__u00AC_/* $VF was: spr“¬ */(sprddm sprddm) {
      if (spr_u2031_.contains(sprddm.spr_u250F_/* $VF was: spr┏ */())) {
         return new sprddm(sprdl.spr_u252A_, sprpen.spr_u2031_);
      } else {
         return spr_u201D_.containsKey(sprddm.spr_u250F_/* $VF was: spr┏ */()) ? (sprddm)spr_u201D_.get(sprddm.spr_u250F_/* $VF was: spr┏ */()) : sprddm;
      }
   }
}
