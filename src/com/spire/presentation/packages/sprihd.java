package com.spire.presentation.packages;

public final class sprihd implements sprel {
   private final byte[] spr_u2020_;
   private final boolean spr_u2026_;
   private final int spr_u203C_;
   private final byte[] spr_u201D_;
   private static final int spr_u2031_ = 32;

   public byte[] spr_u2535__uFE3B_/* $VF was: spr┵︻ */() {
      return this.spr_u2020_;
   }

   public static com.spire.presentation.packages.sprihd spr_u322B__u20E1__uFE3B_(byte[] arg0, byte[] arg1, int arg2) {
      com.spire.presentation.packages.sprihd recoveredValue1 = new com.spire.presentation.packages.sprihd((byte[])(arg0), (byte[])(arg1), (int)(arg2), (boolean)(((1 & 1) != 0)));
      return (com.spire.presentation.packages.sprihd)(recoveredValue1);
   }

   public static com.spire.presentation.packages.sprihd spr_u2539__uFE3C_(byte[] arg0, byte[] arg1) {
      com.spire.presentation.packages.sprihd recoveredValue1 = new com.spire.presentation.packages.sprihd((byte[])(arg0), (byte[])(arg1), (int)(32), (boolean)(((0 & 1) != 0)));
      return (com.spire.presentation.packages.sprihd)(recoveredValue1);
   }

   public int spr_u2557__uFE3C_/* $VF was: spr╗︼ */() {
      return this.spr_u203C_;
   }

   public byte[] spr_u253D__uFE34_/* $VF was: spr┽︴ */() {
      return sprzra.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u201D_);
   }

   public boolean spr_u250B__uFE34_/* $VF was: spr┋︴ */() {
      return this.spr_u2026_;
   }


   private sprihd(byte[] arg0, byte[] arg1, int arg2, boolean arg3) {
      super();
      if (!(arg0 != null)) {
         java.lang.IllegalArgumentException recoveredValue3 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.spriln.spr_u2156__u201C_((java.lang.String)(("VP\\4QPe\u0015f\u0005~\u0002r\u00037;~P?\u00117\u0003r\u0015sY7\u0011dP~\u001eg\u0005c"))))));
         throw recoveredValue3;
      }
      byte[] recoveredValue4 = com.spire.presentation.packages.sprzra.spr_u2592__u201D_((byte[])(arg0));
      this.spr_u2020_ = recoveredValue4;
      if (arg1 != null) {
         byte[] recoveredValue5 = com.spire.presentation.packages.sprzra.spr_u2592__u201D_((byte[])(arg1));
         this.spr_u201D_ = recoveredValue5;
         if (arg2 == 8) {
            this.spr_u203C_ = arg2;
            this.spr_u2026_ = arg3;
            return;
         } else {
            if (arg2 == 16) {
               this.spr_u203C_ = arg2;
               this.spr_u2026_ = arg3;
               return;
            } else {
               if (arg2 == 24) {
                  this.spr_u203C_ = arg2;
                  this.spr_u2026_ = arg3;
                  return;
               } else {
                  if (!(arg2 == 32)) {
                     java.lang.IllegalArgumentException recoveredValue9 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprned.spr_u2156__u201C_((java.lang.String)(("W$u&o);.}ax.n/o$iah)t4w%;#~a#m;p-m;s/at3;r)"))))));
                     throw recoveredValue9;
                  }
                  this.spr_u203C_ = arg2;
                  this.spr_u2026_ = arg3;
                  return;
               }
            }
         }
      } else {
         byte[] recoveredValue10 = new byte[0];
         this.spr_u201D_ = recoveredValue10;
         if (arg2 == 8) {
            this.spr_u203C_ = arg2;
            this.spr_u2026_ = arg3;
            return;
         } else {
            if (arg2 == 16) {
               this.spr_u203C_ = arg2;
               this.spr_u2026_ = arg3;
               return;
            } else {
               if (arg2 == 24) {
                  this.spr_u203C_ = arg2;
                  this.spr_u2026_ = arg3;
                  return;
               } else {
                  if (!(arg2 == 32)) {
                     java.lang.IllegalArgumentException recoveredValue14 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprned.spr_u2156__u201C_((java.lang.String)(("W$u&o);.}ax.n/o$iah)t4w%;#~a#m;p-m;s/at3;r)"))))));
                     throw recoveredValue14;
                  }
                  this.spr_u203C_ = arg2;
                  this.spr_u2026_ = arg3;
                  return;
               }
            }
         }
      }
   }
}
