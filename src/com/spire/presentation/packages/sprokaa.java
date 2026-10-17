package com.spire.presentation.packages;


import com.spire.presentation.packages.sprbuy;
import com.spire.presentation.packages.sprcda;
import com.spire.presentation.packages.sprdbaa;
import com.spire.presentation.packages.sprhsz;
import com.spire.presentation.packages.sprmtz;
import com.spire.presentation.packages.sprnbaa;
import com.spire.presentation.packages.sprqga;
import com.spire.presentation.packages.sprqwq;
import com.spire.presentation.packages.sprtea;
import com.spire.presentation.packages.sprwnaa;
import com.spire.presentation.packages.sprysha;
import com.spire.presentation.packages.sprzvz;
@sprtea
public final class sprokaa implements sprcda, sprqga {
   private boolean spr_u2031_;

   public sprokaa(boolean i) {
      this.spr_u2031_ = (boolean)i;
   }

   @Override
   public void spr_u2476__u2122_/* $VF was: spr⑶™ */(sprwnaa sprwnaa, sprqwq sprqwq, sprnbaa sprnbaa) {
      sprzvz a;
      String s = (a = sprnbaa.spr_u2538__u2022_/* $VF was: spr┸• */()[0]).spr_u25D0__u25D0_/* $VF was: spr◐◐ */().spr_u2578__u2505_/* $VF was: spr╸┅ */().toString();
      sprwnaa sprwnaax;
      if (this.spr_u2031_) {
         s = s.replace(' ', '␣');
         sprwnaax = sprwnaa;
      } else {
         s = s.replace(' ', ' ');
         sprwnaax = sprwnaa;
      }

      sprqwq ax = sprwnaax.spr_u252A__u25CD_/* $VF was: spr┪◍ */(sprqwq, sprbuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006u"));
      ax.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("class", "verb");
      sprwnaa.spr_u2122__u25CF_/* $VF was: spr™● */(ax, s, false);
      this.spr_u25A0__u25CF_/* $VF was: spr■● */(sprwnaa, sprqwq, a);
   }

   @Override
   public void spr_u251F__u00A7_/* $VF was: spr┟§ */(sprwnaa sprwnaa, sprqwq sprqwq, sprhsz sprhsz) {
      String s = sprhsz.spr_uFE34__uFEFF__u2014_/* $VF was: spr︴﻿— */().spr_u25D0__u25D0_/* $VF was: spr◐◐ */().spr_u2578__u2505_/* $VF was: spr╸┅ */();
      sprqwq sprqwqx = sprwnaa.spr_u252A__u25CD_/* $VF was: spr┪◍ */(sprqwq, sprysha.spr_u2156__u201C_/* $VF was: spr⅖“ */(":E/"));
      sprqwqx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("class", sprbuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004d\u0000c\u0013u\u001bl"));
      sprwnaa.spr_u2122__u25CF_/* $VF was: spr™● */(sprqwqx, s, false);
      this.spr_u25A0__u25CF_/* $VF was: spr■● */(sprwnaa, sprqwq, sprhsz.spr_uFE34__uFEFF__u2014_/* $VF was: spr︴﻿— */());
   }

   private /* synthetic */ void spr_u25A0__u25CF_(sprwnaa builder, sprqwq parentElement, sprzvz content) {
        for (sprmtz a : content.spr_u322D__u20DF__u21C6_()) {
            if (a.spr_u2583_() != 4) continue;
            builder.spr_u258D__u25CD_(parentElement, (sprdbaa)a);
        }
    }
}
