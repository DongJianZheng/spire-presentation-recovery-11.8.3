package com.spire.presentation.packages;

import java.security.BasicPermission;
import java.security.Permission;

public class spreqc extends BasicPermission {
   private static final int spr_u2022_ = 4;
   private static final int spr_u00AE_ = 8;
   private final int spr_u00A9_;
   private static final String spr_u2019_ = "threadlocalecimplicitlyca";
   private static final String spr_u00B6_ = "threadlocaldhdefaultparams";
   private static final String spr_u201C_ = "dhdefaultparams";
   private static final String spr_u2018_ = "ecimplicitlyca";
   private static final int spr_u2020_ = 15;
   private final String spr_u2026_;
   private static final String spr_u203C_ = "all";
   private static final int spr_u201D_ = 2;
   private static final int spr_u2031_ = 1;

   @Override
   public boolean equals(Object object) {
      if (object == this) {
         return true;
      } else if (object instanceof spreqc) {
         spreqc spreqc = (spreqc)object;
         return this.spr_u00A9_ == spreqc.spr_u00A9_ && this.getName().equals(spreqc.getName());
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return this.getName().hashCode() + this.spr_u00A9_;
   }

   public spreqc(String s, String s1) {
      super(s, s1);
      this.spr_u2026_ = s1;
      this.spr_u00A9_ = this.spr_uFE3B__u2022_/* $VF was: spr︻• */(s1);
   }

   @Override
   public boolean implies(Permission permission) {
      if (!(permission instanceof spreqc)) {
         return false;
      }

      if (!this.getName().equals(permission.getName())) {
         return false;
      }

      spreqc spreqc = (spreqc)permission;
      return (this.spr_u00A9_ & spreqc.spr_u00A9_) == spreqc.spr_u00A9_;
   }

   public spreqc(String s) {
      super(s);
      this.spr_u2026_ = "all";
      this.spr_u00A9_ = 15;
   }

   @Override
   public String getActions() {
      return this.spr_u2026_;
   }

   private int spr_uFE3B__u2022_(java.lang.String arg0) {
      java.util.StringTokenizer recoveredValue4 = new java.util.StringTokenizer((java.lang.String)((com.spire.presentation.packages.sprywa.spr_u2578__u201D_((java.lang.String)(arg0)))), (java.lang.String)((com.spire.presentation.packages.sprwys.spr_u2156__u201C_((java.lang.String)(("\"]"))))));
      java.util.StringTokenizer recoveredValue5 = recoveredValue4;
      int recoveredValue6 = 0;
      int recoveredValue7 = (int)(recoveredValue6);
      looprecoveredValue8: while (true) {
         boolean recoveredValue9 = ((java.util.StringTokenizer)(recoveredValue5)).hasMoreTokens();
         if ((recoveredValue9 ? 1 : 0) == 0) {
            if (!(recoveredValue7 != 0)) {
               java.lang.IllegalArgumentException recoveredValue13 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprwkh.spr_u2156__u201C_((java.lang.String)(("-@3@7Y6\u000e(K*C1]+G7@+\u000e(O+]=JxZ7\u000e5O+E"))))));
               throw recoveredValue13;
            }
            return (int)(recoveredValue7);
         } else {
            java.lang.String recoveredValue14 = ((java.util.StringTokenizer)(recoveredValue5)).nextToken();
            java.lang.String recoveredValue15 = recoveredValue14;
            java.lang.String recoveredValue16 = "threadlocalecimplicitlyca";
            boolean recoveredValue17 = ((java.lang.String)(recoveredValue14)).equals((java.lang.Object)(recoveredValue16));
            if ((recoveredValue17 ? 1 : 0) == 0) {
               java.lang.String recoveredValue18 = "ecimplicitlyca";
               boolean recoveredValue19 = ((java.lang.String)(recoveredValue15)).equals((java.lang.Object)(recoveredValue18));
               if ((recoveredValue19 ? 1 : 0) == 0) {
                  java.lang.String recoveredValue20 = "threadlocaldhdefaultparams";
                  boolean recoveredValue21 = ((java.lang.String)(recoveredValue15)).equals((java.lang.Object)(recoveredValue20));
                  if ((recoveredValue21 ? 1 : 0) == 0) {
                     java.lang.String recoveredValue22 = "dhdefaultparams";
                     boolean recoveredValue23 = ((java.lang.String)(recoveredValue15)).equals((java.lang.Object)(recoveredValue22));
                     if ((recoveredValue23 ? 1 : 0) == 0) {
                        java.lang.String recoveredValue24 = "all";
                        boolean recoveredValue25 = ((java.lang.String)(recoveredValue15)).equals((java.lang.Object)(recoveredValue24));
                        if ((recoveredValue25 ? 1 : 0) == 0) {
                           int recoveredValue26 = (int)(recoveredValue7);
                           recoveredValue7 = recoveredValue26;
                           continue looprecoveredValue8;
                        } else {
                           int recoveredValue27 = (recoveredValue7 | 15);
                           int recoveredValue28 = recoveredValue27;
                           int recoveredValue29 = (int)(recoveredValue28);
                           recoveredValue7 = recoveredValue29;
                           continue looprecoveredValue8;
                        }
                     } else {
                        int recoveredValue30 = (recoveredValue7 | 8);
                        int recoveredValue31 = recoveredValue30;
                        int recoveredValue32 = (int)(recoveredValue31);
                        recoveredValue7 = recoveredValue32;
                        continue looprecoveredValue8;
                     }
                  } else {
                     int recoveredValue33 = (recoveredValue7 | 4);
                     int recoveredValue34 = recoveredValue33;
                     int recoveredValue35 = (int)(recoveredValue34);
                     recoveredValue7 = recoveredValue35;
                     continue looprecoveredValue8;
                  }
               } else {
                  int recoveredValue36 = (recoveredValue7 | 2);
                  int recoveredValue37 = recoveredValue36;
                  int recoveredValue38 = (int)(recoveredValue37);
                  recoveredValue7 = recoveredValue38;
                  continue looprecoveredValue8;
               }
            } else {
               int recoveredValue39 = (recoveredValue7 | 1);
               int recoveredValue40 = recoveredValue39;
               int recoveredValue41 = (int)(recoveredValue40);
               recoveredValue7 = recoveredValue41;
               continue looprecoveredValue8;
            }
         }
      }
   }
}
