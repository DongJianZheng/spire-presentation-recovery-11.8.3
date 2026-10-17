package com.spire.presentation.packages;

@sprtea
public class sprdhaa {
   private int spr_u201C_;
   private boolean spr_u2018_;
   private sprfzo spr_u2020_;
   private spryfja spr_u2026_;
   private byte[] spr_u203C_;
   private int spr_u201D_;
   private boolean spr_u2031_;

   @sprtea
   public boolean spr_u2476__u25A7_/* $VF was: spr⑶▧ */() {
      return this.spr_u2018_;
   }

   @sprtea
   public int spr_u2440__u00AC_/* $VF was: spr⑀¬ */() {
      return this.spr_u201D_;
   }

   @sprtea
   public byte[] spr_u2534__u00AE_/* $VF was: spr┴® */() {
      return this.spr_u203C_;
   }

   @sprtea
   public sprdhaa(byte[] abyte, int i, int j, boolean k) {
      if (abyte == null) {
         throw new NullPointerException(sprqpja.spr_u2156__u201C_/* $VF was: spr⅖“ */("@\u0018H\u0003b\u0016R\u0016"));
      }

      this.spr_u203C_ = abyte;
      this.spr_u201D_ = i;
      this.spr_u201C_ = j;
      this.spr_u2018_ = (boolean)k;
   }

   @sprtea
   public int spr_u2156__u00AE_/* $VF was: spr⅖® */() {
      return this.spr_u201C_;
   }

   @sprtea
   public com.spire.presentation.packages.sprfzo spr_u2588__u25A8_() {
      boolean recoveredValue0 = this.spr_u2031_;
      if ((recoveredValue0 ? 1 : 0) != 0) {
         com.spire.presentation.packages.sprfzo recoveredValue1 = this.spr_u2020_;
         return (com.spire.presentation.packages.sprfzo)(recoveredValue1);
      } else {
         com.spire.presentation.packages.sprfzo recoveredValue2 = this.spr_u2551__u25A7_();
         this.spr_u2020_ = recoveredValue2;
         this.spr_u2031_ = ((1 & 1) != 0);
         com.spire.presentation.packages.sprfzo recoveredValue3 = this.spr_u2020_;
         return (com.spire.presentation.packages.sprfzo)(recoveredValue3);
      }
   }

   private com.spire.presentation.packages.sprfzo spr_u2551__u25A7_() {
      try {
         byte[] recoveredValue0 = ((com.spire.presentation.packages.sprdhaa)(this)).spr_u203C_;
         if (!(recoveredValue0 != null)) {
            return (com.spire.presentation.packages.sprfzo)(null);
         }
         java.lang.Object recoveredValue1 = null;
         int recoveredValue2 = ((com.spire.presentation.packages.sprdhaa)(this)).spr_u201D_;
         if (recoveredValue2 != 1) {
            int recoveredValue3 = ((com.spire.presentation.packages.sprdhaa)(this)).spr_u201D_;
            if (recoveredValue3 != 0) {
               if (!(recoveredValue1 != null)) {
                  return (com.spire.presentation.packages.sprfzo)(null);
               }
               com.spire.presentation.packages.sprjzo recoveredValue5 = new com.spire.presentation.packages.sprjzo();
               com.spire.presentation.packages.sprfzo recoveredValue6 = ((com.spire.presentation.packages.sprjzo)(recoveredValue5)).spr_u322E__u20DE__u251C_((byte[])((byte[])(recoveredValue1)), (java.lang.String)(null));
               return (com.spire.presentation.packages.sprfzo)(recoveredValue6);
            } else {
               byte[] recoveredValue7 = ((com.spire.presentation.packages.sprdhaa)(this)).spr_u203C_;
               byte[] recoveredValue8 = com.spire.presentation.packages.sprrhp.spr_u00B6__u2526_((byte[])(recoveredValue7));
               byte[] recoveredValue9 = recoveredValue8;
               if (!(recoveredValue9 != null)) {
                  return (com.spire.presentation.packages.sprfzo)(null);
               }
               com.spire.presentation.packages.sprjzo recoveredValue11 = new com.spire.presentation.packages.sprjzo();
               com.spire.presentation.packages.sprfzo recoveredValue12 = ((com.spire.presentation.packages.sprjzo)(recoveredValue11)).spr_u322E__u20DE__u251C_((byte[])(recoveredValue9), (java.lang.String)(null));
               return (com.spire.presentation.packages.sprfzo)(recoveredValue12);
            }
         } else {
            byte[] recoveredValue13 = ((com.spire.presentation.packages.sprdhaa)(this)).spr_u203C_;
            byte[] recoveredValue14 = recoveredValue13;
            if (!(recoveredValue13 != null)) {
               return (com.spire.presentation.packages.sprfzo)(null);
            }
            com.spire.presentation.packages.sprjzo recoveredValue16 = new com.spire.presentation.packages.sprjzo();
            com.spire.presentation.packages.sprfzo recoveredValue17 = ((com.spire.presentation.packages.sprjzo)(recoveredValue16)).spr_u322E__u20DE__u251C_((byte[])(recoveredValue14), (java.lang.String)(null));
            return (com.spire.presentation.packages.sprfzo)(recoveredValue17);
         }
      } catch (java.lang.Exception recoveredValue18) {
         return (com.spire.presentation.packages.sprfzo)(null);
      }
   }
}
