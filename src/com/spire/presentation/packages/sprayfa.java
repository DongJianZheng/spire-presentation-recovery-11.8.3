package com.spire.presentation.packages;

import java.util.HashMap;

public abstract class sprayfa {
   private static HashMap<Class, sprayfa> spr_u201D_ = new HashMap<>();
   private static sprayfa spr_u2031_ = new sproyfa(null);

   public static sprayfa spr_u2508__u2042__uFEFF__u2014_/* $VF was: spr┈⁂﻿— */(Class oclass) {
      sprayfa sprayfa;
      return (sprayfa = spr_u201D_.get(oclass)) == null ? spr_u2031_ : sprayfa;
   }

   static {
      spr_u201D_.put(byte.class, new sprbega(null));
      spr_u201D_.put(short.class, new sprdcga(null));
      spr_u201D_.put(int.class, new sprkbga(null));
      spr_u201D_.put(long.class, new sprsfga(null));
      spr_u201D_.put(char.class, new sprqfga(null));
      spr_u201D_.put(float.class, new spriwfa(null));
      spr_u201D_.put(double.class, new sprpzfa(null));
      spr_u201D_.put(boolean.class, new sprvzfa(null));
   }

   public static sprayfa spr_u2506__u2042__uFEFF__u2014_/* $VF was: spr┆⁂﻿— */() {
      return spr_u2031_;
   }

   public abstract void spr_u2512__u2042__uFEFF__u2014_/* $VF was: spr┒⁂﻿— */(Object object, int i, Object object1);

   public abstract int spr_u252A__u2042__uFEFF__u2014_/* $VF was: spr┪⁂﻿— */(Object object);

   public abstract Object spr_u25A0__u2042__uFEFF__u2014_/* $VF was: spr■⁂﻿— */(Object object, int i);
}
