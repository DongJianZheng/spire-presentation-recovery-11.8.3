package com.spire.presentation.packages;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Date;

public class sprpzg {
   public static final char spr_u201C_ = 'b';
   public sprucm spr_u2018_;
   public static final char spr_u2020_ = 'u';
   public static final char spr_u2026_ = 't';
   public static final char spr_u203C_ = 'm';
   public static final Date spr_u201D_ = new Date(0L);
   public static final String spr_u2031_ = "_CONSOLE";

   public sprpzg(InputStream inputstream) throws IOException {
      this(sprnqg.spr_u251F__u232B_/* $VF was: spr┟⌫ */(inputstream, 11));
   }

   public InputStream spr_u2514__u232C_/* $VF was: spr└⌬ */() {
      return this.spr_u2530__uFEFF__u2014_/* $VF was: spr┰﻿— */();
   }

   public sprpzg(byte[] abyte) throws IOException {
      this(sprnqg.spr_u251F__u232B_/* $VF was: spr┟⌫ */(new ByteArrayInputStream(abyte), 11));
   }

   public sprpzg(sprmam sprmam) throws IOException {
      sprtzl sprtzl;
      if (!((sprtzl = sprmam.spr_u2446__u2476_/* $VF was: spr⑆⑶ */()) instanceof sprucm)) {
         throw new IOException(
            new StringBuilder()
               .insert(0, sprwzq.spr_u2156__u201C_/* $VF was: spr⅖“ */("+\u000b;\u001d.\u0000=\u0011;\u0001~\u0015?\u00065\u0000*E7\u000b~\u0016*\u0017;\u00043_~"))
               .append(sprtzl)
               .toString()
         );
      }

      this.spr_u2018_ = (sprucm)sprtzl;
   }

   public byte[] spr_u3181__u232C_/* $VF was: sprㆁ⌬ */() {
      return this.spr_u2018_.spr_u3181__u232C_/* $VF was: sprㆁ⌬ */();
   }

   public int spr_u2440__u00AC_/* $VF was: spr⑀¬ */() {
      return this.spr_u2018_.spr_u2440__u00AC_/* $VF was: spr⑀¬ */();
   }

   public InputStream spr_u2530__uFEFF__u2014_/* $VF was: spr┰﻿— */() {
      return this.spr_u2018_.spr_u2530__uFEFF__u2014_/* $VF was: spr┰﻿— */();
   }

   public String spr_u2509__u2021_/* $VF was: spr┉‡ */() {
      return this.spr_u2018_.spr_u2509__u2021_/* $VF was: spr┉‡ */();
   }

   public Date spr_u25A9__u232B_/* $VF was: spr▩⌫ */() {
      return new Date(this.spr_u2018_.spr_u25A9__u232B_/* $VF was: spr▩⌫ */());
   }
}
