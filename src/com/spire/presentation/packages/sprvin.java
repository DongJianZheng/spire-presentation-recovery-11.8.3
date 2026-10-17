package com.spire.presentation.packages;

import com.sun.jna.Pointer;

@sprtea
public class sprvin extends sprcln {
   public void spr_u2327__u2506_/* $VF was: spr⌧┆ */(int i) {
      sprfu.spr_u2031_.hb_face_set_upem(this.spr_u2157__u00AC_/* $VF was: spr⅗¬ */(), i);
   }

   public void spr_u215C__u2506_/* $VF was: spr⅜┆ */() {
      this.spr_u2122__u2507_/* $VF was: spr™┇ */(sprfu.spr_u2031_.hb_face_reference(this.spr_u2157__u00AC_/* $VF was: spr⅗¬ */()));
   }

   @Override
   public void spr_u00A7__u2506_/* $VF was: spr§┆ */() {
      if (this.spr_u2157__u00AC_/* $VF was: spr⅗¬ */() != Pointer.NULL) {
         sprfu.spr_u2031_.hb_face_destroy(this.spr_u2157__u00AC_/* $VF was: spr⅗¬ */());
      }
   }

   public void spr_u232E__u2506_/* $VF was: spr⌮┆ */(boolean i) {
      super.spr_u257A__u2502_/* $VF was: spr╺│ */((boolean)i);
   }

   public sprvin(sprijn sprijn, long i) {
      this(sprijn, (int)i);
   }

   public int spr_u250B__u2507_/* $VF was: spr┋┇ */() {
      return sprfu.spr_u2031_.hb_face_get_glyph_count(this.spr_u2157__u00AC_/* $VF was: spr⅗¬ */());
   }

   public sprvin(Pointer pointer) {
      super(pointer);
   }

   public sprvin(sprijn sprijn, int i) {
      this(Pointer.NULL);
      if (sprijn == null) {
         throw new sprkyja("blob");
      }

      if (i < 0) {
         throw new sprawja("index", "Index must be non negative.");
      }

      this.spr_u2122__u2507_/* $VF was: spr™┇ */(sprfu.spr_u2031_.hb_face_create(sprijn.spr_u2157__u00AC_/* $VF was: spr⅗¬ */(), i));
   }

   public int spr_u2505__u2507_/* $VF was: spr┅┇ */() {
      return sprfu.spr_u2031_.hb_face_get_upem(this.spr_u2157__u00AC_/* $VF was: spr⅗¬ */());
   }

   public void spr_u2122__u2505_/* $VF was: spr™┅ */(int i) {
      sprfu.spr_u2031_.hb_face_set_glyph_count(this.spr_u2157__u00AC_/* $VF was: spr⅗¬ */(), i);
   }
}
