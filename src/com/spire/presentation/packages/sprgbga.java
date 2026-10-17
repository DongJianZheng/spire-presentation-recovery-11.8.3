package com.spire.presentation.packages;

import java.util.Arrays;

public class sprgbga {
   private final char[] spr_u203C_;
   private static final int spr_u201D_ = 64;
   private final int[] spr_u2031_;

   public sprgbga(String s) {
      this.spr_u203C_ = s.toCharArray();
      if (s.length() != 64) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(
                  0,
                  sprhxa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "\u001b[\n_\u001bU\u001fCZ_\u001bDZ^\u0014T\u0015E\bR\u0019CZ[\u001fY\u001dC\u0012\u0017RD\u0012X\u000f[\u001e\u0017\u0018RZ\u0001N\u001bZY\u0015CZ"
                  )
               )
               .append(s.length())
               .append(")")
               .toString()
         );
      }

      int[] aint = new int[128];
      boolean flag = true;
      this.spr_u2031_ = aint;
      Arrays.fill(this.spr_u2031_, -1);

      int i;
      for (int j = i = 0; j < this.spr_u203C_.length; j = i) {
         char c0;
         if ((c0 = this.spr_u203C_[i]) >= 128) {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(
                     0,
                     sprpefa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e:\u00115\u000b=\u0003t\u0004<\u0006&\u00067\u00131\u0015t\u000e:G5\u000b$\u000f5\u00051\u0013nG")
                  )
                  .append(c0)
                  .toString()
            );
         }

         this.spr_u2031_[c0] = i++;
      }
   }

   public int spr_u06E9__u203B__uFEFF__u2014_/* $VF was: spr۩※﻿— */(byte i) {
      return i >= 128 ? -1 : this.spr_u2031_[i];
   }

   public boolean spr_u2534__u2529_/* $VF was: spr┴┩ */(char i) {
      return i >= 128 ? false : this.spr_u2031_[i] >= 0;
   }

   public byte spr_u2588__u252A_/* $VF was: spr█┪ */(int i) {
      return (byte)this.spr_u203C_[i];
   }
}
