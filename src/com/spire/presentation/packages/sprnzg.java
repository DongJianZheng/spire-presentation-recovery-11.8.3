package com.spire.presentation.packages;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

/** @deprecated */
public class sprnzg {
   private static final byte[] spr_u203C_ = sprfqe.spr_u250A__u201D_/* $VF was: spr┊” */(
      sprttc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\{^\u000f^\f^\u000f_s^\u000e^\f_\u007f_yZz]y^\u007f^\u000f^~^\u007f_xZzZzZzZz")
   );
   private final sprsm spr_u201D_;
   private final int spr_u2031_;

   public byte[] spr_u2339__u2326_/* $VF was: spr⌹⌦ */(sprlem sprlem, spreuh spreuh, byte[] abyte) throws sprtqg {
      try {
         ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
         byte[] abyte1 = sprlem.spr_u2018_/* $VF was: spr‘ */();
         bytearrayoutputstream.write(abyte1, 1, abyte1.length - 1);
         bytearrayoutputstream.write(18);
         bytearrayoutputstream.write(3);
         bytearrayoutputstream.write(1);
         bytearrayoutputstream.write(this.spr_u201D_.spr_u250F_/* $VF was: spr┏ */());
         bytearrayoutputstream.write(this.spr_u2031_);
         bytearrayoutputstream.write(spr_u203C_);
         bytearrayoutputstream.write(abyte);
         return spr_u25D0__u2326_/* $VF was: spr◐⌦ */(this.spr_u201D_, spreuh, spr_u2511__u2326_/* $VF was: spr┑⌦ */(this.spr_u2031_), bytearrayoutputstream.toByteArray());
      } catch (IOException ioexception) {
         throw new sprtqg(
            new StringBuilder()
               .insert(0, sprttc.spr_u2156__u201C_/* $VF was: spr⅖“ */("-2\u000b/\u0018>\u0001%\u0006j\u0018/\u001a,\u00078\u0005#\u0006-H\u0001,\fRj"))
               .append(ioexception.getMessage())
               .toString(),
            ioexception
         );
      }
   }

   public sprnzg(sprsm sprsm, int i) {
      this.spr_u201D_ = sprsm;
      this.spr_u2031_ = i;
   }

   private static int spr_u2511__u2326_(int arg0) throws com.spire.presentation.packages.sprtqg {
      switch (arg0) {
         case 7: {
         int recoveredValue0 = (int)(16);
         looprecoveredValue1: while (true) {
            if (0 != 0) {
               int recoveredValue2 = (int)(recoveredValue0);
               recoveredValue0 = recoveredValue2;
               continue looprecoveredValue1;
            } else {
               return (int)(recoveredValue0);
            }
         }
         }
         case 8: {
         return (int)(24);
         }
         case 9: {
         return (int)(32);
         }
         default: {
         com.spire.presentation.packages.sprtqg recoveredValue11 = new com.spire.presentation.packages.sprtqg((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.pdf.security.PdfSecurity.spr_u2156__u201C_((java.lang.String)(("\u0012\u0019\f\u0019\b\u0000\tW\u0014\u000e\n\u001a\u0002\u0003\u0015\u001e\u0004W\u0006\u001b\u0000\u0018\u0015\u001e\u0013\u001f\nW.3]W"))))))))).append((int)(arg0))))).toString())));
         throw recoveredValue11;
         }
      }
   }

   private static byte[] spr_u25D0__u2326_(com.spire.presentation.packages.sprsm arg0, com.spire.presentation.packages.spreuh arg1, int arg2, byte[] arg3) throws java.io.IOException {
      com.spire.presentation.packages.sprlsh recoveredValue0 = ((com.spire.presentation.packages.spreuh)(arg1)).spr_u25A8__u203B_();
      byte[] recoveredValue1 = ((com.spire.presentation.packages.sprlsh)(recoveredValue0)).spr_u2018_();
      byte[] recoveredValue2 = recoveredValue1;
      java.io.OutputStream recoveredValue3 = ((com.spire.presentation.packages.sprsm)(arg0)).spr_u233C_();
      java.io.OutputStream recoveredValue4 = recoveredValue3;
      ((java.io.OutputStream)(recoveredValue4)).write((int)(0));
      ((java.io.OutputStream)(recoveredValue4)).write((int)(0));
      ((java.io.OutputStream)(recoveredValue4)).write((int)(0));
      ((java.io.OutputStream)(recoveredValue4)).write((int)(1));
      ((java.io.OutputStream)(recoveredValue4)).write((byte[])(recoveredValue2));
      ((java.io.OutputStream)(recoveredValue4)).write((byte[])(arg3));
      byte[] recoveredValue5 = ((com.spire.presentation.packages.sprsm)(arg0)).spr_u2525_();
      byte[] recoveredValue6 = recoveredValue5;
      byte[] recoveredValue7 = new byte[arg2];
      byte[] recoveredValue8 = recoveredValue7;
      int recoveredValue9 = recoveredValue8.length;
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue6), (int)(0), (java.lang.Object)(recoveredValue8), (int)(0), (int)(recoveredValue9));
      return (byte[])(recoveredValue8);
   }
}
