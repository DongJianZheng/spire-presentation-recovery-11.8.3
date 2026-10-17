package com.spire.presentation.packages;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;

public class spryqa {
   private static final sprg spr_u2031_ = new spropa();

   public static String spr_uFE3C__u2021_/* $VF was: spr︼‡ */(byte[] abyte, int i, int j) {
      return sprywa.spr_u25D1__u2019_/* $VF was: spr◑’ */(spr_u233B__u201D_/* $VF was: spr⌻” */(abyte, i, j));
   }

   public static byte[] spr_u251C__u201D_/* $VF was: spr├” */(byte[] abyte) {
      return spr_u233B__u201D_/* $VF was: spr⌻” */(abyte, 0, abyte.length);
   }

   public static byte[] spr_u25A9__uFEFF__u2014_/* $VF was: spr▩﻿— */(byte[] abyte) {
      int i = abyte.length / 4 * 3;
      ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream(i);

      try {
         spr_u2031_.spr_u2013_/* $VF was: spr– */(abyte, 0, abyte.length, bytearrayoutputstream);
      } catch (Exception exception) {
         throw new sprtra(
            new StringBuilder()
               .insert(0, sprceaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("[\u0007O\u000bB\f\u000e\u001dAIJ\fM\u0006J\f\u000e\u000bO\u001aK_\u001aIJ\bZ\b\u0014I"))
               .append(exception.getMessage())
               .toString(),
            exception
         );
      }

      return bytearrayoutputstream.toByteArray();
   }

   public static int spr_u2030_/* $VF was: spr‰ */(byte[] abyte, int i, int j, OutputStream outputstream) throws IOException {
      return spr_u2031_.spr_u2030_/* $VF was: spr‰ */(abyte, i, j, outputstream);
   }

   public static int spr_u2513__u201D_/* $VF was: spr┓” */(byte[] abyte, OutputStream outputstream) throws IOException {
      return spr_u2031_.spr_u2030_/* $VF was: spr‰ */(abyte, 0, abyte.length, outputstream);
   }

   public static byte[] spr_u233B__u201D_/* $VF was: spr⌻” */(byte[] abyte, int i, int j) {
      int k = (j + 2) / 3 * 4;
      ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream(k);

      try {
         spr_u2031_.spr_u2030_/* $VF was: spr‰ */(abyte, i, j, bytearrayoutputstream);
      } catch (Exception exception) {
         throw new sprgpa(
            new StringBuilder()
               .insert(0, sproho.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002!\u0004<\u0017-\u000e6\ty\u00027\u00046\u00030\t>G;\u0006*\u0002oSy\u0014-\u00150\t>]y"))
               .append(exception.getMessage())
               .toString(),
            exception
         );
      }

      return bytearrayoutputstream.toByteArray();
   }

   public static byte[] spr_u250A__u201D_/* $VF was: spr┊” */(String s) {
      int i = s.length() / 4 * 3;
      ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream(i);

      try {
         spr_u2031_.spr_u2026_/* $VF was: spr… */(s, bytearrayoutputstream);
      } catch (Exception exception) {
         throw new sprtra(
            new StringBuilder()
               .insert(
                  0, sprceaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("[\u0007O\u000bB\f\u000e\u001dAIJ\fM\u0006J\f\u000e\u000bO\u001aK_\u001aI]\u001d\\\u0000@\u000e\u0014I")
               )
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

   public static String spr_u251D__u2021_/* $VF was: spr┝‡ */(byte[] abyte) {
      return spr_uFE3C__u2021_/* $VF was: spr︼‡ */(abyte, 0, abyte.length);
   }
}
