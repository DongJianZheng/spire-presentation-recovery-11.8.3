package com.spire.presentation.packages;


import com.spire.presentation.packages.sprcmn;
import com.spire.presentation.packages.sprcxda;
import com.spire.presentation.packages.sprhaia;
import com.spire.presentation.packages.sprkyja;
import com.spire.presentation.packages.sproaea;
import com.spire.presentation.packages.sprpsd;
import com.spire.presentation.packages.sprrtda;
import com.spire.presentation.packages.sprvfia;
import com.spire.presentation.packages.sprvlia;
import com.spire.presentation.packages.spryxha;
import com.spire.presentation.packages.sprzxda;
public class sprewha extends spryxha {
   private sprhaia spr_u201D_;
   private sprrtda spr_u2031_;

   public void spr_u2030__u222C__uFEFF__u2014_/* $VF was: spr‰∬﻿— */(sprhaia sprhaia) {
      this.spr_u201D_ = sprhaia;
   }

   @Override
   public byte[] spr_u2589__u222C__uFEFF__u2014_/* $VF was: spr▉∬﻿— */(byte[] abyte, sprvfia sprvfia) {
      return this.spr_u2502__u222C__uFEFF__u2014_/* $VF was: spr│∬﻿— */(abyte);
   }

   public sprewha(sprcxda sprcxda) {
      this.spr_u2326__u222C__uFEFF__u2014_/* $VF was: spr⌦∬﻿— */(sprcxda);
   }

   public sprewha() {
   }

   @Override
   public void spr_u2529__u215E_/* $VF was: spr┩⅞ */(sprcxda sprcxda) {
      this.spr_u2326__u222C__uFEFF__u2014_/* $VF was: spr⌦∬﻿— */(sprcxda);
   }

   @Override
   public byte[] spr_u2502__u222C__uFEFF__u2014_/* $VF was: spr│∬﻿— */(byte[] abyte) {
      if (abyte == null) {
         throw new sprkyja(sprcmn.spr_u2156__u201C_/* $VF was: spr⅖“ */("a=q\u001er.r"));
      }

      if (this.spr_u2031_ == null) {
         String s = sprzxda.spr_u250D__u215E_/* $VF was: spr┍⅞ */(sprpsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016]x`\u000bsxY=KxA(W;[>[=V"));
         throw new sprvlia(s);
      }

      if (this.spr_u201D_ == null) {
         this.spr_u201D_ = sprhaia.spr_u2447__u203B_/* $VF was: spr⑇※ */();
      }

      return sproaea.spr_u2042__u215E_/* $VF was: spr⁂⅞ */(this.spr_u2031_, this.spr_u201D_, abyte);
   }

   @Override
   public String spr_u25D1_/* $VF was: spr◑ */() {
      return sprcmn.spr_u2156__u201C_/* $VF was: spr⅖“ */(
         "fv4p`X?j\u001f}9a#c.z5}\u0017v.{5wzv4p`R6t5a3g2~g12g.c`<ud-dt~3p(|)|<gtp5~uk7\u007fu`?p/a3g#<;\u007f=|(z.{7<\nX\u0019@k>,\"t&wX?j\u001fkx3\"~6}))?}9.x{.g*)u<-d-=7z9a5`5u.=9|7<\"~6<)v9f(z.juv4p(j*g3|4<,\"t#x3u-"
      );
   }

   public sprhaia spr_u3028__u215E_/* $VF was: spr〨⅞ */() {
      return this.spr_u201D_;
   }

   private /* synthetic */ void spr_u2326__u222C__uFEFF__u2014_(sprcxda arg0) {
        if (arg0 == null) {
            throw new sprkyja("key");
        }
        this.spr_u2031_ = (sprrtda)arg0;
    }
}
