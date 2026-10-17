package com.spire.presentation.packages;

public class sprjzea implements sprwfa {
   private final sprhba spr_u2026_;
   private final sprcrfa spr_u203C_ = new sprcrfa();
   private sprofea spr_u201D_;
   private final sprqgfa spr_u2031_;

   public sprjzea(sprcrfa sprcrfa, sprqgfa sprqgfa, sprhba sprhba) {
      sprcrfa.spr_u258E__u201C__uFEFF__u2014_/* $VF was: spr▎“﻿— */(this.spr_u203C_);
      this.spr_u2031_ = sprqgfa;
      this.spr_u2026_ = sprhba;
   }

   @Override
   public void spr_u2527__u2018_/* $VF was: spr┧‘ */(sprcrfa sprcrfa, byte[] abyte, sprkrfa sprkrfa, sprkrfa sprkrfa2) {
      int[] aint = sprqgfa.spr_u2247__u2026__uFEFF__u2014_/* $VF was: spr≇…﻿— */(this.spr_u2031_).spr_u2557__u2019_/* $VF was: spr╗’ */();
      sprwifa sprwifa;
      int i;
      if (sprqgfa.spr_u25A4__u2026__uFEFF__u2014_/* $VF was: spr▤…﻿— */(this.spr_u2031_) != null
         && (sprwifa = sprqgfa.spr_u25A4__u2026__uFEFF__u2014_/* $VF was: spr▤…﻿— */(this.spr_u2031_).spr_u2533__u2026__uFEFF__u2014_/* $VF was: spr┳…﻿— */()) != null
         && sprwifa.spr_u2524__u2122__uFEFF__u2014_/* $VF was: spr┤™﻿— */()
         && (i = spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(sprwifa.spr_u06E9__u00A9__uFEFF__u2014_/* $VF was: spr۩©﻿— */(), 6)) >= 0
         && i < aint.length) {
         aint[i] &= 16777215;
      }

      sprrefa sprrefa = new sprrefa(abyte, sprcrfa.spr_u215C__u2530_/* $VF was: spr⅜┰ */(), aint, this.spr_u2026_);
      sprztfa.spr_u2528__u2019__uFEFF__u2014_/* $VF was: spr┨’﻿— */(this.spr_u203C_.spr_u215C__u2530_/* $VF was: spr⅜┰ */(), sprrefa);
   }

   @Override
   public void spr_u2026__u2019_/* $VF was: spr…’ */(sprcrfa sprcrfa, byte[] abyte, sprkrfa sprkrfa, sprkrfa sprkrfa2, sprofea sprofea) {
      throw new sprrdia();
   }
}
