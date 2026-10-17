package com.spire.presentation.packages;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;

public class sprmma {
   private static final sprg spr_u2031_ = new sprnpa();

   public static String spr_u2510__u201D_/* $VF was: spr┐” */(byte[] abyte, int i, int j) {
      return sprywa.spr_u25D1__u2019_/* $VF was: spr◑’ */(spr_u233B__u201D_/* $VF was: spr⌻” */(abyte, i, j));
   }

   public static int spr_u2513__u201D_/* $VF was: spr┓” */(byte[] abyte, OutputStream outputstream) throws IOException {
      return spr_u2031_.spr_u2030_/* $VF was: spr‰ */(abyte, 0, abyte.length, outputstream);
   }

   public static byte[] spr_u25A9__uFEFF__u2014_/* $VF was: spr▩﻿— */(byte[] abyte) {
      ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();

      try {
         spr_u2031_.spr_u2013_/* $VF was: spr– */(abyte, 0, abyte.length, bytearrayoutputstream);
      } catch (Exception exception) {
         throw new sprtra(
            new StringBuilder()
               .insert(
                  0,
                  sprjpfa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "\u001c\u0004\u001a\u0019\t\b\u0010\u0013\u0017\\\u001d\u0019\u001a\u0013\u001d\u0015\u0017\u001bY4\u001c\u0004Y\u0018\u0018\b\u0018FY"
                  )
               )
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
         throw new sprtra(
            new StringBuilder()
               .insert(0, sprsso.spr_u2156__u201C_/* $VF was: spr⅖“ */("[8]%N4W/P`Z%]/Z)P'\u001e\b[8\u001e3J2W.Yz\u001e"))
               .append(exception.getMessage())
               .toString(),
            exception
         );
      }

      return bytearrayoutputstream.toByteArray();
   }

   public static byte[] spr_u251C__u201D_/* $VF was: spr├” */(byte[] abyte) {
      return spr_u233B__u201D_/* $VF was: spr⌻” */(abyte, 0, abyte.length);
   }

   public static int spr_u2030_/* $VF was: spr‰ */(byte[] abyte, int i, int j, OutputStream outputstream) throws IOException {
      return spr_u2031_.spr_u2030_/* $VF was: spr‰ */(abyte, i, j, outputstream);
   }

   public static byte[] spr_u233B__u201D_/* $VF was: spr⌻” */(byte[] abyte, int i, int j) {
      ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();

      try {
         spr_u2031_.spr_u2030_/* $VF was: spr‰ */(abyte, i, j, bytearrayoutputstream);
      } catch (Exception exception) {
         throw new sprgpa(
            new StringBuilder()
               .insert(
                  0,
                  sprjpfa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "\u001c\u0004\u001a\u0019\t\b\u0010\u0013\u0017\\\u001c\u0012\u001a\u0013\u001d\u0015\u0017\u001bY4\u001c\u0004Y\u000f\r\u000e\u0010\u0012\u001eFY"
                  )
               )
               .append(exception.getMessage())
               .toString(),
            exception
         );
      }

      return bytearrayoutputstream.toByteArray();
   }

   public static String spr_u252A__u201D_/* $VF was: spr┪” */(byte[] abyte) {
      return spr_u2510__u201D_/* $VF was: spr┐” */(abyte, 0, abyte.length);
   }

   public static int spr_u2026_/* $VF was: spr… */(String s, OutputStream outputstream) throws IOException {
      return spr_u2031_.spr_u2026_/* $VF was: spr… */(s, outputstream);
   }
}
