package com.spire.presentation.packages;


import com.spire.presentation.packages.sprocia;
import com.spire.presentation.packages.sprriia;
import com.spire.presentation.packages.sprtjja;
import java.awt.Font;
import java.awt.GraphicsEnvironment;
import java.util.TreeMap;

public final class sprjija extends sprtjja {
   private static Font spr_u203C_;
   public static TreeMap<String, Font> spr_u201D_ = new TreeMap<>(sprocia.spr_u2109__u2242__uFEFF__u2014_/* $VF was: spr℉≂﻿— */());

   public sprjija() {
      super(spr_u201D_);
   }

   @Override
   public Font spr_u250B__u232D__uFEFF__u2014_/* $VF was: spr┋⌭﻿— */(String s) {
      Font font;
      if ((font = super.spr_u250B__u232D__uFEFF__u2014_/* $VF was: spr┋⌭﻿— */(s)) == null) {
         font = this.spr_u251C__u232D__uFEFF__u2014_/* $VF was: spr├⌭﻿— */(s);
      }

      return font;
   }

   @Override
   public boolean spr_u2440__u2516_/* $VF was: spr⑀┖ */(String s) {
      boolean flag;
      if (!(flag = super.spr_u2440__u2516_/* $VF was: spr⑀┖ */(s))) {
         flag = this.spr_u251C__u232D__uFEFF__u2014_/* $VF was: spr├⌭﻿— */(s) != null;
      }

      return flag;
   }

   public static void spr_u25CF__u232C__uFEFF__u2014_/* $VF was: spr●⌬﻿— */() {
      spr_u201D_ = new TreeMap<>(sprocia.spr_u2109__u2242__uFEFF__u2014_/* $VF was: spr℉≂﻿— */());
      Font[] afont;
      int i = (afont = GraphicsEnvironment.getLocalGraphicsEnvironment().getAllFonts()).length;

      int j;
      for (int k = j = 0; k < i; k = ++j) {
         Font font;
         String s = (font = afont[j]).getFamily();
         if (!spr_u201D_.containsKey(s)) {
            spr_u201D_.put(s, font);
         }
      }

      spr_u203C_ = new Font("", 0, 1);
   }

   static {
      Font[] afont;
      int i = (afont = GraphicsEnvironment.getLocalGraphicsEnvironment().getAllFonts()).length;

      int j;
      for (int k = j = 0; k < i; k = ++j) {
         Font font;
         String s = (font = afont[j]).getFamily();
         if (!spr_u201D_.containsKey(s)) {
            spr_u201D_.put(s, font);
         }
      }

      spr_u203C_ = new Font("", 0, 1);
   }

   private /* synthetic */ Font spr_u251C__u232D__uFEFF__u2014_(String arg0) {
        Font font = new Font(arg0, 0, 1);
        if (!sprriia.spr_u2533__u2019_((Object)font.getFamily(), (Object)spr_u203C_.getFamily())) {
            Font font2 = font;
            this.spr_u2031_.put(arg0, font2);
            return font2;
        }
        return null;
    }
}
