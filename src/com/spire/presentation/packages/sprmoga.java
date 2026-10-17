package com.spire.presentation.packages;

public class sprmoga implements Cloneable {
   private Object spr_u203C_;
   private sprjeka spr_u201D_ = new sprjeka();
   public sprnhga spr_u2031_;

   public void spr_u258F__u203B__uFEFF__u2014_/* $VF was: spr▏※﻿— */(Object object) {
      this.spr_u203C_ = object;
   }

   public Object spr_u2514__u203C__uFEFF__u2014_/* $VF was: spr└‼﻿— */() {
      if (this.spr_u201D_.size() == 0) {
         return null;
      } else if (this.spr_u215A__u203B__uFEFF__u2014_/* $VF was: spr⅚※﻿— */() != null) {
         return this.spr_u215A__u203B__uFEFF__u2014_/* $VF was: spr⅚※﻿— */();
      } else {
         return this.spr_u2547__u2020_/* $VF was: spr╇† */() != null ? this.spr_u2547__u2020_/* $VF was: spr╇† */().spr_u252E__u3180_/* $VF was: spr┮ㆀ */() : null;
      }
   }

   public sprzqga spr_u2579__u203C__uFEFF__u2014_/* $VF was: spr╹‼﻿— */() {
      Object object;
      if ((object = this.spr_u2514__u203C__uFEFF__u2014_/* $VF was: spr└‼﻿— */()) == null) {
         return null;
      }

      sprzqga sprzqga = object instanceof sprzqga ? (sprzqga)object : null;
      if (sprzqga == null) {
         sprzqga = sprzqga.spr_u232E__uFE3B__uFEFF__u2014_/* $VF was: spr⌮︻﻿— */(((sprzkga)object).spr_u2539__u201C_/* $VF was: spr┹“ */());
      }

      return sprzqga;
   }

   public void spr_u257A__u203C__uFEFF__u2014_/* $VF was: spr╺‼﻿— */(String s, String s1) {
      this.spr_u2031_ = this.spr_u2031_.spr_u257A__u203C__uFEFF__u2014_/* $VF was: spr╺‼﻿— */(s, s1);
   }

   public boolean spr_u2511__u203C__uFEFF__u2014_/* $VF was: spr┑‼﻿— */() {
      return this.spr_u2031_.spr_u2511__u203C__uFEFF__u2014_/* $VF was: spr┑‼﻿— */();
   }

   public void spr_u2555__u203C__uFEFF__u2014_/* $VF was: spr╕‼﻿— */() {
      this.spr_u201D_.spr_u2153__u2506_/* $VF was: spr⅓┆ */();
   }

   public boolean spr_u2449__u203C__uFEFF__u2014_/* $VF was: spr⑉‼﻿— */() {
      return this.spr_u2031_ == sprnhga.spr_u254B__u2030__uFEFF__u2014_/* $VF was: spr╋‰﻿— */();
   }

   public void spr_u2503__u203C__uFEFF__u2014_/* $VF was: spr┃‼﻿— */(sprztga sprztga) {
      this.spr_u201D_.spr_u252A__u2522_/* $VF was: spr┪┢ */(sprztga);
   }

   public sprztga spr_u2547__u2020_/* $VF was: spr╇† */() {
      if (this.spr_u201D_.size() > 0) {
         Object object;
         return (object = this.spr_u201D_.spr_u2579__u2506_/* $VF was: spr╹┆ */()) instanceof sprztga ? (sprztga)object : null;
      } else {
         return null;
      }
   }

   public Object spr_u201C__u2503_/* $VF was: spr“┃ */() {
      try {
         return this.clone();
      } catch (CloneNotSupportedException clonenotsupportedexception) {
         throw new IllegalStateException(clonenotsupportedexception);
      }
   }

   public Object spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      return this.spr_u201C__u2503_/* $VF was: spr“┃ */();
   }

   public Object spr_u215A__u203B__uFEFF__u2014_/* $VF was: spr⅚※﻿— */() {
      return this.spr_u203C_;
   }
}
