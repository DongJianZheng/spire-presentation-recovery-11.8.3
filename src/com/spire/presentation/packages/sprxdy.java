package com.spire.presentation.packages;

public class sprxdy extends sprwmx implements sprzha {
   private long spr_u203C_;
   private spreny spr_u201D_;
   public static final int spr_u2031_ = 12052;

   @Override
   public void spr_u00B6__u2122_/* $VF was: spr¶™ */(long i) {
      this.spr_u203C_ = i;
   }

   @Override
   public void spr_u232C__u2585_/* $VF was: spr⌬▅ */(sprfgja sprfgja) throws Exception {
      this.spr_u201D_.spr_u232C__u2585_/* $VF was: spr⌬▅ */(sprfgja);
   }

   public sprxdy() {
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2585__u06E9_/* $VF was: spr▅۩ */(12052);
   }

   @Override
   public void spr_u2590__u2584_/* $VF was: spr▐▄ */(sprujo sprujo) throws Exception {
      this.spr_u201D_ = spreny.spr_u2523__u2588_/* $VF was: spr┣█ */(sprujo.spr_u251A__u250B_/* $VF was: spr┚┋ */());
   }

   @Override
   public long spr_u2595__u00A9_/* $VF was: spr▕© */() {
      return this.spr_u203C_;
   }

   public sprxdy(String s) {
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2585__u06E9_/* $VF was: spr▅۩ */(12052);
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u244A__u2544_/* $VF was: spr⑊╄ */((short)0);
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2042__u258F_/* $VF was: spr⁂▏ */((byte)15);
      this.spr_u201D_ = new spreny(s);
   }

   public spreny spr_u2503__u2589_/* $VF was: spr┃▉ */() {
      return this.spr_u201D_;
   }

   public static sprxdy spr_u2523__u2588_/* $VF was: spr┣█ */(spreen spreen) throws Exception {
      spramja.spr_u251F__u233E__uFEFF__u2014_/* $VF was: spr┟⌾﻿— */(spreen != null);
      sprxdy a;
      spramja.spr_u251F__u233E__uFEFF__u2014_/* $VF was: spr┟⌾﻿— */(
         (a = (sprxdy)sprryx.spr_u2500__u2587_/* $VF was: spr─▇ */(new sprujo(spreen), null)).spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u201D_/* $VF was: spr” */() == 15
      );
      spramja.spr_u251F__u233E__uFEFF__u2014_/* $VF was: spr┟⌾﻿— */(a.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u232C__u2527_/* $VF was: spr⌬┧ */() == 0);
      spramja.spr_u251F__u233E__uFEFF__u2014_/* $VF was: spr┟⌾﻿— */((a.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2583_/* $VF was: spr▃ */() & 65535) == 12052);
      return a;
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return this.spr_u201D_.spr_u222B__u2518_/* $VF was: spr∫┘ */();
   }
}
