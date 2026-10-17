package com.spire.presentation.packages;

import java.io.IOException;
import java.util.Enumeration;

public class sprdpe extends spryte {
   @Override
   public void spr_u2588__u201D_/* $VF was: spr█” */(sprope sprope) throws IOException {
      sprope.spr_u06E9__u222B_/* $VF was: spr۩∫ */(160, this.spr_u203C_);
      sprope.spr_u2502__u222B_/* $VF was: spr│∫ */(128);
      if (!this.spr_u201D_) {
         if (!this.spr_u2031_) {
            Enumeration enumeration;
            Enumeration enumeration1;
            if (this.spr_u2026_ instanceof sprxue) {
               if (this.spr_u2026_ instanceof sprnle) {
                  enumeration1 = enumeration = ((sprnle)this.spr_u2026_).spr_u2532__u222B_/* $VF was: spr┲∫ */();
               } else {
                  sprxue sprxue = (sprxue)this.spr_u2026_;
                  enumeration1 = enumeration = new sprnle(sprxue.spr_u222D__u21C6_/* $VF was: spr∭⇆ */()).spr_u2532__u222B_/* $VF was: spr┲∫ */();
               }
            } else if (this.spr_u2026_ instanceof sprbne) {
               enumeration1 = enumeration = ((sprbne)this.spr_u2026_).spr_u2532__u222B_/* $VF was: spr┲∫ */();
            } else {
               if (!(this.spr_u2026_ instanceof sprere)) {
                  throw new RuntimeException(
                     new StringBuilder()
                        .insert(0, sprmfaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f\u007fe0x}a|t}t~euu*1"))
                        .append(this.spr_u2026_.getClass().getName())
                        .toString()
                  );
               }

               enumeration1 = enumeration = ((sprere)this.spr_u2026_).spr_u2532__u222B_/* $VF was: spr┲∫ */();
            }

            while (enumeration1.hasMoreElements()) {
               sprope.spr_u2158__u21C6_/* $VF was: spr⅘⇆ */((spra)enumeration.nextElement());
               enumeration1 = enumeration;
            }
         } else {
            sprope.spr_u2158__u21C6_/* $VF was: spr⅘⇆ */(this.spr_u2026_);
         }
      }

      sprope.spr_u2502__u222B_/* $VF was: spr│∫ */(0);
      sprope.spr_u2502__u222B_/* $VF was: spr│∫ */(0);
   }

   public sprdpe(int i) {
      super(false, i, new sprjve());
   }

   public sprdpe(boolean i, int j, spra spra) {
      super((boolean)i, j, spra);
   }

   @Override
   public boolean spr_u252F__u201D_/* $VF was: spr┯” */() {
      if (!this.spr_u201D_) {
         return this.spr_u2031_ ? true : this.spr_u2026_.spr_u201C_/* $VF was: spr“ */().spr_u253C__u201D_/* $VF was: spr┼” */().spr_u252F__u201D_/* $VF was: spr┯” */();
      } else {
         return true;
      }
   }

   @Override
   public int spr_u201D__u2021_/* $VF was: spr”‡ */() throws IOException {
      if (!this.spr_u201D_) {
         int i = this.spr_u2026_.spr_u201C_/* $VF was: spr“ */().spr_u201D__u2021_/* $VF was: spr”‡ */();
         return this.spr_u2031_
            ? sprcme.spr_uFEFF__u2014__u222C_/* $VF was: spr﻿—∬ */(this.spr_u203C_) + sprcme.spr_u252C__u222B_/* $VF was: spr┬∫ */(i) + i
            : sprcme.spr_uFEFF__u2014__u222C_/* $VF was: spr﻿—∬ */(this.spr_u203C_) + --i;
      } else {
         return sprcme.spr_uFEFF__u2014__u222C_/* $VF was: spr﻿—∬ */(this.spr_u203C_) + 1;
      }
   }

   public sprdpe(int i, spra spra) {
      super(true, i, spra);
   }
}
