package com.spire.presentation.packages;

public final class sprmcka {
   private final int spr_u2020_;
   private final boolean spr_u2026_;
   private final int[] spr_u203C_;
   private final long spr_u201D_;
   private final Class<?> spr_u2031_;

   public sprmcka(Object object, int rank, boolean flag, sprkeka ignored) { this(object, rank, flag); }
   private sprmcka(Object object, int rank, boolean flag) {
      int depth = 0;
      Class<?> component = object == null ? null : object.getClass().getComponentType();
      Class<?> leaf = null;
      while (component != null) {
         leaf = component;
         component = component.getComponentType();
         depth++;
         if (flag && depth == rank) break;
      }
      if (depth == 0) throw new sprquha("array");
      if (rank > depth) throw new sprquha("rank");
      this.spr_u2020_ = rank;
      this.spr_u2031_ = leaf;
      this.spr_u203C_ = new int[rank];
      java.util.Arrays.fill(this.spr_u203C_, -1);
      this.spr_u2026_ = flag;
      long size = 1;
      Object current = object;
      sprayfa generic = sprayfa.spr_u2506__u2042__uFEFF__u2014_();
      sprayfa typed = sprayfa.spr_u2508__u2042__uFEFF__u2014_(leaf);
      for (int i = 0; i < rank; i++) {
         if (current == null && !flag) throw new sprquha("array");
         int length = (i < rank - 1 ? generic : typed).spr_u252A__u2042__uFEFF__u2014_(current);
         size *= length;
         this.spr_u203C_[i] = length - 1;
         if (i < rank - 1) current = generic.spr_u25A0__u2042__uFEFF__u2014_(current, 0);
      }
      this.spr_u201D_ = size;
   }

   public static int[] spr_u2339__u2449__uFEFF__u2014_(sprmcka value) { return value.spr_u203C_; }
   public static int spr_u2156__u2449__uFEFF__u2014_(sprmcka value) { return value.spr_u2020_; }
   public static Class<?> spr_u2557__u2449__uFEFF__u2014_(sprmcka value) { return value.spr_u2031_; }
   public static long spr_u232C__u2449__uFEFF__u2014_(sprmcka value) { return value.spr_u201D_; }

   public final boolean spr_u2503__u2022__uFEFF__u2014_/* $VF was: spr┃•﻿— */() {
      return false;
   }

   public final boolean spr_u233E__u21A1__uFEFF__u2014_/* $VF was: spr⌾↡﻿— */() {
      return false;
   }
}
