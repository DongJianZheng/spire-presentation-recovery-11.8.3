package com.spire.presentation.packages;

public class spretq extends sprbtq implements sprgga {
   private sprlsq spr_u2031_ = new sprlsq(this);

   @Override
   public sprver[] spr_u25A6__u00A9_/* $VF was: spr▦© */() {
      throw new sprrpq("Metric font is not supporded");
   }

   @Override
   public String spr_u215A__u00A9_/* $VF was: spr⅚© */() {
      return ((sprftq)this.spr_u246B__u00AE_/* $VF was: spr⑫® */()).spr_u215A__u00A9_/* $VF was: spr⅚© */();
   }

   @Override
   public sprylq spr_u2042__u252D_/* $VF was: spr⁂┭ */() {
      throw new sprrpq("Metric font is not supporded");
   }

   @Override
   public sprqxq spr_u21A0__u00AE_/* $VF was: spr↠® */(sprver sprver) {
      throw new sprrpq("Metric font is not supporded");
   }

   @Override
   public int spr_u2155__u00A9_/* $VF was: spr⅕© */() {
      return this.spr_u251C__u252D_/* $VF was: spr├┭ */();
   }

   @Override
   public sprxia spr_u2122__u00AE_/* $VF was: spr™® */() {
      return super.spr_u2122__u00AE_/* $VF was: spr™® */();
   }

   public spretq(sprjbr sprjbr) {
      super(sprjbr);
   }

   @Override
   public String spr_u2156__u00AE_/* $VF was: spr⅖® */() {
      return ((sprftq)this.spr_u246B__u00AE_/* $VF was: spr⑫® */()).spr_u322F__u20E0__u250E_/* $VF was: spr㈯⃠┎ */();
   }

   @Override
   public void spr_u257E__u252E_/* $VF was: spr╾┮ */(sprylq sprylq) {
   }

   @Override
   public String spr_u25A2__u00A9_/* $VF was: spr▢© */() {
      return ((sprftq)this.spr_u246B__u00AE_/* $VF was: spr⑫® */()).spr_u2543__u250E_/* $VF was: spr╃┎ */();
   }

   @Override
   public spriga spr_u00B6__u00AE_/* $VF was: spr¶® */() {
      return this.spr_u2031_;
   }

   @Override
   public sprqxq spr_u251C__u252E_/* $VF was: spr├┮ */(String s) {
      throw new sprrpq("Metric font is not supporded");
   }

   private int spr_u251C__u252D_() {
      int recoveredValue0 = 0;
      com.spire.presentation.packages.spryaa recoveredValue1 = ((com.spire.presentation.packages.spretq)(this)).spr_u246B__u00AE_();
      com.spire.presentation.packages.sprftq recoveredValue2 = (com.spire.presentation.packages.sprftq)((java.lang.Object)(recoveredValue1));
      java.lang.String recoveredValue3 = ((com.spire.presentation.packages.sprftq)(recoveredValue2)).spr_u322F__u20E0__u250E_();
      java.lang.String recoveredValue4 = recoveredValue3;
      com.spire.presentation.packages.spryaa recoveredValue5 = ((com.spire.presentation.packages.spretq)(this)).spr_u246B__u00AE_();
      com.spire.presentation.packages.sprftq recoveredValue6 = (com.spire.presentation.packages.sprftq)((java.lang.Object)(recoveredValue5));
      double recoveredValue7 = ((com.spire.presentation.packages.sprftq)(recoveredValue6)).spr_u25A7__u2510_();
      double recoveredValue8 = recoveredValue7;
      if (recoveredValue4 == null) {
         if (recoveredValue0 != 0) {
            return (int)(recoveredValue0);
         } else {
            int recoveredValue9 = 1;
            return (int)(recoveredValue9);
         }
      } else {
         java.lang.String recoveredValue10 = ((java.lang.String)(recoveredValue4)).toLowerCase();
         java.lang.String recoveredValue11 = recoveredValue10;
         java.lang.String recoveredValue12 = "bold";
         boolean recoveredValue13 = ((java.lang.String)(recoveredValue10)).contains((java.lang.CharSequence)(recoveredValue12));
         if ((recoveredValue13 ? 1 : 0) == 0) {
            int recoveredValue14 = (recoveredValue8 > 0.0D ? 1 : recoveredValue8 == 0.0D ? 0 : -1);
            if (recoveredValue14 != 0) {
               int recoveredValue15 = (recoveredValue0 | 4);
               int recoveredValue16 = recoveredValue15;
               if (recoveredValue16 != 0) {
                  return (int)(recoveredValue16);
               } else {
                  int recoveredValue17 = 1;
                  return (int)(recoveredValue17);
               }
            } else {
               java.lang.String recoveredValue18 = "italic";
               boolean recoveredValue19 = ((java.lang.String)(recoveredValue11)).contains((java.lang.CharSequence)(recoveredValue18));
               if ((recoveredValue19 ? 1 : 0) != 0) {
                  int recoveredValue20 = (recoveredValue0 | 4);
                  int recoveredValue21 = recoveredValue20;
                  if (recoveredValue21 != 0) {
                     return (int)(recoveredValue21);
                  } else {
                     int recoveredValue22 = 1;
                     return (int)(recoveredValue22);
                  }
               } else {
                  java.lang.String recoveredValue23 = "oblique";
                  boolean recoveredValue24 = ((java.lang.String)(recoveredValue11)).contains((java.lang.CharSequence)(recoveredValue23));
                  if ((recoveredValue24 ? 1 : 0) == 0) {
                     if (recoveredValue0 != 0) {
                        return (int)(recoveredValue0);
                     } else {
                        int recoveredValue25 = 1;
                        return (int)(recoveredValue25);
                     }
                  } else {
                     int recoveredValue26 = (recoveredValue0 | 4);
                     int recoveredValue27 = recoveredValue26;
                     if (recoveredValue27 != 0) {
                        return (int)(recoveredValue27);
                     } else {
                        int recoveredValue28 = 1;
                        return (int)(recoveredValue28);
                     }
                  }
               }
            }
         } else {
            int recoveredValue29 = (recoveredValue0 | 2);
            int recoveredValue30 = recoveredValue29;
            int recoveredValue31 = (recoveredValue8 > 0.0D ? 1 : recoveredValue8 == 0.0D ? 0 : -1);
            if (recoveredValue31 != 0) {
               int recoveredValue32 = (recoveredValue30 | 4);
               int recoveredValue33 = recoveredValue32;
               if (recoveredValue33 != 0) {
                  return (int)(recoveredValue33);
               } else {
                  int recoveredValue34 = 1;
                  return (int)(recoveredValue34);
               }
            } else {
               java.lang.String recoveredValue35 = "italic";
               boolean recoveredValue36 = ((java.lang.String)(recoveredValue11)).contains((java.lang.CharSequence)(recoveredValue35));
               if ((recoveredValue36 ? 1 : 0) != 0) {
                  int recoveredValue37 = (recoveredValue30 | 4);
                  int recoveredValue38 = recoveredValue37;
                  if (recoveredValue38 != 0) {
                     return (int)(recoveredValue38);
                  } else {
                     int recoveredValue39 = 1;
                     return (int)(recoveredValue39);
                  }
               } else {
                  java.lang.String recoveredValue40 = "oblique";
                  boolean recoveredValue41 = ((java.lang.String)(recoveredValue11)).contains((java.lang.CharSequence)(recoveredValue40));
                  if ((recoveredValue41 ? 1 : 0) == 0) {
                     if (recoveredValue30 != 0) {
                        return (int)(recoveredValue30);
                     } else {
                        int recoveredValue42 = 1;
                        return (int)(recoveredValue42);
                     }
                  } else {
                     int recoveredValue43 = (recoveredValue30 | 4);
                     int recoveredValue44 = recoveredValue43;
                     if (recoveredValue44 != 0) {
                        return (int)(recoveredValue44);
                     } else {
                        int recoveredValue45 = 1;
                        return (int)(recoveredValue45);
                     }
                  }
               }
            }
         }
      }
   }
}
