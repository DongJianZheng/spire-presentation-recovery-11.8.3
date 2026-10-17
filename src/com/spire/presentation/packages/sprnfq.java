package com.spire.presentation.packages;

import com.spire.presentation.pdf.security.PdfPermissionsFlags;

// $VF: synthetic class
public class sprnfq {
   public static final int[] spr_u2031_;

   static {
      int[] aint = new int[PdfPermissionsFlags.values().length];
      boolean flag = true;
      spr_u2031_ = aint;

      try {
         spr_u2031_[PdfPermissionsFlags.None.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror9) {
      }

      try {
         spr_u2031_[PdfPermissionsFlags.Default.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror8) {
      }

      try {
         spr_u2031_[PdfPermissionsFlags.Print.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror7) {
      }

      try {
         spr_u2031_[PdfPermissionsFlags.Edit_Content.ordinal()] = 4;
      } catch (NoSuchFieldError nosuchfielderror6) {
      }

      try {
         spr_u2031_[PdfPermissionsFlags.Copy_Content.ordinal()] = 5;
      } catch (NoSuchFieldError nosuchfielderror5) {
      }

      try {
         spr_u2031_[PdfPermissionsFlags.Edit_Annotations.ordinal()] = 6;
      } catch (NoSuchFieldError nosuchfielderror4) {
      }

      try {
         spr_u2031_[PdfPermissionsFlags.Fill_Fields.ordinal()] = 7;
      } catch (NoSuchFieldError nosuchfielderror3) {
      }

      try {
         spr_u2031_[PdfPermissionsFlags.Accessibility_Copy_Content.ordinal()] = 8;
      } catch (NoSuchFieldError nosuchfielderror2) {
      }

      try {
         spr_u2031_[PdfPermissionsFlags.Assemble_Document.ordinal()] = 9;
      } catch (NoSuchFieldError nosuchfielderror1) {
      }

      try {
         spr_u2031_[PdfPermissionsFlags.Full_Quality_Print.ordinal()] = 10;
      } catch (NoSuchFieldError nosuchfielderror) {
      }
   }
}
