package com.spire.presentation.packages;

public final class sprrdd implements sprel {
   private final byte[] spr_u2018_;
   private final byte[] spr_u2020_;
   private final boolean spr_u2026_;
   private static final int spr_u203C_ = -1;
   private final int spr_u201D_;
   private final byte[] spr_u2031_;

   public byte[] spr_u252A_/* $VF was: spr┪ */() {
      return this.spr_u2031_;
   }

   public static com.spire.presentation.packages.sprrdd spr_u3020__uFE3B_(byte[] arg0, byte[] arg1, byte[] arg2, int arg3) {
      if (arg3 == 8) {
         com.spire.presentation.packages.sprrdd recoveredValue1 = new com.spire.presentation.packages.sprrdd((byte[])(arg0), (byte[])(arg1), (byte[])(arg2), (int)(arg3), (boolean)(((1 & 1) != 0)));
         return (com.spire.presentation.packages.sprrdd)(recoveredValue1);
      } else {
         if (arg3 == 16) {
            com.spire.presentation.packages.sprrdd recoveredValue3 = new com.spire.presentation.packages.sprrdd((byte[])(arg0), (byte[])(arg1), (byte[])(arg2), (int)(arg3), (boolean)(((1 & 1) != 0)));
            return (com.spire.presentation.packages.sprrdd)(recoveredValue3);
         } else {
            if (arg3 == 24) {
               com.spire.presentation.packages.sprrdd recoveredValue5 = new com.spire.presentation.packages.sprrdd((byte[])(arg0), (byte[])(arg1), (byte[])(arg2), (int)(arg3), (boolean)(((1 & 1) != 0)));
               return (com.spire.presentation.packages.sprrdd)(recoveredValue5);
            } else {
               if (!(arg3 == 32)) {
                  java.lang.IllegalArgumentException recoveredValue9 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprywe.spr_u2156__u201C_((java.lang.String)(("\u001f<=>'1s65y06&7'<!y 1<,?=s;6ykusheuskgy<+sja"))))));
                  throw recoveredValue9;
               }
               com.spire.presentation.packages.sprrdd recoveredValue11 = new com.spire.presentation.packages.sprrdd((byte[])(arg0), (byte[])(arg1), (byte[])(arg2), (int)(arg3), (boolean)(((1 & 1) != 0)));
               return (com.spire.presentation.packages.sprrdd)(recoveredValue11);
            }
         }
      }
   }

   public int spr_u2557__uFE3C_/* $VF was: spr╗︼ */() {
      return this.spr_u201D_;
   }

   public static com.spire.presentation.packages.sprrdd spr_u233E__uFE3B_(byte[] arg0, byte[] arg1, byte[] arg2) {
      com.spire.presentation.packages.sprrdd recoveredValue1 = new com.spire.presentation.packages.sprrdd((byte[])(arg0), (byte[])(arg1), (byte[])(arg2), (int)(-1), (boolean)(((0 & 1) != 0)));
      return (com.spire.presentation.packages.sprrdd)(recoveredValue1);
   }

   public boolean spr_u250B__uFE34_/* $VF was: spr┋︴ */() {
      return this.spr_u2026_;
   }

   public byte[] spr_u2535__uFE3B_/* $VF was: spr┵︻ */() {
      return this.spr_u2020_;
   }

   public byte[] spr_u253D__uFE34_/* $VF was: spr┽︴ */() {
      return sprzra.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2018_);
   }


   private sprrdd(byte[] arg0, byte[] arg1, byte[] arg2, int arg3, boolean arg4) {
      super();
      if (!(arg0 != null)) {
         java.lang.IllegalArgumentException recoveredValue3 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprbff.spr_u2156__u201C_((java.lang.String)(("i<cXn<ZyYiAnMo\bWA<\u0000}\boMyL5\b}[<ArXi\\"))))));
         throw recoveredValue3;
      }
      byte[] recoveredValue4 = com.spire.presentation.packages.sprzra.spr_u2592__u201D_((byte[])(arg0));
      this.spr_u2020_ = recoveredValue4;
      if (arg2 != null) {
         byte[] recoveredValue5 = com.spire.presentation.packages.sprzra.spr_u2592__u201D_((byte[])(arg2));
         this.spr_u2018_ = recoveredValue5;
         this.spr_u201D_ = arg3;
         if (arg1 != null) {
            byte[] recoveredValue6 = com.spire.presentation.packages.sprzra.spr_u2592__u201D_((byte[])(arg1));
            this.spr_u2031_ = recoveredValue6;
            this.spr_u2026_ = arg4;
            return;
         } else {
            byte[] recoveredValue7 = new byte[0];
            this.spr_u2031_ = recoveredValue7;
            this.spr_u2026_ = arg4;
            return;
         }
      } else {
         byte[] recoveredValue8 = new byte[0];
         this.spr_u2018_ = recoveredValue8;
         this.spr_u201D_ = arg3;
         if (arg1 != null) {
            byte[] recoveredValue9 = com.spire.presentation.packages.sprzra.spr_u2592__u201D_((byte[])(arg1));
            this.spr_u2031_ = recoveredValue9;
            this.spr_u2026_ = arg4;
            return;
         } else {
            byte[] recoveredValue10 = new byte[0];
            this.spr_u2031_ = recoveredValue10;
            this.spr_u2026_ = arg4;
            return;
         }
      }
   }
}
