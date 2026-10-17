package com.spire.presentation.packages;

public final class spritk implements sprut {
   private final byte[] spr_u2018_;
   private final byte[] spr_u2020_;
   private final boolean spr_u2026_;
   private final int spr_u203C_;
   private final byte[] spr_u201D_;
   private static final int spr_u2031_ = -1;

   public int spr_u2557__uFE3C_/* $VF was: spr╗︼ */() {
      return this.spr_u203C_;
   }

   public static com.spire.presentation.packages.spritk spr_u3020__uFE3B_(byte[] arg0, byte[] arg1, byte[] arg2, int arg3) {
      if (arg3 == 8) {
         com.spire.presentation.packages.spritk recoveredValue1 = new com.spire.presentation.packages.spritk((byte[])(arg0), (byte[])(arg1), (byte[])(arg2), (int)(arg3), (boolean)(((1 & 1) != 0)));
         return (com.spire.presentation.packages.spritk)(recoveredValue1);
      } else {
         if (arg3 == 16) {
            com.spire.presentation.packages.spritk recoveredValue3 = new com.spire.presentation.packages.spritk((byte[])(arg0), (byte[])(arg1), (byte[])(arg2), (int)(arg3), (boolean)(((1 & 1) != 0)));
            return (com.spire.presentation.packages.spritk)(recoveredValue3);
         } else {
            if (arg3 == 24) {
               com.spire.presentation.packages.spritk recoveredValue5 = new com.spire.presentation.packages.spritk((byte[])(arg0), (byte[])(arg1), (byte[])(arg2), (int)(arg3), (boolean)(((1 & 1) != 0)));
               return (com.spire.presentation.packages.spritk)(recoveredValue5);
            } else {
               if (!(arg3 == 32)) {
                  java.lang.IllegalArgumentException recoveredValue9 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.spryoy.spr_u2156__u201C_((java.lang.String)(("\u0016l4n.azf<)9f/g.l())a5|6mzk?)b%z8l%z;n)5{z:h"))))));
                  throw recoveredValue9;
               }
               com.spire.presentation.packages.spritk recoveredValue11 = new com.spire.presentation.packages.spritk((byte[])(arg0), (byte[])(arg1), (byte[])(arg2), (int)(arg3), (boolean)(((1 & 1) != 0)));
               return (com.spire.presentation.packages.spritk)(recoveredValue11);
            }
         }
      }
   }

   public byte[] spr_u2535__uFE3B_/* $VF was: spr┵︻ */() {
      return this.spr_u201D_;
   }

   public byte[] spr_u252A_/* $VF was: spr┪ */() {
      return this.spr_u2020_;
   }

   public static com.spire.presentation.packages.spritk spr_u233E__uFE3B_(byte[] arg0, byte[] arg1, byte[] arg2) {
      com.spire.presentation.packages.spritk recoveredValue1 = new com.spire.presentation.packages.spritk((byte[])(arg0), (byte[])(arg1), (byte[])(arg2), (int)(-1), (boolean)(((0 & 1) != 0)));
      return (com.spire.presentation.packages.spritk)(recoveredValue1);
   }

   public boolean spr_u250B__uFE34_/* $VF was: spr┋︴ */() {
      return this.spr_u2026_;
   }

   public byte[] spr_u253D__uFE34_/* $VF was: spr┽︴ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2018_);
   }


   private spritk(byte[] arg0, byte[] arg1, byte[] arg2, int arg3, boolean arg4) {
      super();
      if (!(arg0 != null)) {
         java.lang.IllegalArgumentException recoveredValue3 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprcma.spr_u2156__u201C_((java.lang.String)(("\u0006Z\f>\u0001Z5\u001f6\u000f.\b\"\tg1.Zo\u001bg\t\"\u001f#Sg\u001b4Z.\u00147\u000f3"))))));
         throw recoveredValue3;
      }
      byte[] recoveredValue4 = com.spire.presentation.packages.sproze.spr_u2592__u201D_((byte[])(arg0));
      this.spr_u201D_ = recoveredValue4;
      if (arg2 != null) {
         byte[] recoveredValue5 = com.spire.presentation.packages.sproze.spr_u2592__u201D_((byte[])(arg2));
         this.spr_u2018_ = recoveredValue5;
         this.spr_u203C_ = arg3;
         if (arg1 != null) {
            byte[] recoveredValue6 = com.spire.presentation.packages.sproze.spr_u2592__u201D_((byte[])(arg1));
            this.spr_u2020_ = recoveredValue6;
            this.spr_u2026_ = arg4;
            return;
         } else {
            byte[] recoveredValue7 = new byte[0];
            this.spr_u2020_ = recoveredValue7;
            this.spr_u2026_ = arg4;
            return;
         }
      } else {
         byte[] recoveredValue8 = new byte[0];
         this.spr_u2018_ = recoveredValue8;
         this.spr_u203C_ = arg3;
         if (arg1 != null) {
            byte[] recoveredValue9 = com.spire.presentation.packages.sproze.spr_u2592__u201D_((byte[])(arg1));
            this.spr_u2020_ = recoveredValue9;
            this.spr_u2026_ = arg4;
            return;
         } else {
            byte[] recoveredValue10 = new byte[0];
            this.spr_u2020_ = recoveredValue10;
            this.spr_u2026_ = arg4;
            return;
         }
      }
   }
}
