package com.spire.presentation.packages;

import java.awt.Color;
import java.awt.RenderingHints.Key;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;

public final class sprxdga {
   private HashMap spr_u2026_;
   /** @deprecated */
   public static Key spr_u203C_ = sprxdga.spr_u201D_;
   public static Key spr_u201D_ = new sprnufa(1, "");
   private HashMap spr_u2031_ = null;

   public void spr_uFEFF__u2014__u2046__uFEFF__u2014_/* $VF was: spr﻿—⁆﻿— */(Color color, Color color1) throws sprrofa {
      if (color == null) {
         throw new sprrofa(spruir.spr_u2156__u201C_/* $VF was: spr⅖“ */("/w=2's*502&wd|1~("));
      }

      if (color1 == null) {
         throw new sprrofa(spruoo.spr_u2156__u201C_/* $VF was: spr⅖“ */("pGjSc\u0006eGh\u0001r\u0006dC&HsJj"));
      }

      if (color.equals(color1)) {
         this.spr_u2026_.remove(color);
      } else {
         this.spr_u2026_.put(color, color1);
      }
   }

   public void spr_u254B__u2046__uFEFF__u2014_/* $VF was: spr╋⁆﻿— */(Map map) throws sprrofa {
      Iterator iterator = map.entrySet().iterator();

      while (iterator.hasNext()) {
         Entry entry;
         if (!((entry = (Entry)iterator.next()).getKey() instanceof Color) || !(entry.getValue() instanceof Color)) {
            throw new sprrofa(spruir.spr_u2156__u201C_/* $VF was: spr⅖“ */("q+~+`\ts42)g7fdq+|0s-|dQ+~+`df+2\u0007}(}62!|0`-w72+|(kj"));
         }

         this.spr_uFEFF__u2014__u2046__uFEFF__u2014_/* $VF was: spr﻿—⁆﻿— */((Color)entry.getKey(), (Color)entry.getValue());
      }
   }

   public sprxdga(Map map) throws sprrofa {
      this(16);
      this.spr_u254B__u2046__uFEFF__u2014_/* $VF was: spr╋⁆﻿— */(map);
   }

   public boolean spr_u250A__u2013_/* $VF was: spr┊– */() {
      return this.spr_u2026_.size() == 0;
   }

   public HashMap spr_u2031__u2046__uFEFF__u2014_/* $VF was: spr‱⁆﻿— */() {
      if (this.spr_u2031_ != null) {
         return this.spr_u2031_;
      }

      Iterator iterator = this.spr_u2026_.entrySet().iterator();
      this.spr_u2031_ = new HashMap(256, 0.5F);
      Iterator iterator1 = iterator;

      while (iterator1.hasNext()) {
         Entry entry;
         int i = ((Color)(entry = (Entry)iterator.next()).getKey()).getRGB() & 16777215;
         int j = ((Color)entry.getValue()).getRGB() & 16777215;
         iterator1 = iterator;
         this.spr_u2031_.put(new Integer(i), new Integer(j));
      }

      return this.spr_u2031_;
   }

   public Color spr_u2533__u2021__uFEFF__u2014_/* $VF was: spr┳‡﻿— */(Color color) {
      Color color1;
      return (color1 = (Color)this.spr_u2026_.get(color)) != null ? color1 : color;
   }

   public sprxdga(int i) {
      this.spr_u2026_ = new HashMap();
   }
}
