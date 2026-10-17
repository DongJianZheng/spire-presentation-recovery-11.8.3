package com.spire.presentation.packages;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;

public class sprldg extends sprodg implements sprag {
   private final int spr_u201D_;
   private final sprbxf spr_u2031_;

   @Override
   public sprvcg spr_u2121__u2013_/* $VF was: spr℡– */(byte[] abyte) {
      sprkwf sprkwf;
      try {
         sprkwf = com.spire.presentation.packages.sprkwf.spr_u233E__u224B_/* $VF was: spr⌾≋ */(abyte, this.spr_u2535__uFE3C_/* $VF was: spr┵︼ */());
      } catch (IOException ioexception) {
         throw new IllegalStateException(
            new StringBuilder()
               .insert(0, sprlhca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001>\f1\r+B/\u0003-\u0011:B,\u000b8\f>\u0016*\u0010:X\u007f"))
               .append(ioexception.getMessage())
               .toString()
         );
      }

      spruag[] aspruag;
      spruag[] aspruag1 = aspruag = sprkwf.spr_u203C__u224B_/* $VF was: spr‼≋ */();
      return aspruag1[aspruag1.length - 1]
         .spr_u2157_/* $VF was: spr⅗ */()
         .spr_u258C__u2243_/* $VF was: spr▌≃ */(sprkwf.spr_u2046_/* $VF was: spr⁆ */())
         .spr_u2523__u224B_/* $VF was: spr┣≋ */(aspruag);
   }

   public static sprldg spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) throws IOException {
      if (object instanceof sprldg) {
         return (sprldg)object;
      }

      if (object instanceof DataInputStream) {
         int i = ((DataInputStream)object).readInt();
         sprbxf sprbxf = com.spire.presentation.packages.sprbxf.spr_u2531__u201C_/* $VF was: spr┱“ */(object);
         return new sprldg(i, sprbxf);
      }

      if (object instanceof byte[]) {
         DataInputStream datainputstream = null;

         try {
            return spr_u2531__u201C_/* $VF was: spr┱“ */(datainputstream = new DataInputStream(new ByteArrayInputStream((byte[])object)));
         } finally {
            if (datainputstream != null) {
               datainputstream.close();
            }
         }
      } else if (object instanceof InputStream) {
         return spr_u2531__u201C_/* $VF was: spr┱“ */(sprkqe.spr_u203C__u201D_/* $VF was: spr‼” */((InputStream)object));
      } else {
         throw new IllegalArgumentException(new StringBuilder().insert(0, sprniaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("~JsEr_=[|YnN=")).append(object).toString());
      }
   }

   public sprldg(int i, sprbxf sprbxf) {
      super(false);
      this.spr_u201D_ = i;
      this.spr_u2031_ = sprbxf;
   }

   @Override
   public boolean spr_u224B__u2013_(com.spire.presentation.packages.sprvcg arg0) {
      int recoveredValue0 = 0;
      com.spire.presentation.packages.spruag[] recoveredValue1 = ((com.spire.presentation.packages.sprvcg)(arg0)).spr_u2591__u2243_();
      com.spire.presentation.packages.spruag[] recoveredValue2 = recoveredValue1;
      int recoveredValue3 = recoveredValue1.length;
      int recoveredValue4 = ((com.spire.presentation.packages.sprldg)(this)).spr_u2535__uFE3C_();
      int recoveredValue5 = (recoveredValue4 - 1);
      if (recoveredValue3 == recoveredValue5) {
         com.spire.presentation.packages.sprbxf recoveredValue6 = ((com.spire.presentation.packages.sprldg)(this)).spr_u2547__u224B_();
         com.spire.presentation.packages.sprbxf recoveredValue7 = recoveredValue6;
         int recoveredValue8 = 0;
         int recoveredValue9 = (int)(recoveredValue0);
         com.spire.presentation.packages.sprbxf recoveredValue10 = (com.spire.presentation.packages.sprbxf)(recoveredValue7);
         int recoveredValue11 = (int)(recoveredValue8);
         int recoveredValue12 = (int)(0);
         looprecoveredValue13: while (true) {
            int recoveredValue14 = recoveredValue2.length;
            if (recoveredValue12 >= recoveredValue14) {
               if (recoveredValue9 != 0) {
                  boolean recoveredValue15 = ((com.spire.presentation.packages.sprbxf)(recoveredValue10)).spr_u224B__u2013_((com.spire.presentation.packages.sprvcg)(arg0));
                  int recoveredValue16 = (0 & (recoveredValue15 ? 1 : 0));
                  return ((recoveredValue16 & 1) != 0);
               } else {
                  boolean recoveredValue17 = ((com.spire.presentation.packages.sprbxf)(recoveredValue10)).spr_u224B__u2013_((com.spire.presentation.packages.sprvcg)(arg0));
                  int recoveredValue18 = (1 & (recoveredValue17 ? 1 : 0));
                  return ((recoveredValue18 & 1) != 0);
               }
            } else {
               com.spire.presentation.packages.spruag recoveredValue19 = recoveredValue2[recoveredValue11];
               com.spire.presentation.packages.sprlyf recoveredValue20 = ((com.spire.presentation.packages.spruag)(recoveredValue19)).spr_u2046_();
               com.spire.presentation.packages.sprlyf recoveredValue21 = recoveredValue20;
               com.spire.presentation.packages.spruag recoveredValue22 = recoveredValue2[recoveredValue11];
               com.spire.presentation.packages.sprbxf recoveredValue23 = ((com.spire.presentation.packages.spruag)(recoveredValue22)).spr_u2157_();
               byte[] recoveredValue24 = ((com.spire.presentation.packages.sprbxf)(recoveredValue23)).spr_u21C7_();
               byte[] recoveredValue25 = recoveredValue24;
               boolean recoveredValue26 = com.spire.presentation.packages.spruzf.spr_u2544__u224B_((com.spire.presentation.packages.sprbxf)(recoveredValue10), (com.spire.presentation.packages.sprlyf)(recoveredValue21), (byte[])(recoveredValue25));
               if ((recoveredValue26 ? 1 : 0) != 0) {
                  int recoveredValue27 = recoveredValue11 + (1);
                  com.spire.presentation.packages.spruag recoveredValue28 = recoveredValue2[recoveredValue11];
                  com.spire.presentation.packages.sprbxf recoveredValue29 = ((com.spire.presentation.packages.spruag)(recoveredValue28)).spr_u2157_();
                  com.spire.presentation.packages.sprbxf recoveredValue30 = recoveredValue29;
                  int recoveredValue31 = (int)(recoveredValue9);
                  com.spire.presentation.packages.sprbxf recoveredValue32 = (com.spire.presentation.packages.sprbxf)(recoveredValue30);
                  int recoveredValue33 = (int)(recoveredValue27);
                  int recoveredValue34 = (int)(recoveredValue27);
                  recoveredValue9 = recoveredValue31;
                  recoveredValue10 = recoveredValue32;
                  recoveredValue11 = recoveredValue33;
                  recoveredValue12 = recoveredValue34;
                  continue looprecoveredValue13;
               } else {
                  int recoveredValue35 = 1;
                  int recoveredValue36 = recoveredValue11 + (1);
                  com.spire.presentation.packages.spruag recoveredValue37 = recoveredValue2[recoveredValue11];
                  com.spire.presentation.packages.sprbxf recoveredValue38 = ((com.spire.presentation.packages.spruag)(recoveredValue37)).spr_u2157_();
                  com.spire.presentation.packages.sprbxf recoveredValue39 = recoveredValue38;
                  int recoveredValue40 = (int)(recoveredValue35);
                  com.spire.presentation.packages.sprbxf recoveredValue41 = (com.spire.presentation.packages.sprbxf)(recoveredValue39);
                  int recoveredValue42 = (int)(recoveredValue36);
                  int recoveredValue43 = (int)(recoveredValue36);
                  recoveredValue9 = recoveredValue40;
                  recoveredValue10 = recoveredValue41;
                  recoveredValue11 = recoveredValue42;
                  recoveredValue12 = recoveredValue43;
                  continue looprecoveredValue13;
               }
            }
         }
      } else {
         return ((0 & 1) != 0);
      }
   }

   @Override
   public int hashCode() {
      int i = this.spr_u201D_;
      return 31 * i + this.spr_u2031_.hashCode();
   }

   public sprbxf spr_u2547__u224B_/* $VF was: spr╇≋ */() {
      return this.spr_u2031_;
   }

   @Override
   public boolean equals(Object object) {
      if (this == object) {
         return true;
      } else if (object != null && this.getClass() == object.getClass()) {
         sprldg sprldg = (sprldg)object;
         return this.spr_u201D_ != sprldg.spr_u201D_ ? false : this.spr_u2031_.equals(sprldg.spr_u2031_);
      } else {
         return false;
      }
   }

   @Override
   public byte[] spr_u2018_/* $VF was: spr‘ */() throws IOException {
      return sprutf.spr_u215D__u224B_/* $VF was: spr⅝≋ */()
         .spr_u2520__u224B_/* $VF was: spr┠≋ */(this.spr_u201D_)
         .spr_u215C__u224B_/* $VF was: spr⅜≋ */(this.spr_u2031_.spr_u2018_/* $VF was: spr‘ */())
         .spr_u2535__u2013_/* $VF was: spr┵– */();
   }

   public int spr_u2535__uFE3C_/* $VF was: spr┵︼ */() {
      return this.spr_u201D_;
   }
}
