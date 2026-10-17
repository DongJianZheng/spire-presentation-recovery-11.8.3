package com.spire.presentation.packages;

public final class sprzdka extends sprjdka {
   private sprzdka(Object value, boolean flag) { super(value, 1, flag); }
   public sprzdka(Object value, boolean flag, sprkeka ignored) { this(value, flag); }
   @Override
   public sprasa spr_u253E__u2446__uFEFF__u2014_/* $VF was: spr┾⑆﻿— */(int i, int j) {
      return new spruxja(this, i, j);
   }

   @Override
   public Object spr_u250C__u2449__uFEFF__u2014_/* $VF was: spr┌⑉﻿— */(int... aint) {
      int i = aint[0];
      return sprvvja.spr_u2529__u2447__uFEFF__u2014_/* $VF was: spr┩⑇﻿— */(this.spr_u2507__u244A__uFEFF__u2014_/* $VF was: spr┇⑊﻿— */(), this.spr_u2501__u244A__uFEFF__u2014_/* $VF was: spr━⑊﻿— */(), i);
   }

   @Override
   public void spr_u2247__u2447__uFEFF__u2014_/* $VF was: spr≇⑇﻿— */(Object object, int... aint) {
      int i = aint[0];
      Class oclass = sprmcka.spr_u2557__u2449__uFEFF__u2014_/* $VF was: spr╗⑉﻿— */(this.spr_u2588__u2446__uFEFF__u2014_/* $VF was: spr█⑆﻿— */());
      if (object == null && oclass.isPrimitive()) {
         object = spresca.spr_u00A9__u2158_/* $VF was: spr©⅘ */(oclass);
      }

      if (object == null
         || sprwgga.spr_u2155__u2042__uFEFF__u2014_/* $VF was: spr⅕⁂﻿— */(object.getClass(), oclass)
         || !oclass.isPrimitive() && sprwgga.spr_u2157__u2042__uFEFF__u2014_/* $VF was: spr⅗⁂﻿— */(oclass) == null) {
         try {
            sprvvja.spr_u258A__u2447__uFEFF__u2014_/* $VF was: spr▊⑇﻿— */(this.spr_u2507__u244A__uFEFF__u2014_/* $VF was: spr┇⑊﻿— */(), this.spr_u2501__u244A__uFEFF__u2014_/* $VF was: spr━⑊﻿— */(), i, object);
         } catch (sprawja sprawja) {
            throw sprawja;
         } catch (Exception exception) {
            throw new sprkfja(sprtgba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f R/S5\u001c2]7YaJ P4YaU/\u001c5T(Oa]3N E"));
         }
      } else {
         throw new sprquha(
            sprnjp.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0013N>A?[pX9K5ApI\"@=\u000f#@%]3Jp[)_5\u000f$@p[1]7J$\u000f$V JpJ9[8J\"\u000f2J3N%\\5\u000f$G5\u000f#@%]3Jp[)_5\u000f9\\pNpA?[pNp_\"F=F$F&Jp[)_5\u000f?]p[8JpL?A&J\"\\9@>\u000f3N>A?[pM5\u000f1L3@=_<F#G5K"
            )
         );
      }
   }

   @Override
   public Object spr_u2440__u2449__uFEFF__u2014_/* $VF was: spr⑀⑉﻿— */(int i) {
      int[] aint = new int[1];
      boolean flag = true;
      aint[0] = i;
      return this.spr_u250C__u2449__uFEFF__u2014_/* $VF was: spr┌⑉﻿— */(aint);
   }

   @Override
   public void spr_u253A__u2449__uFEFF__u2014_/* $VF was: spr┺⑉﻿— */(Object object, int i) {
      int[] aint = new int[1];
      boolean flag = true;
      aint[0] = i;
      this.spr_u2247__u2447__uFEFF__u2014_/* $VF was: spr≇⑇﻿— */(object, aint);
   }
}
