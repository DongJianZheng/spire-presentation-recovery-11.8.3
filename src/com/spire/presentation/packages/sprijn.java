package com.spire.presentation.packages;

import com.sun.jna.Pointer;

@sprtea
public class sprijn extends sprcln {
   public boolean spr_u253E__u2506_/* $VF was: spr┾┆ */() {
      return sprfu.spr_u2031_.hb_blob_is_immutable(this.spr_u2157__u00AC_/* $VF was: spr⅗¬ */());
   }

   @Override
   public void spr_u257A__u2502_/* $VF was: spr╺│ */(boolean i) {
      super.spr_u257A__u2502_/* $VF was: spr╺│ */((boolean)i);
   }

   public void spr_u2511__u2506_/* $VF was: spr┑┆ */() {
      sprfu.spr_u2031_.hb_blob_make_immutable(this.spr_u2157__u00AC_/* $VF was: spr⅗¬ */());
   }

   @Override
   public void spr_u00A7__u2506_/* $VF was: spr§┆ */() {
      if (this.spr_u2157__u00AC_/* $VF was: spr⅗¬ */() != Pointer.NULL) {
         sprfu.spr_u2031_.hb_blob_destroy(this.spr_u2157__u00AC_/* $VF was: spr⅗¬ */());
      }
   }

   public static sprijn spr_u222E__u2507_/* $VF was: spr∮┇ */(String s) {
      if (!sprbhja.spr_u2547__u2516_/* $VF was: spr╇┖ */(s)) {
         throw new spreeja("Unable to find file.", s);
      }

      Pointer pointer = sprfu.spr_u2031_.hb_blob_create_from_file(s);
      return new sprijn(pointer);
   }

   public sprijn(Pointer pointer) {
      super(pointer);
   }

   public void spr_u215C__u2506_/* $VF was: spr⅜┆ */() {
      this.spr_u2122__u2507_/* $VF was: spr™┇ */(sprfu.spr_u2031_.hb_blob_reference(this.spr_u2157__u00AC_/* $VF was: spr⅗¬ */()));
   }
}
