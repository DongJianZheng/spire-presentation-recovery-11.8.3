package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public final class sprlnaa {
   private static sprvrx<sprlnaa> spr_u2019_ = new sprvrx<>();
   private String spr_u00B6_;
   private static int spr_u201C_ = 0;
   public int spr_u2018_;
   private String spr_u2020_;
   private sprlnaa(String namespace, int value, String name) {
      this.spr_u00B6_ = name;
      this.spr_u2020_ = namespace;
      spr_u201C_++;
      this.spr_u201D_ = value;
      this.spr_u2018_ = spr_u201C_;
   }

   public static sprlnaa spr_u2026_ = new sprlnaa(sprtyba.spr_u2156__u201C_/* $VF was: spr⅖“ */("!\u0011$\t"), 2, sprqzx.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004\u0001\u0001\u0019"));
   public static sprlnaa spr_u203C_ = new sprlnaa(sprqzx.spr_u2156__u201C_/* $VF was: spr⅖“ */("-!9"), 0, "xml");
   private int spr_u201D_;
   public static sprlnaa spr_u2031_ = new sprlnaa(
      sprtyba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001d!\u0011$\t"), 1, sprqzx.spr_u2156__u201C_/* $VF was: spr⅖“ */("\r\u0004\u0001\u0001\u0019")
   );

   @Override
   public String toString() {
      return this.spr_u2020_;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u00B6_;
   }

   public int spr_u244A__u250E_/* $VF was: spr⑊┎ */() {
      return this.spr_u201D_;
   }

   public static sprvrx<sprlnaa> spr_u2588__u250E_/* $VF was: spr█┎ */() {
      return spr_u2019_;
   }

   public static sprlnaa spr_u215A__u2511_/* $VF was: spr⅚┑ */(String s) {
      Iterator iterator = spr_u2019_.iterator();

      while (iterator.hasNext()) {
         sprlnaa a;
         if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */((a = (sprlnaa)iterator.next()).spr_u2020_, s)) {
            return a;
         }
      }

      throw new IllegalArgumentException(s);
   }

   static {
      spr_u2019_.add(spr_u203C_);
      spr_u2019_.add(spr_u2031_);
      spr_u2019_.add(spr_u2026_);
   }
}
