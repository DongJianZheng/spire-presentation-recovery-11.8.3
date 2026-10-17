package com.spire.presentation.packages;

import java.security.BasicPermission;
import java.security.Permission;

public class spriij extends BasicPermission {
   private final int spr_u00A7_;
   private static final String spr_u2046_ = "ecimplicitlyca";
   private static final int spr_u2122_ = 1;
   private static final String spr_u2021_ = "dhdefaultparams";
   private static final int spr_u2022_ = 32;
   private static final String spr_u00AE_ = "additionalecparameters";
   private static final int spr_u00A9_ = 2;
   private static final int spr_u2019_ = 16;
   private static final String spr_u00B6_ = "threadlocaldhdefaultparams";
   private static final int spr_u201C_ = 8;
   private static final int spr_u2018_ = 4;
   private static final String spr_u2020_ = "acceptableeccurves";
   private static final String spr_u2026_ = "all";
   private static final String spr_u203C_ = "threadlocalecimplicitlyca";
   private static final int spr_u201D_ = 63;
   private final String spr_u2031_;

   public spriij(String s, String s1) {
      super(s, s1);
      this.spr_u2031_ = s1;
      this.spr_u00A7_ = this.spr_uFE3B__u2022_/* $VF was: spr︻• */(s1);
   }

   public spriij(String s) {
      super(s);
      this.spr_u2031_ = "all";
      this.spr_u00A7_ = 63;
   }

   @Override
   public String getActions() {
      return this.spr_u2031_;
   }

   @Override
   public int hashCode() {
      return this.getName().hashCode() + this.spr_u00A7_;
   }

   @Override
   public boolean implies(Permission permission) {
      if (!(permission instanceof spriij)) {
         return false;
      }

      if (!this.getName().equals(permission.getName())) {
         return false;
      }

      spriij spriij = (spriij)permission;
      return (this.spr_u00A7_ & spriij.spr_u00A7_) == spriij.spr_u00A7_;
   }

   @Override
   public boolean equals(Object object) {
      if (object == this) {
         return true;
      } else if (object instanceof spriij) {
         spriij spriij = (spriij)object;
         return this.spr_u00A7_ == spriij.spr_u00A7_ && this.getName().equals(spriij.getName());
      } else {
         return false;
      }
   }

   private int spr_uFE3B__u2022_(java.lang.String arg0) {
      java.util.StringTokenizer recoveredValue4 = new java.util.StringTokenizer((java.lang.String)((com.spire.presentation.packages.sprkoe.spr_u2578__u201D_((java.lang.String)(arg0)))), (java.lang.String)((com.spire.presentation.packages.sprknb.spr_u2156__u201C_((java.lang.String)(("N\u001d"))))));
      java.util.StringTokenizer recoveredValue5 = recoveredValue4;
      int recoveredValue6 = 0;
      int recoveredValue7 = (int)(recoveredValue6);
      looprecoveredValue8: while (true) {
         boolean recoveredValue9 = ((java.util.StringTokenizer)(recoveredValue5)).hasMoreTokens();
         if ((recoveredValue9 ? 1 : 0) == 0) {
            if (!(recoveredValue7 != 0)) {
               java.lang.IllegalArgumentException recoveredValue13 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprxll.spr_u2156__u201C_((java.lang.String)(("!>?>;':p$5&==#'9;>'p$1'#14t$;p91';"))))));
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
                        java.lang.String recoveredValue24 = "acceptableeccurves";
                        boolean recoveredValue25 = ((java.lang.String)(recoveredValue15)).equals((java.lang.Object)(recoveredValue24));
                        if ((recoveredValue25 ? 1 : 0) == 0) {
                           java.lang.String recoveredValue26 = "additionalecparameters";
                           boolean recoveredValue27 = ((java.lang.String)(recoveredValue15)).equals((java.lang.Object)(recoveredValue26));
                           if ((recoveredValue27 ? 1 : 0) == 0) {
                              java.lang.String recoveredValue28 = "all";
                              boolean recoveredValue29 = ((java.lang.String)(recoveredValue15)).equals((java.lang.Object)(recoveredValue28));
                              if ((recoveredValue29 ? 1 : 0) == 0) {
                                 int recoveredValue30 = (int)(recoveredValue7);
                                 recoveredValue7 = recoveredValue30;
                                 continue looprecoveredValue8;
                              } else {
                                 int recoveredValue31 = (recoveredValue7 | 63);
                                 int recoveredValue32 = recoveredValue31;
                                 int recoveredValue33 = (int)(recoveredValue32);
                                 recoveredValue7 = recoveredValue33;
                                 continue looprecoveredValue8;
                              }
                           } else {
                              int recoveredValue34 = (recoveredValue7 | 32);
                              int recoveredValue35 = recoveredValue34;
                              int recoveredValue36 = (int)(recoveredValue35);
                              recoveredValue7 = recoveredValue36;
                              continue looprecoveredValue8;
                           }
                        } else {
                           int recoveredValue37 = (recoveredValue7 | 16);
                           int recoveredValue38 = recoveredValue37;
                           int recoveredValue39 = (int)(recoveredValue38);
                           recoveredValue7 = recoveredValue39;
                           continue looprecoveredValue8;
                        }
                     } else {
                        int recoveredValue40 = (recoveredValue7 | 8);
                        int recoveredValue41 = recoveredValue40;
                        int recoveredValue42 = (int)(recoveredValue41);
                        recoveredValue7 = recoveredValue42;
                        continue looprecoveredValue8;
                     }
                  } else {
                     int recoveredValue43 = (recoveredValue7 | 4);
                     int recoveredValue44 = recoveredValue43;
                     int recoveredValue45 = (int)(recoveredValue44);
                     recoveredValue7 = recoveredValue45;
                     continue looprecoveredValue8;
                  }
               } else {
                  int recoveredValue46 = (recoveredValue7 | 2);
                  int recoveredValue47 = recoveredValue46;
                  int recoveredValue48 = (int)(recoveredValue47);
                  recoveredValue7 = recoveredValue48;
                  continue looprecoveredValue8;
               }
            } else {
               int recoveredValue49 = (recoveredValue7 | 1);
               int recoveredValue50 = recoveredValue49;
               int recoveredValue51 = (int)(recoveredValue50);
               recoveredValue7 = recoveredValue51;
               continue looprecoveredValue8;
            }
         }
      }
   }
}
