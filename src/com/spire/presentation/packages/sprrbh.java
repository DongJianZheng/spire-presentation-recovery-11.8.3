package com.spire.presentation.packages;


import com.spire.presentation.packages.sprjah;
import com.spire.presentation.packages.sprkoe;
import com.spire.presentation.packages.sprmvo;
import com.spire.presentation.packages.sprpzg;
import com.spire.presentation.packages.sprqm;
import com.spire.presentation.packages.sprrpk;
import com.spire.presentation.packages.sprzrg;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Date;

public class sprrbh implements sprqm {
   private sprjah spr_u201C_;
   public static final Date spr_u2018_ = sprpzg.spr_u201D_;
   public static final char spr_u2020_ = 'b';
   private boolean spr_u2026_ = false;
   public static final char spr_u203C_ = 't';
   public static final String spr_u201D_ = "_CONSOLE";
   public static final char spr_u2031_ = 'u';

   public OutputStream spr_u2547__u232B_/* $VF was: spr╇⌫ */(OutputStream outputstream, char i, File file1) throws IOException {
      return this.spr_u215F__u232C_/* $VF was: spr⅟⌬ */(outputstream, (char)i, file1.getName(), file1.length(), new Date(file1.lastModified()));
   }

   public sprrbh() {
   }

   public java.io.OutputStream spr_u25D1__u232B_(java.io.OutputStream arg0, char arg1, java.lang.String arg2, java.util.Date arg3, byte[] arg4) throws java.io.IOException {
      com.spire.presentation.packages.sprjah recoveredValue0 = ((com.spire.presentation.packages.sprrbh)(this)).spr_u201C_;
      if (!(recoveredValue0 == null)) {
         java.lang.IllegalStateException recoveredValue4 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprmvo.spr_u2156__u201C_((java.lang.String)(("fJoJsNu@s\u000f`CsJ`Kx\u000fhA!@qJo\u000fr[`[d"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprjah recoveredValue6 = new com.spire.presentation.packages.sprjah((java.io.OutputStream)(arg0), (int)(11), (byte[])(arg4));
      ((com.spire.presentation.packages.sprrbh)(this)).spr_u201C_ = recoveredValue6;
      byte[] recoveredValue7 = com.spire.presentation.packages.sprkoe.spr_u2026__u2021_((java.lang.String)(arg2));
      byte[] recoveredValue8 = recoveredValue7;
      com.spire.presentation.packages.sprjah recoveredValue9 = ((com.spire.presentation.packages.sprrbh)(this)).spr_u201C_;
      long recoveredValue10 = ((java.util.Date)(arg3)).getTime();
      this.spr_u322B__u20E1__u232B_((java.io.OutputStream)(recoveredValue9), (char)(arg1), (byte[])(recoveredValue8), (long)(recoveredValue10));
      com.spire.presentation.packages.sprzrg recoveredValue13 = new com.spire.presentation.packages.sprzrg((java.io.OutputStream)((((com.spire.presentation.packages.sprrbh)(this)).spr_u201C_)), (com.spire.presentation.packages.sprqm)(this));
      return (java.io.OutputStream)(recoveredValue13);
   }

   public java.io.OutputStream spr_u215F__u232C_(java.io.OutputStream arg0, char arg1, java.lang.String arg2, long arg3, java.util.Date arg4) throws java.io.IOException {
      com.spire.presentation.packages.sprjah recoveredValue0 = ((com.spire.presentation.packages.sprrbh)(this)).spr_u201C_;
      if (!(recoveredValue0 == null)) {
         java.lang.IllegalStateException recoveredValue4 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprrpk.spr_u2156__u201C_((java.lang.String)(("`/i/u+s%ujf&u/f.~jn$'%w/ijt>f>b"))))));
         throw recoveredValue4;
      }
      byte[] recoveredValue5 = com.spire.presentation.packages.sprkoe.spr_u2026__u2021_((java.lang.String)(arg2));
      byte[] recoveredValue6 = recoveredValue5;
      com.spire.presentation.packages.sprjah recoveredValue14 = new com.spire.presentation.packages.sprjah((java.io.OutputStream)(arg0), (int)(11), (long)(((((((arg3 + 2L)) + ((long)((recoveredValue6.length))))) + 4L))), (boolean)((((com.spire.presentation.packages.sprrbh)(this)).spr_u2026_)));
      ((com.spire.presentation.packages.sprrbh)(this)).spr_u201C_ = recoveredValue14;
      com.spire.presentation.packages.sprjah recoveredValue15 = ((com.spire.presentation.packages.sprrbh)(this)).spr_u201C_;
      long recoveredValue16 = ((java.util.Date)(arg4)).getTime();
      this.spr_u322B__u20E1__u232B_((java.io.OutputStream)(recoveredValue15), (char)(arg1), (byte[])(recoveredValue6), (long)(recoveredValue16));
      com.spire.presentation.packages.sprzrg recoveredValue19 = new com.spire.presentation.packages.sprzrg((java.io.OutputStream)((((com.spire.presentation.packages.sprrbh)(this)).spr_u201C_)), (com.spire.presentation.packages.sprqm)(this));
      return (java.io.OutputStream)(recoveredValue19);
   }

   @Override
   public void spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */() throws IOException {
      if (this.spr_u201C_ != null) {
         this.spr_u201C_.spr_u2547__uFE34_/* $VF was: spr╇︴ */();
         this.spr_u201C_.flush();
         this.spr_u201C_ = null;
      }
   }

   public sprrbh(boolean i) {
      this.spr_u2026_ = (boolean)i;
   }


   private void spr_u322B__u20E1__u232B_(java.io.OutputStream arg0, char arg1, byte[] arg2, long arg3) throws java.io.IOException {
      ((java.io.OutputStream)(arg0)).write((int)(arg1));
      int recoveredValue0 = arg2.length;
      byte recoveredValue1 = (byte)(recoveredValue0);
      ((java.io.OutputStream)(arg0)).write((int)(recoveredValue1));
      int recoveredValue2 = 0;
      int recoveredValue3 = (int)(recoveredValue2);
      int recoveredValue4 = (int)(0);
      looprecoveredValue5: while (true) {
         int recoveredValue6 = arg2.length;
         if (recoveredValue4 == recoveredValue6) {
            long recoveredValue7 = (arg3 / 1000L);
            long recoveredValue8 = recoveredValue7;
            long recoveredValue9 = (recoveredValue8 >> 24);
            int recoveredValue10 = (int)(recoveredValue9);
            byte recoveredValue11 = (byte)(recoveredValue10);
            ((java.io.OutputStream)(arg0)).write((int)(recoveredValue11));
            long recoveredValue12 = (recoveredValue8 >> 16);
            int recoveredValue13 = (int)(recoveredValue12);
            byte recoveredValue14 = (byte)(recoveredValue13);
            ((java.io.OutputStream)(arg0)).write((int)(recoveredValue14));
            long recoveredValue15 = (recoveredValue8 >> 8);
            int recoveredValue16 = (int)(recoveredValue15);
            byte recoveredValue17 = (byte)(recoveredValue16);
            ((java.io.OutputStream)(arg0)).write((int)(recoveredValue17));
            int recoveredValue18 = (int)(recoveredValue7);
            byte recoveredValue19 = (byte)(recoveredValue18);
            ((java.io.OutputStream)(arg0)).write((int)(recoveredValue19));
            return;
         } else {
            int recoveredValue20 = recoveredValue3 + (1);
            byte recoveredValue21 = arg2[recoveredValue3];
            ((java.io.OutputStream)(arg0)).write((int)(recoveredValue21));
            int recoveredValue22 = (int)(recoveredValue20);
            int recoveredValue23 = (int)(recoveredValue20);
            recoveredValue3 = recoveredValue22;
            recoveredValue4 = recoveredValue23;
            continue looprecoveredValue5;
         }
      }
   }
}
