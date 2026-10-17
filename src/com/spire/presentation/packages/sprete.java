package com.spire.presentation.packages;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;

public class sprete {
   private static final sprtf spr_u2031_ = new sprjoe();

   public static int spr_u2513__u201D_/* $VF was: spr┓” */(byte[] abyte, OutputStream outputstream) throws IOException {
      return spr_u2031_.spr_u2030_/* $VF was: spr‰ */(abyte, 0, abyte.length, outputstream);
   }

   public static byte[] spr_u250A__u201D_/* $VF was: spr┊” */(String s) {
      int i = s.length() / 8 * 5;
      ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream(i);

      try {
         spr_u2031_.spr_u2026_/* $VF was: spr… */(s, bytearrayoutputstream);
      } catch (Exception exception) {
         throw new sprqve(
            new StringBuilder()
               .insert(0, sprssy.spr_u2156__u201C_/* $VF was: spr⅖“ */("C\rW\u0001Z\u0006\u0016\u0017YCR\u0006U\fR\u0006\u0016\u0001W\u0010SP\u0004CE\u0017D\nX\u0004\fC"))
               .append(exception.getMessage())
               .toString(),
            exception
         );
      }

      return bytearrayoutputstream.toByteArray();
   }

   public static int spr_u2026_/* $VF was: spr… */(String s, OutputStream outputstream) throws IOException {
      return spr_u2031_.spr_u2026_/* $VF was: spr… */(s, outputstream);
   }

   public static byte[] spr_u233B__u201D_/* $VF was: spr⌻” */(byte[] abyte, int i, int j) {
      int k = spr_u2031_.spr_u2555__uFEFF__u2014_/* $VF was: spr╕﻿— */(j);
      ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream(k);

      try {
         spr_u2031_.spr_u2030_/* $VF was: spr‰ */(abyte, i, j, bytearrayoutputstream);
      } catch (Exception exception) {
         throw new sprioe(
            new StringBuilder()
               .insert(0, sprzyd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002!\u0004<\u0017-\u000e6\ty\u00027\u00046\u00030\t>G;\u0006*\u0002jUy\u0014-\u00150\t>]y"))
               .append(exception.getMessage())
               .toString(),
            exception
         );
      }

      return bytearrayoutputstream.toByteArray();
   }

   public static String spr_u253A__u222C_/* $VF was: spr┺∬ */(byte[] abyte) {
      return spr_u257D__u222C_/* $VF was: spr╽∬ */(abyte, 0, abyte.length);
   }

   public static byte[] spr_u251C__u201D_/* $VF was: spr├” */(byte[] abyte) {
      return spr_u233B__u201D_/* $VF was: spr⌻” */(abyte, 0, abyte.length);
   }

   public static byte[] spr_u25A9__uFEFF__u2014_/* $VF was: spr▩﻿— */(byte[] abyte) {
      int i = abyte.length / 8 * 5;
      ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream(i);

      try {
         spr_u2031_.spr_u2013_/* $VF was: spr– */(abyte, 0, abyte.length, bytearrayoutputstream);
      } catch (Exception exception) {
         throw new sprqve(
            new StringBuilder()
               .insert(0, sprssy.spr_u2156__u201C_/* $VF was: spr⅖“ */("C\rW\u0001Z\u0006\u0016\u0017YCR\u0006U\fR\u0006\u0016\u0001W\u0010SP\u0004CR\u0002B\u0002\fC"))
               .append(exception.getMessage())
               .toString(),
            exception
         );
      }

      return bytearrayoutputstream.toByteArray();
   }

   public static String spr_u257D__u222C_/* $VF was: spr╽∬ */(byte[] abyte, int i, int j) {
      return sprkoe.spr_u25D1__u2019_/* $VF was: spr◑’ */(spr_u233B__u201D_/* $VF was: spr⌻” */(abyte, i, j));
   }

   public static int spr_u2030_/* $VF was: spr‰ */(byte[] abyte, int i, int j, OutputStream outputstream) throws IOException {
      return spr_u2031_.spr_u2030_/* $VF was: spr‰ */(abyte, i, j, outputstream);
   }

   public static int spr_u2013_/* $VF was: spr– */(byte[] abyte, int i, int j, OutputStream outputstream) {
      try {
         return spr_u2031_.spr_u2013_/* $VF was: spr– */(abyte, i, j, outputstream);
      } catch (Exception exception) {
         throw new sprqve(
            new StringBuilder()
               .insert(0, sprzyd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00127\u0006;\u000b<G-\by\u0003<\u00046\u0003<G;\u0006*\u0002jUy\u00038\u00138]y"))
               .append(exception.getMessage())
               .toString(),
            exception
         );
      }
   }
}
