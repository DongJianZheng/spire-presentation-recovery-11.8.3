package com.spire.presentation.packages;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;

public class sprtue {
   private static final sprtf spr_u2031_ = new spryme();

   public static String spr_u251D__u2021_/* $VF was: spr┝‡ */(byte[] abyte) {
      return spr_uFE3C__u2021_/* $VF was: spr︼‡ */(abyte, 0, abyte.length);
   }

   public static byte[] spr_u250A__u201D_/* $VF was: spr┊” */(String s) {
      int i = s.length() / 4 * 3;
      ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream(i);

      try {
         spr_u2031_.spr_u2026_/* $VF was: spr… */(s, bytearrayoutputstream);
      } catch (Exception exception) {
         throw new sprqve(
            new StringBuilder().insert(0, sprbvh.spr_u2156__u201C_/* $VF was: spr⅖“ */("&;27?0s!<u700:70s72&6cgu !!<=2iu")).append(exception.getMessage()).toString(),
            exception
         );
      }

      return bytearrayoutputstream.toByteArray();
   }

   public static int spr_u2026_/* $VF was: spr… */(String s, OutputStream outputstream) throws IOException {
      return spr_u2031_.spr_u2026_/* $VF was: spr… */(s, outputstream);
   }

   public static byte[] spr_u25A9__uFEFF__u2014_/* $VF was: spr▩﻿— */(byte[] abyte) {
      int i = abyte.length / 4 * 3;
      ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream(i);

      try {
         spr_u2031_.spr_u2013_/* $VF was: spr– */(abyte, 0, abyte.length, bytearrayoutputstream);
      } catch (Exception exception) {
         throw new sprqve(
            new StringBuilder()
               .insert(0, sprqpb.spr_u2156__u201C_/* $VF was: spr⅖“ */("i\u001c}\u0010p\u0017<\u0006sRx\u0017\u007f\u001dx\u0017<\u0010}\u0001yD(Rx\u0013h\u0013&R"))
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

   public static byte[] spr_u251C__u201D_/* $VF was: spr├” */(byte[] abyte) {
      return spr_u233B__u201D_/* $VF was: spr⌻” */(abyte, 0, abyte.length);
   }

   public static byte[] spr_u233B__u201D_/* $VF was: spr⌻” */(byte[] abyte, int i, int j) {
      int k = spr_u2031_.spr_u2555__uFEFF__u2014_/* $VF was: spr╕﻿— */(j);
      ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream(k);

      try {
         spr_u2031_.spr_u2030_/* $VF was: spr‰ */(abyte, i, j, bytearrayoutputstream);
      } catch (Exception exception) {
         throw new sprioe(
            new StringBuilder().insert(0, sprbvh.spr_u2156__u201C_/* $VF was: spr⅖“ */("6-00#!::=u6;0:7<=2s72&6cgu !!<=2iu")).append(exception.getMessage()).toString(),
            exception
         );
      }

      return bytearrayoutputstream.toByteArray();
   }

   public static String spr_uFE3C__u2021_/* $VF was: spr︼‡ */(byte[] abyte, int i, int j) {
      return sprkoe.spr_u25D1__u2019_/* $VF was: spr◑’ */(spr_u233B__u201D_/* $VF was: spr⌻” */(abyte, i, j));
   }

   public static int spr_u2513__u201D_/* $VF was: spr┓” */(byte[] abyte, OutputStream outputstream) throws IOException {
      return spr_u2031_.spr_u2030_/* $VF was: spr‰ */(abyte, 0, abyte.length, outputstream);
   }

   public static int spr_u2013_/* $VF was: spr– */(byte[] abyte, int i, int j, OutputStream outputstream) {
      try {
         return spr_u2031_.spr_u2013_/* $VF was: spr– */(abyte, i, j, outputstream);
      } catch (Exception exception) {
         throw new sprqve(
            new StringBuilder()
               .insert(0, sprqpb.spr_u2156__u201C_/* $VF was: spr⅖“ */("i\u001c}\u0010p\u0017<\u0006sRx\u0017\u007f\u001dx\u0017<\u0010}\u0001yD(Rx\u0013h\u0013&R"))
               .append(exception.getMessage())
               .toString(),
            exception
         );
      }
   }
}
