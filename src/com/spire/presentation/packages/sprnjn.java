package com.spire.presentation.packages;

import com.sun.jna.Pointer;

@sprtea
public class sprnjn extends sprcln {
   public int spr_u2528__u21C7_/* $VF was: spr┨⇇ */() {
      return sprfu.spr_u2031_.hb_buffer_get_flags(this.spr_u2157__u00AC_/* $VF was: spr⅗¬ */());
   }

   public void spr_u2503__u2506_/* $VF was: spr┃┆ */(char[] achar, int i, int j, int k) {
      if (j < 0) {
         throw new sprawja("itemOffset", "ItemOffset must be non negative.");
      }

      if (this.spr_u2031__u2013_/* $VF was: spr‱– */() != 0 && this.spr_u322C__u20DD__uFEFF__u2014_/* $VF was: spr㈬⃝﻿— */() != 1) {
         throw new spreica("Non empty buffer's ContentType must be of type Unicode.");
      }

      if (this.spr_u322C__u20DD__uFEFF__u2014_/* $VF was: spr㈬⃝﻿— */() == 2) {
         throw new spreica("ContentType must not be of type Glyphs");
      }

      sprfu.spr_u2031_.hb_buffer_add_utf16(this.spr_u2157__u00AC_/* $VF was: spr⅗¬ */(), achar, i, j, k);
   }

   public sprnjn(Pointer pointer) {
      super(pointer);
   }

   public int spr_u3181__u2506_/* $VF was: sprㆁ┆ */() {
      return sprfu.spr_u2031_.hb_buffer_get_direction(this.spr_u2157__u00AC_/* $VF was: spr⅗¬ */());
   }

   public void spr_u2514__u2506_/* $VF was: spr└┆ */(int i) {
      sprfu.spr_u2031_.hb_buffer_set_cluster_level(this.spr_u2157__u00AC_/* $VF was: spr⅗¬ */(), i);
   }

   public int spr_u2584__u2506_/* $VF was: spr▄┆ */() {
      return sprfu.spr_u2031_.hb_buffer_get_cluster_level(this.spr_u2157__u00AC_/* $VF was: spr⅗¬ */());
   }

   public com.spire.presentation.packages.sprmmn[] spr_u21A1__u2506_() {
      com.spire.presentation.packages.sprmmn[] recoveredValue0 = this.spr_u2157__u2506_();
      return (com.spire.presentation.packages.sprmmn[])(recoveredValue0);
   }

   public sprnjn() {
      this(sprfu.spr_u2031_.hb_buffer_create());
   }

   @Override
   public String toString() {
      sprghha sprghha = new sprghha();
      sprmqn[] asprmqn = this.spr_u2516__u2506_/* $VF was: spr┖┆ */();

      int i;
      for (int j = i = 0; j < asprmqn.length; j = i) {
         sprghha.spr_u2519__u21C7__uFEFF__u2014_/* $VF was: spr┙⇇﻿— */(asprmqn[i++].toString());
      }

      return sprghha.toString();
   }

   public int spr_u2031__u2013_/* $VF was: spr‱– */() {
      return sprfu.spr_u2031_.hb_buffer_get_length(this.spr_u2157__u00AC_/* $VF was: spr⅗¬ */());
   }

   @Override
   public void spr_u00A7__u2506_/* $VF was: spr§┆ */() {
      if (this.spr_u2157__u00AC_/* $VF was: spr⅗¬ */() != Pointer.NULL) {
         sprfu.spr_u2031_.hb_buffer_destroy(this.spr_u2157__u00AC_/* $VF was: spr⅗¬ */());
      }
   }

   public void spr_u215B__u2505_/* $VF was: spr⅛┅ */(int i) {
      sprfu.spr_u2031_.hb_buffer_set_length(this.spr_u2157__u00AC_/* $VF was: spr⅗¬ */(), i);
   }

   public void spr_u215C__u2506_/* $VF was: spr⅜┆ */() {
      this.spr_u2122__u2507_/* $VF was: spr™┇ */(sprfu.spr_u2031_.hb_buffer_reference(this.spr_u2157__u00AC_/* $VF was: spr⅗¬ */()));
   }

   public void spr_u00A9__u2506_/* $VF was: spr©┆ */(String s) {
      this.spr_u2020__u2506_/* $VF was: spr†┆ */(s, 0, -1);
   }

   public void spr_u201C__u2507_/* $VF was: spr“┇ */(int i) {
      sprfu.spr_u2031_.hb_buffer_set_content_type(this.spr_u2157__u00AC_/* $VF was: spr⅗¬ */(), i);
   }

   public void spr_u2020__u2506_/* $VF was: spr†┆ */(String s, int i, int j) {
      this.spr_u2503__u2506_/* $VF was: spr┃┆ */(s.toCharArray(), s.length(), i, j);
   }

   public sprjqn spr_u2247__u2506_/* $VF was: spr≇┆ */() {
      return sprjqn.spr_u2504__u2506_/* $VF was: spr┄┆ */(sprfu.spr_u2031_.hb_buffer_get_script(this.spr_u2157__u00AC_/* $VF was: spr⅗¬ */()));
   }

   public void spr_u2531__u2506_/* $VF was: spr┱┆ */(int i) {
      sprfu.spr_u2031_.hb_buffer_set_direction(this.spr_u2157__u00AC_/* $VF was: spr⅗¬ */(), i);
   }

   public com.spire.presentation.packages.sprmqn[] spr_u2516__u2506_() {
      com.spire.presentation.packages.sprmqn[] recoveredValue0 = this.spr_u322B__u20E1__u2506_();
      return (com.spire.presentation.packages.sprmqn[])(recoveredValue0);
   }

   public int spr_u322C__u20DD__uFEFF__u2014_/* $VF was: spr㈬⃝﻿— */() {
      return sprfu.spr_u2031_.hb_buffer_get_content_type(this.spr_u2157__u00AC_/* $VF was: spr⅗¬ */());
   }

   public void spr_u2440__u2507_/* $VF was: spr⑀┇ */(sprjqn sprjqn) {
      sprfu.spr_u2031_.hb_buffer_set_script(this.spr_u2157__u00AC_/* $VF was: spr⅗¬ */(), sprjqn.spr_u25A5__u2506_/* $VF was: spr▥┆ */(sprjqn));
   }

   public void spr_u201D__u2506_/* $VF was: spr”┆ */() {
      if (this.spr_u322C__u20DD__uFEFF__u2014_/* $VF was: spr㈬⃝﻿— */() != 1) {
         throw new spreica("ContentType must be of type Unicode.");
      }

      sprfu.spr_u2031_.hb_buffer_guess_segment_properties(this.spr_u2157__u00AC_/* $VF was: spr⅗¬ */());
   }

   @Override
   public void spr_u257A__u2502_/* $VF was: spr╺│ */(boolean i) {
      super.spr_u257A__u2502_/* $VF was: spr╺│ */((boolean)i);
   }

   public void spr_u2247__u2507_/* $VF was: spr≇┇ */(int i) {
      sprfu.spr_u2031_.hb_buffer_set_flags(this.spr_u2157__u00AC_/* $VF was: spr⅗¬ */(), i);
   }

   private com.spire.presentation.packages.sprmmn[] spr_u2157__u2506_() {
      com.sun.jna.ptr.IntByReference recoveredValue1 = new com.sun.jna.ptr.IntByReference();
      com.sun.jna.ptr.IntByReference recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprfu recoveredValue3 = com.spire.presentation.packages.sprfu.spr_u2031_;
      com.sun.jna.Pointer recoveredValue4 = ((com.spire.presentation.packages.sprnjn)(this)).spr_u2157__u00AC_();
      com.sun.jna.Pointer recoveredValue5 = ((com.spire.presentation.packages.sprfu)(recoveredValue3)).hb_buffer_get_glyph_positions((com.sun.jna.Pointer)(recoveredValue4), (com.sun.jna.ptr.IntByReference)(recoveredValue2));
      com.sun.jna.Pointer recoveredValue6 = recoveredValue5;
      int recoveredValue7 = ((com.sun.jna.ptr.IntByReference)(recoveredValue2)).getValue();
      int recoveredValue8 = recoveredValue7;
      com.spire.presentation.packages.sprmmn recoveredValue10 = new com.spire.presentation.packages.sprmmn((com.sun.jna.Pointer)(recoveredValue6));
      com.sun.jna.Structure[] recoveredValue11 = ((com.spire.presentation.packages.sprmmn)(recoveredValue10)).toArray((int)(recoveredValue8));
      com.spire.presentation.packages.sprmmn[] recoveredValue12 = (com.spire.presentation.packages.sprmmn[])((java.lang.Object)(recoveredValue11));
      com.spire.presentation.packages.sprmmn[] recoveredValue13 = (com.spire.presentation.packages.sprmmn[])((java.lang.Object)(recoveredValue12));
      return (com.spire.presentation.packages.sprmmn[])(recoveredValue13);
   }

   private com.spire.presentation.packages.sprmqn[] spr_u322B__u20E1__u2506_() {
      com.sun.jna.ptr.IntByReference recoveredValue1 = new com.sun.jna.ptr.IntByReference();
      com.sun.jna.ptr.IntByReference recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprfu recoveredValue3 = com.spire.presentation.packages.sprfu.spr_u2031_;
      com.sun.jna.Pointer recoveredValue4 = ((com.spire.presentation.packages.sprnjn)(this)).spr_u2157__u00AC_();
      com.sun.jna.Pointer recoveredValue5 = ((com.spire.presentation.packages.sprfu)(recoveredValue3)).hb_buffer_get_glyph_infos((com.sun.jna.Pointer)(recoveredValue4), (com.sun.jna.ptr.IntByReference)(recoveredValue2));
      com.sun.jna.Pointer recoveredValue6 = recoveredValue5;
      int recoveredValue7 = ((com.sun.jna.ptr.IntByReference)(recoveredValue2)).getValue();
      int recoveredValue8 = recoveredValue7;
      com.spire.presentation.packages.sprmqn recoveredValue10 = new com.spire.presentation.packages.sprmqn((com.sun.jna.Pointer)(recoveredValue6));
      com.sun.jna.Structure[] recoveredValue11 = ((com.spire.presentation.packages.sprmqn)(recoveredValue10)).toArray((int)(recoveredValue8));
      com.spire.presentation.packages.sprmqn[] recoveredValue12 = (com.spire.presentation.packages.sprmqn[])((java.lang.Object)(recoveredValue11));
      com.spire.presentation.packages.sprmqn[] recoveredValue13 = (com.spire.presentation.packages.sprmqn[])((java.lang.Object)(recoveredValue12));
      return (com.spire.presentation.packages.sprmqn[])(recoveredValue13);
   }
}
