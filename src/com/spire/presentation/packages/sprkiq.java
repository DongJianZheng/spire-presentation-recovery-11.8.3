package com.spire.presentation.packages;

import java.util.Iterator;
import java.util.Map.Entry;

public abstract class sprkiq {
   private final Class<? extends Number> spr_u203C_;
   private final Class<?> spr_u201D_;
   public final sprkaja spr_u2031_;

   public sprkiq(Class<?> oclass, Class<? extends Number> oclass1) {
      this.spr_u201D_ = oclass;
      this.spr_u203C_ = oclass1;
      this.spr_u2031_ = new sprkaja();
   }

   public final void spr_u232B__u252F_/* $VF was: spr⌫┯ */(String s, long i) {
      this.spr_u2031_.put(i, s);
   }

   public final Class<?> spr_u253A__u252F_/* $VF was: spr┺┯ */() {
      return this.spr_u201D_;
   }

   public abstract String spr_u2532__u2515_/* $VF was: spr┲┕ */(long i);

   public final Class<? extends Number> spr_u25A5__u252F_/* $VF was: spr▥┯ */() {
      return this.spr_u203C_;
   }

   public final long spr_u2156__u252F_/* $VF was: spr⅖┯ */(String s, boolean i) {
      Iterator iterator = this.spr_u2031_.entrySet().iterator();

      while (iterator.hasNext()) {
         Entry entry;
         if (sprraia.spr_u322C__u20DD__u21C6__uFEFF__u2014_/* $VF was: spr㈬⃝⇆﻿— */((String)(entry = (Entry)iterator.next()).getValue(), s, (boolean)i) == 0) {
            return (Long)entry.getKey();
         }
      }

      throw new sprquha(sprqvn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\p\u007f`kfzpj5xtb`k5)n>h)5yt}5`zz5hz{{j;"), s);
   }
}
