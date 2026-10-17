package com.spire.presentation.packages;

public class spryry extends sprrys {
   public static final int spr_u201D_ = 2022;

   private sprxez spr_u2505__u2584_/* $VF was: spr┅▄ */(short instance) {
      for (Object value : this.spr_u2031_) if (value instanceof sprxez && ((sprxez)value).spr_u2591__u2543_() == instance) return (sprxez)value;
      return null;
   }

   @Override
   public byte spr_u2583_/* $VF was: spr▃ */() {
      int i = 0;
      return this.spr_u2505__u2584_/* $VF was: spr┅▄ */((short)1).spr_u2583_/* $VF was: spr▃ */();
   }

   public sprkny spr_u25A6__u258F_/* $VF was: spr▦▏ */() {
      return (sprkny)this.spr_u232D__u2556_/* $VF was: spr⌭╖ */(2023);
   }

   public sprxez spr_u2583__u2590_/* $VF was: spr▃▐ */() {
      return this.spr_u2505__u2584_/* $VF was: spr┅▄ */((short)2);
   }

   public spryry(Object object, int i, int j, int k, byte[] abyte) throws Exception {
      super(object, i, j, k, abyte);
   }

   public int spr_u2539__u2018_/* $VF was: spr┹‘ */() {
      sprxez a;
      if ((a = this.spr_u2583__u2590_/* $VF was: spr▃▐ */()) != null) {
         try {
            return Integer.parseInt(a.spr_u2327_/* $VF was: spr⌧ */());
         } catch (Exception exception) {
            spraqaa.spr_u232C__u25A4_/* $VF was: spr⌬▤ */(exception);
         }
      }

      return 0;
   }

   @Override
   public int spr_u2339__u2543_/* $VF was: spr⌹╃ */() {
      return 2022;
   }

   public void spr_u2583__u2554_/* $VF was: spr▃╔ */(int i) {
      sprxez a;
      if ((a = this.spr_u2583__u2590_/* $VF was: spr▃▐ */()) != null) {
         a.spr_u25A2__u2530_/* $VF was: spr▢┰ */(Integer.toString(i));
      }
   }

   public sprxez spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2505__u2584_/* $VF was: spr┅▄ */((short)0);
   }

   public spryry() {
      this.spr_u2026_ = 2022;
      this.spr_u244A__u2544_/* $VF was: spr⑊╄ */((short)15);
      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2031_, new sprxez("", (short)0));
      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2031_, new sprxez(sprqyh.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001fgpf"), (short)1));
      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2031_, new sprxez("0", (short)2));
      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2031_, new sprkny());
   }
}
