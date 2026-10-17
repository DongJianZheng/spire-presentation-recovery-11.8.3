package com.spire.presentation.packages;

@sprrsa
public class sprvgja extends sprtbja {
   private sprghha spr_u201D_;
   private boolean spr_u2031_;

   public sprghha spr_u215B__u2326__uFEFF__u2014_/* $VF was: spr⅛⌦﻿— */() {
      return this.spr_u201D_;
   }

   @Override
   public void spr_u257F__u2326__uFEFF__u2014_/* $VF was: spr╿⌦﻿— */(char[] achar, int i, int j) {
      if (this.spr_u2031_) {
         throw new sprofia(
            sprqpja.spr_u2156__u201C_/* $VF was: spr⅖“ */("u\u0003T\u001eH\u0010t\u0012G\u0013C\u0005"),
            sprdpo.spr_u2156__u201C_/* $VF was: spr⅖“ */("^GsHrR=QoOiC=Rr\u0006|\u0006~JrUxB=uiTtHzqoOiCo")
         );
      }

      if (achar == null) {
         throw new sprkyja(sprqpja.spr_u2156__u201C_/* $VF was: spr⅖“ */("D\u0002@\u0011C\u0005"));
      }

      if (i < 0) {
         throw new sprawja("index", sprdpo.spr_u2156__u201C_/* $VF was: spr⅖“ */("!\u0006-"));
      }

      if (j < 0) {
         throw new sprawja("count", sprqpja.spr_u2156__u201C_/* $VF was: spr⅖“ */("K\u0006G"));
      }

      if (i > achar.length - j) {
         throw new sprquha(sprdpo.spr_u2156__u201C_/* $VF was: spr⅖“ */("tHyCe\u00066\u0006~IhHi\u0006#\u0006\u007fS{@xT3jxHzRu"));
      }

      this.spr_u201D_.spr_u254B__u21C7__uFEFF__u2014_/* $VF was: spr╋⇇﻿— */(achar, i, j);
   }

   public sprvgja() {
      this(new sprghha());
   }

   @Override
   public void spr_u2046__u2326__uFEFF__u2014_/* $VF was: spr⁆⌦﻿— */(char i) {
      if (this.spr_u2031_) {
         throw new sprofia(
            sprqpja.spr_u2156__u201C_/* $VF was: spr⅖“ */("u\u0003T\u001eH\u0010t\u0012G\u0013C\u0005"),
            sprdpo.spr_u2156__u201C_/* $VF was: spr⅖“ */("^GsHrR=QoOiC=Rr\u0006|\u0006~JrUxB=uiTtHzqoOiCo")
         );
      }

      this.spr_u201D_.spr_u257D__u2523_/* $VF was: spr╽┣ */((char)i);
   }

   public sprvgja(sprcta sprcta) {
      this(new sprghha(), sprcta);
   }

   @Override
   public void spr_u251D__u250B_/* $VF was: spr┝┋ */(String s) {
      if (this.spr_u2031_) {
         throw new sprofia(
            sprqpja.spr_u2156__u201C_/* $VF was: spr⅖“ */("u\u0003T\u001eH\u0010t\u0012G\u0013C\u0005"),
            sprdpo.spr_u2156__u201C_/* $VF was: spr⅖“ */("^GsHrR=QoOiC=Rr\u0006|\u0006~JrUxB=uiTtHzqoOiCo")
         );
      }

      this.spr_u201D_.spr_u253F__u2523_/* $VF was: spr┿┣ */(s);
   }

   @Override
   public sprszca spr_u2122__u00AE_/* $VF was: spr™® */() {
      return sprszca.spr_u2542__u00A9_/* $VF was: spr╂© */();
   }

   @Override
   public String toString() {
      return this.spr_u201D_.toString();
   }

   @Override
   public void spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */() {
      this.spr_u257A__u2502_/* $VF was: spr╺│ */(true);
      this.spr_u2031_ = true;
   }

   @Override
   public void spr_u257A__u2502_/* $VF was: spr╺│ */(boolean i) {
      super.spr_u257A__u2502_/* $VF was: spr╺│ */((boolean)i);
      this.spr_u2031_ = true;
   }

   public sprvgja(sprghha sprghha, sprcta sprcta) {
      if (sprghha == null) {
         throw new sprkyja("sb");
      }

      this.spr_u201D_ = sprghha;
      this.spr_u203C_ = sprcta;
   }

   public sprvgja(sprghha sprghha) {
      this(sprghha, null);
   }
}
