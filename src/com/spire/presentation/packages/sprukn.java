package com.spire.presentation.packages;

import com.sun.jna.Pointer;
import com.sun.jna.ptr.IntByReference;

@sprtea
public class sprukn extends sprcln {
   private sprukn spr_u203C_;
   private sprsrn spr_u201D_;
   private final int spr_u2031_ = 128;

   @Override
   public void spr_u257A__u2502_/* $VF was: spr╺│ */(boolean i) {
      super.spr_u257A__u2502_/* $VF was: spr╺│ */((boolean)i);
   }

   public void spr_u2509__u2506_/* $VF was: spr┉┆ */() {
      sprfu.spr_u2031_.hb_ot_font_set_funcs(this.spr_u2157__u00AC_/* $VF was: spr⅗¬ */());
   }

   public sprukn spr_u222F__u2026_/* $VF was: spr∯… */() {
      return this.spr_u203C_;
   }

   public sprukn(sprukn sprukn) {
      super(Pointer.NULL);
      if (sprukn == null) {
         throw new sprkyja("parent");
      }

      if (sprukn.spr_u2157__u00AC_/* $VF was: spr⅗¬ */() == Pointer.NULL) {
         throw new sprquha("Handle");
      }

      this.spr_u203C_ = sprukn;
      this.spr_u2122__u2507_/* $VF was: spr™┇ */(sprfu.spr_u2031_.hb_font_create_sub_font(sprukn.spr_u2157__u00AC_/* $VF was: spr⅗¬ */()));
      this.spr_u201D_ = new sprsrn(this.spr_u2157__u00AC_/* $VF was: spr⅗¬ */());
   }

   public boolean spr_u233A__u2507_/* $VF was: spr⌺┇ */(int i, int j, int k, int[] aint, int[] aint1) {
      IntByReference intbyreference = new IntByReference(aint[0]);
      IntByReference intbyreference1 = new IntByReference(aint1[0]);
      boolean flag = sprfu.spr_u2031_.hb_font_get_glyph_contour_point_for_origin(this.spr_u2157__u00AC_/* $VF was: spr⅗¬ */(), i, j, k, intbyreference, intbyreference1);
      aint[0] = intbyreference.getValue();
      aint1[0] = intbyreference1.getValue();
      return flag;
   }

   public int spr_u224B__u2506_/* $VF was: spr≋┆ */(int i) {
      return sprfu.spr_u2031_.hb_font_get_glyph_h_advance(this.spr_u2157__u00AC_/* $VF was: spr⅗¬ */(), i);
   }

   public void spr_u21C7__u2507_/* $VF was: spr⇇┇ */(sprnjn sprnjn, sprskn[] asprskn) {
      this.spr_u2502__u2506_/* $VF was: spr│┆ */(sprnjn, asprskn, null);
   }

   public boolean spr_u00A9__u2507_/* $VF was: spr©┇ */(int i, int[] aint, int[] aint1) {
      IntByReference intbyreference = new IntByReference(aint[0]);
      IntByReference intbyreference1 = new IntByReference(aint1[0]);
      boolean flag = false;
      boolean flag1 = sprfu.spr_u2031_.hb_font_get_glyph_h_origin(this.spr_u2157__u00AC_/* $VF was: spr⅗¬ */(), i, intbyreference, intbyreference1);
      aint[0] = intbyreference.getValue();
      aint1[0] = intbyreference1.getValue();
      return flag1;
   }

   public void spr_u2109__u2506_/* $VF was: spr℉┆ */(int i, int j, int[] aint, int[] aint1) {
      IntByReference intbyreference = new IntByReference(aint[0]);
      IntByReference intbyreference1 = new IntByReference(aint1[0]);
      sprfu.spr_u2031_.hb_font_get_glyph_advance_for_direction(this.spr_u2157__u00AC_/* $VF was: spr⅗¬ */(), i, j, intbyreference, intbyreference1);
      aint[0] = intbyreference.getValue();
      aint1[0] = intbyreference1.getValue();
   }

   public void spr_u2502__u2506_/* $VF was: spr│┆ */(sprnjn sprnjn, sprskn[] asprskn, String[] astring) {
      if (sprnjn == null) {
         throw new sprkyja("buffer");
      }

      if (sprnjn.spr_u3181__u2506_/* $VF was: sprㆁ┆ */() == 0) {
         throw new spreica("Buffer's Direction must be valid.");
      }

      if (sprnjn.spr_u322C__u20DD__uFEFF__u2014_/* $VF was: spr㈬⃝﻿— */() != 1) {
         throw new spreica("Buffer's ContentType must of type Unicode.");
      }

      Pointer pointer = asprskn != null && asprskn.length != 0 ? sprcln.spr_u06E9__u2507_/* $VF was: spr۩┇ */(asprskn) : Pointer.NULL;
      Pointer pointer1 = astring != null && astring.length != 0 ? Pointer.NULL : Pointer.NULL;

      Pointer pointer2;
      label42: {
         try {
            sprfu.spr_u2031_
               .hb_shape_full(this.spr_u2157__u00AC_/* $VF was: spr⅗¬ */(), sprnjn.spr_u2157__u00AC_/* $VF was: spr⅗¬ */(), pointer, asprskn == null ? 0 : asprskn.length, Pointer.NULL);
         } catch (Exception exception) {
            System.out.println(exception.getMessage());
            pointer2 = pointer;
            break label42;
         }

         pointer2 = pointer;
      }

      if (pointer2 != Pointer.NULL) {
      }

      if (pointer1 != Pointer.NULL) {
      }
   }

   public sprsrn spr_u2154__u2506_/* $VF was: spr⅔┆ */() {
      return this.spr_u201D_;
   }

   public sprukn(sprvin sprvin) {
      super(Pointer.NULL);
      if (sprvin == null) {
         throw new sprkyja("face");
      }

      this.spr_u2122__u2507_/* $VF was: spr™┇ */(sprfu.spr_u2031_.hb_font_create(sprvin.spr_u2157__u00AC_/* $VF was: spr⅗¬ */()));
      this.spr_u201D_ = new sprsrn(this.spr_u2157__u00AC_/* $VF was: spr⅗¬ */());
   }

   public boolean spr_u3180__u2506_/* $VF was: sprㆀ┆ */(int i, int[] aint, int[] aint1) {
      IntByReference intbyreference = new IntByReference(aint[0]);
      IntByReference intbyreference1 = new IntByReference(aint1[0]);
      boolean flag = sprfu.spr_u2031_.hb_font_get_glyph_v_origin(this.spr_u2157__u00AC_/* $VF was: spr⅗¬ */(), i, intbyreference, intbyreference1);
      aint[0] = intbyreference.getValue();
      aint1[0] = intbyreference1.getValue();
      return flag;
   }

   public void spr_u215C__u2506_/* $VF was: spr⅜┆ */() {
      this.spr_u2122__u2507_/* $VF was: spr™┇ */(sprfu.spr_u2031_.hb_font_reference(this.spr_u2157__u00AC_/* $VF was: spr⅗¬ */()));
   }

   @Override
   public void spr_u00A7__u2506_/* $VF was: spr§┆ */() {
      if (this.spr_u2157__u00AC_/* $VF was: spr⅗¬ */() != Pointer.NULL) {
         sprfu.spr_u2031_.hb_font_destroy(this.spr_u2157__u00AC_/* $VF was: spr⅗¬ */());
      }
   }

   public boolean spr_u203B__u2506_/* $VF was: spr※┆ */(spryon spryon) {
      return sprfu.spr_u2031_.hb_font_get_h_extents(this.spr_u2157__u00AC_/* $VF was: spr⅗¬ */(), spryon);
   }
}
