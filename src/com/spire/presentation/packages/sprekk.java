package com.spire.presentation.packages;

import com.spire.presentation.drawing.GradientStop;
import java.io.IOException;
import java.util.Map;

public class sprekk implements sprwt {
   public final sprpok spr_u2031_;

   public sprekk(sprpok sprpok) {
      this.spr_u2031_ = sprpok;
   }

   @Override
   public sprfpk spr_u2556__u2013_/* $VF was: spr╖– */(sprvnk sprvnk, sprhp sprhp) throws IOException {
      sprfpk sprfpk;
      if ((sprfpk = new sprfpk(sprvnk, sprhp)).spr_u2022__u2446_/* $VF was: spr•⑆ */() == 401) {
         String s;
         if ((s = sprfpk.spr_u21C7__u2446_/* $VF was: spr⇇⑆ */(sprgon.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004*\u0004P\u0012\b'\u00156\u0013'\u00140\u001c'\u0018"))) == null) {
            throw new sprkfk(GradientStop.spr_u2156__u201C_/* $VF was: spr⅖“ */("n#\\#H$\u001d8[w\tg\fw_\"IwS8\u001d\u0000j\u0000\u0010\u0016H#U2S#T4\\#XwU2\\3X%"));
         }

         if ((s = sprkoe.spr_u2578__u201D_/* $VF was: spr╸” */(s)).startsWith("digest")) {
            return sprpok.spr_u232E__u2446_/* $VF was: spr⌮⑆ */(this.spr_u2031_, sprfpk);
         }

         if (s.startsWith(sprgon.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001f2\u000e:\u001e"))) {
            sprfpk.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
            Map map = sprynk.spr_u2542__u2446_/* $VF was: spr╂⑆ */(
               GradientStop.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015\\$T4"),
               sprfpk.spr_u21C7__u2446_/* $VF was: spr⇇⑆ */(sprgon.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004*\u0004P\u0012\b'\u00156\u0013'\u00140\u001c'\u0018"))
            );
            if (sprpok.spr_u2046__u2446_/* $VF was: spr⁆⑆ */(this.spr_u2031_) != null
               && !sprpok.spr_u2046__u2446_/* $VF was: spr⁆⑆ */(this.spr_u2031_).equals(map.get(GradientStop.spr_u2156__u201C_/* $VF was: spr⅖“ */("%X6Q:")))) {
               throw new sprkfk(
                  new StringBuilder()
                     .insert(0, sprgon.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000\b#\r?\u00146\u0019s\u000f6\u001c?\u0010sZ"))
                     .append(sprpok.spr_u2046__u2446_/* $VF was: spr⁆⑆ */(this.spr_u2031_))
                     .append(GradientStop.spr_u2156__u201C_/* $VF was: spr⅖“ */("p\u001d3R2NwS8IwP6I4UwN2O!X%\u001d%X6Q:\u001dp"))
                     .append((String)map.get(sprgon.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f6\u001c?\u0010")))
                     .append(GradientStop.spr_u2156__u201C_/* $VF was: spr⅖“ */("p"))
                     .toString(),
                  null,
                  401,
                  null
               );
            }

            sprmnk sprmnk = new sprmnk(sprvnk).spr_u253D__u2444_/* $VF was: spr┽⑄ */(null);
            if (sprpok.spr_u2046__u2446_/* $VF was: spr⁆⑆ */(this.spr_u2031_) != null && sprpok.spr_u2046__u2446_/* $VF was: spr⁆⑆ */(this.spr_u2031_).length() > 0) {
               sprmnk.spr_u2327__u2446_/* $VF was: spr⌧⑆ */(
                  sprgon.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004*\u0004P\u0012\b'\u00156\u0013'\u00140\u001c'\u0018"),
                  new StringBuilder()
                     .insert(0, GradientStop.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015\\$T4\u001d%X6Q:\u0000u"))
                     .append(sprpok.spr_u2046__u2446_/* $VF was: spr⁆⑆ */(this.spr_u2031_))
                     .append(sprgon.spr_u2156__u201C_/* $VF was: spr⅖“ */("_"))
                     .toString()
               );
            }

            if (sprpok.spr_u215D__u2444_/* $VF was: spr⅝⑄ */(this.spr_u2031_).contains(":")) {
               throw new IllegalArgumentException(GradientStop.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002N2OwP\"N#\u001d9R#\u001d4R9I6T9\u001d6\u001dp\u0007p"));
            }

            char[] achar1 = new char[sprpok.spr_u215D__u2444_/* $VF was: spr⅝⑄ */(this.spr_u2031_).length() + 1 + sprpok.spr_u251F__u2444_/* $VF was: spr┟⑄ */(this.spr_u2031_).length];
            boolean flag = true;
            char[] achar = achar1;
            System.arraycopy(sprpok.spr_u215D__u2444_/* $VF was: spr⅝⑄ */(this.spr_u2031_).toCharArray(), 0, achar, 0, sprpok.spr_u215D__u2444_/* $VF was: spr⅝⑄ */(this.spr_u2031_).length());
            achar1[sprpok.spr_u215D__u2444_/* $VF was: spr⅝⑄ */(this.spr_u2031_).length()] = ':';
            System.arraycopy(
               sprpok.spr_u251F__u2444_/* $VF was: spr┟⑄ */(this.spr_u2031_),
               0,
               achar,
               sprpok.spr_u215D__u2444_/* $VF was: spr⅝⑄ */(this.spr_u2031_).length() + 1,
               sprpok.spr_u251F__u2444_/* $VF was: spr┟⑄ */(this.spr_u2031_).length
            );
            sprmnk.spr_u2327__u2446_/* $VF was: spr⌧⑆ */(
               sprgon.spr_u2156__u201C_/* $VF was: spr⅖“ */("<&\t;\u0012!\u0014)\u001c'\u0014<\u0013"),
               new StringBuilder()
                  .insert(0, GradientStop.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f6N>^w"))
                  .append(sprtue.spr_u251D__u2021_/* $VF was: spr┝‡ */(sprkoe.spr_u2521__u201D_/* $VF was: spr┡” */(achar)))
                  .toString()
            );
            sprfpk = sprvnk.spr_u2582__u2446_/* $VF was: spr▂⑆ */().spr_u3180__u2013_/* $VF was: sprㆀ– */(sprmnk.spr_u2535__u2013_/* $VF was: spr┵– */());
            sproze.spr_u25A4__u201D_/* $VF was: spr▤” */(achar, '\u0000');
            return sprfpk;
         } else {
            throw new sprkfk(
               new StringBuilder().insert(0, sprgon.spr_u2156__u201C_/* $VF was: spr⅖“ */("(=\u0016=\u0012$\u0013s\u001c&\t;]>\u00127\u0018i]")).append(s).toString()
            );
         }
      } else {
         return sprfpk;
      }
   }
}
