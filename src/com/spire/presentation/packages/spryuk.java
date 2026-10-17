package com.spire.presentation.packages;

public final class spryuk implements sprut {
   private final boolean spr_u2020_;
   private final byte[] spr_u2026_;
   private final byte[] spr_u203C_;
   private static final int spr_u201D_ = 32;
   private final int spr_u2031_;

   public byte[] spr_u2535__uFE3B_/* $VF was: spr┵︻ */() {
      return this.spr_u203C_;
   }

   public boolean spr_u250B__uFE34_/* $VF was: spr┋︴ */() {
      return this.spr_u2020_;
   }

   public int spr_u2557__uFE3C_/* $VF was: spr╗︼ */() {
      return this.spr_u2031_;
   }

   public static com.spire.presentation.packages.spryuk spr_u322B__u20E1__uFE3B_(byte[] arg0, byte[] arg1, int arg2) {
      com.spire.presentation.packages.spryuk recoveredValue1 = new com.spire.presentation.packages.spryuk((byte[])(arg0), (byte[])(arg1), (int)(arg2), (boolean)(((1 & 1) != 0)));
      return (com.spire.presentation.packages.spryuk)(recoveredValue1);
   }

   public static com.spire.presentation.packages.spryuk spr_u2539__uFE3C_(byte[] arg0, byte[] arg1) {
      com.spire.presentation.packages.spryuk recoveredValue1 = new com.spire.presentation.packages.spryuk((byte[])(arg0), (byte[])(arg1), (int)(32), (boolean)(((0 & 1) != 0)));
      return (com.spire.presentation.packages.spryuk)(recoveredValue1);
   }

   public byte[] spr_u253D__uFE34_/* $VF was: spr┽︴ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2026_);
   }


   private spryuk(byte[] arg0, byte[] arg1, int arg2, boolean arg3) {
      super();
      if (!(arg0 != null)) {
         java.lang.IllegalArgumentException recoveredValue3 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprpfm.spr_u2156__u201C_((java.lang.String)(("\u001d;\u0017_\u001a;.~-n5i9h|P5;tz|h9~82|z/;5u,n("))))));
         throw recoveredValue3;
      }
      byte[] recoveredValue4 = com.spire.presentation.packages.sproze.spr_u2592__u201D_((byte[])(arg0));
      this.spr_u203C_ = recoveredValue4;
      if (arg1 != null) {
         byte[] recoveredValue5 = com.spire.presentation.packages.sproze.spr_u2592__u201D_((byte[])(arg1));
         this.spr_u2026_ = recoveredValue5;
         if (arg2 == 8) {
            this.spr_u2031_ = arg2;
            this.spr_u2020_ = arg3;
            return;
         } else {
            if (arg2 == 16) {
               this.spr_u2031_ = arg2;
               this.spr_u2020_ = arg3;
               return;
            } else {
               if (arg2 == 24) {
                  this.spr_u2031_ = arg2;
                  this.spr_u2020_ = arg3;
                  return;
               } else {
                  if (!(arg2 == 32)) {
                     java.lang.IllegalArgumentException recoveredValue9 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprxfca.spr_u2156__u201C_((java.lang.String)(("n\u000eL\fV\u0003\u0002\u0004DKA\u0004W\u0005V\u000ePKQ\u0003M\u001eN\u000f\u0002\tGK\u001aG\u0002Z\u0014G\u0002Y\u0016KM\u0019\u0002X\u0010"))))));
                     throw recoveredValue9;
                  }
                  this.spr_u2031_ = arg2;
                  this.spr_u2020_ = arg3;
                  return;
               }
            }
         }
      } else {
         byte[] recoveredValue10 = new byte[0];
         this.spr_u2026_ = recoveredValue10;
         if (arg2 == 8) {
            this.spr_u2031_ = arg2;
            this.spr_u2020_ = arg3;
            return;
         } else {
            if (arg2 == 16) {
               this.spr_u2031_ = arg2;
               this.spr_u2020_ = arg3;
               return;
            } else {
               if (arg2 == 24) {
                  this.spr_u2031_ = arg2;
                  this.spr_u2020_ = arg3;
                  return;
               } else {
                  if (!(arg2 == 32)) {
                     java.lang.IllegalArgumentException recoveredValue14 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprxfca.spr_u2156__u201C_((java.lang.String)(("n\u000eL\fV\u0003\u0002\u0004DKA\u0004W\u0005V\u000ePKQ\u0003M\u001eN\u000f\u0002\tGK\u001aG\u0002Z\u0014G\u0002Y\u0016KM\u0019\u0002X\u0010"))))));
                     throw recoveredValue14;
                  }
                  this.spr_u2031_ = arg2;
                  this.spr_u2020_ = arg3;
                  return;
               }
            }
         }
      }
   }
}
