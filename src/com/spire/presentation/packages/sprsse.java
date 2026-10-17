package com.spire.presentation.packages;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;

public class sprsse {
   private static final sprtf spr_u2031_ = new sprene();

   public static int spr_u2513__u201D_/* $VF was: spr┓” */(byte[] abyte, OutputStream outputstream) throws IOException {
      return spr_u2031_.spr_u2030_/* $VF was: spr‰ */(abyte, 0, abyte.length, outputstream);
   }

   public static byte[] spr_u25A9__uFEFF__u2014_/* $VF was: spr▩﻿— */(byte[] abyte) {
      ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();

      try {
         spr_u2031_.spr_u2013_/* $VF was: spr– */(abyte, 0, abyte.length, bytearrayoutputstream);
      } catch (Exception exception) {
         throw new sprqve(
            new StringBuilder()
               .insert(0, spruao.spr_u2156__u201C_/* $VF was: spr⅖“ */("PnVsEb\\y[6QsVyQ\u007f[q\u0015CgZ\u0015eTpP6WwFs\u0003\"\u0015eAd\\xR,\u0015"))
               .append(exception.getMessage())
               .toString(),
            exception
         );
      }

      return bytearrayoutputstream.toByteArray();
   }

   public static byte[] spr_u250A__u201D_/* $VF was: spr┊” */(String s) {
      ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();

      try {
         spr_u2031_.spr_u2026_/* $VF was: spr… */(s, bytearrayoutputstream);
      } catch (Exception exception) {
         throw new sprqve(
            new StringBuilder()
               .insert(0, sprlob.spr_u2156__u201C_/* $VF was: spr⅖“ */("nGhZ{KbPe\u001foZhPoVeX+jYs+LjYn\u001fi^xZ=\u000b+L\u007fMbQl\u0005+"))
               .append(exception.getMessage())
               .toString(),
            exception
         );
      }

      return bytearrayoutputstream.toByteArray();
   }

   public static byte[] spr_u251C__u201D_/* $VF was: spr├” */(byte[] abyte) {
      ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();

      try {
         spr_u2031_.spr_u2030_/* $VF was: spr‰ */(abyte, 0, abyte.length, bytearrayoutputstream);
      } catch (Exception exception) {
         throw new sprioe(
            new StringBuilder()
               .insert(0, spruao.spr_u2156__u201C_/* $VF was: spr⅖“ */("PnVsEb\\y[6PxVyQ\u007f[q\u0015CgZ\u0015eTpP6WwFs\u0003\"\u0015rTbT,\u0015"))
               .append(exception.getMessage())
               .toString(),
            exception
         );
      }

      return bytearrayoutputstream.toByteArray();
   }

   public static int spr_u232C__u201D_/* $VF was: spr⌬” */(byte[] abyte, OutputStream outputstream) throws IOException {
      return spr_u2031_.spr_u2013_/* $VF was: spr– */(abyte, 0, abyte.length, outputstream);
   }

   public static int spr_u2026_/* $VF was: spr… */(String s, OutputStream outputstream) throws IOException {
      return spr_u2031_.spr_u2026_/* $VF was: spr… */(s, outputstream);
   }
}
