package com.spire.presentation.packages;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;

public class sprjma {
   private static final sprg spr_u2031_ = new sproua();

   public static byte[] spr_u25A9__uFEFF__u2014_/* $VF was: spr▩﻿— */(byte[] abyte) {
      ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();

      try {
         spr_u2031_.spr_u2013_/* $VF was: spr– */(abyte, 0, abyte.length, bytearrayoutputstream);
      } catch (Exception exception) {
         throw new sprtra(
            new StringBuilder()
               .insert(0, sprawha.spr_u2156__u201C_/* $VF was: spr⅖“ */("W{QfBw[l\\#VfQlVj\\d\u0012V`O\u0012pSeW#PbAf\u00047\u0012pFq[mU9\u0012"))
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
         throw new sprgpa(
            new StringBuilder()
               .insert(0, sprwwn.spr_u2156__u201C_/* $VF was: spr⅖“ */("h-n0}!d:cuh;n:i<c2-\u0000_\u0019-&l3huo4~0;a-1l!lo-"))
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

   public static byte[] spr_u250A__u201D_/* $VF was: spr┊” */(String s) {
      ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();

      try {
         spr_u2031_.spr_u2026_/* $VF was: spr… */(s, bytearrayoutputstream);
      } catch (Exception exception) {
         throw new sprtra(
            new StringBuilder()
               .insert(0, sprawha.spr_u2156__u201C_/* $VF was: spr⅖“ */("W{QfBw[l\\#VfQlVj\\d\u0012V`O\u0012pSeW#PbAf\u00047\u0012pFq[mU9\u0012"))
               .append(exception.getMessage())
               .toString(),
            exception
         );
      }

      return bytearrayoutputstream.toByteArray();
   }

   public static int spr_u2513__u201D_/* $VF was: spr┓” */(byte[] abyte, OutputStream outputstream) throws IOException {
      return spr_u2031_.spr_u2030_/* $VF was: spr‰ */(abyte, 0, abyte.length, outputstream);
   }
}
