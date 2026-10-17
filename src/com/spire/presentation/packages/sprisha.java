package com.spire.presentation.packages;

public class sprisha extends sprxyha {
   private boolean spr_u201C_;
   private String spr_u2018_;
   public static sprisha spr_u2020_ = new sprisha("", false);
   public String spr_u2026_;
   public int spr_u203C_ = 0;
   private sprzvha spr_u201D_;
   private String spr_u2031_;

   public void spr_u2546__u21C6__uFEFF__u2014_/* $VF was: spr╆⇆﻿— */() {
      try {
         if (this.spr_u2018_ == null) {
            this.spr_u2018_ = this.spr_u2031_;
         }

         sprmuha sprmuhax = sprmvha.spr_u252F__u203B__uFEFF__u2014_/* $VF was: spr┯※﻿— */(this.spr_u2026_).spr_u2512__u222B__uFEFF__u2014_/* $VF was: spr┒∫﻿— */(this.spr_u2018_);
         sprvrx sprvrx = new sprvrx();
         sprmuha sprmuhax__local20_18 = sprmuhax;

         while (sprmuhax__local20_18.spr_u2523__u21C6__uFEFF__u2014_/* $VF was: spr┣⇆﻿— */()) {
            sprmuhax__local20_18 = sprmuhax__local20_18;
            sprvrx.add(sprmuhax__local20_18.spr_uFE3C__u2019_/* $VF was: spr︼’ */());
         }

         this.spr_u201D_ = new sprzvha(sprvrx.size());
         int i = 0;

         while (i < sprvrx.size()) {
            this.spr_u201D_.spr_u233B__u222B__uFEFF__u2014_/* $VF was: spr⌻∫﻿— */(new sprxyha((String)sprvrx.get(i), 0, ((String)sprvrx.get(i)).length()), i++);
         }
      } catch (NullPointerException nullpointerexception) {
         this.spr_u201D_ = new sprzvha(0);
      }
   }

   public sprisha(String s, String s1, boolean i, int j) {
      this(s, s1, (boolean)i);
      this.spr_u203C_ = j;
   }

   public sprisha(String s, String s1, String s2, boolean i, int j) {
      super(s);
      this.spr_u2031_ = s;
      this.spr_u201C_ = (boolean)i;
      this.spr_u203C_ = j;
      this.spr_u2018_ = s1;
      this.spr_u2026_ = s2;
   }

   public boolean spr_u2587__u2019__uFEFF__u2014_/* $VF was: spr▇’﻿— */() {
      return this.spr_u201C_;
   }

   public sprisha(String s, boolean i) {
      this(s, "", (boolean)i);
   }

   public sprisha(String s, String s1, boolean i) {
      super(s);
      this.spr_u2031_ = s;
      this.spr_u201C_ = (boolean)i;
      this.spr_u2026_ = s1;
   }

   @Override
   public String spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2031_;
   }

   @Override
   public int spr_u2031__u2013_/* $VF was: spr‱– */() {
      return this.spr_u2031_.length();
   }

   public sprzvha spr_u258E__u222B__uFEFF__u2014_/* $VF was: spr▎∫﻿— */() {
      if (this.spr_u201D_ == null) {
         this.spr_u2546__u21C6__uFEFF__u2014_/* $VF was: spr╆⇆﻿— */();
      }

      return this.spr_u201D_;
   }
}
