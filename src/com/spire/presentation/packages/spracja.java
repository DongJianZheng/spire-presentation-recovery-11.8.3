package com.spire.presentation.packages;

import java.io.File;
import java.io.FilenameFilter;
import java.util.regex.Pattern;

public class spracja implements FilenameFilter {
   private boolean spr_u201D_;
   private Pattern spr_u2031_;

   @Override
   public boolean accept(File file1, String s) {
      String s1 = sprazia.spr_u2023__u2326__uFEFF__u2014_/* $VF was: spr‣⌦﻿— */(file1.getAbsolutePath(), s);
      File file2 = new File(s1);
      if (this.spr_u201D_ && file2.isFile() || !this.spr_u201D_ && file2.isDirectory()) {
         if (file2.isFile() && !sprraia.spr_u2594__u21C6__uFEFF__u2014_/* $VF was: spr▔⇆﻿— */(s, ".")) {
            String s2;
            if ((s2 = this.spr_u2031_.pattern()).endsWith(spryth.spr_u2156__u201C_/* $VF was: spr⅖“ */("@?2;8"))) {
               s2 = sprraia.spr_u224C__u222B__uFEFF__u2014_/* $VF was: spr≌∫﻿— */(s2, sprtlo.spr_u2156__u201C_/* $VF was: spr⅖“ */("-h_lU"), spryth.spr_u2156__u201C_/* $VF was: spr⅖“ */("2;8"));
            }

            if (s2.endsWith(sprtlo.spr_u2156__u201C_/* $VF was: spr⅖“ */("-hU"))) {
               s2 = sprraia.spr_u224C__u222B__uFEFF__u2014_/* $VF was: spr≌∫﻿— */(s2, spryth.spr_u2156__u201C_/* $VF was: spr⅖“ */("@?8"), sprtlo.spr_u2156__u201C_/* $VF was: spr⅖“ */("U"));
            }

            return Pattern.compile(s2).matcher(s).find();
         } else {
            return this.spr_u2031_.matcher(file2.getName()).find();
         }
      } else {
         return false;
      }
   }

   public spracja(String s, boolean i) {
      spracja spracja;
      if (spryth.spr_u2156__u201C_/* $VF was: spr⅖“ */("6?6").equals(s)) {
         spracja = this;
         this.spr_u2031_ = Pattern.compile(sprtlo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018_lU"));
      } else {
         s = s.replace(".", spryth.spr_u2156__u201C_/* $VF was: spr⅖“ */("M2"));
         spracja = this;
         this.spr_u2031_ = Pattern.compile(
            "^"
               + s.replace("*", sprtlo.spr_u2156__u201C_/* $VF was: spr⅖“ */("h[")).replace(spryth.spr_u2156__u201C_/* $VF was: spr⅖“ */("#"), ".")
               + sprtlo.spr_u2156__u201C_/* $VF was: spr⅖“ */("U"),
            2
         );
      }

      spracja.spr_u201D_ = (boolean)i;
   }
}
