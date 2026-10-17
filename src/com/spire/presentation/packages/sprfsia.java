package com.spire.presentation.packages;

import java.util.Iterator;

public class sprfsia {
   private static final int spr_u201D_ = 2;
   private spralq spr_u2031_ = new spralq(sprjzja.spr_u25A6__u2446__uFEFF__u2014_/* $VF was: spr▦⑆﻿— */(), sprvgka.spr_u25A6__u2446__uFEFF__u2014_/* $VF was: spr▦⑆﻿— */());

   public void spr_u252A__u00A9_/* $VF was: spr┪© */(String s) {
      this.spr_u2031_.spr_u2527__u00AC_/* $VF was: spr┧¬ */(s);
   }

   public long spr_u203B__u2326__uFEFF__u2014_/* $VF was: spr※⌦﻿— */(String s) {
      Object object;
      if ((object = this.spr_u2031_.spr_u2447__u00A9_/* $VF was: spr⑇© */(s)) == null) {
         object = this.spr_u2031_.spr_u2447__u00A9_/* $VF was: spr⑇© */("*");
      }

      return object == null ? spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(2, 9) : spresca.spr_u2517__u2158_/* $VF was: spr┗⅘ */(object, long.class);
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      this.spr_u2031_.clear();
   }

   public void spr_u2533__u2444_/* $VF was: spr┳⑄ */(String s, String s1) {
      if (s1 == null || "".equals(s1)) {
         s1 = sprzjh.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015");
      }

      this.spr_u2031_.spr_u257A__u00AC_/* $VF was: spr╺¬ */(s, spresca.spr_u2243__u2158_/* $VF was: spr≃⅘ */(sprhjha.spr_u251E__u2512_/* $VF was: spr┞┒ */(s1)));
   }

   public sprfsia(Object object) {
      if (object != null && spresca.spr_u2533__u2157_/* $VF was: spr┳⅗ */(object, sprfsia.class)) {
         sprfsia sprfsia;
         Iterator iterator;
         Iterator iterator1 = iterator = (sprfsia = (sprfsia)object).spr_u2031_.spr_u257C__u00AC_/* $VF was: spr╼¬ */().iterator();

         while (iterator1.hasNext()) {
            String s = (String)iterator.next();
            iterator1 = iterator;
            this.spr_u2031_.spr_u257A__u00AC_/* $VF was: spr╺¬ */(s, sprfsia.spr_u2031_.spr_u2447__u00A9_/* $VF was: spr⑇© */(s));
         }
      }
   }

   public spralq spr_u2534__u00AE_/* $VF was: spr┴® */() {
      return this.spr_u2031_;
   }

   public void spr_u257C__u2521_/* $VF was: spr╼┡ */(String s, int i) {
      this.spr_u2031_.spr_u257A__u00AC_/* $VF was: spr╺¬ */(s, spresca.spr_u2243__u2158_/* $VF was: spr≃⅘ */((long)i));
   }
}
