package com.spire.presentation.packages;

import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;

public abstract class sprhih implements sprgj {
   private sprjj[] spr_u201D_;
   private sprshh spr_u2031_;

   public void spr_u2042__u233A_/* $VF was: spr⁂⌺ */(sprsh sprsh, sprfhh sprfhh, InputStream inputstream) throws IOException {
      throw new IllegalStateException(spregm.spr_u2156__u201C_/* $VF was: spr⅖“ */("18<#79&w:6<3>><0r9=#r>?'>2?2<#73"));
   }

   public void spr_u2156__u233A_/* $VF was: spr⅖⌺ */(sprsh sprsh, sprfhh sprfhh, sprnpl sprnpl, sprbyl sprbyl) throws IOException, sprlyl {
      throw new IllegalStateException(sprpfm.spr_u2156__u201C_/* $VF was: spr⅖“ */("~2m9w3k9\u007f\u0018z(z|s=u8w5u;;2t(;5v,w9v9u(~8"));
   }

   @Override
   public void spr_u2582__u2013_/* $VF was: spr▂– */(sprsh sprsh, sprfhh sprfhh, InputStream inputstream) throws IOException {
      try {
         if (sprfhh.spr_u322C__u20DD__uFEFF__u2014_/* $VF was: spr㈬⃝﻿— */().equals(spregm.spr_u2156__u201C_/* $VF was: spr⅖“ */("6\"'>>16&>=9}'94!`\u007f$;0<6&\" 2"))
            || sprfhh.spr_u322C__u20DD__uFEFF__u2014_/* $VF was: spr㈬⃝﻿— */().equals(sprpfm.spr_u2156__u201C_/* $VF was: spr⅖“ */("=k,w5x=o5t24$6,p?hk6/r;u=o)i9"))) {
            HashMap hashmap = new HashMap();

            int i;
            for (int j = i = 0; j != this.spr_u201D_.length; j = i) {
               this.spr_u201D_[i].spr_u233C_/* $VF was: spr⌼ */().close();
               hashmap.put(this.spr_u201D_[i].spr_u250C_/* $VF was: spr┌ */().spr_u250F_/* $VF was: spr┏ */(), this.spr_u201D_[i++].spr_u2525_/* $VF was: spr┥ */());
            }

            byte[] abyte = sprkqe.spr_u203C__u201D_/* $VF was: spr‼” */(inputstream);
            sprywl sprywl = new sprywl(hashmap, abyte);
            this.spr_u2510__u233A_/* $VF was: spr┐⌺ */(
               sprsh,
               sprfhh,
               sprywl.spr_u233B__u2021_/* $VF was: spr⌻‡ */(),
               sprywl.spr_u2121__u201D_/* $VF was: spr℡” */(),
               sprywl.spr_u2476__u2021_/* $VF was: spr⑶‡ */(),
               sprywl.spr_u25A8__u21A1_/* $VF was: spr▨↡ */()
            );
         } else if (!sprfhh.spr_u322C__u20DD__uFEFF__u2014_/* $VF was: spr㈬⃝﻿— */().equals(spregm.spr_u2156__u201C_/* $VF was: spr⅖“ */("3'\";;43#;8<x\"<1$ez?>?2"))
            && !sprfhh.spr_u322C__u20DD__uFEFF__u2014_/* $VF was: spr㈬⃝﻿— */().equals(sprpfm.spr_u2156__u201C_/* $VF was: spr⅖“ */("z,k0r?z(r3uscqk7x/,qv5v9"))) {
            this.spr_u2042__u233A_/* $VF was: spr⁂⌺ */(sprsh, sprfhh, inputstream);
         } else {
            sprnrl sprnrlx;
            sprnrl sprnrlx__local47_20 = sprnrlx = new sprnrl(inputstream);
            this.spr_u2156__u233A_/* $VF was: spr⅖⌺ */(sprsh, sprfhh, sprnrlx__local47_20.spr_u2595__u21A0_/* $VF was: spr▕↠ */(), sprnrlx__local47_20.spr_u06E9__u21A0_/* $VF was: spr۩↠ */());
            sprnrlx__local47_20.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         }
      } catch (sprlyl sprlyl) {
         throw new sprcch(
            new StringBuilder().insert(0, spregm.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014\u001f\u0004r13>>\" 2hw")).append(sprlyl.getMessage()).toString(), sprlyl
         );
      }
   }

   @Override
   public spril spr_u2122__u2013_/* $VF was: spr™– */(sprsh sprsh, sprfhh sprfhh) {
      if (sprfhh.spr_u25A8__u2339_/* $VF was: spr▨⌹ */()) {
         this.spr_u2031_ = new sprshh(sprsh, sprfhh);
         this.spr_u201D_ = this.spr_u2031_.spr_u2158__u233A_/* $VF was: spr⅘⌺ */();
         return this.spr_u2031_;
      } else {
         return new sprygh();
      }
   }

   public void spr_u2510__u233A_/* $VF was: spr┐⌺ */(sprsh sprsh, sprfhh sprfhh, sprug sprug, sprug sprug2, sprug sprug3, sprmul sprmul) throws IOException, sprlyl {
      throw new IllegalStateException(sprpfm.spr_u2156__u201C_/* $VF was: spr⅖“ */("/r;u9\u007f\u0018z(z|s=u8w5u;;2t(;5v,w9v9u(~8"));
   }
}
