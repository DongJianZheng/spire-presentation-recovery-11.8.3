package com.spire.presentation.packages;

public final class sprewja extends sprjdka {
   private sprewja(Object value, int rank, boolean flag) { super(value, rank, flag); }
   public sprewja(Object value, int rank, boolean flag, sprkeka ignored) { this(value, rank, flag); }

   private int[] spr_u215A__u2449__uFEFF__u2014_(int flatIndex) {
      sprmcka metadata = this.spr_u2588__u2446__uFEFF__u2014_();
      int rank = sprmcka.spr_u2156__u2449__uFEFF__u2014_(metadata);
      int[] coordinates = new int[rank];
      for (int axis = rank - 1; axis >= 0; axis--) {
         int dimensionLength = this.spr_u2018__u250A_(axis);
         coordinates[axis] = flatIndex % dimensionLength;
         flatIndex /= dimensionLength;
      }
      return coordinates;
   }
   @Override
   public Object spr_u250C__u2449__uFEFF__u2014_/* $VF was: spr┌⑉﻿— */(int... aint) {
      if (sprmcka.spr_u2156__u2449__uFEFF__u2014_/* $VF was: spr⅖⑉﻿— */(this.spr_u2588__u2446__uFEFF__u2014_/* $VF was: spr█⑆﻿— */()) != aint.length) {
         throw new sprquha(sprtwn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011q<v;z+?4z6x,wx{7z+?6p,?5~,|0?,w=?9m*~!?*~6tv"));
      }

      Object object = this.spr_u2501__u244A__uFEFF__u2014_/* $VF was: spr━⑊﻿— */();

      int i;
      for (int j = i = 0; j < aint.length; j = i) {
         sprayfa accessor = i == aint.length - 1 ? this.spr_u2507__u244A__uFEFF__u2014_/* $VF was: spr┇⑊﻿— */() : sprayfa.spr_u2506__u2042__uFEFF__u2014_/* $VF was: spr┆⁂﻿— */();
         object = sprvvja.spr_u2529__u2447__uFEFF__u2014_/* $VF was: spr┩⑇﻿— */(accessor, object, aint[i++]);
      }

      return object;
   }

   @Override
   public sprasa spr_u253E__u2446__uFEFF__u2014_/* $VF was: spr┾⑆﻿— */(int i, int j) {
      return new sprmwja(this, i, j);
   }

   @Override
   public void spr_u253A__u2449__uFEFF__u2014_/* $VF was: spr┺⑉﻿— */(Object object, int i) {
      int[] aint = this.spr_u215A__u2449__uFEFF__u2014_/* $VF was: spr⅚⑉﻿— */(i);
      this.spr_u2247__u2447__uFEFF__u2014_/* $VF was: spr≇⑇﻿— */(object, aint);
   }

   @Override
   public Object spr_u2440__u2449__uFEFF__u2014_/* $VF was: spr⑀⑉﻿— */(int i) {
      return this.spr_u250C__u2449__uFEFF__u2014_/* $VF was: spr┌⑉﻿— */(this.spr_u215A__u2449__uFEFF__u2014_/* $VF was: spr⅚⑉﻿— */(i));
   }
}
