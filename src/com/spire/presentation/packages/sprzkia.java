package com.spire.presentation.packages;

import java.util.LinkedHashMap;

public final class sprzkia {
   private static final LinkedHashMap<Class, sprvfia> spr_u2031_ = new LinkedHashMap<>();

   private static boolean spr_u3180__u222F__uFEFF__u2014_(Class<?> type, sprtnca<sprvfia> result) {
      if (!spr_u2031_.containsKey(type)) return false;
      result.spr_u2031_ = spr_u2031_.get(type);
      return true;
   }

   private static void spr_u2557__u222F__uFEFF__u2014_(Class<?> type, sprvfia value) {
      if (!spr_u2031_.containsKey(type)) spr_u2031_.put(type, value);
   }

   public static sprvfia spr_u258F__u2157_/* $VF was: spr▏⅗ */(Class<?> oclass) {
      if (oclass == null) {
         throw new sprkyja(
            sprukq.spr_u2156__u201C_/* $VF was: spr⅖“ */("DxIZVH"),
            sprpwk.spr_u2156__u201C_/* $VF was: spr⅖“ */(">[\u001cD\u000e\u0017\u000e_\u0012B\u0011S]U\u0018\u0017\u0013X\t\u0017\u0013B\u0011[")
         );
      }

      sprvfia sprvfia = null;
      sprtnca sprtnca = new sprtnca<>(sprvfia);
      boolean flag = spr_u3180__u222F__uFEFF__u2014_/* $VF was: sprㆀ∯﻿— */(oclass, sprtnca);
      sprvfia = (sprvfia)sprtnca.spr_u2031_;
      if (!flag) {
         sprvfia = new sprclia(oclass);
         spr_u2557__u222F__uFEFF__u2014_/* $VF was: spr╗∯﻿— */(oclass, sprvfia);
      }

      return sprvfia;
   }
}
