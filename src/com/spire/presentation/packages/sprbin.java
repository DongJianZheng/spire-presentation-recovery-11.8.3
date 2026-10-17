package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public class sprbin {
   private sprlln spr_u2018_;
   private Object spr_u2020_;
   private String spr_u2026_;
   private Object spr_u203C_;
   private String spr_u201D_;
   private byte spr_u2031_;

   @sprtea
   public void spr_u2509__u2507_/* $VF was: spr┉┇ */(spruln spruln) {
      this.spr_u2020_ = spruln;
   }

   public boolean spr_u251C__u2506_/* $VF was: spr├┆ */() {
      return (this.spr_u2031_ & 255 & 8) >> 3 != 0;
   }

   public void spr_u252C__u2506_/* $VF was: spr┬┆ */(boolean i) {
      this.spr_u2031_ = (byte)(this.spr_u2031_ & 0xFF & 247 | (i ? 1 : 0) << 3);
   }

   public String spr_u2022__u2506_/* $VF was: spr•┆ */() {
      return this.spr_u201D_;
   }

   public String spr_u2539__u2018_/* $VF was: spr┹‘ */() {
      return this.spr_u2026_;
   }

   @sprtea
   public spruln spr_u203C__u2507_/* $VF was: spr‼┇ */(sprqwq sprqwq, sprywq sprywq) {
      Object object = null;
      spruln spruln;
      if (((spruln = new spruln()).spr_u2031_ = sprywq).spr_u252F__u253B_/* $VF was: spr┯┻ */() != null
         && sprywq.spr_u252F__u253B_/* $VF was: spr┯┻ */().spr_u2500__u253B_/* $VF was: spr─┻ */() != null
         && sprhky.spr_u2156__u201C_/* $VF was: spr⅖“ */("8\u0012?\b1\u00182\t\u0011\u001c2\u001c;\u00181\u00182\t")
            .equals(sprywq.spr_u252F__u253B_/* $VF was: spr┯┻ */().spr_u2500__u253B_/* $VF was: spr─┻ */().spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
         Iterator iterator;
         Iterator iterator3 = iterator = sprywq.spr_u252F__u253B_/* $VF was: spr┯┻ */().spr_u2500__u253B_/* $VF was: spr─┻ */().spr_u25CF__u253A_/* $VF was: spr●┺ */().iterator();

         while (iterator3.hasNext()) {
            sprkgr sprkgrxx = (sprkgr)iterator.next();
            sprbin sprbinx = new sprbin();
            sprbin sprbinx__local49_20;
            if (sprkgrxx.spr_u2581__u253B_/* $VF was: spr▁┻ */() && sprkgrxx.spr_u25CF__u253A_/* $VF was: spr●┺ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */() > 1) {
               sprnxga sprnxga = sprkgrxx.spr_u25CF__u253A_/* $VF was: spr●┺ */();
               sprvrx sprvrx = new sprvrx();
               Iterator iterator2;
               iterator3 = iterator2 = sprnxga.iterator();

               while (iterator3.hasNext()) {
                  sprkgr sprkgrx = (sprkgr)iterator2.next();
                  iterator3 = iterator2;
                  sprvrx.add(sprkgrx.spr_u201D__u253B_/* $VF was: spr”┻ */());
               }

               object = sprvrx.toArray();
               sprbinx__local49_20 = this;
            } else {
               if (sprkgrxx.spr_u2581__u253B_/* $VF was: spr▁┻ */()
                  && sprkgrxx.spr_u25CF__u253A_/* $VF was: spr●┺ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */() == 1
                  && sprkgrxx.spr_u2500__u253B_/* $VF was: spr─┻ */().spr_u2586__u2122_/* $VF was: spr▆™ */() != 3) {
                  sprnxga sprnxgax;
                  if ((sprnxgax = sprkgrxx.spr_u2500__u253B_/* $VF was: spr─┻ */().spr_u25CF__u253A_/* $VF was: spr●┺ */()).spr_u2593__u00AC_/* $VF was: spr▓¬ */() != 0
                     && (sprnxgax.spr_u2593__u00AC_/* $VF was: spr▓¬ */() != 1 || sprnxgax.spr_uFE3B__uFE3C__uFEFF__u2014_/* $VF was: spr︻︼﻿— */(0).spr_u2586__u2122_/* $VF was: spr▆™ */() != 3)) {
                     sprvrx sprvrxx = new sprvrx();
                     Iterator iterator1 = sprnxgax.iterator();

                     while (iterator1.hasNext()) {
                        sprkgr sprkgrx;
                        if ((sprkgrx = (sprkgr)iterator1.next()) instanceof sprqwq && !((sprqwq)sprkgrx).spr_u250A__u2013_/* $VF was: spr┊– */()) {
                           sprvrxx.add(sprkgrx.spr_u201D__u253B_/* $VF was: spr”┻ */());
                        }
                     }

                     object = sprvrxx.toArray();
                  } else {
                     object = sprkgrxx.spr_u2500__u253B_/* $VF was: spr─┻ */().spr_u201D__u253B_/* $VF was: spr”┻ */();
                  }
               } else {
                  object = sprkgrxx.spr_u201D__u253B_/* $VF was: spr”┻ */();
               }

               sprbinx__local49_20 = this;
            }

            sprbinx__local49_20.spr_u2030__u2506_/* $VF was: spr‰┆ */(sprqwq.spr_u25CF__u253A_/* $VF was: spr●┺ */(), sprkgrxx.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), object, sprbinx__local49_20);
            iterator3 = iterator;
            spruln.spr_u201C__u2506_/* $VF was: spr“┆ */(sprbinx__local49_20);
         }
      }

      return spruln;
   }

   public void spr_u2554__u2506_/* $VF was: spr╔┆ */(boolean i) {
      this.spr_u2031_ = (byte)(this.spr_u2031_ & 0xFF & 251 | (i ? 1 : 0) << 2);
   }

   public sprlln spr_u2583_/* $VF was: spr▃ */() {
      return this.spr_u2018_;
   }

   public boolean spr_u232B__u00A9_/* $VF was: spr⌫© */() {
      return (this.spr_u2031_ & 255 & 4) >> 2 != 0;
   }

   public Object spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u203C_;
   }

   @sprtea
   public spruln spr_u222F__u2026_/* $VF was: spr∯… */() {
      return (spruln)this.spr_u2020_;
   }

   public void spr_u246B__u2507_(java.lang.Object arg0) throws java.lang.Exception {
      java.lang.Object[] recoveredValue0 = new java.lang.Object[1];
      ((java.lang.Object[])(recoveredValue0))[0] = arg0;
      java.lang.Object[] recoveredValue1 = recoveredValue0;
      boolean recoveredValue2 = this.spr_u2585__u2506_((java.lang.Object[])(recoveredValue1));
      boolean recoveredValue3 = recoveredValue2;
      java.lang.Object recoveredValue4 = recoveredValue1[0];
      java.lang.Object recoveredValue5 = recoveredValue4;
      if ((recoveredValue3 ? 1 : 0) == 0) {
         return;
      } else {
         this.spr_u203C_ = recoveredValue5;
         this.spr_uFEFF__u2014__u2506_();
         return;
      }
   }

   private boolean spr_u2585__u2506_(java.lang.Object[] arg0) throws java.lang.Exception {
      com.spire.presentation.packages.sprlln recoveredValue0 = ((com.spire.presentation.packages.sprbin)(this)).spr_u2018_;
      com.spire.presentation.packages.sprlln recoveredValue1 = com.spire.presentation.packages.sprlln.spr_u2019_;
      if (((java.lang.Object)(recoveredValue0)) == ((java.lang.Object)(recoveredValue1))) {
         boolean recoveredValue2 = this.spr_u224B__u2507_((java.lang.Object[])(arg0));
         return recoveredValue2;
      } else {
         com.spire.presentation.packages.sprlln recoveredValue3 = ((com.spire.presentation.packages.sprbin)(this)).spr_u2018_;
         com.spire.presentation.packages.sprlln recoveredValue4 = com.spire.presentation.packages.sprlln.spr_u2122_;
         if (((java.lang.Object)(recoveredValue3)) == ((java.lang.Object)(recoveredValue4))) {
            boolean recoveredValue5 = this.spr_u224B__u2507_((java.lang.Object[])(arg0));
            return recoveredValue5;
         } else {
            com.spire.presentation.packages.sprlln recoveredValue6 = ((com.spire.presentation.packages.sprbin)(this)).spr_u2018_;
            com.spire.presentation.packages.sprlln recoveredValue7 = com.spire.presentation.packages.sprlln.spr_u2026_;
            if (((java.lang.Object)(recoveredValue6)) == ((java.lang.Object)(recoveredValue7))) {
               boolean recoveredValue8 = this.spr_u224B__u2507_((java.lang.Object[])(arg0));
               return recoveredValue8;
            } else {
               com.spire.presentation.packages.sprlln recoveredValue9 = ((com.spire.presentation.packages.sprbin)(this)).spr_u2018_;
               com.spire.presentation.packages.sprlln recoveredValue10 = com.spire.presentation.packages.sprlln.spr_u203C_;
               if (!(((java.lang.Object)(recoveredValue9)) != ((java.lang.Object)(recoveredValue10)))) {
                  boolean recoveredValue11 = this.spr_u224B__u2507_((java.lang.Object[])(arg0));
                  return recoveredValue11;
               }
               com.spire.presentation.packages.sprlln recoveredValue12 = ((com.spire.presentation.packages.sprbin)(this)).spr_u2018_;
               com.spire.presentation.packages.sprlln recoveredValue13 = com.spire.presentation.packages.sprlln.spr_u2021_;
               if (!(((java.lang.Object)(recoveredValue12)) != ((java.lang.Object)(recoveredValue13)))) {
                  boolean recoveredValue14 = this.spr_u2159__u2506_((java.lang.Object[])(arg0));
                  return recoveredValue14;
               }
               com.spire.presentation.packages.sprlln recoveredValue15 = ((com.spire.presentation.packages.sprbin)(this)).spr_u2018_;
               com.spire.presentation.packages.sprlln recoveredValue16 = com.spire.presentation.packages.sprlln.spr_u00AE_;
               if (!(((java.lang.Object)(recoveredValue15)) != ((java.lang.Object)(recoveredValue16)))) {
                  boolean recoveredValue17 = this.spr_u3004__u2506_((java.lang.Object[])(arg0));
                  return recoveredValue17;
               }
               com.spire.presentation.packages.sprlln recoveredValue18 = ((com.spire.presentation.packages.sprbin)(this)).spr_u2018_;
               com.spire.presentation.packages.sprlln recoveredValue19 = com.spire.presentation.packages.sprlln.spr_u2046_;
               if (((java.lang.Object)(recoveredValue18)) == ((java.lang.Object)(recoveredValue19))) {
                  boolean recoveredValue20 = this.spr_u2449__u2507_((java.lang.Object[])(arg0));
                  return recoveredValue20;
               } else {
                  com.spire.presentation.packages.sprlln recoveredValue21 = ((com.spire.presentation.packages.sprbin)(this)).spr_u2018_;
                  com.spire.presentation.packages.sprlln recoveredValue22 = com.spire.presentation.packages.sprlln.spr_u201D_;
                  if (!(((java.lang.Object)(recoveredValue21)) != ((java.lang.Object)(recoveredValue22)))) {
                     boolean recoveredValue23 = this.spr_u2449__u2507_((java.lang.Object[])(arg0));
                     return recoveredValue23;
                  }
                  com.spire.presentation.packages.sprlln recoveredValue24 = ((com.spire.presentation.packages.sprbin)(this)).spr_u2018_;
                  com.spire.presentation.packages.sprlln recoveredValue25 = com.spire.presentation.packages.sprlln.spr_u2031_;
                  if (!(((java.lang.Object)(recoveredValue24)) != ((java.lang.Object)(recoveredValue25)))) {
                     boolean recoveredValue26 = this.spr_u252E__u2506_((java.lang.Object[])(arg0));
                     return recoveredValue26;
                  }
                  com.spire.presentation.packages.sprlln recoveredValue27 = ((com.spire.presentation.packages.sprbin)(this)).spr_u2018_;
                  com.spire.presentation.packages.sprlln recoveredValue28 = com.spire.presentation.packages.sprlln.spr_u2022_;
                  if (!(((java.lang.Object)(recoveredValue27)) != ((java.lang.Object)(recoveredValue28)))) {
                     boolean recoveredValue29 = this.spr_u00B6__u2507_((java.lang.Object[])(arg0));
                     return recoveredValue29;
                  }
                  com.spire.presentation.packages.sprlln recoveredValue30 = ((com.spire.presentation.packages.sprbin)(this)).spr_u2018_;
                  com.spire.presentation.packages.sprlln recoveredValue31 = com.spire.presentation.packages.sprlln.spr_u00A9_;
                  if (!(((java.lang.Object)(recoveredValue30)) != ((java.lang.Object)(recoveredValue31)))) {
                     boolean recoveredValue32 = this.spr_u2018__u2506_((java.lang.Object[])(arg0));
                     return recoveredValue32;
                  }
                  return ((0 & 1) != 0);
               }
            }
         }
      }
   }

   private boolean spr_u2159__u2506_(java.lang.Object[] arg0) throws java.lang.Exception {
      java.lang.Object recoveredValue0 = arg0[0];
      if (recoveredValue0 == null) {
         boolean recoveredValue1 = ((com.spire.presentation.packages.sprbin)(this)).spr_u232B__u00A9_();
         if (!((recoveredValue1 ? 1 : 0) != 0)) {
            return ((1 & 1) != 0);
         }
         boolean recoveredValue2 = ((com.spire.presentation.packages.sprbin)(this)).spr_u232B__u00A9_();
         if (!((recoveredValue2 ? 1 : 0) == 0)) {
            java.lang.Exception recoveredValue6 = new java.lang.Exception((java.lang.String)((com.spire.presentation.packages.sprupn.spr_u2156__u201C_((java.lang.String)((" A\u0011\t\u0007Y\u0011J\u001dO\u001dL\u0010\t\u0012@\u0018LT@\u0007\t\u0006L\u0015MTF\u001aE\r\u0007"))))));
            throw recoveredValue6;
         }
         java.lang.Exception recoveredValue10 = new java.lang.Exception((java.lang.String)((com.spire.presentation.packages.sprhky.spr_u2156__u201C_((java.lang.String)(("9=\t=]5\u000e|\u00142\u000b=\u00115\u0019"))))));
         throw recoveredValue10;
      } else {
         java.lang.Object recoveredValue11 = arg0[0];
         java.lang.Class recoveredValue12 = ((java.lang.Object)(recoveredValue11)).getClass();
         java.lang.Class recoveredValue13 = java.lang.Boolean.TYPE;
         if (((java.lang.Object)(recoveredValue12)) != ((java.lang.Object)(recoveredValue13))) {
            boolean recoveredValue14 = ((com.spire.presentation.packages.sprbin)(this)).spr_u232B__u00A9_();
            if (!((recoveredValue14 ? 1 : 0) == 0)) {
               java.lang.Exception recoveredValue18 = new java.lang.Exception((java.lang.String)((com.spire.presentation.packages.sprupn.spr_u2156__u201C_((java.lang.String)((" A\u0011\t\u0007Y\u0011J\u001dO\u001dL\u0010\t\u0012@\u0018LT@\u0007\t\u0006L\u0015MTF\u001aE\r\u0007"))))));
               throw recoveredValue18;
            }
            java.lang.Exception recoveredValue22 = new java.lang.Exception((java.lang.String)((com.spire.presentation.packages.sprhky.spr_u2156__u201C_((java.lang.String)(("9=\t=]5\u000e|\u00142\u000b=\u00115\u0019"))))));
            throw recoveredValue22;
         } else {
            boolean recoveredValue23 = ((com.spire.presentation.packages.sprbin)(this)).spr_u232B__u00A9_();
            if (!((recoveredValue23 ? 1 : 0) != 0)) {
               return ((1 & 1) != 0);
            }
            boolean recoveredValue24 = ((com.spire.presentation.packages.sprbin)(this)).spr_u232B__u00A9_();
            if (!((recoveredValue24 ? 1 : 0) == 0)) {
               java.lang.Exception recoveredValue28 = new java.lang.Exception((java.lang.String)((com.spire.presentation.packages.sprupn.spr_u2156__u201C_((java.lang.String)((" A\u0011\t\u0007Y\u0011J\u001dO\u001dL\u0010\t\u0012@\u0018LT@\u0007\t\u0006L\u0015MTF\u001aE\r\u0007"))))));
               throw recoveredValue28;
            }
            java.lang.Exception recoveredValue32 = new java.lang.Exception((java.lang.String)((com.spire.presentation.packages.sprhky.spr_u2156__u201C_((java.lang.String)(("9=\t=]5\u000e|\u00142\u000b=\u00115\u0019"))))));
            throw recoveredValue32;
         }
      }
   }

   private boolean spr_u2449__u2507_(java.lang.Object[] arg0) throws java.lang.Exception {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprbin)(this)).spr_u232B__u00A9_();
      if (!((recoveredValue0 ? 1 : 0) != 0)) {
         java.lang.Object recoveredValue1 = arg0[0];
         if (recoveredValue1 == null) {
            java.lang.Object recoveredValue2 = arg0[0];
            if (recoveredValue2 == null) {
               java.lang.Object recoveredValue3 = arg0[0];
               if (recoveredValue3 == null) {
                  java.lang.Object recoveredValue4 = arg0[0];
                  java.lang.String recoveredValue5 = "";
                  if (((java.lang.Object)(recoveredValue4)) != ((java.lang.Object)(recoveredValue5))) {
                     return ((1 & 1) != 0);
                  } else {
                     ((java.lang.Object[])(arg0))[0] = null;
                     return ((1 & 1) != 0);
                  }
               } else {
                  java.lang.Object recoveredValue6 = arg0[0];
                  java.lang.Class recoveredValue7 = ((java.lang.Object)(recoveredValue6)).getClass();
                  java.lang.Class recoveredValue8 = java.lang.Character.TYPE;
                  if (((java.lang.Object)(recoveredValue7)) != ((java.lang.Object)(recoveredValue8))) {
                     java.lang.Object recoveredValue9 = arg0[0];
                     java.lang.String recoveredValue10 = "";
                     if (((java.lang.Object)(recoveredValue9)) != ((java.lang.Object)(recoveredValue10))) {
                        return ((1 & 1) != 0);
                     } else {
                        ((java.lang.Object[])(arg0))[0] = null;
                        return ((1 & 1) != 0);
                     }
                  } else {
                     java.lang.Object recoveredValue11 = arg0[0];
                     java.lang.Character recoveredValue12 = (java.lang.Character)((java.lang.Object)(recoveredValue11));
                     char recoveredValue13 = ((java.lang.Character)(recoveredValue12)).charValue();
                     java.lang.Integer recoveredValue14 = java.lang.Integer.valueOf((int)(recoveredValue13));
                     ((java.lang.Object[])(arg0))[0] = recoveredValue14;
                     return ((1 & 1) != 0);
                  }
               }
            } else {
               java.lang.Object recoveredValue15 = arg0[0];
               java.lang.Class recoveredValue16 = ((java.lang.Object)(recoveredValue15)).getClass();
               java.lang.Class recoveredValue17 = java.lang.Boolean.TYPE;
               if (((java.lang.Object)(recoveredValue16)) != ((java.lang.Object)(recoveredValue17))) {
                  java.lang.Object recoveredValue18 = arg0[0];
                  if (recoveredValue18 == null) {
                     java.lang.Object recoveredValue19 = arg0[0];
                     java.lang.String recoveredValue20 = "";
                     if (((java.lang.Object)(recoveredValue19)) != ((java.lang.Object)(recoveredValue20))) {
                        return ((1 & 1) != 0);
                     } else {
                        ((java.lang.Object[])(arg0))[0] = null;
                        return ((1 & 1) != 0);
                     }
                  } else {
                     java.lang.Object recoveredValue21 = arg0[0];
                     java.lang.Class recoveredValue22 = ((java.lang.Object)(recoveredValue21)).getClass();
                     java.lang.Class recoveredValue23 = java.lang.Character.TYPE;
                     if (((java.lang.Object)(recoveredValue22)) != ((java.lang.Object)(recoveredValue23))) {
                        java.lang.Object recoveredValue24 = arg0[0];
                        java.lang.String recoveredValue25 = "";
                        if (((java.lang.Object)(recoveredValue24)) != ((java.lang.Object)(recoveredValue25))) {
                           return ((1 & 1) != 0);
                        } else {
                           ((java.lang.Object[])(arg0))[0] = null;
                           return ((1 & 1) != 0);
                        }
                     } else {
                        java.lang.Object recoveredValue26 = arg0[0];
                        java.lang.Character recoveredValue27 = (java.lang.Character)((java.lang.Object)(recoveredValue26));
                        char recoveredValue28 = ((java.lang.Character)(recoveredValue27)).charValue();
                        java.lang.Integer recoveredValue29 = java.lang.Integer.valueOf((int)(recoveredValue28));
                        ((java.lang.Object[])(arg0))[0] = recoveredValue29;
                        return ((1 & 1) != 0);
                     }
                  }
               } else {
                  java.lang.Object recoveredValue30 = arg0[0];
                  java.lang.String recoveredValue31 = ((java.lang.Object)(recoveredValue30)).toString();
                  java.lang.String recoveredValue32 = ((java.lang.String)(recoveredValue31)).toLowerCase();
                  ((java.lang.Object[])(arg0))[0] = recoveredValue32;
                  return ((1 & 1) != 0);
               }
            }
         } else {
            java.lang.Object recoveredValue33 = arg0[0];
            java.lang.Class recoveredValue34 = ((java.lang.Object)(recoveredValue33)).getClass();
            java.lang.Class recoveredValue35 = com.spire.presentation.packages.sprgtja.class;
            if (((java.lang.Object)(recoveredValue34)) != ((java.lang.Object)(recoveredValue35))) {
               java.lang.Object recoveredValue36 = arg0[0];
               if (recoveredValue36 == null) {
                  java.lang.Object recoveredValue37 = arg0[0];
                  if (recoveredValue37 == null) {
                     java.lang.Object recoveredValue38 = arg0[0];
                     java.lang.String recoveredValue39 = "";
                     if (((java.lang.Object)(recoveredValue38)) != ((java.lang.Object)(recoveredValue39))) {
                        return ((1 & 1) != 0);
                     } else {
                        ((java.lang.Object[])(arg0))[0] = null;
                        return ((1 & 1) != 0);
                     }
                  } else {
                     java.lang.Object recoveredValue40 = arg0[0];
                     java.lang.Class recoveredValue41 = ((java.lang.Object)(recoveredValue40)).getClass();
                     java.lang.Class recoveredValue42 = java.lang.Character.TYPE;
                     if (((java.lang.Object)(recoveredValue41)) != ((java.lang.Object)(recoveredValue42))) {
                        java.lang.Object recoveredValue43 = arg0[0];
                        java.lang.String recoveredValue44 = "";
                        if (((java.lang.Object)(recoveredValue43)) != ((java.lang.Object)(recoveredValue44))) {
                           return ((1 & 1) != 0);
                        } else {
                           ((java.lang.Object[])(arg0))[0] = null;
                           return ((1 & 1) != 0);
                        }
                     } else {
                        java.lang.Object recoveredValue45 = arg0[0];
                        java.lang.Character recoveredValue46 = (java.lang.Character)((java.lang.Object)(recoveredValue45));
                        char recoveredValue47 = ((java.lang.Character)(recoveredValue46)).charValue();
                        java.lang.Integer recoveredValue48 = java.lang.Integer.valueOf((int)(recoveredValue47));
                        ((java.lang.Object[])(arg0))[0] = recoveredValue48;
                        return ((1 & 1) != 0);
                     }
                  }
               } else {
                  java.lang.Object recoveredValue49 = arg0[0];
                  java.lang.Class recoveredValue50 = ((java.lang.Object)(recoveredValue49)).getClass();
                  java.lang.Class recoveredValue51 = java.lang.Boolean.TYPE;
                  if (((java.lang.Object)(recoveredValue50)) != ((java.lang.Object)(recoveredValue51))) {
                     java.lang.Object recoveredValue52 = arg0[0];
                     if (recoveredValue52 == null) {
                        java.lang.Object recoveredValue53 = arg0[0];
                        java.lang.String recoveredValue54 = "";
                        if (((java.lang.Object)(recoveredValue53)) != ((java.lang.Object)(recoveredValue54))) {
                           return ((1 & 1) != 0);
                        } else {
                           ((java.lang.Object[])(arg0))[0] = null;
                           return ((1 & 1) != 0);
                        }
                     } else {
                        java.lang.Object recoveredValue55 = arg0[0];
                        java.lang.Class recoveredValue56 = ((java.lang.Object)(recoveredValue55)).getClass();
                        java.lang.Class recoveredValue57 = java.lang.Character.TYPE;
                        if (((java.lang.Object)(recoveredValue56)) != ((java.lang.Object)(recoveredValue57))) {
                           java.lang.Object recoveredValue58 = arg0[0];
                           java.lang.String recoveredValue59 = "";
                           if (((java.lang.Object)(recoveredValue58)) != ((java.lang.Object)(recoveredValue59))) {
                              return ((1 & 1) != 0);
                           } else {
                              ((java.lang.Object[])(arg0))[0] = null;
                              return ((1 & 1) != 0);
                           }
                        } else {
                           java.lang.Object recoveredValue60 = arg0[0];
                           java.lang.Character recoveredValue61 = (java.lang.Character)((java.lang.Object)(recoveredValue60));
                           char recoveredValue62 = ((java.lang.Character)(recoveredValue61)).charValue();
                           java.lang.Integer recoveredValue63 = java.lang.Integer.valueOf((int)(recoveredValue62));
                           ((java.lang.Object[])(arg0))[0] = recoveredValue63;
                           return ((1 & 1) != 0);
                        }
                     }
                  } else {
                     java.lang.Object recoveredValue64 = arg0[0];
                     java.lang.String recoveredValue65 = ((java.lang.Object)(recoveredValue64)).toString();
                     java.lang.String recoveredValue66 = ((java.lang.String)(recoveredValue65)).toLowerCase();
                     ((java.lang.Object[])(arg0))[0] = recoveredValue66;
                     return ((1 & 1) != 0);
                  }
               }
            } else {
               java.lang.Object recoveredValue67 = arg0[0];
               com.spire.presentation.packages.sprgtja recoveredValue68 = (com.spire.presentation.packages.sprgtja)((java.lang.Object)(recoveredValue67));
               com.spire.presentation.packages.sprgtja recoveredValue69 = ((com.spire.presentation.packages.sprgtja)(recoveredValue68)).spr_u25A5__u2440__uFEFF__u2014_();
               java.lang.String recoveredValue70 = "s";
               com.spire.presentation.packages.sprvfja recoveredValue71 = com.spire.presentation.packages.sprvfja.spr_u2042__u2243__uFEFF__u2014_();
               java.lang.String recoveredValue72 = ((com.spire.presentation.packages.sprgtja)(recoveredValue69)).spr_u21A1__u00A7_((java.lang.String)(recoveredValue70), (com.spire.presentation.packages.sprcta)(recoveredValue71));
               ((java.lang.Object[])(arg0))[0] = recoveredValue72;
               return ((1 & 1) != 0);
            }
         }
      }
      boolean recoveredValue73 = ((com.spire.presentation.packages.sprbin)(this)).spr_u232B__u00A9_();
      if (!((recoveredValue73 ? 1 : 0) == 0)) {
         java.lang.Exception recoveredValue77 = new java.lang.Exception((java.lang.String)((com.spire.presentation.packages.sprupn.spr_u2156__u201C_((java.lang.String)((" A\u0011\t\u0007Y\u0011J\u001dO\u001dL\u0010\t\u0012@\u0018LT@\u0007\t\u0006L\u0015MTF\u001aE\r\u0007"))))));
         throw recoveredValue77;
      }
      return ((0 & 1) != 0);
   }

   private boolean spr_u3004__u2506_(java.lang.Object[] arg0) throws java.lang.Exception {
      java.lang.Object recoveredValue0 = arg0[0];
      if (recoveredValue0 == null) {
         boolean recoveredValue1 = ((com.spire.presentation.packages.sprbin)(this)).spr_u232B__u00A9_();
         if (!((recoveredValue1 ? 1 : 0) != 0)) {
            java.lang.Object recoveredValue2 = arg0[0];
            java.lang.String recoveredValue3 = "";
            if (((java.lang.Object)(recoveredValue2)) != ((java.lang.Object)(recoveredValue3))) {
               return ((1 & 1) != 0);
            } else {
               ((java.lang.Object[])(arg0))[0] = null;
               return ((1 & 1) != 0);
            }
         }
         boolean recoveredValue4 = ((com.spire.presentation.packages.sprbin)(this)).spr_u232B__u00A9_();
         if (!((recoveredValue4 ? 1 : 0) == 0)) {
            java.lang.Exception recoveredValue8 = new java.lang.Exception((java.lang.String)((com.spire.presentation.packages.sprhky.spr_u2156__u201C_((java.lang.String)(("\b\u00159]/\r9\u001e5\u001b5\u00188]:\u00140\u0018|\u0014/].\u0018=\u0019|\u00122\u0011%S"))))));
            throw recoveredValue8;
         }
         java.lang.Exception recoveredValue12 = new java.lang.Exception((java.lang.String)((com.spire.presentation.packages.sprupn.spr_u2156__u201C_((java.lang.String)(("m\u0015]\u0015\t\u001dZT@\u001a_\u0015E\u001dM"))))));
         throw recoveredValue12;
      } else {
         java.lang.Object recoveredValue13 = arg0[0];
         java.lang.Class recoveredValue14 = ((java.lang.Object)(recoveredValue13)).getClass();
         java.lang.Class recoveredValue15 = com.spire.presentation.packages.sprgtja.class;
         if (((java.lang.Object)(recoveredValue14)) == ((java.lang.Object)(recoveredValue15))) {
            boolean recoveredValue16 = ((com.spire.presentation.packages.sprbin)(this)).spr_u232B__u00A9_();
            if (!((recoveredValue16 ? 1 : 0) != 0)) {
               java.lang.Object recoveredValue17 = arg0[0];
               java.lang.String recoveredValue18 = "";
               if (((java.lang.Object)(recoveredValue17)) != ((java.lang.Object)(recoveredValue18))) {
                  return ((1 & 1) != 0);
               } else {
                  ((java.lang.Object[])(arg0))[0] = null;
                  return ((1 & 1) != 0);
               }
            }
            boolean recoveredValue19 = ((com.spire.presentation.packages.sprbin)(this)).spr_u232B__u00A9_();
            if (!((recoveredValue19 ? 1 : 0) == 0)) {
               java.lang.Exception recoveredValue23 = new java.lang.Exception((java.lang.String)((com.spire.presentation.packages.sprhky.spr_u2156__u201C_((java.lang.String)(("\b\u00159]/\r9\u001e5\u001b5\u00188]:\u00140\u0018|\u0014/].\u0018=\u0019|\u00122\u0011%S"))))));
               throw recoveredValue23;
            }
            java.lang.Exception recoveredValue27 = new java.lang.Exception((java.lang.String)((com.spire.presentation.packages.sprupn.spr_u2156__u201C_((java.lang.String)(("m\u0015]\u0015\t\u001dZT@\u001a_\u0015E\u001dM"))))));
            throw recoveredValue27;
         } else {
            java.lang.Object recoveredValue28 = arg0[0];
            java.lang.String recoveredValue29 = "";
            if (((java.lang.Object)(recoveredValue28)) != ((java.lang.Object)(recoveredValue29))) {
               boolean recoveredValue30 = ((com.spire.presentation.packages.sprbin)(this)).spr_u232B__u00A9_();
               if (!((recoveredValue30 ? 1 : 0) == 0)) {
                  java.lang.Exception recoveredValue34 = new java.lang.Exception((java.lang.String)((com.spire.presentation.packages.sprhky.spr_u2156__u201C_((java.lang.String)(("\b\u00159]/\r9\u001e5\u001b5\u00188]:\u00140\u0018|\u0014/].\u0018=\u0019|\u00122\u0011%S"))))));
                  throw recoveredValue34;
               }
               java.lang.Exception recoveredValue38 = new java.lang.Exception((java.lang.String)((com.spire.presentation.packages.sprupn.spr_u2156__u201C_((java.lang.String)(("m\u0015]\u0015\t\u001dZT@\u001a_\u0015E\u001dM"))))));
               throw recoveredValue38;
            } else {
               boolean recoveredValue39 = ((com.spire.presentation.packages.sprbin)(this)).spr_u232B__u00A9_();
               if (!((recoveredValue39 ? 1 : 0) != 0)) {
                  java.lang.Object recoveredValue40 = arg0[0];
                  java.lang.String recoveredValue41 = "";
                  if (((java.lang.Object)(recoveredValue40)) != ((java.lang.Object)(recoveredValue41))) {
                     return ((1 & 1) != 0);
                  } else {
                     ((java.lang.Object[])(arg0))[0] = null;
                     return ((1 & 1) != 0);
                  }
               }
               boolean recoveredValue42 = ((com.spire.presentation.packages.sprbin)(this)).spr_u232B__u00A9_();
               if (!((recoveredValue42 ? 1 : 0) == 0)) {
                  java.lang.Exception recoveredValue46 = new java.lang.Exception((java.lang.String)((com.spire.presentation.packages.sprhky.spr_u2156__u201C_((java.lang.String)(("\b\u00159]/\r9\u001e5\u001b5\u00188]:\u00140\u0018|\u0014/].\u0018=\u0019|\u00122\u0011%S"))))));
                  throw recoveredValue46;
               }
               java.lang.Exception recoveredValue50 = new java.lang.Exception((java.lang.String)((com.spire.presentation.packages.sprupn.spr_u2156__u201C_((java.lang.String)(("m\u0015]\u0015\t\u001dZT@\u001a_\u0015E\u001dM"))))));
               throw recoveredValue50;
            }
         }
      }
   }

   private boolean spr_u252E__u2506_(java.lang.Object[] arg0) throws java.lang.Exception {
      java.lang.Object recoveredValue0 = arg0[0];
      if (recoveredValue0 == null) {
         boolean recoveredValue1 = ((com.spire.presentation.packages.sprbin)(this)).spr_u232B__u00A9_();
         if (!((recoveredValue1 ? 1 : 0) == 0)) {
            java.lang.Exception recoveredValue5 = new java.lang.Exception((java.lang.String)((com.spire.presentation.packages.sprhky.spr_u2156__u201C_((java.lang.String)(("\b\u00159]/\r9\u001e5\u001b5\u00188]:\u00140\u0018|\u0014/].\u0018=\u0019|\u00122\u0011%S"))))));
            throw recoveredValue5;
         }
         java.lang.Object recoveredValue6 = arg0[0];
         if (recoveredValue6 == null) {
            return ((0 & 1) != 0);
         } else {
            java.lang.Object recoveredValue7 = arg0[0];
            java.lang.String recoveredValue8 = "";
            if (!(((java.lang.Object)(recoveredValue7)) == ((java.lang.Object)(recoveredValue8)))) {
               java.lang.Exception recoveredValue12 = new java.lang.Exception((java.lang.String)((com.spire.presentation.packages.sprupn.spr_u2156__u201C_((java.lang.String)(("}\rY\u0011\t\u0019@\u0007D\u0015]\u0017A"))))));
               throw recoveredValue12;
            }
            return ((0 & 1) != 0);
         }
      } else {
         java.lang.Object recoveredValue13 = arg0[0];
         java.lang.Class recoveredValue14 = ((java.lang.Object)(recoveredValue13)).getClass();
         java.lang.Class recoveredValue15 = java.lang.String[].class;
         if (((java.lang.Object)(recoveredValue14)) != ((java.lang.Object)(recoveredValue15))) {
            boolean recoveredValue16 = ((com.spire.presentation.packages.sprbin)(this)).spr_u232B__u00A9_();
            if (!((recoveredValue16 ? 1 : 0) == 0)) {
               java.lang.Exception recoveredValue20 = new java.lang.Exception((java.lang.String)((com.spire.presentation.packages.sprhky.spr_u2156__u201C_((java.lang.String)(("\b\u00159]/\r9\u001e5\u001b5\u00188]:\u00140\u0018|\u0014/].\u0018=\u0019|\u00122\u0011%S"))))));
               throw recoveredValue20;
            }
            java.lang.Object recoveredValue21 = arg0[0];
            if (recoveredValue21 == null) {
               return ((0 & 1) != 0);
            } else {
               java.lang.Object recoveredValue22 = arg0[0];
               java.lang.String recoveredValue23 = "";
               if (!(((java.lang.Object)(recoveredValue22)) == ((java.lang.Object)(recoveredValue23)))) {
                  java.lang.Exception recoveredValue27 = new java.lang.Exception((java.lang.String)((com.spire.presentation.packages.sprupn.spr_u2156__u201C_((java.lang.String)(("}\rY\u0011\t\u0019@\u0007D\u0015]\u0017A"))))));
                  throw recoveredValue27;
               }
               return ((0 & 1) != 0);
            }
         } else {
            java.lang.Object recoveredValue28 = arg0[0];
            java.lang.String[] recoveredValue29 = (java.lang.String[])((java.lang.Object)(recoveredValue28));
            java.lang.String[] recoveredValue30 = (java.lang.String[])((java.lang.Object)(recoveredValue29));
            int recoveredValue31 = recoveredValue30.length;
            if (recoveredValue31 > 3) {
               boolean recoveredValue32 = ((com.spire.presentation.packages.sprbin)(this)).spr_u232B__u00A9_();
               if (!((recoveredValue32 ? 1 : 0) == 0)) {
                  java.lang.Exception recoveredValue36 = new java.lang.Exception((java.lang.String)((com.spire.presentation.packages.sprhky.spr_u2156__u201C_((java.lang.String)(("\b\u00159]/\r9\u001e5\u001b5\u00188]:\u00140\u0018|\u0014/].\u0018=\u0019|\u00122\u0011%S"))))));
                  throw recoveredValue36;
               }
               java.lang.Object recoveredValue37 = arg0[0];
               if (recoveredValue37 == null) {
                  return ((0 & 1) != 0);
               } else {
                  java.lang.Object recoveredValue38 = arg0[0];
                  java.lang.String recoveredValue39 = "";
                  if (!(((java.lang.Object)(recoveredValue38)) == ((java.lang.Object)(recoveredValue39)))) {
                     java.lang.Exception recoveredValue43 = new java.lang.Exception((java.lang.String)((com.spire.presentation.packages.sprupn.spr_u2156__u201C_((java.lang.String)(("}\rY\u0011\t\u0019@\u0007D\u0015]\u0017A"))))));
                     throw recoveredValue43;
                  }
                  return ((0 & 1) != 0);
               }
            } else {
               boolean recoveredValue44 = ((com.spire.presentation.packages.sprbin)(this)).spr_u232B__u00A9_();
               if (!((recoveredValue44 ? 1 : 0) != 0)) {
                  java.lang.Object recoveredValue45 = arg0[0];
                  java.lang.String[] recoveredValue46 = (java.lang.String[])((java.lang.Object)(recoveredValue45));
                  java.lang.String[] recoveredValue47 = (java.lang.String[])((java.lang.Object)(recoveredValue46));
                  int recoveredValue48 = recoveredValue47.length;
                  if (recoveredValue48 != 0) {
                     java.lang.Object recoveredValue49 = arg0[0];
                     java.lang.String[] recoveredValue50 = (java.lang.String[])((java.lang.Object)(recoveredValue49));
                     java.lang.String[] recoveredValue51 = (java.lang.String[])((java.lang.Object)(recoveredValue50));
                     int recoveredValue52 = recoveredValue51.length;
                     if (recoveredValue52 != 1) {
                        return ((1 & 1) != 0);
                     } else {
                        java.lang.String[] recoveredValue53 = new java.lang.String[2];
                        java.lang.Object recoveredValue54 = arg0[0];
                        java.lang.String[] recoveredValue55 = (java.lang.String[])((java.lang.Object)(recoveredValue54));
                        java.lang.String[] recoveredValue56 = (java.lang.String[])((java.lang.Object)(recoveredValue55));
                        java.lang.String recoveredValue57 = recoveredValue56[0];
                        ((java.lang.Object[])(recoveredValue53))[0] = recoveredValue57;
                        java.lang.String recoveredValue58 = "";
                        ((java.lang.Object[])(recoveredValue53))[1] = recoveredValue58;
                        ((java.lang.Object[])(arg0))[0] = recoveredValue53;
                        return ((1 & 1) != 0);
                     }
                  } else {
                     ((java.lang.Object[])(arg0))[0] = null;
                     return ((1 & 1) != 0);
                  }
               }
               boolean recoveredValue59 = ((com.spire.presentation.packages.sprbin)(this)).spr_u232B__u00A9_();
               if (!((recoveredValue59 ? 1 : 0) == 0)) {
                  java.lang.Exception recoveredValue63 = new java.lang.Exception((java.lang.String)((com.spire.presentation.packages.sprhky.spr_u2156__u201C_((java.lang.String)(("\b\u00159]/\r9\u001e5\u001b5\u00188]:\u00140\u0018|\u0014/].\u0018=\u0019|\u00122\u0011%S"))))));
                  throw recoveredValue63;
               }
               java.lang.Object recoveredValue64 = arg0[0];
               if (recoveredValue64 == null) {
                  return ((0 & 1) != 0);
               } else {
                  java.lang.Object recoveredValue65 = arg0[0];
                  java.lang.String recoveredValue66 = "";
                  if (!(((java.lang.Object)(recoveredValue65)) == ((java.lang.Object)(recoveredValue66)))) {
                     java.lang.Exception recoveredValue70 = new java.lang.Exception((java.lang.String)((com.spire.presentation.packages.sprupn.spr_u2156__u201C_((java.lang.String)(("}\rY\u0011\t\u0019@\u0007D\u0015]\u0017A"))))));
                     throw recoveredValue70;
                  }
                  return ((0 & 1) != 0);
               }
            }
         }
      }
   }

   private void spr_uFEFF__u2014__u2506_() {
      com.spire.presentation.packages.spruln recoveredValue0 = ((com.spire.presentation.packages.sprbin)(this)).spr_u222F__u2026_();
      com.spire.presentation.packages.sprywq recoveredValue1 = ((com.spire.presentation.packages.spruln)(recoveredValue0)).spr_u2031_;
      if (recoveredValue1 == null) {
         return;
      } else {
         com.spire.presentation.packages.spruln recoveredValue2 = ((com.spire.presentation.packages.sprbin)(this)).spr_u222F__u2026_();
         com.spire.presentation.packages.sprywq recoveredValue3 = ((com.spire.presentation.packages.spruln)(recoveredValue2)).spr_u2031_;
         com.spire.presentation.packages.sprqwq recoveredValue4 = ((com.spire.presentation.packages.sprywq)(recoveredValue3)).spr_u252F__u253B_();
         if (recoveredValue4 == null) {
            return;
         } else {
            com.spire.presentation.packages.spruln recoveredValue5 = ((com.spire.presentation.packages.sprbin)(this)).spr_u222F__u2026_();
            com.spire.presentation.packages.sprywq recoveredValue6 = ((com.spire.presentation.packages.spruln)(recoveredValue5)).spr_u2031_;
            com.spire.presentation.packages.sprqwq recoveredValue7 = ((com.spire.presentation.packages.sprywq)(recoveredValue6)).spr_u252F__u253B_();
            com.spire.presentation.packages.sprkgr recoveredValue8 = ((com.spire.presentation.packages.sprqwq)(recoveredValue7)).spr_u2500__u253B_();
            if (recoveredValue8 == null) {
               return;
            } else {
               java.lang.String recoveredValue9 = "\u0010F\u0017\\\u0019L\u001a]9H\u001aH\u0013L\u0019L\u001a]";
               java.lang.String recoveredValue10 = com.spire.presentation.packages.sprupn.spr_u2156__u201C_((java.lang.String)(recoveredValue9));
               com.spire.presentation.packages.spruln recoveredValue11 = ((com.spire.presentation.packages.sprbin)(this)).spr_u222F__u2026_();
               com.spire.presentation.packages.sprywq recoveredValue12 = ((com.spire.presentation.packages.spruln)(recoveredValue11)).spr_u2031_;
               com.spire.presentation.packages.sprqwq recoveredValue13 = ((com.spire.presentation.packages.sprywq)(recoveredValue12)).spr_u252F__u253B_();
               com.spire.presentation.packages.sprkgr recoveredValue14 = ((com.spire.presentation.packages.sprqwq)(recoveredValue13)).spr_u2500__u253B_();
               java.lang.String recoveredValue15 = ((com.spire.presentation.packages.sprkgr)(recoveredValue14)).spr_u25A7__u253B_();
               boolean recoveredValue16 = ((java.lang.String)(recoveredValue10)).equals((java.lang.Object)(recoveredValue15));
               if ((recoveredValue16 ? 1 : 0) == 0) {
                  return;
               } else {
                  com.spire.presentation.packages.spruln recoveredValue17 = ((com.spire.presentation.packages.sprbin)(this)).spr_u222F__u2026_();
                  com.spire.presentation.packages.sprywq recoveredValue18 = ((com.spire.presentation.packages.spruln)(recoveredValue17)).spr_u2031_;
                  com.spire.presentation.packages.sprqwq recoveredValue19 = ((com.spire.presentation.packages.sprywq)(recoveredValue18)).spr_u252F__u253B_();
                  com.spire.presentation.packages.sprkgr recoveredValue20 = ((com.spire.presentation.packages.sprqwq)(recoveredValue19)).spr_u2500__u253B_();
                  com.spire.presentation.packages.sprnxga recoveredValue21 = ((com.spire.presentation.packages.sprkgr)(recoveredValue20)).spr_u25CF__u253A_();
                  java.util.Iterator recoveredValue22 = ((java.lang.Iterable)(recoveredValue21)).iterator();
                  java.util.Iterator recoveredValue23 = recoveredValue22;
                  looprecoveredValue24: while (true) {
                     java.util.Iterator recoveredValue25 = (java.util.Iterator)(recoveredValue23);
                     looprecoveredValue26: while (true) {
                        boolean recoveredValue27 = ((java.util.Iterator)(recoveredValue25)).hasNext();
                        if ((recoveredValue27 ? 1 : 0) == 0) {
                           return;
                        } else {
                           java.lang.Object recoveredValue28 = ((java.util.Iterator)(recoveredValue23)).next();
                           com.spire.presentation.packages.sprkgr recoveredValue29 = (com.spire.presentation.packages.sprkgr)((java.lang.Object)(recoveredValue28));
                           com.spire.presentation.packages.sprkgr recoveredValue30 = recoveredValue29;
                           java.lang.String recoveredValue31 = ((com.spire.presentation.packages.sprkgr)(recoveredValue29)).spr_u232D__uFEFF__u2014_();
                           java.lang.String recoveredValue32 = ((com.spire.presentation.packages.sprbin)(this)).spr_u2026_;
                           boolean recoveredValue33 = com.spire.presentation.packages.sprraia.spr_u25A5__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue31), (java.lang.String)(recoveredValue32));
                           if ((recoveredValue33 ? 1 : 0) != 0) {
                              com.spire.presentation.packages.sprlln recoveredValue34 = ((com.spire.presentation.packages.sprbin)(this)).spr_u2018_;
                              com.spire.presentation.packages.sprlln recoveredValue35 = com.spire.presentation.packages.sprlln.spr_u00AE_;
                              if (((java.lang.Object)(recoveredValue34)) != ((java.lang.Object)(recoveredValue35))) {
                                 com.spire.presentation.packages.sprlln recoveredValue36 = ((com.spire.presentation.packages.sprbin)(this)).spr_u2018_;
                                 com.spire.presentation.packages.sprlln recoveredValue37 = com.spire.presentation.packages.sprlln.spr_u2022_;
                                 if (((java.lang.Object)(recoveredValue36)) != ((java.lang.Object)(recoveredValue37))) {
                                    com.spire.presentation.packages.sprlln recoveredValue38 = ((com.spire.presentation.packages.sprbin)(this)).spr_u2018_;
                                    com.spire.presentation.packages.sprlln recoveredValue39 = com.spire.presentation.packages.sprlln.spr_u2031_;
                                    if (((java.lang.Object)(recoveredValue38)) != ((java.lang.Object)(recoveredValue39))) {
                                       com.spire.presentation.packages.sprlln recoveredValue40 = ((com.spire.presentation.packages.sprbin)(this)).spr_u2018_;
                                       com.spire.presentation.packages.sprlln recoveredValue41 = com.spire.presentation.packages.sprlln.spr_u2019_;
                                       if (((java.lang.Object)(recoveredValue40)) == ((java.lang.Object)(recoveredValue41))) {
                                          java.lang.Object recoveredValue42 = ((com.spire.presentation.packages.sprbin)(this)).spr_u203C_;
                                          com.spire.presentation.packages.sprvfja recoveredValue43 = com.spire.presentation.packages.sprvfja.spr_u2042__u2243__uFEFF__u2014_();
                                          java.lang.String recoveredValue44 = com.spire.presentation.packages.sprpkja.spr_u2534__u2440__uFEFF__u2014_((java.lang.Object)(recoveredValue42), (com.spire.presentation.packages.sprcta)(recoveredValue43));
                                          ((com.spire.presentation.packages.sprkgr)(recoveredValue30)).spr_u2517__u253B_((java.lang.String)(recoveredValue44));
                                          continue looprecoveredValue24;
                                       } else {
                                          com.spire.presentation.packages.sprlln recoveredValue45 = ((com.spire.presentation.packages.sprbin)(this)).spr_u2018_;
                                          com.spire.presentation.packages.sprlln recoveredValue46 = com.spire.presentation.packages.sprlln.spr_u2122_;
                                          if (((java.lang.Object)(recoveredValue45)) == ((java.lang.Object)(recoveredValue46))) {
                                             java.lang.Object recoveredValue47 = ((com.spire.presentation.packages.sprbin)(this)).spr_u203C_;
                                             com.spire.presentation.packages.sprvfja recoveredValue48 = com.spire.presentation.packages.sprvfja.spr_u2042__u2243__uFEFF__u2014_();
                                             java.lang.String recoveredValue49 = com.spire.presentation.packages.sprpkja.spr_u2534__u2440__uFEFF__u2014_((java.lang.Object)(recoveredValue47), (com.spire.presentation.packages.sprcta)(recoveredValue48));
                                             ((com.spire.presentation.packages.sprkgr)(recoveredValue30)).spr_u2517__u253B_((java.lang.String)(recoveredValue49));
                                             continue looprecoveredValue24;
                                          } else {
                                             com.spire.presentation.packages.sprlln recoveredValue50 = ((com.spire.presentation.packages.sprbin)(this)).spr_u2018_;
                                             com.spire.presentation.packages.sprlln recoveredValue51 = com.spire.presentation.packages.sprlln.spr_u2026_;
                                             if (((java.lang.Object)(recoveredValue50)) == ((java.lang.Object)(recoveredValue51))) {
                                                java.lang.Object recoveredValue52 = ((com.spire.presentation.packages.sprbin)(this)).spr_u203C_;
                                                com.spire.presentation.packages.sprvfja recoveredValue53 = com.spire.presentation.packages.sprvfja.spr_u2042__u2243__uFEFF__u2014_();
                                                java.lang.String recoveredValue54 = com.spire.presentation.packages.sprpkja.spr_u2534__u2440__uFEFF__u2014_((java.lang.Object)(recoveredValue52), (com.spire.presentation.packages.sprcta)(recoveredValue53));
                                                ((com.spire.presentation.packages.sprkgr)(recoveredValue30)).spr_u2517__u253B_((java.lang.String)(recoveredValue54));
                                                continue looprecoveredValue24;
                                             } else {
                                                com.spire.presentation.packages.sprlln recoveredValue55 = ((com.spire.presentation.packages.sprbin)(this)).spr_u2018_;
                                                com.spire.presentation.packages.sprlln recoveredValue56 = com.spire.presentation.packages.sprlln.spr_u203C_;
                                                if (((java.lang.Object)(recoveredValue55)) == ((java.lang.Object)(recoveredValue56))) {
                                                   java.lang.Object recoveredValue57 = ((com.spire.presentation.packages.sprbin)(this)).spr_u203C_;
                                                   com.spire.presentation.packages.sprvfja recoveredValue58 = com.spire.presentation.packages.sprvfja.spr_u2042__u2243__uFEFF__u2014_();
                                                   java.lang.String recoveredValue59 = com.spire.presentation.packages.sprpkja.spr_u2534__u2440__uFEFF__u2014_((java.lang.Object)(recoveredValue57), (com.spire.presentation.packages.sprcta)(recoveredValue58));
                                                   ((com.spire.presentation.packages.sprkgr)(recoveredValue30)).spr_u2517__u253B_((java.lang.String)(recoveredValue59));
                                                   continue looprecoveredValue24;
                                                } else {
                                                   com.spire.presentation.packages.sprlln recoveredValue60 = ((com.spire.presentation.packages.sprbin)(this)).spr_u2018_;
                                                   com.spire.presentation.packages.sprlln recoveredValue61 = com.spire.presentation.packages.sprlln.spr_u2046_;
                                                   if (((java.lang.Object)(recoveredValue60)) == ((java.lang.Object)(recoveredValue61))) {
                                                      java.lang.Object recoveredValue62 = ((com.spire.presentation.packages.sprbin)(this)).spr_u203C_;
                                                      com.spire.presentation.packages.sprvfja recoveredValue63 = com.spire.presentation.packages.sprvfja.spr_u2042__u2243__uFEFF__u2014_();
                                                      java.lang.String recoveredValue64 = com.spire.presentation.packages.sprpkja.spr_u2534__u2440__uFEFF__u2014_((java.lang.Object)(recoveredValue62), (com.spire.presentation.packages.sprcta)(recoveredValue63));
                                                      ((com.spire.presentation.packages.sprkgr)(recoveredValue30)).spr_u2517__u253B_((java.lang.String)(recoveredValue64));
                                                      continue looprecoveredValue24;
                                                   } else {
                                                      com.spire.presentation.packages.sprlln recoveredValue65 = ((com.spire.presentation.packages.sprbin)(this)).spr_u2018_;
                                                      com.spire.presentation.packages.sprlln recoveredValue66 = com.spire.presentation.packages.sprlln.spr_u201D_;
                                                      if (((java.lang.Object)(recoveredValue65)) == ((java.lang.Object)(recoveredValue66))) {
                                                         java.lang.Object recoveredValue67 = ((com.spire.presentation.packages.sprbin)(this)).spr_u203C_;
                                                         com.spire.presentation.packages.sprvfja recoveredValue68 = com.spire.presentation.packages.sprvfja.spr_u2042__u2243__uFEFF__u2014_();
                                                         java.lang.String recoveredValue69 = com.spire.presentation.packages.sprpkja.spr_u2534__u2440__uFEFF__u2014_((java.lang.Object)(recoveredValue67), (com.spire.presentation.packages.sprcta)(recoveredValue68));
                                                         ((com.spire.presentation.packages.sprkgr)(recoveredValue30)).spr_u2517__u253B_((java.lang.String)(recoveredValue69));
                                                         continue looprecoveredValue24;
                                                      } else {
                                                         com.spire.presentation.packages.sprlln recoveredValue70 = ((com.spire.presentation.packages.sprbin)(this)).spr_u2018_;
                                                         com.spire.presentation.packages.sprlln recoveredValue71 = com.spire.presentation.packages.sprlln.spr_u00A9_;
                                                         if (((java.lang.Object)(recoveredValue70)) != ((java.lang.Object)(recoveredValue71))) {
                                                            com.spire.presentation.packages.sprlln recoveredValue72 = ((com.spire.presentation.packages.sprbin)(this)).spr_u2018_;
                                                            com.spire.presentation.packages.sprlln recoveredValue73 = com.spire.presentation.packages.sprlln.spr_u2021_;
                                                            if (((java.lang.Object)(recoveredValue72)) != ((java.lang.Object)(recoveredValue73))) {
                                                               continue looprecoveredValue24;
                                                            } else {
                                                               java.lang.Object recoveredValue74 = ((com.spire.presentation.packages.sprbin)(this)).spr_u203C_;
                                                               com.spire.presentation.packages.sprvfja recoveredValue75 = com.spire.presentation.packages.sprvfja.spr_u2042__u2243__uFEFF__u2014_();
                                                               java.lang.String recoveredValue76 = com.spire.presentation.packages.sprpkja.spr_u2534__u2440__uFEFF__u2014_((java.lang.Object)(recoveredValue74), (com.spire.presentation.packages.sprcta)(recoveredValue75));
                                                               java.lang.String recoveredValue77 = ((java.lang.String)(recoveredValue76)).toLowerCase();
                                                               ((com.spire.presentation.packages.sprkgr)(recoveredValue30)).spr_u2517__u253B_((java.lang.String)(recoveredValue77));
                                                               continue looprecoveredValue24;
                                                            }
                                                         } else {
                                                            java.lang.Object recoveredValue78 = ((com.spire.presentation.packages.sprbin)(this)).spr_u203C_;
                                                            com.spire.presentation.packages.sprvfja recoveredValue79 = com.spire.presentation.packages.sprvfja.spr_u2042__u2243__uFEFF__u2014_();
                                                            java.lang.String recoveredValue80 = com.spire.presentation.packages.sprpkja.spr_u2534__u2440__uFEFF__u2014_((java.lang.Object)(recoveredValue78), (com.spire.presentation.packages.sprcta)(recoveredValue79));
                                                            ((com.spire.presentation.packages.sprkgr)(recoveredValue30)).spr_u2517__u253B_((java.lang.String)(recoveredValue80));
                                                            continue looprecoveredValue24;
                                                         }
                                                      }
                                                   }
                                                }
                                             }
                                          }
                                       }
                                    } else {
                                       java.lang.Object recoveredValue81 = ((com.spire.presentation.packages.sprbin)(this)).spr_u203C_;
                                       if (recoveredValue81 == null) {
                                          continue looprecoveredValue24;
                                       } else {
                                          int recoveredValue82 = 0;
                                          java.lang.Object recoveredValue83 = ((com.spire.presentation.packages.sprbin)(this)).spr_u203C_;
                                          java.lang.String[] recoveredValue84 = (java.lang.String[])((java.lang.Object)(recoveredValue83));
                                          java.lang.String[] recoveredValue85 = (java.lang.String[])((java.lang.Object)(recoveredValue84));
                                          java.lang.String[] recoveredValue86 = recoveredValue85;
                                          boolean recoveredValue87 = ((com.spire.presentation.packages.sprkgr)(recoveredValue30)).spr_u2581__u253B_();
                                          if ((recoveredValue87 ? 1 : 0) == 0) {
                                             continue looprecoveredValue24;
                                          } else {
                                             com.spire.presentation.packages.sprkgr recoveredValue88 = ((com.spire.presentation.packages.sprkgr)(recoveredValue30)).spr_u2500__u253B_();
                                             if (recoveredValue88 == null) {
                                                continue looprecoveredValue24;
                                             } else {
                                                com.spire.presentation.packages.sprkgr recoveredValue89 = ((com.spire.presentation.packages.sprkgr)(recoveredValue30)).spr_u2500__u253B_();
                                                com.spire.presentation.packages.sprnxga recoveredValue90 = ((com.spire.presentation.packages.sprkgr)(recoveredValue89)).spr_u25CF__u253A_();
                                                com.spire.presentation.packages.sprnxga recoveredValue91 = recoveredValue90;
                                                java.lang.String[] recoveredValue92 = recoveredValue86;
                                                int recoveredValue93 = recoveredValue86.length;
                                                int recoveredValue94 = recoveredValue93;
                                                int recoveredValue95 = 0;
                                                int recoveredValue96 = (int)(recoveredValue82);
                                                int recoveredValue97 = (int)(recoveredValue95);
                                                int recoveredValue98 = (int)(0);
                                                looprecoveredValue99: while (true) {
                                                   if (recoveredValue98 >= recoveredValue94) {
                                                      continue looprecoveredValue24;
                                                   } else {
                                                      java.lang.String recoveredValue100 = recoveredValue92[recoveredValue97];
                                                      java.lang.String recoveredValue101 = recoveredValue100;
                                                      int recoveredValue102 = recoveredValue96 + (1);
                                                      com.spire.presentation.packages.sprkgr recoveredValue103 = ((com.spire.presentation.packages.sprnxga)(recoveredValue91)).spr_uFE3B__uFE3C__uFEFF__u2014_((int)(recoveredValue96));
                                                      ((com.spire.presentation.packages.sprkgr)(recoveredValue103)).spr_u2517__u253B_((java.lang.String)(recoveredValue101));
                                                      int recoveredValue104 = recoveredValue97 + (1);
                                                      int recoveredValue105 = (int)(recoveredValue102);
                                                      int recoveredValue106 = (int)(recoveredValue104);
                                                      int recoveredValue107 = (int)(recoveredValue104);
                                                      recoveredValue96 = recoveredValue105;
                                                      recoveredValue97 = recoveredValue106;
                                                      recoveredValue98 = recoveredValue107;
                                                      continue looprecoveredValue99;
                                                   }
                                                }
                                             }
                                          }
                                       }
                                    }
                                 } else {
                                    java.lang.Object recoveredValue108 = ((com.spire.presentation.packages.sprbin)(this)).spr_u203C_;
                                    if (recoveredValue108 == null) {
                                       continue looprecoveredValue24;
                                    } else {
                                       int recoveredValue109 = 0;
                                       java.lang.Object recoveredValue110 = ((com.spire.presentation.packages.sprbin)(this)).spr_u203C_;
                                       java.lang.String[] recoveredValue111 = (java.lang.String[])((java.lang.Object)(recoveredValue110));
                                       java.lang.String[] recoveredValue112 = (java.lang.String[])((java.lang.Object)(recoveredValue111));
                                       java.lang.String[] recoveredValue113 = recoveredValue112;
                                       java.lang.String[] recoveredValue114 = recoveredValue112;
                                       int recoveredValue115 = recoveredValue114.length;
                                       int recoveredValue116 = recoveredValue115;
                                       int recoveredValue117 = 0;
                                       int recoveredValue118 = (int)(recoveredValue109);
                                       int recoveredValue119 = (int)(recoveredValue117);
                                       int recoveredValue120 = (int)(0);
                                       looprecoveredValue121: while (true) {
                                          if (recoveredValue120 >= recoveredValue116) {
                                             continue looprecoveredValue24;
                                          } else {
                                             java.lang.String recoveredValue122 = recoveredValue114[recoveredValue119];
                                             java.lang.String recoveredValue123 = recoveredValue122;
                                             com.spire.presentation.packages.sprnxga recoveredValue124 = ((com.spire.presentation.packages.sprkgr)(recoveredValue30)).spr_u25CF__u253A_();
                                             int recoveredValue125 = recoveredValue118 + (1);
                                             com.spire.presentation.packages.sprkgr recoveredValue126 = ((com.spire.presentation.packages.sprnxga)(recoveredValue124)).spr_uFE3B__uFE3C__uFEFF__u2014_((int)(recoveredValue118));
                                             ((com.spire.presentation.packages.sprkgr)(recoveredValue126)).spr_u2517__u253B_((java.lang.String)(recoveredValue123));
                                             int recoveredValue127 = recoveredValue119 + (1);
                                             int recoveredValue128 = (int)(recoveredValue125);
                                             int recoveredValue129 = (int)(recoveredValue127);
                                             int recoveredValue130 = (int)(recoveredValue127);
                                             recoveredValue118 = recoveredValue128;
                                             recoveredValue119 = recoveredValue129;
                                             recoveredValue120 = recoveredValue130;
                                             continue looprecoveredValue121;
                                          }
                                       }
                                    }
                                 }
                              } else {
                                 java.lang.Object recoveredValue131 = ((com.spire.presentation.packages.sprbin)(this)).spr_u203C_;
                                 if (recoveredValue131 == null) {
                                    java.lang.Object recoveredValue132 = ((com.spire.presentation.packages.sprbin)(this)).spr_u203C_;
                                    java.lang.String recoveredValue133 = com.spire.presentation.packages.sprpkja.spr_u2444__u2019_((java.lang.Object)(recoveredValue132));
                                    ((com.spire.presentation.packages.sprkgr)(recoveredValue30)).spr_u2517__u253B_((java.lang.String)(recoveredValue133));
                                    continue looprecoveredValue24;
                                 } else {
                                    java.lang.Object recoveredValue134 = ((com.spire.presentation.packages.sprbin)(this)).spr_u203C_;
                                    com.spire.presentation.packages.sprgtja recoveredValue135 = (com.spire.presentation.packages.sprgtja)((java.lang.Object)(recoveredValue134));
                                    com.spire.presentation.packages.sprgtja recoveredValue136 = ((com.spire.presentation.packages.sprgtja)(recoveredValue135)).spr_u25A5__u2440__uFEFF__u2014_();
                                    java.lang.String recoveredValue137 = "s";
                                    com.spire.presentation.packages.sprvfja recoveredValue138 = com.spire.presentation.packages.sprvfja.spr_u2042__u2243__uFEFF__u2014_();
                                    java.lang.String recoveredValue139 = ((com.spire.presentation.packages.sprgtja)(recoveredValue136)).spr_u21A1__u00A7_((java.lang.String)(recoveredValue137), (com.spire.presentation.packages.sprcta)(recoveredValue138));
                                    ((com.spire.presentation.packages.sprkgr)(recoveredValue30)).spr_u2517__u253B_((java.lang.String)(recoveredValue139));
                                    continue looprecoveredValue24;
                                 }
                              }
                           } else {
                              java.util.Iterator recoveredValue140 = (java.util.Iterator)(recoveredValue23);
                              recoveredValue25 = recoveredValue140;
                              continue looprecoveredValue26;
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private boolean spr_u2018__u2506_(java.lang.Object[] arg0) throws java.lang.Exception {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprbin)(this)).spr_u232B__u00A9_();
      if (!((recoveredValue0 ? 1 : 0) != 0)) {
         java.lang.Object recoveredValue1 = arg0[0];
         joinrecoveredValue2: {
   if (recoveredValue1 == null) {
            java.lang.Object recoveredValue3 = arg0[0];
            if (recoveredValue3 == null) {
               
               break joinrecoveredValue2;
            } else {
               java.lang.Integer recoveredValue5 = java.lang.Integer.valueOf((int)(-1));
               com.spire.presentation.packages.sprvfja recoveredValue6 = com.spire.presentation.packages.sprvfja.spr_u2042__u2243__uFEFF__u2014_();
               java.lang.String recoveredValue7 = com.spire.presentation.packages.sprpkja.spr_u2449__u2446__uFEFF__u2014_((java.lang.Integer)(recoveredValue5), (com.spire.presentation.packages.sprcta)(recoveredValue6));
               ((java.lang.Object[])(arg0))[0] = recoveredValue7;
               
               break joinrecoveredValue2;
            }
         } else {
            java.lang.Object recoveredValue9 = arg0[0];
            java.lang.Class recoveredValue10 = ((java.lang.Object)(recoveredValue9)).getClass();
            java.lang.Class recoveredValue11 = java.lang.Boolean.TYPE;
            if (((java.lang.Object)(recoveredValue10)) == ((java.lang.Object)(recoveredValue11))) {
               java.lang.Object recoveredValue12 = arg0[0];
               if (recoveredValue12 == null) {
                  
                  break joinrecoveredValue2;
               } else {
                  java.lang.Integer recoveredValue14 = java.lang.Integer.valueOf((int)(-1));
                  com.spire.presentation.packages.sprvfja recoveredValue15 = com.spire.presentation.packages.sprvfja.spr_u2042__u2243__uFEFF__u2014_();
                  java.lang.String recoveredValue16 = com.spire.presentation.packages.sprpkja.spr_u2449__u2446__uFEFF__u2014_((java.lang.Integer)(recoveredValue14), (com.spire.presentation.packages.sprcta)(recoveredValue15));
                  ((java.lang.Object[])(arg0))[0] = recoveredValue16;
                  
                  break joinrecoveredValue2;
               }
            } else {
               java.lang.Object recoveredValue18 = arg0[0];
               java.lang.Class recoveredValue19 = ((java.lang.Object)(recoveredValue18)).getClass();
               java.lang.Class recoveredValue20 = com.spire.presentation.packages.sprgtja.class;
               if (((java.lang.Object)(recoveredValue19)) != ((java.lang.Object)(recoveredValue20))) {
                  java.lang.Object recoveredValue21 = arg0[0];
                  if (recoveredValue21 == null) {
                     java.lang.Object recoveredValue22 = arg0[0];
                     java.lang.String recoveredValue23 = "";
                     if (((java.lang.Object)(recoveredValue22)) != ((java.lang.Object)(recoveredValue23))) {
                        java.lang.Object recoveredValue24 = arg0[0];
                        java.lang.Class recoveredValue25 = ((java.lang.Object)(recoveredValue24)).getClass();
                        java.lang.Class recoveredValue26 = java.lang.Double.TYPE;
                        if (((java.lang.Object)(recoveredValue25)) == ((java.lang.Object)(recoveredValue26))) {
                           java.lang.Object recoveredValue27 = arg0[0];
                           java.lang.Class recoveredValue28 = ((java.lang.Object)(recoveredValue27)).getClass();
                           java.lang.Class recoveredValue29 = java.lang.Double.TYPE;
                           if (((java.lang.Object)(recoveredValue28)) != ((java.lang.Object)(recoveredValue29))) {
                              
                              break joinrecoveredValue2;
                           } else {
                              com.spire.presentation.packages.sprvfja recoveredValue31 = com.spire.presentation.packages.sprvfja.spr_u2042__u2243__uFEFF__u2014_();
                              java.lang.String recoveredValue32 = ((com.spire.presentation.packages.sprvfja)(recoveredValue31)).toString();
                              java.lang.Object[] recoveredValue33 = new java.lang.Object[1];
                              java.lang.Object recoveredValue34 = arg0[0];
                              java.lang.Double recoveredValue35 = (java.lang.Double)((java.lang.Object)(recoveredValue34));
                              double recoveredValue36 = ((java.lang.Double)(recoveredValue35)).doubleValue();
                              double recoveredValue37 = com.spire.presentation.packages.sprrgga.spr_u2328__u203B__uFEFF__u2014_((double)(recoveredValue36));
                              int recoveredValue38 = (int)(recoveredValue37);
                              java.lang.Integer recoveredValue39 = java.lang.Integer.valueOf((int)(recoveredValue38));
                              ((java.lang.Object[])(recoveredValue33))[0] = recoveredValue39;
                              java.lang.String recoveredValue40 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue32), (java.lang.Object[])(recoveredValue33));
                              ((java.lang.Object[])(arg0))[0] = recoveredValue40;
                              
                              break joinrecoveredValue2;
                           }
                        } else {
                           java.lang.Object recoveredValue42 = arg0[0];
                           com.spire.presentation.packages.sprvfja recoveredValue43 = com.spire.presentation.packages.sprvfja.spr_u2042__u2243__uFEFF__u2014_();
                           java.lang.String recoveredValue44 = com.spire.presentation.packages.sprpkja.spr_u2534__u2440__uFEFF__u2014_((java.lang.Object)(recoveredValue42), (com.spire.presentation.packages.sprcta)(recoveredValue43));
                           ((java.lang.Object[])(arg0))[0] = recoveredValue44;
                           
                           break joinrecoveredValue2;
                        }
                     } else {
                        ((java.lang.Object[])(arg0))[0] = null;
                        
                        break joinrecoveredValue2;
                     }
                  } else {
                     java.lang.Object recoveredValue47 = arg0[0];
                     java.lang.Class recoveredValue48 = ((java.lang.Object)(recoveredValue47)).getClass();
                     java.lang.Class recoveredValue49 = java.lang.Character.TYPE;
                     if (((java.lang.Object)(recoveredValue48)) != ((java.lang.Object)(recoveredValue49))) {
                        java.lang.Object recoveredValue50 = arg0[0];
                        java.lang.String recoveredValue51 = "";
                        if (((java.lang.Object)(recoveredValue50)) != ((java.lang.Object)(recoveredValue51))) {
                           java.lang.Object recoveredValue52 = arg0[0];
                           java.lang.Class recoveredValue53 = ((java.lang.Object)(recoveredValue52)).getClass();
                           java.lang.Class recoveredValue54 = java.lang.Double.TYPE;
                           if (((java.lang.Object)(recoveredValue53)) == ((java.lang.Object)(recoveredValue54))) {
                              java.lang.Object recoveredValue55 = arg0[0];
                              java.lang.Class recoveredValue56 = ((java.lang.Object)(recoveredValue55)).getClass();
                              java.lang.Class recoveredValue57 = java.lang.Double.TYPE;
                              if (((java.lang.Object)(recoveredValue56)) != ((java.lang.Object)(recoveredValue57))) {
                                 
                                 break joinrecoveredValue2;
                              } else {
                                 com.spire.presentation.packages.sprvfja recoveredValue59 = com.spire.presentation.packages.sprvfja.spr_u2042__u2243__uFEFF__u2014_();
                                 java.lang.String recoveredValue60 = ((com.spire.presentation.packages.sprvfja)(recoveredValue59)).toString();
                                 java.lang.Object[] recoveredValue61 = new java.lang.Object[1];
                                 java.lang.Object recoveredValue62 = arg0[0];
                                 java.lang.Double recoveredValue63 = (java.lang.Double)((java.lang.Object)(recoveredValue62));
                                 double recoveredValue64 = ((java.lang.Double)(recoveredValue63)).doubleValue();
                                 double recoveredValue65 = com.spire.presentation.packages.sprrgga.spr_u2328__u203B__uFEFF__u2014_((double)(recoveredValue64));
                                 int recoveredValue66 = (int)(recoveredValue65);
                                 java.lang.Integer recoveredValue67 = java.lang.Integer.valueOf((int)(recoveredValue66));
                                 ((java.lang.Object[])(recoveredValue61))[0] = recoveredValue67;
                                 java.lang.String recoveredValue68 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue60), (java.lang.Object[])(recoveredValue61));
                                 ((java.lang.Object[])(arg0))[0] = recoveredValue68;
                                 
                                 break joinrecoveredValue2;
                              }
                           } else {
                              java.lang.Object recoveredValue70 = arg0[0];
                              com.spire.presentation.packages.sprvfja recoveredValue71 = com.spire.presentation.packages.sprvfja.spr_u2042__u2243__uFEFF__u2014_();
                              java.lang.String recoveredValue72 = com.spire.presentation.packages.sprpkja.spr_u2534__u2440__uFEFF__u2014_((java.lang.Object)(recoveredValue70), (com.spire.presentation.packages.sprcta)(recoveredValue71));
                              ((java.lang.Object[])(arg0))[0] = recoveredValue72;
                              
                              break joinrecoveredValue2;
                           }
                        } else {
                           ((java.lang.Object[])(arg0))[0] = null;
                           
                           break joinrecoveredValue2;
                        }
                     } else {
                        com.spire.presentation.packages.sprvfja recoveredValue75 = com.spire.presentation.packages.sprvfja.spr_u2042__u2243__uFEFF__u2014_();
                        java.lang.String recoveredValue76 = ((com.spire.presentation.packages.sprvfja)(recoveredValue75)).toString();
                        java.lang.Object[] recoveredValue77 = new java.lang.Object[1];
                        java.lang.Object recoveredValue78 = arg0[0];
                        java.lang.Character recoveredValue79 = (java.lang.Character)((java.lang.Object)(recoveredValue78));
                        char recoveredValue80 = ((java.lang.Character)(recoveredValue79)).charValue();
                        java.lang.Integer recoveredValue81 = java.lang.Integer.valueOf((int)(recoveredValue80));
                        ((java.lang.Object[])(recoveredValue77))[0] = recoveredValue81;
                        java.lang.String recoveredValue82 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue76), (java.lang.Object[])(recoveredValue77));
                        ((java.lang.Object[])(arg0))[0] = recoveredValue82;
                        
                        break joinrecoveredValue2;
                     }
                  }
               } else {
                  java.lang.Object recoveredValue84 = arg0[0];
                  if (recoveredValue84 == null) {
                     
                     break joinrecoveredValue2;
                  } else {
                     java.lang.Integer recoveredValue86 = java.lang.Integer.valueOf((int)(-1));
                     com.spire.presentation.packages.sprvfja recoveredValue87 = com.spire.presentation.packages.sprvfja.spr_u2042__u2243__uFEFF__u2014_();
                     java.lang.String recoveredValue88 = com.spire.presentation.packages.sprpkja.spr_u2449__u2446__uFEFF__u2014_((java.lang.Integer)(recoveredValue86), (com.spire.presentation.packages.sprcta)(recoveredValue87));
                     ((java.lang.Object[])(arg0))[0] = recoveredValue88;
                     
                     break joinrecoveredValue2;
                  }
               }
            }
         }
         }
         return ((1 & 1) != 0);
      }
      java.lang.Exception recoveredValue93 = new java.lang.Exception((java.lang.String)((com.spire.presentation.packages.sprhky.spr_u2156__u201C_((java.lang.String)(("\b\u00159]/\r9\u001e5\u001b5\u00188]:\u00140\u0018|\u0014/].\u0018=\u0019|\u00122\u0011%S"))))));
      throw recoveredValue93;
   }

   private void spr_u2030__u2506_(com.spire.presentation.packages.sprnxga arg0, java.lang.String arg1, java.lang.Object arg2, com.spire.presentation.packages.sprbin arg3) {
      java.lang.String recoveredValue0 = "";
      java.lang.String recoveredValue1 = recoveredValue0;
      java.lang.String recoveredValue2 = "";
      java.lang.String recoveredValue3 = recoveredValue2;
      java.lang.String recoveredValue4 = "";
      java.lang.String recoveredValue5 = recoveredValue4;
      java.lang.String recoveredValue6 = "";
      java.lang.String recoveredValue7 = recoveredValue6;
      int recoveredValue8 = 0;
      int recoveredValue9 = 0;
      java.lang.String recoveredValue10 = (java.lang.String)(recoveredValue1);
      java.lang.String recoveredValue11 = (java.lang.String)(recoveredValue3);
      java.lang.String recoveredValue12 = (java.lang.String)(recoveredValue5);
      java.lang.String recoveredValue13 = (java.lang.String)(recoveredValue7);
      int recoveredValue14 = (int)(recoveredValue8);
      int recoveredValue15 = (int)(recoveredValue9);
      int recoveredValue16 = (int)(0);
      looprecoveredValue17: while (true) {
         int recoveredValue18 = ((com.spire.presentation.packages.sprnxga)(arg0)).spr_u2593__u00AC_();
         if (recoveredValue16 >= recoveredValue18) {
            return;
         } else {
            com.spire.presentation.packages.sprkgr recoveredValue19 = ((com.spire.presentation.packages.sprnxga)(arg0)).spr_uFE3B__uFE3C__uFEFF__u2014_((int)(recoveredValue15));
            com.spire.presentation.packages.sprnxga recoveredValue20 = ((com.spire.presentation.packages.sprkgr)(recoveredValue19)).spr_u25CF__u253A_();
            java.util.Iterator recoveredValue21 = ((java.lang.Iterable)(recoveredValue20)).iterator();
            java.util.Iterator recoveredValue22 = recoveredValue21;
            java.lang.String recoveredValue23 = (java.lang.String)(recoveredValue10);
            java.lang.String recoveredValue24 = (java.lang.String)(recoveredValue11);
            java.lang.String recoveredValue25 = (java.lang.String)(recoveredValue12);
            java.lang.String recoveredValue26 = (java.lang.String)(recoveredValue13);
            int recoveredValue27 = (int)(recoveredValue14);
            looprecoveredValue28: while (true) {
               boolean recoveredValue29 = ((java.util.Iterator)(recoveredValue22)).hasNext();
               if ((recoveredValue29 ? 1 : 0) == 0) {
                  if (!(recoveredValue27 == 0)) {
                     return;
                  }
                  int recoveredValue30 = recoveredValue15 + (1);
                  java.lang.String recoveredValue31 = (java.lang.String)(recoveredValue23);
                  java.lang.String recoveredValue32 = (java.lang.String)(recoveredValue24);
                  java.lang.String recoveredValue33 = (java.lang.String)(recoveredValue25);
                  java.lang.String recoveredValue34 = (java.lang.String)(recoveredValue26);
                  int recoveredValue35 = (int)(recoveredValue27);
                  int recoveredValue36 = (int)(recoveredValue30);
                  int recoveredValue37 = (int)(recoveredValue30);
                  recoveredValue10 = recoveredValue31;
                  recoveredValue11 = recoveredValue32;
                  recoveredValue12 = recoveredValue33;
                  recoveredValue13 = recoveredValue34;
                  recoveredValue14 = recoveredValue35;
                  recoveredValue15 = recoveredValue36;
                  recoveredValue16 = recoveredValue37;
                  continue looprecoveredValue17;
               } else {
                  java.lang.Object recoveredValue38 = ((java.util.Iterator)(recoveredValue22)).next();
                  com.spire.presentation.packages.sprkgr recoveredValue39 = (com.spire.presentation.packages.sprkgr)((java.lang.Object)(recoveredValue38));
                  com.spire.presentation.packages.sprkgr recoveredValue40 = recoveredValue39;
                  java.lang.String recoveredValue41 = "element";
                  java.lang.String recoveredValue42 = ((com.spire.presentation.packages.sprkgr)(recoveredValue40)).spr_u25A7__u253B_();
                  boolean recoveredValue43 = ((java.lang.String)(recoveredValue41)).equals((java.lang.Object)(recoveredValue42));
                  if ((recoveredValue43 ? 1 : 0) == 0) {
                     if (recoveredValue27 == 0) {
                        java.lang.String recoveredValue44 = (java.lang.String)(recoveredValue23);
                        java.lang.String recoveredValue45 = (java.lang.String)(recoveredValue24);
                        java.lang.String recoveredValue46 = (java.lang.String)(recoveredValue25);
                        java.lang.String recoveredValue47 = (java.lang.String)(recoveredValue26);
                        int recoveredValue48 = (int)(recoveredValue27);
                        recoveredValue23 = recoveredValue44;
                        recoveredValue24 = recoveredValue45;
                        recoveredValue25 = recoveredValue46;
                        recoveredValue26 = recoveredValue47;
                        recoveredValue27 = recoveredValue48;
                        continue looprecoveredValue28;
                     } else {
                        if (!(recoveredValue27 == 0)) {
                           return;
                        }
                        int recoveredValue49 = recoveredValue15 + (1);
                        java.lang.String recoveredValue50 = (java.lang.String)(recoveredValue23);
                        java.lang.String recoveredValue51 = (java.lang.String)(recoveredValue24);
                        java.lang.String recoveredValue52 = (java.lang.String)(recoveredValue25);
                        java.lang.String recoveredValue53 = (java.lang.String)(recoveredValue26);
                        int recoveredValue54 = (int)(recoveredValue27);
                        int recoveredValue55 = (int)(recoveredValue49);
                        int recoveredValue56 = (int)(recoveredValue49);
                        recoveredValue10 = recoveredValue50;
                        recoveredValue11 = recoveredValue51;
                        recoveredValue12 = recoveredValue52;
                        recoveredValue13 = recoveredValue53;
                        recoveredValue14 = recoveredValue54;
                        recoveredValue15 = recoveredValue55;
                        recoveredValue16 = recoveredValue56;
                        continue looprecoveredValue17;
                     }
                  } else {
                     com.spire.presentation.packages.sprntga recoveredValue57 = ((com.spire.presentation.packages.sprkgr)(recoveredValue40)).spr_u2042_();
                     com.spire.presentation.packages.sprntga recoveredValue58 = recoveredValue57;
                     java.lang.String recoveredValue59 = "name";
                     com.spire.presentation.packages.sprkgr recoveredValue60 = ((com.spire.presentation.packages.sprntga)(recoveredValue57)).spr_u00B6__u06E9__uFEFF__u2014_((java.lang.String)(recoveredValue59));
                     if (recoveredValue60 == null) {
                        if (recoveredValue27 == 0) {
                           java.lang.String recoveredValue61 = (java.lang.String)(recoveredValue23);
                           java.lang.String recoveredValue62 = (java.lang.String)(recoveredValue24);
                           java.lang.String recoveredValue63 = (java.lang.String)(recoveredValue25);
                           java.lang.String recoveredValue64 = (java.lang.String)(recoveredValue26);
                           int recoveredValue65 = (int)(recoveredValue27);
                           recoveredValue23 = recoveredValue61;
                           recoveredValue24 = recoveredValue62;
                           recoveredValue25 = recoveredValue63;
                           recoveredValue26 = recoveredValue64;
                           recoveredValue27 = recoveredValue65;
                           continue looprecoveredValue28;
                        } else {
                           if (!(recoveredValue27 == 0)) {
                              return;
                           }
                           int recoveredValue66 = recoveredValue15 + (1);
                           java.lang.String recoveredValue67 = (java.lang.String)(recoveredValue23);
                           java.lang.String recoveredValue68 = (java.lang.String)(recoveredValue24);
                           java.lang.String recoveredValue69 = (java.lang.String)(recoveredValue25);
                           java.lang.String recoveredValue70 = (java.lang.String)(recoveredValue26);
                           int recoveredValue71 = (int)(recoveredValue27);
                           int recoveredValue72 = (int)(recoveredValue66);
                           int recoveredValue73 = (int)(recoveredValue66);
                           recoveredValue10 = recoveredValue67;
                           recoveredValue11 = recoveredValue68;
                           recoveredValue12 = recoveredValue69;
                           recoveredValue13 = recoveredValue70;
                           recoveredValue14 = recoveredValue71;
                           recoveredValue15 = recoveredValue72;
                           recoveredValue16 = recoveredValue73;
                           continue looprecoveredValue17;
                        }
                     } else {
                        java.lang.String recoveredValue74 = "name";
                        com.spire.presentation.packages.sprkgr recoveredValue75 = ((com.spire.presentation.packages.sprntga)(recoveredValue58)).spr_u00B6__u06E9__uFEFF__u2014_((java.lang.String)(recoveredValue74));
                        java.lang.String recoveredValue76 = ((com.spire.presentation.packages.sprkgr)(recoveredValue75)).spr_u2540_();
                        boolean recoveredValue77 = com.spire.presentation.packages.sprraia.spr_u25A5__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue76), (java.lang.String)(arg1));
                        if ((recoveredValue77 ? 1 : 0) == 0) {
                           if (recoveredValue27 == 0) {
                              java.lang.String recoveredValue78 = (java.lang.String)(recoveredValue23);
                              java.lang.String recoveredValue79 = (java.lang.String)(recoveredValue24);
                              java.lang.String recoveredValue80 = (java.lang.String)(recoveredValue25);
                              java.lang.String recoveredValue81 = (java.lang.String)(recoveredValue26);
                              int recoveredValue82 = (int)(recoveredValue27);
                              recoveredValue23 = recoveredValue78;
                              recoveredValue24 = recoveredValue79;
                              recoveredValue25 = recoveredValue80;
                              recoveredValue26 = recoveredValue81;
                              recoveredValue27 = recoveredValue82;
                              continue looprecoveredValue28;
                           } else {
                              if (!(recoveredValue27 == 0)) {
                                 return;
                              }
                              int recoveredValue83 = recoveredValue15 + (1);
                              java.lang.String recoveredValue84 = (java.lang.String)(recoveredValue23);
                              java.lang.String recoveredValue85 = (java.lang.String)(recoveredValue24);
                              java.lang.String recoveredValue86 = (java.lang.String)(recoveredValue25);
                              java.lang.String recoveredValue87 = (java.lang.String)(recoveredValue26);
                              int recoveredValue88 = (int)(recoveredValue27);
                              int recoveredValue89 = (int)(recoveredValue83);
                              int recoveredValue90 = (int)(recoveredValue83);
                              recoveredValue10 = recoveredValue84;
                              recoveredValue11 = recoveredValue85;
                              recoveredValue12 = recoveredValue86;
                              recoveredValue13 = recoveredValue87;
                              recoveredValue14 = recoveredValue88;
                              recoveredValue15 = recoveredValue89;
                              recoveredValue16 = recoveredValue90;
                              continue looprecoveredValue17;
                           }
                        } else {
                           java.lang.String recoveredValue91 = "\u001a@\u0018E\u0015K\u0018L";
                           java.lang.String recoveredValue92 = com.spire.presentation.packages.sprupn.spr_u2156__u201C_((java.lang.String)(recoveredValue91));
                           com.spire.presentation.packages.sprkgr recoveredValue93 = ((com.spire.presentation.packages.sprntga)(recoveredValue58)).spr_u00B6__u06E9__uFEFF__u2014_((java.lang.String)(recoveredValue92));
                           java.lang.String recoveredValue102;
                           joinrecoveredValue94: {
                     if (recoveredValue93 == null) {
                              recoveredValue102 = (java.lang.String)(recoveredValue23);
                              break joinrecoveredValue94;
                           } else {
                              java.lang.String recoveredValue96 = "2\u00140\u0011=\u001f0\u0018";
                              java.lang.String recoveredValue97 = com.spire.presentation.packages.sprhky.spr_u2156__u201C_((java.lang.String)(recoveredValue96));
                              com.spire.presentation.packages.sprkgr recoveredValue98 = ((com.spire.presentation.packages.sprntga)(recoveredValue58)).spr_u00B6__u06E9__uFEFF__u2014_((java.lang.String)(recoveredValue97));
                              java.lang.String recoveredValue99 = ((com.spire.presentation.packages.sprkgr)(recoveredValue98)).spr_u2540_();
                              java.lang.String recoveredValue100 = recoveredValue99;
                              recoveredValue102 = (java.lang.String)(recoveredValue100);
                              break joinrecoveredValue94;
                           }
                           }
                           java.lang.String recoveredValue103 = "\u0019HNM\u001dZ\u0004E\u0015P:H\u0019L";
                           java.lang.String recoveredValue104 = com.spire.presentation.packages.sprupn.spr_u2156__u201C_((java.lang.String)(recoveredValue103));
                           com.spire.presentation.packages.sprkgr recoveredValue105 = ((com.spire.presentation.packages.sprntga)(recoveredValue58)).spr_u00B6__u06E9__uFEFF__u2014_((java.lang.String)(recoveredValue104));
                           java.lang.String recoveredValue114;
                           joinrecoveredValue106: {
                     if (recoveredValue105 == null) {
                              recoveredValue114 = (java.lang.String)(recoveredValue24);
                              break joinrecoveredValue106;
                           } else {
                              java.lang.String recoveredValue108 = "1\u001cf\u00195\u000e,\u0011=\u0004\u0012\u001c1\u0018";
                              java.lang.String recoveredValue109 = com.spire.presentation.packages.sprhky.spr_u2156__u201C_((java.lang.String)(recoveredValue108));
                              com.spire.presentation.packages.sprkgr recoveredValue110 = ((com.spire.presentation.packages.sprntga)(recoveredValue58)).spr_u00B6__u06E9__uFEFF__u2014_((java.lang.String)(recoveredValue109));
                              java.lang.String recoveredValue111 = ((com.spire.presentation.packages.sprkgr)(recoveredValue110)).spr_u2540_();
                              java.lang.String recoveredValue112 = recoveredValue111;
                              recoveredValue114 = (java.lang.String)(recoveredValue112);
                              break joinrecoveredValue106;
                           }
                           }
                           java.lang.String recoveredValue115 = "D\u0015\u0013\u0006L\u0015M;G\u0018P";
                           java.lang.String recoveredValue116 = com.spire.presentation.packages.sprupn.spr_u2156__u201C_((java.lang.String)(recoveredValue115));
                           com.spire.presentation.packages.sprkgr recoveredValue117 = ((com.spire.presentation.packages.sprntga)(recoveredValue58)).spr_u00B6__u06E9__uFEFF__u2014_((java.lang.String)(recoveredValue116));
                           java.lang.String recoveredValue126;
                           joinrecoveredValue118: {
                     if (recoveredValue117 == null) {
                              recoveredValue126 = (java.lang.String)(recoveredValue25);
                              break joinrecoveredValue118;
                           } else {
                              java.lang.String recoveredValue120 = "\u0010=G.\u0018=\u0019\u0013\u00130\u0004";
                              java.lang.String recoveredValue121 = com.spire.presentation.packages.sprhky.spr_u2156__u201C_((java.lang.String)(recoveredValue120));
                              com.spire.presentation.packages.sprkgr recoveredValue122 = ((com.spire.presentation.packages.sprntga)(recoveredValue58)).spr_u00B6__u06E9__uFEFF__u2014_((java.lang.String)(recoveredValue121));
                              java.lang.String recoveredValue123 = ((com.spire.presentation.packages.sprkgr)(recoveredValue122)).spr_u2540_();
                              java.lang.String recoveredValue124 = recoveredValue123;
                              recoveredValue126 = (java.lang.String)(recoveredValue124);
                              break joinrecoveredValue118;
                           }
                           }
                           com.spire.presentation.packages.sprnxga recoveredValue127 = ((com.spire.presentation.packages.sprkgr)(recoveredValue40)).spr_u25CF__u253A_();
                           java.util.Iterator recoveredValue128 = ((java.lang.Iterable)(recoveredValue127)).iterator();
                           java.util.Iterator recoveredValue129 = recoveredValue128;
                           java.lang.String recoveredValue130 = (java.lang.String)(recoveredValue26);
                           looprecoveredValue131: while (true) {
                              boolean recoveredValue132 = ((java.util.Iterator)(recoveredValue129)).hasNext();
                              if ((recoveredValue132 ? 1 : 0) == 0) {
                                 boolean recoveredValue133 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue102));
                                 java.lang.String recoveredValue139;
                                 joinrecoveredValue134: {
                           if ((recoveredValue133 ? 1 : 0) == 0) {
                                    recoveredValue139 = (java.lang.String)(recoveredValue102);
                                    break joinrecoveredValue134;
                                 } else {
                                    java.lang.String recoveredValue136 = "false";
                                    java.lang.String recoveredValue137 = recoveredValue136;
                                    recoveredValue139 = (java.lang.String)(recoveredValue137);
                                    break joinrecoveredValue134;
                                 }
                                 }
                                 boolean recoveredValue140 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue126));
                                 java.lang.String recoveredValue146;
                                 joinrecoveredValue141: {
                           if ((recoveredValue140 ? 1 : 0) == 0) {
                                    recoveredValue146 = (java.lang.String)(recoveredValue126);
                                    break joinrecoveredValue141;
                                 } else {
                                    java.lang.String recoveredValue143 = "false";
                                    java.lang.String recoveredValue144 = recoveredValue143;
                                    recoveredValue146 = (java.lang.String)(recoveredValue144);
                                    break joinrecoveredValue141;
                                 }
                                 }
                                 this.spr_u257E__u2506_((java.lang.String)(arg1), (java.lang.String)(recoveredValue139), (java.lang.String)(recoveredValue146), (java.lang.String)(recoveredValue114), (java.lang.String)(recoveredValue130), (java.lang.Object)(arg2), (com.spire.presentation.packages.sprbin)(arg3));
                                 int recoveredValue147 = 1;
                                 if (recoveredValue147 == 0) {
                                    java.lang.String recoveredValue148 = (java.lang.String)(recoveredValue139);
                                    java.lang.String recoveredValue149 = (java.lang.String)(recoveredValue114);
                                    java.lang.String recoveredValue150 = (java.lang.String)(recoveredValue146);
                                    java.lang.String recoveredValue151 = (java.lang.String)(recoveredValue130);
                                    int recoveredValue152 = (int)(recoveredValue147);
                                    recoveredValue23 = recoveredValue148;
                                    recoveredValue24 = recoveredValue149;
                                    recoveredValue25 = recoveredValue150;
                                    recoveredValue26 = recoveredValue151;
                                    recoveredValue27 = recoveredValue152;
                                    continue looprecoveredValue28;
                                 } else {
                                    if (!(recoveredValue147 == 0)) {
                                       return;
                                    }
                                    int recoveredValue153 = recoveredValue15 + (1);
                                    java.lang.String recoveredValue154 = (java.lang.String)(recoveredValue139);
                                    java.lang.String recoveredValue155 = (java.lang.String)(recoveredValue114);
                                    java.lang.String recoveredValue156 = (java.lang.String)(recoveredValue146);
                                    java.lang.String recoveredValue157 = (java.lang.String)(recoveredValue130);
                                    int recoveredValue158 = (int)(recoveredValue147);
                                    int recoveredValue159 = (int)(recoveredValue153);
                                    int recoveredValue160 = (int)(recoveredValue153);
                                    recoveredValue10 = recoveredValue154;
                                    recoveredValue11 = recoveredValue155;
                                    recoveredValue12 = recoveredValue156;
                                    recoveredValue13 = recoveredValue157;
                                    recoveredValue14 = recoveredValue158;
                                    recoveredValue15 = recoveredValue159;
                                    recoveredValue16 = recoveredValue160;
                                    continue looprecoveredValue17;
                                 }
                              } else {
                                 java.lang.Object recoveredValue161 = ((java.util.Iterator)(recoveredValue129)).next();
                                 com.spire.presentation.packages.sprkgr recoveredValue162 = (com.spire.presentation.packages.sprkgr)((java.lang.Object)(recoveredValue161));
                                 com.spire.presentation.packages.sprkgr recoveredValue163 = recoveredValue162;
                                 java.lang.String recoveredValue164 = "simpleType";
                                 java.lang.String recoveredValue165 = ((com.spire.presentation.packages.sprkgr)(recoveredValue163)).spr_u25A7__u253B_();
                                 boolean recoveredValue166 = ((java.lang.String)(recoveredValue164)).equals((java.lang.Object)(recoveredValue165));
                                 if ((recoveredValue166 ? 1 : 0) != 0) {
                                    com.spire.presentation.packages.sprnxga recoveredValue167 = ((com.spire.presentation.packages.sprkgr)(recoveredValue163)).spr_u25CF__u253A_();
                                    java.util.Iterator recoveredValue168 = ((java.lang.Iterable)(recoveredValue167)).iterator();
                                    java.util.Iterator recoveredValue169 = recoveredValue168;
                                    java.lang.String recoveredValue170 = (java.lang.String)(recoveredValue130);
                                    looprecoveredValue171: while (true) {
                                       boolean recoveredValue172 = ((java.util.Iterator)(recoveredValue169)).hasNext();
                                       if ((recoveredValue172 ? 1 : 0) == 0) {
                                          java.lang.String recoveredValue173 = (java.lang.String)(recoveredValue170);
                                          recoveredValue130 = recoveredValue173;
                                          continue looprecoveredValue131;
                                       } else {
                                          java.lang.Object recoveredValue174 = ((java.util.Iterator)(recoveredValue169)).next();
                                          com.spire.presentation.packages.sprkgr recoveredValue175 = (com.spire.presentation.packages.sprkgr)((java.lang.Object)(recoveredValue174));
                                          com.spire.presentation.packages.sprkgr recoveredValue176 = recoveredValue175;
                                          java.lang.String recoveredValue177 = "restriction";
                                          java.lang.String recoveredValue178 = ((com.spire.presentation.packages.sprkgr)(recoveredValue176)).spr_u25A7__u253B_();
                                          boolean recoveredValue179 = ((java.lang.String)(recoveredValue177)).equals((java.lang.Object)(recoveredValue178));
                                          if ((recoveredValue179 ? 1 : 0) == 0) {
                                             java.lang.String recoveredValue180 = "complexContent";
                                             java.lang.String recoveredValue181 = ((com.spire.presentation.packages.sprkgr)(recoveredValue176)).spr_u25A7__u253B_();
                                             boolean recoveredValue182 = ((java.lang.String)(recoveredValue180)).equals((java.lang.Object)(recoveredValue181));
                                             if ((recoveredValue182 ? 1 : 0) == 0) {
                                                java.lang.String recoveredValue183 = (java.lang.String)(recoveredValue170);
                                                recoveredValue170 = recoveredValue183;
                                                continue looprecoveredValue171;
                                             } else {
                                                com.spire.presentation.packages.sprnxga recoveredValue184 = ((com.spire.presentation.packages.sprkgr)(recoveredValue176)).spr_u25CF__u253A_();
                                                java.util.Iterator recoveredValue185 = ((java.lang.Iterable)(recoveredValue184)).iterator();
                                                java.util.Iterator recoveredValue186 = recoveredValue185;
                                                java.lang.String recoveredValue187 = (java.lang.String)(recoveredValue170);
                                                looprecoveredValue188: while (true) {
                                                   boolean recoveredValue189 = ((java.util.Iterator)(recoveredValue186)).hasNext();
                                                   if ((recoveredValue189 ? 1 : 0) == 0) {
                                                      java.lang.String recoveredValue190 = (java.lang.String)(recoveredValue187);
                                                      recoveredValue170 = recoveredValue190;
                                                      continue looprecoveredValue171;
                                                   } else {
                                                      java.lang.Object recoveredValue191 = ((java.util.Iterator)(recoveredValue186)).next();
                                                      com.spire.presentation.packages.sprkgr recoveredValue192 = (com.spire.presentation.packages.sprkgr)((java.lang.Object)(recoveredValue191));
                                                      com.spire.presentation.packages.sprkgr recoveredValue193 = recoveredValue192;
                                                      java.lang.String recoveredValue194 = "extension";
                                                      java.lang.String recoveredValue195 = ((com.spire.presentation.packages.sprkgr)(recoveredValue193)).spr_u25A7__u253B_();
                                                      boolean recoveredValue196 = ((java.lang.String)(recoveredValue194)).equals((java.lang.Object)(recoveredValue195));
                                                      if ((recoveredValue196 ? 1 : 0) == 0) {
                                                         java.lang.String recoveredValue197 = (java.lang.String)(recoveredValue187);
                                                         recoveredValue187 = recoveredValue197;
                                                         continue looprecoveredValue188;
                                                      } else {
                                                         com.spire.presentation.packages.sprntga recoveredValue198 = ((com.spire.presentation.packages.sprkgr)(recoveredValue193)).spr_u2042_();
                                                         java.lang.String recoveredValue199 = "base";
                                                         com.spire.presentation.packages.sprkgr recoveredValue200 = ((com.spire.presentation.packages.sprntga)(recoveredValue198)).spr_u00B6__u06E9__uFEFF__u2014_((java.lang.String)(recoveredValue199));
                                                         java.lang.String recoveredValue209;
                                                         joinrecoveredValue201: {
                                                   if (recoveredValue200 == null) {
                                                            recoveredValue209 = (java.lang.String)(recoveredValue187);
                                                            break joinrecoveredValue201;
                                                         } else {
                                                            com.spire.presentation.packages.sprntga recoveredValue203 = ((com.spire.presentation.packages.sprkgr)(recoveredValue193)).spr_u2042_();
                                                            java.lang.String recoveredValue204 = "base";
                                                            com.spire.presentation.packages.sprkgr recoveredValue205 = ((com.spire.presentation.packages.sprntga)(recoveredValue203)).spr_u00B6__u06E9__uFEFF__u2014_((java.lang.String)(recoveredValue204));
                                                            java.lang.String recoveredValue206 = ((com.spire.presentation.packages.sprkgr)(recoveredValue205)).spr_u2540_();
                                                            java.lang.String recoveredValue207 = recoveredValue206;
                                                            recoveredValue209 = (java.lang.String)(recoveredValue207);
                                                            break joinrecoveredValue201;
                                                         }
                                                         }
                                                         java.lang.String recoveredValue210 = ((java.lang.String)(recoveredValue209)).substring((int)(4));
                                                         java.lang.String recoveredValue211 = recoveredValue210;
                                                         java.lang.String recoveredValue212 = (java.lang.String)(recoveredValue211);
                                                         recoveredValue187 = recoveredValue212;
                                                         continue looprecoveredValue188;
                                                      }
                                                   }
                                                }
                                             }
                                          } else {
                                             com.spire.presentation.packages.sprntga recoveredValue213 = ((com.spire.presentation.packages.sprkgr)(recoveredValue176)).spr_u2042_();
                                             java.lang.String recoveredValue214 = "base";
                                             com.spire.presentation.packages.sprkgr recoveredValue215 = ((com.spire.presentation.packages.sprntga)(recoveredValue213)).spr_u00B6__u06E9__uFEFF__u2014_((java.lang.String)(recoveredValue214));
                                             java.lang.String recoveredValue224;
                                             joinrecoveredValue216: {
                                       if (recoveredValue215 == null) {
                                                recoveredValue224 = (java.lang.String)(recoveredValue170);
                                                break joinrecoveredValue216;
                                             } else {
                                                com.spire.presentation.packages.sprntga recoveredValue218 = ((com.spire.presentation.packages.sprkgr)(recoveredValue176)).spr_u2042_();
                                                java.lang.String recoveredValue219 = "base";
                                                com.spire.presentation.packages.sprkgr recoveredValue220 = ((com.spire.presentation.packages.sprntga)(recoveredValue218)).spr_u00B6__u06E9__uFEFF__u2014_((java.lang.String)(recoveredValue219));
                                                java.lang.String recoveredValue221 = ((com.spire.presentation.packages.sprkgr)(recoveredValue220)).spr_u2540_();
                                                java.lang.String recoveredValue222 = recoveredValue221;
                                                recoveredValue224 = (java.lang.String)(recoveredValue222);
                                                break joinrecoveredValue216;
                                             }
                                             }
                                             java.lang.String recoveredValue225 = ((java.lang.String)(recoveredValue224)).substring((int)(4));
                                             java.lang.String recoveredValue226 = recoveredValue225;
                                             java.lang.String recoveredValue227 = (java.lang.String)(recoveredValue226);
                                             recoveredValue170 = recoveredValue227;
                                             continue looprecoveredValue171;
                                          }
                                       }
                                    }
                                 } else {
                                    java.lang.String recoveredValue228 = "complexType";
                                    java.lang.String recoveredValue229 = ((com.spire.presentation.packages.sprkgr)(recoveredValue163)).spr_u25A7__u253B_();
                                    boolean recoveredValue230 = ((java.lang.String)(recoveredValue228)).equals((java.lang.Object)(recoveredValue229));
                                    if ((recoveredValue230 ? 1 : 0) == 0) {
                                       java.lang.String recoveredValue231 = (java.lang.String)(recoveredValue130);
                                       recoveredValue130 = recoveredValue231;
                                       continue looprecoveredValue131;
                                    } else {
                                       com.spire.presentation.packages.sprnxga recoveredValue232 = ((com.spire.presentation.packages.sprkgr)(recoveredValue163)).spr_u25CF__u253A_();
                                       java.util.Iterator recoveredValue233 = ((java.lang.Iterable)(recoveredValue232)).iterator();
                                       java.util.Iterator recoveredValue234 = recoveredValue233;
                                       java.lang.String recoveredValue235 = (java.lang.String)(recoveredValue130);
                                       looprecoveredValue236: while (true) {
                                          boolean recoveredValue237 = ((java.util.Iterator)(recoveredValue234)).hasNext();
                                          if ((recoveredValue237 ? 1 : 0) == 0) {
                                             java.lang.String recoveredValue238 = (java.lang.String)(recoveredValue235);
                                             recoveredValue130 = recoveredValue238;
                                             continue looprecoveredValue131;
                                          } else {
                                             java.lang.Object recoveredValue239 = ((java.util.Iterator)(recoveredValue234)).next();
                                             com.spire.presentation.packages.sprkgr recoveredValue240 = (com.spire.presentation.packages.sprkgr)((java.lang.Object)(recoveredValue239));
                                             com.spire.presentation.packages.sprkgr recoveredValue241 = recoveredValue240;
                                             java.lang.String recoveredValue242 = "restriction";
                                             java.lang.String recoveredValue243 = ((com.spire.presentation.packages.sprkgr)(recoveredValue241)).spr_u25A7__u253B_();
                                             boolean recoveredValue244 = ((java.lang.String)(recoveredValue242)).equals((java.lang.Object)(recoveredValue243));
                                             if ((recoveredValue244 ? 1 : 0) == 0) {
                                                java.lang.String recoveredValue245 = "complexContent";
                                                java.lang.String recoveredValue246 = ((com.spire.presentation.packages.sprkgr)(recoveredValue241)).spr_u25A7__u253B_();
                                                boolean recoveredValue247 = ((java.lang.String)(recoveredValue245)).equals((java.lang.Object)(recoveredValue246));
                                                if ((recoveredValue247 ? 1 : 0) == 0) {
                                                   java.lang.String recoveredValue248 = (java.lang.String)(recoveredValue235);
                                                   recoveredValue235 = recoveredValue248;
                                                   continue looprecoveredValue236;
                                                } else {
                                                   com.spire.presentation.packages.sprnxga recoveredValue249 = ((com.spire.presentation.packages.sprkgr)(recoveredValue241)).spr_u25CF__u253A_();
                                                   java.util.Iterator recoveredValue250 = ((java.lang.Iterable)(recoveredValue249)).iterator();
                                                   java.util.Iterator recoveredValue251 = recoveredValue250;
                                                   java.lang.String recoveredValue252 = (java.lang.String)(recoveredValue235);
                                                   looprecoveredValue253: while (true) {
                                                      boolean recoveredValue254 = ((java.util.Iterator)(recoveredValue251)).hasNext();
                                                      if ((recoveredValue254 ? 1 : 0) == 0) {
                                                         java.lang.String recoveredValue255 = (java.lang.String)(recoveredValue252);
                                                         recoveredValue235 = recoveredValue255;
                                                         continue looprecoveredValue236;
                                                      } else {
                                                         java.lang.Object recoveredValue256 = ((java.util.Iterator)(recoveredValue251)).next();
                                                         com.spire.presentation.packages.sprkgr recoveredValue257 = (com.spire.presentation.packages.sprkgr)((java.lang.Object)(recoveredValue256));
                                                         com.spire.presentation.packages.sprkgr recoveredValue258 = recoveredValue257;
                                                         java.lang.String recoveredValue259 = "extension";
                                                         java.lang.String recoveredValue260 = ((com.spire.presentation.packages.sprkgr)(recoveredValue258)).spr_u25A7__u253B_();
                                                         boolean recoveredValue261 = ((java.lang.String)(recoveredValue259)).equals((java.lang.Object)(recoveredValue260));
                                                         if ((recoveredValue261 ? 1 : 0) == 0) {
                                                            java.lang.String recoveredValue262 = (java.lang.String)(recoveredValue252);
                                                            recoveredValue252 = recoveredValue262;
                                                            continue looprecoveredValue253;
                                                         } else {
                                                            com.spire.presentation.packages.sprntga recoveredValue263 = ((com.spire.presentation.packages.sprkgr)(recoveredValue258)).spr_u2042_();
                                                            java.lang.String recoveredValue264 = "base";
                                                            com.spire.presentation.packages.sprkgr recoveredValue265 = ((com.spire.presentation.packages.sprntga)(recoveredValue263)).spr_u00B6__u06E9__uFEFF__u2014_((java.lang.String)(recoveredValue264));
                                                            java.lang.String recoveredValue274;
                                                            joinrecoveredValue266: {
                                                      if (recoveredValue265 == null) {
                                                               recoveredValue274 = (java.lang.String)(recoveredValue252);
                                                               break joinrecoveredValue266;
                                                            } else {
                                                               com.spire.presentation.packages.sprntga recoveredValue268 = ((com.spire.presentation.packages.sprkgr)(recoveredValue258)).spr_u2042_();
                                                               java.lang.String recoveredValue269 = "base";
                                                               com.spire.presentation.packages.sprkgr recoveredValue270 = ((com.spire.presentation.packages.sprntga)(recoveredValue268)).spr_u00B6__u06E9__uFEFF__u2014_((java.lang.String)(recoveredValue269));
                                                               java.lang.String recoveredValue271 = ((com.spire.presentation.packages.sprkgr)(recoveredValue270)).spr_u2540_();
                                                               java.lang.String recoveredValue272 = recoveredValue271;
                                                               recoveredValue274 = (java.lang.String)(recoveredValue272);
                                                               break joinrecoveredValue266;
                                                            }
                                                            }
                                                            java.lang.String recoveredValue275 = ((java.lang.String)(recoveredValue274)).substring((int)(4));
                                                            java.lang.String recoveredValue276 = recoveredValue275;
                                                            java.lang.String recoveredValue277 = (java.lang.String)(recoveredValue276);
                                                            recoveredValue252 = recoveredValue277;
                                                            continue looprecoveredValue253;
                                                         }
                                                      }
                                                   }
                                                }
                                             } else {
                                                com.spire.presentation.packages.sprntga recoveredValue278 = ((com.spire.presentation.packages.sprkgr)(recoveredValue241)).spr_u2042_();
                                                java.lang.String recoveredValue279 = "base";
                                                com.spire.presentation.packages.sprkgr recoveredValue280 = ((com.spire.presentation.packages.sprntga)(recoveredValue278)).spr_u00B6__u06E9__uFEFF__u2014_((java.lang.String)(recoveredValue279));
                                                java.lang.String recoveredValue289;
                                                joinrecoveredValue281: {
                                          if (recoveredValue280 == null) {
                                                   recoveredValue289 = (java.lang.String)(recoveredValue235);
                                                   break joinrecoveredValue281;
                                                } else {
                                                   com.spire.presentation.packages.sprntga recoveredValue283 = ((com.spire.presentation.packages.sprkgr)(recoveredValue241)).spr_u2042_();
                                                   java.lang.String recoveredValue284 = "base";
                                                   com.spire.presentation.packages.sprkgr recoveredValue285 = ((com.spire.presentation.packages.sprntga)(recoveredValue283)).spr_u00B6__u06E9__uFEFF__u2014_((java.lang.String)(recoveredValue284));
                                                   java.lang.String recoveredValue286 = ((com.spire.presentation.packages.sprkgr)(recoveredValue285)).spr_u2540_();
                                                   java.lang.String recoveredValue287 = recoveredValue286;
                                                   recoveredValue289 = (java.lang.String)(recoveredValue287);
                                                   break joinrecoveredValue281;
                                                }
                                                }
                                                java.lang.String recoveredValue290 = ((java.lang.String)(recoveredValue289)).substring((int)(4));
                                                java.lang.String recoveredValue291 = recoveredValue290;
                                                java.lang.String recoveredValue292 = (java.lang.String)(recoveredValue291);
                                                recoveredValue235 = recoveredValue292;
                                                continue looprecoveredValue236;
                                             }
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private boolean spr_u00B6__u2507_(java.lang.Object[] arg0) throws java.lang.Exception {
      java.lang.Object recoveredValue0 = arg0[0];
      if (recoveredValue0 == null) {
         java.lang.Object recoveredValue1 = arg0[0];
         if (recoveredValue1 == null) {
            boolean recoveredValue2 = ((com.spire.presentation.packages.sprbin)(this)).spr_u232B__u00A9_();
            if (!((recoveredValue2 ? 1 : 0) == 0)) {
               java.lang.Exception recoveredValue6 = new java.lang.Exception((java.lang.String)((com.spire.presentation.packages.sprhky.spr_u2156__u201C_((java.lang.String)(("\b\u00159]/\r9\u001e5\u001b5\u00188]:\u00140\u0018|\u0014/].\u0018=\u0019|\u00122\u0011%S"))))));
               throw recoveredValue6;
            }
            java.lang.Object recoveredValue7 = arg0[0];
            if (!(recoveredValue7 == null)) {
               java.lang.Exception recoveredValue11 = new java.lang.Exception((java.lang.String)((com.spire.presentation.packages.sprupn.spr_u2156__u201C_((java.lang.String)(("}\rY\u0011\t\u0019@\u0007D\u0015]\u0017A"))))));
               throw recoveredValue11;
            }
            return ((0 & 1) != 0);
         } else {
            java.lang.Object recoveredValue12 = arg0[0];
            java.lang.Class recoveredValue13 = ((java.lang.Object)(recoveredValue12)).getClass();
            java.lang.Class recoveredValue14 = java.lang.String[].class;
            if (((java.lang.Object)(recoveredValue13)) != ((java.lang.Object)(recoveredValue14))) {
               boolean recoveredValue15 = ((com.spire.presentation.packages.sprbin)(this)).spr_u232B__u00A9_();
               if (!((recoveredValue15 ? 1 : 0) == 0)) {
                  java.lang.Exception recoveredValue19 = new java.lang.Exception((java.lang.String)((com.spire.presentation.packages.sprhky.spr_u2156__u201C_((java.lang.String)(("\b\u00159]/\r9\u001e5\u001b5\u00188]:\u00140\u0018|\u0014/].\u0018=\u0019|\u00122\u0011%S"))))));
                  throw recoveredValue19;
               }
               java.lang.Object recoveredValue20 = arg0[0];
               if (!(recoveredValue20 == null)) {
                  java.lang.Exception recoveredValue24 = new java.lang.Exception((java.lang.String)((com.spire.presentation.packages.sprupn.spr_u2156__u201C_((java.lang.String)(("}\rY\u0011\t\u0019@\u0007D\u0015]\u0017A"))))));
                  throw recoveredValue24;
               }
               return ((0 & 1) != 0);
            } else {
               boolean recoveredValue25 = ((com.spire.presentation.packages.sprbin)(this)).spr_u232B__u00A9_();
               if ((recoveredValue25 ? 1 : 0) != 0) {
                  boolean recoveredValue26 = ((com.spire.presentation.packages.sprbin)(this)).spr_u232B__u00A9_();
                  if (!((recoveredValue26 ? 1 : 0) == 0)) {
                     java.lang.Exception recoveredValue30 = new java.lang.Exception((java.lang.String)((com.spire.presentation.packages.sprhky.spr_u2156__u201C_((java.lang.String)(("\b\u00159]/\r9\u001e5\u001b5\u00188]:\u00140\u0018|\u0014/].\u0018=\u0019|\u00122\u0011%S"))))));
                     throw recoveredValue30;
                  }
                  java.lang.Object recoveredValue31 = arg0[0];
                  if (!(recoveredValue31 == null)) {
                     java.lang.Exception recoveredValue35 = new java.lang.Exception((java.lang.String)((com.spire.presentation.packages.sprupn.spr_u2156__u201C_((java.lang.String)(("}\rY\u0011\t\u0019@\u0007D\u0015]\u0017A"))))));
                     throw recoveredValue35;
                  }
                  return ((0 & 1) != 0);
               } else {
                  java.lang.Object recoveredValue36 = arg0[0];
                  java.lang.String[] recoveredValue37 = (java.lang.String[])((java.lang.Object)(recoveredValue36));
                  java.lang.String[] recoveredValue38 = (java.lang.String[])((java.lang.Object)(recoveredValue37));
                  int recoveredValue39 = recoveredValue38.length;
                  if (!(recoveredValue39 != 2)) {
                     java.lang.Object recoveredValue40 = arg0[0];
                     java.lang.String[] recoveredValue41 = (java.lang.String[])((java.lang.Object)(recoveredValue40));
                     java.lang.String[] recoveredValue42 = (java.lang.String[])((java.lang.Object)(recoveredValue41));
                     java.lang.String[] recoveredValue43 = recoveredValue42;
                     java.lang.String recoveredValue44 = recoveredValue42[0];
                     if (recoveredValue44 == null) {
                        java.lang.String[] recoveredValue45 = new java.lang.String[2];
                        java.lang.String recoveredValue46 = recoveredValue43[0];
                        ((java.lang.Object[])(recoveredValue45))[0] = recoveredValue46;
                        java.lang.String recoveredValue47 = recoveredValue43[1];
                        ((java.lang.Object[])(recoveredValue45))[1] = recoveredValue47;
                        ((java.lang.Object[])(arg0))[0] = recoveredValue45;
                        return ((1 & 1) != 0);
                     } else {
                        java.lang.String recoveredValue48 = recoveredValue43[0];
                        java.lang.String recoveredValue49 = "A\u0000]\u0004\u0013[\u0006";
                        java.lang.String recoveredValue50 = com.spire.presentation.packages.sprupn.spr_u2156__u201C_((java.lang.String)(recoveredValue49));
                        boolean recoveredValue51 = ((java.lang.String)(recoveredValue48)).contains((java.lang.CharSequence)(recoveredValue50));
                        if ((recoveredValue51 ? 1 : 0) != 0) {
                           java.lang.String[] recoveredValue52 = new java.lang.String[2];
                           java.lang.String recoveredValue53 = recoveredValue43[0];
                           ((java.lang.Object[])(recoveredValue52))[0] = recoveredValue53;
                           java.lang.String recoveredValue54 = recoveredValue43[1];
                           ((java.lang.Object[])(recoveredValue52))[1] = recoveredValue54;
                           ((java.lang.Object[])(arg0))[0] = recoveredValue52;
                           return ((1 & 1) != 0);
                        } else {
                           java.lang.String recoveredValue55 = recoveredValue43[0];
                           java.lang.String recoveredValue56 = "4\t(\r/GsR";
                           java.lang.String recoveredValue57 = com.spire.presentation.packages.sprhky.spr_u2156__u201C_((java.lang.String)(recoveredValue56));
                           boolean recoveredValue58 = ((java.lang.String)(recoveredValue55)).contains((java.lang.CharSequence)(recoveredValue57));
                           if (!((recoveredValue58 ? 1 : 0) != 0)) {
                              java.lang.String recoveredValue59 = recoveredValue43[0];
                              java.lang.String recoveredValue60 = ((java.lang.String)(recoveredValue59)).toString();
                              java.lang.String recoveredValue61 = com.spire.presentation.packages.sprspga.spr_u2023__uFE3B__uFEFF__u2014_((java.lang.String)(recoveredValue60));
                              ((java.lang.Object[])(recoveredValue43))[0] = recoveredValue61;
                              java.lang.String[] recoveredValue62 = new java.lang.String[2];
                              java.lang.StringBuilder recoveredValue64 = new java.lang.StringBuilder();
                              java.lang.String recoveredValue65 = "A\u0000]\u0004\u0013[\u0006";
                              java.lang.String recoveredValue66 = com.spire.presentation.packages.sprupn.spr_u2156__u201C_((java.lang.String)(recoveredValue65));
                              java.lang.StringBuilder recoveredValue67 = ((java.lang.StringBuilder)(recoveredValue64)).insert((int)(0), (java.lang.String)(recoveredValue66));
                              java.lang.String recoveredValue68 = recoveredValue43[0];
                              java.lang.StringBuilder recoveredValue69 = ((java.lang.StringBuilder)(recoveredValue67)).append((java.lang.String)(recoveredValue68));
                              java.lang.String recoveredValue70 = ((java.lang.StringBuilder)(recoveredValue69)).toString();
                              ((java.lang.Object[])(recoveredValue62))[0] = recoveredValue70;
                              java.lang.String recoveredValue71 = recoveredValue43[1];
                              ((java.lang.Object[])(recoveredValue62))[1] = recoveredValue71;
                              ((java.lang.Object[])(arg0))[0] = recoveredValue62;
                              return ((1 & 1) != 0);
                           }
                           java.lang.String[] recoveredValue72 = new java.lang.String[2];
                           java.lang.String recoveredValue73 = recoveredValue43[0];
                           ((java.lang.Object[])(recoveredValue72))[0] = recoveredValue73;
                           java.lang.String recoveredValue74 = recoveredValue43[1];
                           ((java.lang.Object[])(recoveredValue72))[1] = recoveredValue74;
                           ((java.lang.Object[])(arg0))[0] = recoveredValue72;
                           return ((1 & 1) != 0);
                        }
                     }
                  }
                  boolean recoveredValue75 = ((com.spire.presentation.packages.sprbin)(this)).spr_u232B__u00A9_();
                  if (!((recoveredValue75 ? 1 : 0) == 0)) {
                     java.lang.Exception recoveredValue79 = new java.lang.Exception((java.lang.String)((com.spire.presentation.packages.sprhky.spr_u2156__u201C_((java.lang.String)(("\b\u00159]/\r9\u001e5\u001b5\u00188]:\u00140\u0018|\u0014/].\u0018=\u0019|\u00122\u0011%S"))))));
                     throw recoveredValue79;
                  }
                  java.lang.Object recoveredValue80 = arg0[0];
                  if (!(recoveredValue80 == null)) {
                     java.lang.Exception recoveredValue84 = new java.lang.Exception((java.lang.String)((com.spire.presentation.packages.sprupn.spr_u2156__u201C_((java.lang.String)(("}\rY\u0011\t\u0019@\u0007D\u0015]\u0017A"))))));
                     throw recoveredValue84;
                  }
                  return ((0 & 1) != 0);
               }
            }
         }
      } else {
         java.lang.Object recoveredValue85 = arg0[0];
         java.lang.Class recoveredValue86 = ((java.lang.Object)(recoveredValue85)).getClass();
         java.lang.Class recoveredValue87 = java.lang.String.class;
         if (((java.lang.Object)(recoveredValue86)) != ((java.lang.Object)(recoveredValue87))) {
            java.lang.Object recoveredValue88 = arg0[0];
            if (recoveredValue88 == null) {
               boolean recoveredValue89 = ((com.spire.presentation.packages.sprbin)(this)).spr_u232B__u00A9_();
               if (!((recoveredValue89 ? 1 : 0) == 0)) {
                  java.lang.Exception recoveredValue93 = new java.lang.Exception((java.lang.String)((com.spire.presentation.packages.sprhky.spr_u2156__u201C_((java.lang.String)(("\b\u00159]/\r9\u001e5\u001b5\u00188]:\u00140\u0018|\u0014/].\u0018=\u0019|\u00122\u0011%S"))))));
                  throw recoveredValue93;
               }
               java.lang.Object recoveredValue94 = arg0[0];
               if (!(recoveredValue94 == null)) {
                  java.lang.Exception recoveredValue98 = new java.lang.Exception((java.lang.String)((com.spire.presentation.packages.sprupn.spr_u2156__u201C_((java.lang.String)(("}\rY\u0011\t\u0019@\u0007D\u0015]\u0017A"))))));
                  throw recoveredValue98;
               }
               return ((0 & 1) != 0);
            } else {
               java.lang.Object recoveredValue99 = arg0[0];
               java.lang.Class recoveredValue100 = ((java.lang.Object)(recoveredValue99)).getClass();
               java.lang.Class recoveredValue101 = java.lang.String[].class;
               if (((java.lang.Object)(recoveredValue100)) != ((java.lang.Object)(recoveredValue101))) {
                  boolean recoveredValue102 = ((com.spire.presentation.packages.sprbin)(this)).spr_u232B__u00A9_();
                  if (!((recoveredValue102 ? 1 : 0) == 0)) {
                     java.lang.Exception recoveredValue106 = new java.lang.Exception((java.lang.String)((com.spire.presentation.packages.sprhky.spr_u2156__u201C_((java.lang.String)(("\b\u00159]/\r9\u001e5\u001b5\u00188]:\u00140\u0018|\u0014/].\u0018=\u0019|\u00122\u0011%S"))))));
                     throw recoveredValue106;
                  }
                  java.lang.Object recoveredValue107 = arg0[0];
                  if (!(recoveredValue107 == null)) {
                     java.lang.Exception recoveredValue111 = new java.lang.Exception((java.lang.String)((com.spire.presentation.packages.sprupn.spr_u2156__u201C_((java.lang.String)(("}\rY\u0011\t\u0019@\u0007D\u0015]\u0017A"))))));
                     throw recoveredValue111;
                  }
                  return ((0 & 1) != 0);
               } else {
                  boolean recoveredValue112 = ((com.spire.presentation.packages.sprbin)(this)).spr_u232B__u00A9_();
                  if ((recoveredValue112 ? 1 : 0) != 0) {
                     boolean recoveredValue113 = ((com.spire.presentation.packages.sprbin)(this)).spr_u232B__u00A9_();
                     if (!((recoveredValue113 ? 1 : 0) == 0)) {
                        java.lang.Exception recoveredValue117 = new java.lang.Exception((java.lang.String)((com.spire.presentation.packages.sprhky.spr_u2156__u201C_((java.lang.String)(("\b\u00159]/\r9\u001e5\u001b5\u00188]:\u00140\u0018|\u0014/].\u0018=\u0019|\u00122\u0011%S"))))));
                        throw recoveredValue117;
                     }
                     java.lang.Object recoveredValue118 = arg0[0];
                     if (!(recoveredValue118 == null)) {
                        java.lang.Exception recoveredValue122 = new java.lang.Exception((java.lang.String)((com.spire.presentation.packages.sprupn.spr_u2156__u201C_((java.lang.String)(("}\rY\u0011\t\u0019@\u0007D\u0015]\u0017A"))))));
                        throw recoveredValue122;
                     }
                     return ((0 & 1) != 0);
                  } else {
                     java.lang.Object recoveredValue123 = arg0[0];
                     java.lang.String[] recoveredValue124 = (java.lang.String[])((java.lang.Object)(recoveredValue123));
                     java.lang.String[] recoveredValue125 = (java.lang.String[])((java.lang.Object)(recoveredValue124));
                     int recoveredValue126 = recoveredValue125.length;
                     if (!(recoveredValue126 != 2)) {
                        java.lang.Object recoveredValue127 = arg0[0];
                        java.lang.String[] recoveredValue128 = (java.lang.String[])((java.lang.Object)(recoveredValue127));
                        java.lang.String[] recoveredValue129 = (java.lang.String[])((java.lang.Object)(recoveredValue128));
                        java.lang.String[] recoveredValue130 = recoveredValue129;
                        java.lang.String recoveredValue131 = recoveredValue129[0];
                        if (recoveredValue131 == null) {
                           java.lang.String[] recoveredValue132 = new java.lang.String[2];
                           java.lang.String recoveredValue133 = recoveredValue130[0];
                           ((java.lang.Object[])(recoveredValue132))[0] = recoveredValue133;
                           java.lang.String recoveredValue134 = recoveredValue130[1];
                           ((java.lang.Object[])(recoveredValue132))[1] = recoveredValue134;
                           ((java.lang.Object[])(arg0))[0] = recoveredValue132;
                           return ((1 & 1) != 0);
                        } else {
                           java.lang.String recoveredValue135 = recoveredValue130[0];
                           java.lang.String recoveredValue136 = "A\u0000]\u0004\u0013[\u0006";
                           java.lang.String recoveredValue137 = com.spire.presentation.packages.sprupn.spr_u2156__u201C_((java.lang.String)(recoveredValue136));
                           boolean recoveredValue138 = ((java.lang.String)(recoveredValue135)).contains((java.lang.CharSequence)(recoveredValue137));
                           if ((recoveredValue138 ? 1 : 0) != 0) {
                              java.lang.String[] recoveredValue139 = new java.lang.String[2];
                              java.lang.String recoveredValue140 = recoveredValue130[0];
                              ((java.lang.Object[])(recoveredValue139))[0] = recoveredValue140;
                              java.lang.String recoveredValue141 = recoveredValue130[1];
                              ((java.lang.Object[])(recoveredValue139))[1] = recoveredValue141;
                              ((java.lang.Object[])(arg0))[0] = recoveredValue139;
                              return ((1 & 1) != 0);
                           } else {
                              java.lang.String recoveredValue142 = recoveredValue130[0];
                              java.lang.String recoveredValue143 = "4\t(\r/GsR";
                              java.lang.String recoveredValue144 = com.spire.presentation.packages.sprhky.spr_u2156__u201C_((java.lang.String)(recoveredValue143));
                              boolean recoveredValue145 = ((java.lang.String)(recoveredValue142)).contains((java.lang.CharSequence)(recoveredValue144));
                              if (!((recoveredValue145 ? 1 : 0) != 0)) {
                                 java.lang.String recoveredValue146 = recoveredValue130[0];
                                 java.lang.String recoveredValue147 = ((java.lang.String)(recoveredValue146)).toString();
                                 java.lang.String recoveredValue148 = com.spire.presentation.packages.sprspga.spr_u2023__uFE3B__uFEFF__u2014_((java.lang.String)(recoveredValue147));
                                 ((java.lang.Object[])(recoveredValue130))[0] = recoveredValue148;
                                 java.lang.String[] recoveredValue149 = new java.lang.String[2];
                                 java.lang.StringBuilder recoveredValue151 = new java.lang.StringBuilder();
                                 java.lang.String recoveredValue152 = "A\u0000]\u0004\u0013[\u0006";
                                 java.lang.String recoveredValue153 = com.spire.presentation.packages.sprupn.spr_u2156__u201C_((java.lang.String)(recoveredValue152));
                                 java.lang.StringBuilder recoveredValue154 = ((java.lang.StringBuilder)(recoveredValue151)).insert((int)(0), (java.lang.String)(recoveredValue153));
                                 java.lang.String recoveredValue155 = recoveredValue130[0];
                                 java.lang.StringBuilder recoveredValue156 = ((java.lang.StringBuilder)(recoveredValue154)).append((java.lang.String)(recoveredValue155));
                                 java.lang.String recoveredValue157 = ((java.lang.StringBuilder)(recoveredValue156)).toString();
                                 ((java.lang.Object[])(recoveredValue149))[0] = recoveredValue157;
                                 java.lang.String recoveredValue158 = recoveredValue130[1];
                                 ((java.lang.Object[])(recoveredValue149))[1] = recoveredValue158;
                                 ((java.lang.Object[])(arg0))[0] = recoveredValue149;
                                 return ((1 & 1) != 0);
                              }
                              java.lang.String[] recoveredValue159 = new java.lang.String[2];
                              java.lang.String recoveredValue160 = recoveredValue130[0];
                              ((java.lang.Object[])(recoveredValue159))[0] = recoveredValue160;
                              java.lang.String recoveredValue161 = recoveredValue130[1];
                              ((java.lang.Object[])(recoveredValue159))[1] = recoveredValue161;
                              ((java.lang.Object[])(arg0))[0] = recoveredValue159;
                              return ((1 & 1) != 0);
                           }
                        }
                     }
                     boolean recoveredValue162 = ((com.spire.presentation.packages.sprbin)(this)).spr_u232B__u00A9_();
                     if (!((recoveredValue162 ? 1 : 0) == 0)) {
                        java.lang.Exception recoveredValue166 = new java.lang.Exception((java.lang.String)((com.spire.presentation.packages.sprhky.spr_u2156__u201C_((java.lang.String)(("\b\u00159]/\r9\u001e5\u001b5\u00188]:\u00140\u0018|\u0014/].\u0018=\u0019|\u00122\u0011%S"))))));
                        throw recoveredValue166;
                     }
                     java.lang.Object recoveredValue167 = arg0[0];
                     if (!(recoveredValue167 == null)) {
                        java.lang.Exception recoveredValue171 = new java.lang.Exception((java.lang.String)((com.spire.presentation.packages.sprupn.spr_u2156__u201C_((java.lang.String)(("}\rY\u0011\t\u0019@\u0007D\u0015]\u0017A"))))));
                        throw recoveredValue171;
                     }
                     return ((0 & 1) != 0);
                  }
               }
            }
         } else {
            boolean recoveredValue172 = ((com.spire.presentation.packages.sprbin)(this)).spr_u232B__u00A9_();
            if (!((recoveredValue172 ? 1 : 0) != 0)) {
               java.lang.Object recoveredValue173 = arg0[0];
               java.lang.String recoveredValue174 = (java.lang.String)((java.lang.Object)(recoveredValue173));
               java.lang.String recoveredValue175 = "A\u0000]\u0004\u0013[\u0006";
               java.lang.String recoveredValue176 = com.spire.presentation.packages.sprupn.spr_u2156__u201C_((java.lang.String)(recoveredValue175));
               boolean recoveredValue177 = ((java.lang.String)(recoveredValue174)).contains((java.lang.CharSequence)(recoveredValue176));
               joinrecoveredValue178: {
         if ((recoveredValue177 ? 1 : 0) != 0) {
                  
                  break joinrecoveredValue178;
               } else {
                  java.lang.Object recoveredValue180 = arg0[0];
                  java.lang.String recoveredValue181 = (java.lang.String)((java.lang.Object)(recoveredValue180));
                  java.lang.String recoveredValue182 = "4\t(\r/GsR";
                  java.lang.String recoveredValue183 = com.spire.presentation.packages.sprhky.spr_u2156__u201C_((java.lang.String)(recoveredValue182));
                  boolean recoveredValue184 = ((java.lang.String)(recoveredValue181)).contains((java.lang.CharSequence)(recoveredValue183));
                  if ((recoveredValue184 ? 1 : 0) != 0) {
                     
                     break joinrecoveredValue178;
                  } else {
                     java.lang.Object recoveredValue186 = arg0[0];
                     java.lang.String recoveredValue187 = ((java.lang.Object)(recoveredValue186)).toString();
                     java.lang.String recoveredValue188 = com.spire.presentation.packages.sprspga.spr_u2023__uFE3B__uFEFF__u2014_((java.lang.String)(recoveredValue187));
                     ((java.lang.Object[])(arg0))[0] = recoveredValue188;
                     
                     break joinrecoveredValue178;
                  }
               }
               }
               java.lang.Object recoveredValue190 = arg0[0];
               java.lang.String recoveredValue191 = ((java.lang.Object)(recoveredValue190)).toString();
               java.lang.String recoveredValue192 = "A\u0000]\u0004\u0013[\u0006";
               java.lang.String recoveredValue193 = com.spire.presentation.packages.sprupn.spr_u2156__u201C_((java.lang.String)(recoveredValue192));
               boolean recoveredValue194 = ((java.lang.String)(recoveredValue191)).contains((java.lang.CharSequence)(recoveredValue193));
               if ((recoveredValue194 ? 1 : 0) != 0) {
                  java.lang.String[] recoveredValue195 = new java.lang.String[2];
                  java.lang.Object recoveredValue196 = arg0[0];
                  java.lang.String recoveredValue197 = ((java.lang.Object)(recoveredValue196)).toString();
                  ((java.lang.Object[])(recoveredValue195))[0] = recoveredValue197;
                  java.lang.Object recoveredValue198 = arg0[0];
                  java.lang.String recoveredValue199 = ((java.lang.Object)(recoveredValue198)).toString();
                  ((java.lang.Object[])(recoveredValue195))[1] = recoveredValue199;
                  ((java.lang.Object[])(arg0))[0] = recoveredValue195;
                  return ((1 & 1) != 0);
               } else {
                  java.lang.Object recoveredValue200 = arg0[0];
                  java.lang.String recoveredValue201 = ((java.lang.Object)(recoveredValue200)).toString();
                  java.lang.String recoveredValue202 = "4\t(\r/GsR";
                  java.lang.String recoveredValue203 = com.spire.presentation.packages.sprhky.spr_u2156__u201C_((java.lang.String)(recoveredValue202));
                  boolean recoveredValue204 = ((java.lang.String)(recoveredValue201)).contains((java.lang.CharSequence)(recoveredValue203));
                  if (!((recoveredValue204 ? 1 : 0) == 0)) {
                     java.lang.String[] recoveredValue205 = new java.lang.String[2];
                     java.lang.Object recoveredValue206 = arg0[0];
                     java.lang.String recoveredValue207 = ((java.lang.Object)(recoveredValue206)).toString();
                     ((java.lang.Object[])(recoveredValue205))[0] = recoveredValue207;
                     java.lang.Object recoveredValue208 = arg0[0];
                     java.lang.String recoveredValue209 = ((java.lang.Object)(recoveredValue208)).toString();
                     ((java.lang.Object[])(recoveredValue205))[1] = recoveredValue209;
                     ((java.lang.Object[])(arg0))[0] = recoveredValue205;
                     return ((1 & 1) != 0);
                  }
                  java.lang.String[] recoveredValue210 = new java.lang.String[2];
                  java.lang.StringBuilder recoveredValue212 = new java.lang.StringBuilder();
                  java.lang.String recoveredValue213 = "A\u0000]\u0004\u0013[\u0006";
                  java.lang.String recoveredValue214 = com.spire.presentation.packages.sprupn.spr_u2156__u201C_((java.lang.String)(recoveredValue213));
                  java.lang.StringBuilder recoveredValue215 = ((java.lang.StringBuilder)(recoveredValue212)).append((java.lang.String)(recoveredValue214));
                  java.lang.Object recoveredValue216 = arg0[0];
                  java.lang.StringBuilder recoveredValue217 = ((java.lang.StringBuilder)(recoveredValue215)).append((java.lang.Object)(recoveredValue216));
                  java.lang.String recoveredValue218 = ((java.lang.StringBuilder)(recoveredValue217)).toString();
                  ((java.lang.Object[])(recoveredValue210))[0] = recoveredValue218;
                  java.lang.StringBuilder recoveredValue220 = new java.lang.StringBuilder();
                  java.lang.String recoveredValue221 = "\u0015(\t,GsR";
                  java.lang.String recoveredValue222 = com.spire.presentation.packages.sprhky.spr_u2156__u201C_((java.lang.String)(recoveredValue221));
                  java.lang.StringBuilder recoveredValue223 = ((java.lang.StringBuilder)(recoveredValue220)).insert((int)(0), (java.lang.String)(recoveredValue222));
                  java.lang.Object recoveredValue224 = arg0[0];
                  java.lang.StringBuilder recoveredValue225 = ((java.lang.StringBuilder)(recoveredValue223)).append((java.lang.Object)(recoveredValue224));
                  java.lang.String recoveredValue226 = ((java.lang.StringBuilder)(recoveredValue225)).toString();
                  ((java.lang.Object[])(recoveredValue210))[1] = recoveredValue226;
                  ((java.lang.Object[])(arg0))[0] = recoveredValue210;
                  return ((1 & 1) != 0);
               }
            }
            java.lang.Object recoveredValue227 = arg0[0];
            if (recoveredValue227 == null) {
               boolean recoveredValue228 = ((com.spire.presentation.packages.sprbin)(this)).spr_u232B__u00A9_();
               if (!((recoveredValue228 ? 1 : 0) == 0)) {
                  java.lang.Exception recoveredValue232 = new java.lang.Exception((java.lang.String)((com.spire.presentation.packages.sprhky.spr_u2156__u201C_((java.lang.String)(("\b\u00159]/\r9\u001e5\u001b5\u00188]:\u00140\u0018|\u0014/].\u0018=\u0019|\u00122\u0011%S"))))));
                  throw recoveredValue232;
               }
               java.lang.Object recoveredValue233 = arg0[0];
               if (!(recoveredValue233 == null)) {
                  java.lang.Exception recoveredValue237 = new java.lang.Exception((java.lang.String)((com.spire.presentation.packages.sprupn.spr_u2156__u201C_((java.lang.String)(("}\rY\u0011\t\u0019@\u0007D\u0015]\u0017A"))))));
                  throw recoveredValue237;
               }
               return ((0 & 1) != 0);
            } else {
               java.lang.Object recoveredValue238 = arg0[0];
               java.lang.Class recoveredValue239 = ((java.lang.Object)(recoveredValue238)).getClass();
               java.lang.Class recoveredValue240 = java.lang.String[].class;
               if (((java.lang.Object)(recoveredValue239)) != ((java.lang.Object)(recoveredValue240))) {
                  boolean recoveredValue241 = ((com.spire.presentation.packages.sprbin)(this)).spr_u232B__u00A9_();
                  if (!((recoveredValue241 ? 1 : 0) == 0)) {
                     java.lang.Exception recoveredValue245 = new java.lang.Exception((java.lang.String)((com.spire.presentation.packages.sprhky.spr_u2156__u201C_((java.lang.String)(("\b\u00159]/\r9\u001e5\u001b5\u00188]:\u00140\u0018|\u0014/].\u0018=\u0019|\u00122\u0011%S"))))));
                     throw recoveredValue245;
                  }
                  java.lang.Object recoveredValue246 = arg0[0];
                  if (!(recoveredValue246 == null)) {
                     java.lang.Exception recoveredValue250 = new java.lang.Exception((java.lang.String)((com.spire.presentation.packages.sprupn.spr_u2156__u201C_((java.lang.String)(("}\rY\u0011\t\u0019@\u0007D\u0015]\u0017A"))))));
                     throw recoveredValue250;
                  }
                  return ((0 & 1) != 0);
               } else {
                  boolean recoveredValue251 = ((com.spire.presentation.packages.sprbin)(this)).spr_u232B__u00A9_();
                  if ((recoveredValue251 ? 1 : 0) != 0) {
                     boolean recoveredValue252 = ((com.spire.presentation.packages.sprbin)(this)).spr_u232B__u00A9_();
                     if (!((recoveredValue252 ? 1 : 0) == 0)) {
                        java.lang.Exception recoveredValue256 = new java.lang.Exception((java.lang.String)((com.spire.presentation.packages.sprhky.spr_u2156__u201C_((java.lang.String)(("\b\u00159]/\r9\u001e5\u001b5\u00188]:\u00140\u0018|\u0014/].\u0018=\u0019|\u00122\u0011%S"))))));
                        throw recoveredValue256;
                     }
                     java.lang.Object recoveredValue257 = arg0[0];
                     if (!(recoveredValue257 == null)) {
                        java.lang.Exception recoveredValue261 = new java.lang.Exception((java.lang.String)((com.spire.presentation.packages.sprupn.spr_u2156__u201C_((java.lang.String)(("}\rY\u0011\t\u0019@\u0007D\u0015]\u0017A"))))));
                        throw recoveredValue261;
                     }
                     return ((0 & 1) != 0);
                  } else {
                     java.lang.Object recoveredValue262 = arg0[0];
                     java.lang.String[] recoveredValue263 = (java.lang.String[])((java.lang.Object)(recoveredValue262));
                     java.lang.String[] recoveredValue264 = (java.lang.String[])((java.lang.Object)(recoveredValue263));
                     int recoveredValue265 = recoveredValue264.length;
                     if (!(recoveredValue265 != 2)) {
                        java.lang.Object recoveredValue266 = arg0[0];
                        java.lang.String[] recoveredValue267 = (java.lang.String[])((java.lang.Object)(recoveredValue266));
                        java.lang.String[] recoveredValue268 = (java.lang.String[])((java.lang.Object)(recoveredValue267));
                        java.lang.String[] recoveredValue269 = recoveredValue268;
                        java.lang.String recoveredValue270 = recoveredValue268[0];
                        if (recoveredValue270 == null) {
                           java.lang.String[] recoveredValue271 = new java.lang.String[2];
                           java.lang.String recoveredValue272 = recoveredValue269[0];
                           ((java.lang.Object[])(recoveredValue271))[0] = recoveredValue272;
                           java.lang.String recoveredValue273 = recoveredValue269[1];
                           ((java.lang.Object[])(recoveredValue271))[1] = recoveredValue273;
                           ((java.lang.Object[])(arg0))[0] = recoveredValue271;
                           return ((1 & 1) != 0);
                        } else {
                           java.lang.String recoveredValue274 = recoveredValue269[0];
                           java.lang.String recoveredValue275 = "A\u0000]\u0004\u0013[\u0006";
                           java.lang.String recoveredValue276 = com.spire.presentation.packages.sprupn.spr_u2156__u201C_((java.lang.String)(recoveredValue275));
                           boolean recoveredValue277 = ((java.lang.String)(recoveredValue274)).contains((java.lang.CharSequence)(recoveredValue276));
                           if ((recoveredValue277 ? 1 : 0) != 0) {
                              java.lang.String[] recoveredValue278 = new java.lang.String[2];
                              java.lang.String recoveredValue279 = recoveredValue269[0];
                              ((java.lang.Object[])(recoveredValue278))[0] = recoveredValue279;
                              java.lang.String recoveredValue280 = recoveredValue269[1];
                              ((java.lang.Object[])(recoveredValue278))[1] = recoveredValue280;
                              ((java.lang.Object[])(arg0))[0] = recoveredValue278;
                              return ((1 & 1) != 0);
                           } else {
                              java.lang.String recoveredValue281 = recoveredValue269[0];
                              java.lang.String recoveredValue282 = "4\t(\r/GsR";
                              java.lang.String recoveredValue283 = com.spire.presentation.packages.sprhky.spr_u2156__u201C_((java.lang.String)(recoveredValue282));
                              boolean recoveredValue284 = ((java.lang.String)(recoveredValue281)).contains((java.lang.CharSequence)(recoveredValue283));
                              if (!((recoveredValue284 ? 1 : 0) != 0)) {
                                 java.lang.String recoveredValue285 = recoveredValue269[0];
                                 java.lang.String recoveredValue286 = ((java.lang.String)(recoveredValue285)).toString();
                                 java.lang.String recoveredValue287 = com.spire.presentation.packages.sprspga.spr_u2023__uFE3B__uFEFF__u2014_((java.lang.String)(recoveredValue286));
                                 ((java.lang.Object[])(recoveredValue269))[0] = recoveredValue287;
                                 java.lang.String[] recoveredValue288 = new java.lang.String[2];
                                 java.lang.StringBuilder recoveredValue290 = new java.lang.StringBuilder();
                                 java.lang.String recoveredValue291 = "A\u0000]\u0004\u0013[\u0006";
                                 java.lang.String recoveredValue292 = com.spire.presentation.packages.sprupn.spr_u2156__u201C_((java.lang.String)(recoveredValue291));
                                 java.lang.StringBuilder recoveredValue293 = ((java.lang.StringBuilder)(recoveredValue290)).insert((int)(0), (java.lang.String)(recoveredValue292));
                                 java.lang.String recoveredValue294 = recoveredValue269[0];
                                 java.lang.StringBuilder recoveredValue295 = ((java.lang.StringBuilder)(recoveredValue293)).append((java.lang.String)(recoveredValue294));
                                 java.lang.String recoveredValue296 = ((java.lang.StringBuilder)(recoveredValue295)).toString();
                                 ((java.lang.Object[])(recoveredValue288))[0] = recoveredValue296;
                                 java.lang.String recoveredValue297 = recoveredValue269[1];
                                 ((java.lang.Object[])(recoveredValue288))[1] = recoveredValue297;
                                 ((java.lang.Object[])(arg0))[0] = recoveredValue288;
                                 return ((1 & 1) != 0);
                              }
                              java.lang.String[] recoveredValue298 = new java.lang.String[2];
                              java.lang.String recoveredValue299 = recoveredValue269[0];
                              ((java.lang.Object[])(recoveredValue298))[0] = recoveredValue299;
                              java.lang.String recoveredValue300 = recoveredValue269[1];
                              ((java.lang.Object[])(recoveredValue298))[1] = recoveredValue300;
                              ((java.lang.Object[])(arg0))[0] = recoveredValue298;
                              return ((1 & 1) != 0);
                           }
                        }
                     }
                     boolean recoveredValue301 = ((com.spire.presentation.packages.sprbin)(this)).spr_u232B__u00A9_();
                     if (!((recoveredValue301 ? 1 : 0) == 0)) {
                        java.lang.Exception recoveredValue305 = new java.lang.Exception((java.lang.String)((com.spire.presentation.packages.sprhky.spr_u2156__u201C_((java.lang.String)(("\b\u00159]/\r9\u001e5\u001b5\u00188]:\u00140\u0018|\u0014/].\u0018=\u0019|\u00122\u0011%S"))))));
                        throw recoveredValue305;
                     }
                     java.lang.Object recoveredValue306 = arg0[0];
                     if (!(recoveredValue306 == null)) {
                        java.lang.Exception recoveredValue310 = new java.lang.Exception((java.lang.String)((com.spire.presentation.packages.sprupn.spr_u2156__u201C_((java.lang.String)(("}\rY\u0011\t\u0019@\u0007D\u0015]\u0017A"))))));
                        throw recoveredValue310;
                     }
                     return ((0 & 1) != 0);
                  }
               }
            }
         }
      }
   }

   private boolean spr_u224B__u2507_(java.lang.Object[] arg0) throws java.lang.Exception {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprbin)(this)).spr_u232B__u00A9_();
      if (!((recoveredValue0 ? 1 : 0) != 0)) {
         java.lang.Object recoveredValue1 = arg0[0];
         joinrecoveredValue2: {
   if (recoveredValue1 == null) {
            java.lang.Object recoveredValue3 = arg0[0];
            if (recoveredValue3 == null) {
               java.lang.Object recoveredValue4 = arg0[0];
               if (recoveredValue4 == null) {
                  java.lang.Object recoveredValue5 = arg0[0];
                  if (recoveredValue5 == null) {
                     java.lang.Object recoveredValue6 = arg0[0];
                     java.lang.String recoveredValue7 = "";
                     if (((java.lang.Object)(recoveredValue6)) != ((java.lang.Object)(recoveredValue7))) {
                        
                        break joinrecoveredValue2;
                     } else {
                        ((java.lang.Object[])(arg0))[0] = null;
                        
                        break joinrecoveredValue2;
                     }
                  } else {
                     java.lang.Object recoveredValue10 = arg0[0];
                     java.lang.Class recoveredValue11 = ((java.lang.Object)(recoveredValue10)).getClass();
                     java.lang.Class recoveredValue12 = java.lang.String.class;
                     if (((java.lang.Object)(recoveredValue11)) == ((java.lang.Object)(recoveredValue12))) {
                        java.lang.Object recoveredValue13 = arg0[0];
                        java.lang.String recoveredValue14 = "";
                        if (((java.lang.Object)(recoveredValue13)) != ((java.lang.Object)(recoveredValue14))) {
                           
                           break joinrecoveredValue2;
                        } else {
                           ((java.lang.Object[])(arg0))[0] = null;
                           
                           break joinrecoveredValue2;
                        }
                     } else {
                        java.lang.Object recoveredValue17 = arg0[0];
                        com.spire.presentation.packages.sprvfja recoveredValue18 = com.spire.presentation.packages.sprvfja.spr_u2042__u2243__uFEFF__u2014_();
                        java.lang.String recoveredValue19 = com.spire.presentation.packages.sprpkja.spr_u2534__u2440__uFEFF__u2014_((java.lang.Object)(recoveredValue17), (com.spire.presentation.packages.sprcta)(recoveredValue18));
                        ((java.lang.Object[])(arg0))[0] = recoveredValue19;
                        
                        break joinrecoveredValue2;
                     }
                  }
               } else {
                  java.lang.Object recoveredValue21 = arg0[0];
                  java.lang.Class recoveredValue22 = ((java.lang.Object)(recoveredValue21)).getClass();
                  java.lang.Class recoveredValue23 = java.lang.Character.TYPE;
                  if (((java.lang.Object)(recoveredValue22)) != ((java.lang.Object)(recoveredValue23))) {
                     java.lang.Object recoveredValue24 = arg0[0];
                     if (recoveredValue24 == null) {
                        java.lang.Object recoveredValue25 = arg0[0];
                        java.lang.String recoveredValue26 = "";
                        if (((java.lang.Object)(recoveredValue25)) != ((java.lang.Object)(recoveredValue26))) {
                           
                           break joinrecoveredValue2;
                        } else {
                           ((java.lang.Object[])(arg0))[0] = null;
                           
                           break joinrecoveredValue2;
                        }
                     } else {
                        java.lang.Object recoveredValue29 = arg0[0];
                        java.lang.Class recoveredValue30 = ((java.lang.Object)(recoveredValue29)).getClass();
                        java.lang.Class recoveredValue31 = java.lang.String.class;
                        if (((java.lang.Object)(recoveredValue30)) == ((java.lang.Object)(recoveredValue31))) {
                           java.lang.Object recoveredValue32 = arg0[0];
                           java.lang.String recoveredValue33 = "";
                           if (((java.lang.Object)(recoveredValue32)) != ((java.lang.Object)(recoveredValue33))) {
                              
                              break joinrecoveredValue2;
                           } else {
                              ((java.lang.Object[])(arg0))[0] = null;
                              
                              break joinrecoveredValue2;
                           }
                        } else {
                           java.lang.Object recoveredValue36 = arg0[0];
                           com.spire.presentation.packages.sprvfja recoveredValue37 = com.spire.presentation.packages.sprvfja.spr_u2042__u2243__uFEFF__u2014_();
                           java.lang.String recoveredValue38 = com.spire.presentation.packages.sprpkja.spr_u2534__u2440__uFEFF__u2014_((java.lang.Object)(recoveredValue36), (com.spire.presentation.packages.sprcta)(recoveredValue37));
                           ((java.lang.Object[])(arg0))[0] = recoveredValue38;
                           
                           break joinrecoveredValue2;
                        }
                     }
                  } else {
                     com.spire.presentation.packages.sprvfja recoveredValue40 = com.spire.presentation.packages.sprvfja.spr_u2042__u2243__uFEFF__u2014_();
                     java.lang.String recoveredValue41 = ((com.spire.presentation.packages.sprvfja)(recoveredValue40)).toString();
                     java.lang.Object[] recoveredValue42 = new java.lang.Object[1];
                     java.lang.Object recoveredValue43 = arg0[0];
                     java.lang.Character recoveredValue44 = (java.lang.Character)((java.lang.Object)(recoveredValue43));
                     char recoveredValue45 = ((java.lang.Character)(recoveredValue44)).charValue();
                     java.lang.Integer recoveredValue46 = java.lang.Integer.valueOf((int)(recoveredValue45));
                     ((java.lang.Object[])(recoveredValue42))[0] = recoveredValue46;
                     java.lang.String recoveredValue47 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue41), (java.lang.Object[])(recoveredValue42));
                     ((java.lang.Object[])(arg0))[0] = recoveredValue47;
                     
                     break joinrecoveredValue2;
                  }
               }
            } else {
               java.lang.Object recoveredValue49 = arg0[0];
               java.lang.Class recoveredValue50 = ((java.lang.Object)(recoveredValue49)).getClass();
               java.lang.Class recoveredValue51 = java.lang.Boolean.TYPE;
               if (((java.lang.Object)(recoveredValue50)) != ((java.lang.Object)(recoveredValue51))) {
                  java.lang.Object recoveredValue52 = arg0[0];
                  if (recoveredValue52 == null) {
                     java.lang.Object recoveredValue53 = arg0[0];
                     if (recoveredValue53 == null) {
                        java.lang.Object recoveredValue54 = arg0[0];
                        java.lang.String recoveredValue55 = "";
                        if (((java.lang.Object)(recoveredValue54)) != ((java.lang.Object)(recoveredValue55))) {
                           
                           break joinrecoveredValue2;
                        } else {
                           ((java.lang.Object[])(arg0))[0] = null;
                           
                           break joinrecoveredValue2;
                        }
                     } else {
                        java.lang.Object recoveredValue58 = arg0[0];
                        java.lang.Class recoveredValue59 = ((java.lang.Object)(recoveredValue58)).getClass();
                        java.lang.Class recoveredValue60 = java.lang.String.class;
                        if (((java.lang.Object)(recoveredValue59)) == ((java.lang.Object)(recoveredValue60))) {
                           java.lang.Object recoveredValue61 = arg0[0];
                           java.lang.String recoveredValue62 = "";
                           if (((java.lang.Object)(recoveredValue61)) != ((java.lang.Object)(recoveredValue62))) {
                              
                              break joinrecoveredValue2;
                           } else {
                              ((java.lang.Object[])(arg0))[0] = null;
                              
                              break joinrecoveredValue2;
                           }
                        } else {
                           java.lang.Object recoveredValue65 = arg0[0];
                           com.spire.presentation.packages.sprvfja recoveredValue66 = com.spire.presentation.packages.sprvfja.spr_u2042__u2243__uFEFF__u2014_();
                           java.lang.String recoveredValue67 = com.spire.presentation.packages.sprpkja.spr_u2534__u2440__uFEFF__u2014_((java.lang.Object)(recoveredValue65), (com.spire.presentation.packages.sprcta)(recoveredValue66));
                           ((java.lang.Object[])(arg0))[0] = recoveredValue67;
                           
                           break joinrecoveredValue2;
                        }
                     }
                  } else {
                     java.lang.Object recoveredValue69 = arg0[0];
                     java.lang.Class recoveredValue70 = ((java.lang.Object)(recoveredValue69)).getClass();
                     java.lang.Class recoveredValue71 = java.lang.Character.TYPE;
                     if (((java.lang.Object)(recoveredValue70)) != ((java.lang.Object)(recoveredValue71))) {
                        java.lang.Object recoveredValue72 = arg0[0];
                        if (recoveredValue72 == null) {
                           java.lang.Object recoveredValue73 = arg0[0];
                           java.lang.String recoveredValue74 = "";
                           if (((java.lang.Object)(recoveredValue73)) != ((java.lang.Object)(recoveredValue74))) {
                              
                              break joinrecoveredValue2;
                           } else {
                              ((java.lang.Object[])(arg0))[0] = null;
                              
                              break joinrecoveredValue2;
                           }
                        } else {
                           java.lang.Object recoveredValue77 = arg0[0];
                           java.lang.Class recoveredValue78 = ((java.lang.Object)(recoveredValue77)).getClass();
                           java.lang.Class recoveredValue79 = java.lang.String.class;
                           if (((java.lang.Object)(recoveredValue78)) == ((java.lang.Object)(recoveredValue79))) {
                              java.lang.Object recoveredValue80 = arg0[0];
                              java.lang.String recoveredValue81 = "";
                              if (((java.lang.Object)(recoveredValue80)) != ((java.lang.Object)(recoveredValue81))) {
                                 
                                 break joinrecoveredValue2;
                              } else {
                                 ((java.lang.Object[])(arg0))[0] = null;
                                 
                                 break joinrecoveredValue2;
                              }
                           } else {
                              java.lang.Object recoveredValue84 = arg0[0];
                              com.spire.presentation.packages.sprvfja recoveredValue85 = com.spire.presentation.packages.sprvfja.spr_u2042__u2243__uFEFF__u2014_();
                              java.lang.String recoveredValue86 = com.spire.presentation.packages.sprpkja.spr_u2534__u2440__uFEFF__u2014_((java.lang.Object)(recoveredValue84), (com.spire.presentation.packages.sprcta)(recoveredValue85));
                              ((java.lang.Object[])(arg0))[0] = recoveredValue86;
                              
                              break joinrecoveredValue2;
                           }
                        }
                     } else {
                        com.spire.presentation.packages.sprvfja recoveredValue88 = com.spire.presentation.packages.sprvfja.spr_u2042__u2243__uFEFF__u2014_();
                        java.lang.String recoveredValue89 = ((com.spire.presentation.packages.sprvfja)(recoveredValue88)).toString();
                        java.lang.Object[] recoveredValue90 = new java.lang.Object[1];
                        java.lang.Object recoveredValue91 = arg0[0];
                        java.lang.Character recoveredValue92 = (java.lang.Character)((java.lang.Object)(recoveredValue91));
                        char recoveredValue93 = ((java.lang.Character)(recoveredValue92)).charValue();
                        java.lang.Integer recoveredValue94 = java.lang.Integer.valueOf((int)(recoveredValue93));
                        ((java.lang.Object[])(recoveredValue90))[0] = recoveredValue94;
                        java.lang.String recoveredValue95 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue89), (java.lang.Object[])(recoveredValue90));
                        ((java.lang.Object[])(arg0))[0] = recoveredValue95;
                        
                        break joinrecoveredValue2;
                     }
                  }
               } else {
                  java.lang.Object recoveredValue97 = arg0[0];
                  java.lang.String recoveredValue98 = ((java.lang.Object)(recoveredValue97)).toString();
                  java.lang.String recoveredValue99 = ((java.lang.String)(recoveredValue98)).toLowerCase();
                  ((java.lang.Object[])(arg0))[0] = recoveredValue99;
                  
                  break joinrecoveredValue2;
               }
            }
         } else {
            java.lang.Object recoveredValue101 = arg0[0];
            java.lang.Class recoveredValue102 = ((java.lang.Object)(recoveredValue101)).getClass();
            java.lang.Class recoveredValue103 = com.spire.presentation.packages.sprgtja.class;
            if (((java.lang.Object)(recoveredValue102)) != ((java.lang.Object)(recoveredValue103))) {
               java.lang.Object recoveredValue104 = arg0[0];
               if (recoveredValue104 == null) {
                  java.lang.Object recoveredValue105 = arg0[0];
                  if (recoveredValue105 == null) {
                     java.lang.Object recoveredValue106 = arg0[0];
                     if (recoveredValue106 == null) {
                        java.lang.Object recoveredValue107 = arg0[0];
                        java.lang.String recoveredValue108 = "";
                        if (((java.lang.Object)(recoveredValue107)) != ((java.lang.Object)(recoveredValue108))) {
                           
                           break joinrecoveredValue2;
                        } else {
                           ((java.lang.Object[])(arg0))[0] = null;
                           
                           break joinrecoveredValue2;
                        }
                     } else {
                        java.lang.Object recoveredValue111 = arg0[0];
                        java.lang.Class recoveredValue112 = ((java.lang.Object)(recoveredValue111)).getClass();
                        java.lang.Class recoveredValue113 = java.lang.String.class;
                        if (((java.lang.Object)(recoveredValue112)) == ((java.lang.Object)(recoveredValue113))) {
                           java.lang.Object recoveredValue114 = arg0[0];
                           java.lang.String recoveredValue115 = "";
                           if (((java.lang.Object)(recoveredValue114)) != ((java.lang.Object)(recoveredValue115))) {
                              
                              break joinrecoveredValue2;
                           } else {
                              ((java.lang.Object[])(arg0))[0] = null;
                              
                              break joinrecoveredValue2;
                           }
                        } else {
                           java.lang.Object recoveredValue118 = arg0[0];
                           com.spire.presentation.packages.sprvfja recoveredValue119 = com.spire.presentation.packages.sprvfja.spr_u2042__u2243__uFEFF__u2014_();
                           java.lang.String recoveredValue120 = com.spire.presentation.packages.sprpkja.spr_u2534__u2440__uFEFF__u2014_((java.lang.Object)(recoveredValue118), (com.spire.presentation.packages.sprcta)(recoveredValue119));
                           ((java.lang.Object[])(arg0))[0] = recoveredValue120;
                           
                           break joinrecoveredValue2;
                        }
                     }
                  } else {
                     java.lang.Object recoveredValue122 = arg0[0];
                     java.lang.Class recoveredValue123 = ((java.lang.Object)(recoveredValue122)).getClass();
                     java.lang.Class recoveredValue124 = java.lang.Character.TYPE;
                     if (((java.lang.Object)(recoveredValue123)) != ((java.lang.Object)(recoveredValue124))) {
                        java.lang.Object recoveredValue125 = arg0[0];
                        if (recoveredValue125 == null) {
                           java.lang.Object recoveredValue126 = arg0[0];
                           java.lang.String recoveredValue127 = "";
                           if (((java.lang.Object)(recoveredValue126)) != ((java.lang.Object)(recoveredValue127))) {
                              
                              break joinrecoveredValue2;
                           } else {
                              ((java.lang.Object[])(arg0))[0] = null;
                              
                              break joinrecoveredValue2;
                           }
                        } else {
                           java.lang.Object recoveredValue130 = arg0[0];
                           java.lang.Class recoveredValue131 = ((java.lang.Object)(recoveredValue130)).getClass();
                           java.lang.Class recoveredValue132 = java.lang.String.class;
                           if (((java.lang.Object)(recoveredValue131)) == ((java.lang.Object)(recoveredValue132))) {
                              java.lang.Object recoveredValue133 = arg0[0];
                              java.lang.String recoveredValue134 = "";
                              if (((java.lang.Object)(recoveredValue133)) != ((java.lang.Object)(recoveredValue134))) {
                                 
                                 break joinrecoveredValue2;
                              } else {
                                 ((java.lang.Object[])(arg0))[0] = null;
                                 
                                 break joinrecoveredValue2;
                              }
                           } else {
                              java.lang.Object recoveredValue137 = arg0[0];
                              com.spire.presentation.packages.sprvfja recoveredValue138 = com.spire.presentation.packages.sprvfja.spr_u2042__u2243__uFEFF__u2014_();
                              java.lang.String recoveredValue139 = com.spire.presentation.packages.sprpkja.spr_u2534__u2440__uFEFF__u2014_((java.lang.Object)(recoveredValue137), (com.spire.presentation.packages.sprcta)(recoveredValue138));
                              ((java.lang.Object[])(arg0))[0] = recoveredValue139;
                              
                              break joinrecoveredValue2;
                           }
                        }
                     } else {
                        com.spire.presentation.packages.sprvfja recoveredValue141 = com.spire.presentation.packages.sprvfja.spr_u2042__u2243__uFEFF__u2014_();
                        java.lang.String recoveredValue142 = ((com.spire.presentation.packages.sprvfja)(recoveredValue141)).toString();
                        java.lang.Object[] recoveredValue143 = new java.lang.Object[1];
                        java.lang.Object recoveredValue144 = arg0[0];
                        java.lang.Character recoveredValue145 = (java.lang.Character)((java.lang.Object)(recoveredValue144));
                        char recoveredValue146 = ((java.lang.Character)(recoveredValue145)).charValue();
                        java.lang.Integer recoveredValue147 = java.lang.Integer.valueOf((int)(recoveredValue146));
                        ((java.lang.Object[])(recoveredValue143))[0] = recoveredValue147;
                        java.lang.String recoveredValue148 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue142), (java.lang.Object[])(recoveredValue143));
                        ((java.lang.Object[])(arg0))[0] = recoveredValue148;
                        
                        break joinrecoveredValue2;
                     }
                  }
               } else {
                  java.lang.Object recoveredValue150 = arg0[0];
                  java.lang.Class recoveredValue151 = ((java.lang.Object)(recoveredValue150)).getClass();
                  java.lang.Class recoveredValue152 = java.lang.Boolean.TYPE;
                  if (((java.lang.Object)(recoveredValue151)) != ((java.lang.Object)(recoveredValue152))) {
                     java.lang.Object recoveredValue153 = arg0[0];
                     if (recoveredValue153 == null) {
                        java.lang.Object recoveredValue154 = arg0[0];
                        if (recoveredValue154 == null) {
                           java.lang.Object recoveredValue155 = arg0[0];
                           java.lang.String recoveredValue156 = "";
                           if (((java.lang.Object)(recoveredValue155)) != ((java.lang.Object)(recoveredValue156))) {
                              
                              break joinrecoveredValue2;
                           } else {
                              ((java.lang.Object[])(arg0))[0] = null;
                              
                              break joinrecoveredValue2;
                           }
                        } else {
                           java.lang.Object recoveredValue159 = arg0[0];
                           java.lang.Class recoveredValue160 = ((java.lang.Object)(recoveredValue159)).getClass();
                           java.lang.Class recoveredValue161 = java.lang.String.class;
                           if (((java.lang.Object)(recoveredValue160)) == ((java.lang.Object)(recoveredValue161))) {
                              java.lang.Object recoveredValue162 = arg0[0];
                              java.lang.String recoveredValue163 = "";
                              if (((java.lang.Object)(recoveredValue162)) != ((java.lang.Object)(recoveredValue163))) {
                                 
                                 break joinrecoveredValue2;
                              } else {
                                 ((java.lang.Object[])(arg0))[0] = null;
                                 
                                 break joinrecoveredValue2;
                              }
                           } else {
                              java.lang.Object recoveredValue166 = arg0[0];
                              com.spire.presentation.packages.sprvfja recoveredValue167 = com.spire.presentation.packages.sprvfja.spr_u2042__u2243__uFEFF__u2014_();
                              java.lang.String recoveredValue168 = com.spire.presentation.packages.sprpkja.spr_u2534__u2440__uFEFF__u2014_((java.lang.Object)(recoveredValue166), (com.spire.presentation.packages.sprcta)(recoveredValue167));
                              ((java.lang.Object[])(arg0))[0] = recoveredValue168;
                              
                              break joinrecoveredValue2;
                           }
                        }
                     } else {
                        java.lang.Object recoveredValue170 = arg0[0];
                        java.lang.Class recoveredValue171 = ((java.lang.Object)(recoveredValue170)).getClass();
                        java.lang.Class recoveredValue172 = java.lang.Character.TYPE;
                        if (((java.lang.Object)(recoveredValue171)) != ((java.lang.Object)(recoveredValue172))) {
                           java.lang.Object recoveredValue173 = arg0[0];
                           if (recoveredValue173 == null) {
                              java.lang.Object recoveredValue174 = arg0[0];
                              java.lang.String recoveredValue175 = "";
                              if (((java.lang.Object)(recoveredValue174)) != ((java.lang.Object)(recoveredValue175))) {
                                 
                                 break joinrecoveredValue2;
                              } else {
                                 ((java.lang.Object[])(arg0))[0] = null;
                                 
                                 break joinrecoveredValue2;
                              }
                           } else {
                              java.lang.Object recoveredValue178 = arg0[0];
                              java.lang.Class recoveredValue179 = ((java.lang.Object)(recoveredValue178)).getClass();
                              java.lang.Class recoveredValue180 = java.lang.String.class;
                              if (((java.lang.Object)(recoveredValue179)) == ((java.lang.Object)(recoveredValue180))) {
                                 java.lang.Object recoveredValue181 = arg0[0];
                                 java.lang.String recoveredValue182 = "";
                                 if (((java.lang.Object)(recoveredValue181)) != ((java.lang.Object)(recoveredValue182))) {
                                    
                                    break joinrecoveredValue2;
                                 } else {
                                    ((java.lang.Object[])(arg0))[0] = null;
                                    
                                    break joinrecoveredValue2;
                                 }
                              } else {
                                 java.lang.Object recoveredValue185 = arg0[0];
                                 com.spire.presentation.packages.sprvfja recoveredValue186 = com.spire.presentation.packages.sprvfja.spr_u2042__u2243__uFEFF__u2014_();
                                 java.lang.String recoveredValue187 = com.spire.presentation.packages.sprpkja.spr_u2534__u2440__uFEFF__u2014_((java.lang.Object)(recoveredValue185), (com.spire.presentation.packages.sprcta)(recoveredValue186));
                                 ((java.lang.Object[])(arg0))[0] = recoveredValue187;
                                 
                                 break joinrecoveredValue2;
                              }
                           }
                        } else {
                           com.spire.presentation.packages.sprvfja recoveredValue189 = com.spire.presentation.packages.sprvfja.spr_u2042__u2243__uFEFF__u2014_();
                           java.lang.String recoveredValue190 = ((com.spire.presentation.packages.sprvfja)(recoveredValue189)).toString();
                           java.lang.Object[] recoveredValue191 = new java.lang.Object[1];
                           java.lang.Object recoveredValue192 = arg0[0];
                           java.lang.Character recoveredValue193 = (java.lang.Character)((java.lang.Object)(recoveredValue192));
                           char recoveredValue194 = ((java.lang.Character)(recoveredValue193)).charValue();
                           java.lang.Integer recoveredValue195 = java.lang.Integer.valueOf((int)(recoveredValue194));
                           ((java.lang.Object[])(recoveredValue191))[0] = recoveredValue195;
                           java.lang.String recoveredValue196 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue190), (java.lang.Object[])(recoveredValue191));
                           ((java.lang.Object[])(arg0))[0] = recoveredValue196;
                           
                           break joinrecoveredValue2;
                        }
                     }
                  } else {
                     java.lang.Object recoveredValue198 = arg0[0];
                     java.lang.String recoveredValue199 = ((java.lang.Object)(recoveredValue198)).toString();
                     java.lang.String recoveredValue200 = ((java.lang.String)(recoveredValue199)).toLowerCase();
                     ((java.lang.Object[])(arg0))[0] = recoveredValue200;
                     
                     break joinrecoveredValue2;
                  }
               }
            } else {
               java.lang.Object recoveredValue202 = arg0[0];
               com.spire.presentation.packages.sprgtja recoveredValue203 = (com.spire.presentation.packages.sprgtja)((java.lang.Object)(recoveredValue202));
               com.spire.presentation.packages.sprgtja recoveredValue204 = ((com.spire.presentation.packages.sprgtja)(recoveredValue203)).spr_u25A5__u2440__uFEFF__u2014_();
               java.lang.String recoveredValue205 = "s";
               com.spire.presentation.packages.sprvfja recoveredValue206 = com.spire.presentation.packages.sprvfja.spr_u2042__u2243__uFEFF__u2014_();
               java.lang.String recoveredValue207 = ((com.spire.presentation.packages.sprgtja)(recoveredValue204)).spr_u21A1__u00A7_((java.lang.String)(recoveredValue205), (com.spire.presentation.packages.sprcta)(recoveredValue206));
               ((java.lang.Object[])(arg0))[0] = recoveredValue207;
               
               break joinrecoveredValue2;
            }
         }
         }
         return ((1 & 1) != 0);
      }
      java.lang.Exception recoveredValue212 = new java.lang.Exception((java.lang.String)((com.spire.presentation.packages.sprupn.spr_u2156__u201C_((java.lang.String)((" A\u0011\t\u0007Y\u0011J\u001dO\u001dL\u0010\t\u0012@\u0018LT@\u0007\t\u0006L\u0015MTF\u001aE\r\u0007"))))));
      throw recoveredValue212;
   }

   private void spr_u257E__u2506_(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2, java.lang.String arg3, java.lang.String arg4, java.lang.Object arg5, com.spire.presentation.packages.sprbin arg6) {
      ((com.spire.presentation.packages.sprbin)(arg6)).spr_u2026_ = arg0;
      ((com.spire.presentation.packages.sprbin)(arg6)).spr_u201D_ = arg3;
      boolean recoveredValue0 = java.lang.Boolean.parseBoolean((java.lang.String)(arg1));
      int recoveredValue4;
      joinrecoveredValue1: {
if ((recoveredValue0 ? 1 : 0) == 0) {
         recoveredValue4 = (int)(1);
         break joinrecoveredValue1;
      } else {
         recoveredValue4 = (int)(0);
         break joinrecoveredValue1;
      }
      }
      ((com.spire.presentation.packages.sprbin)(arg6)).spr_u252C__u2506_((boolean)(((recoveredValue4 & 1) != 0)));
      boolean recoveredValue5 = java.lang.Boolean.parseBoolean((java.lang.String)(arg2));
      ((com.spire.presentation.packages.sprbin)(arg6)).spr_u2554__u2506_((boolean)(recoveredValue5));
      ((com.spire.presentation.packages.sprbin)(arg6)).spr_u201D_ = arg3;
      com.spire.presentation.packages.sprlln[] recoveredValue6 = com.spire.presentation.packages.sprlln.spr_u2551__u00AC_();
      com.spire.presentation.packages.sprlln[] recoveredValue7 = recoveredValue6;
      int recoveredValue8 = recoveredValue6.length;
      int recoveredValue9 = recoveredValue8;
      int recoveredValue10 = 0;
      java.lang.String recoveredValue11 = (java.lang.String)(arg4);
      int recoveredValue12 = (int)(recoveredValue10);
      int recoveredValue13 = (int)(0);
      looprecoveredValue14: while (true) {
         if (recoveredValue13 >= recoveredValue9) {
            com.spire.presentation.packages.sprlln recoveredValue15 = ((com.spire.presentation.packages.sprbin)(arg6)).spr_u2018_;
            java.lang.Object recoveredValue16 = this.spr_u2013__u2506_((com.spire.presentation.packages.sprlln)(recoveredValue15), (java.lang.Object)(arg5));
            ((com.spire.presentation.packages.sprbin)(arg6)).spr_u203C_ = recoveredValue16;
            return;
         } else {
            com.spire.presentation.packages.sprlln recoveredValue17 = recoveredValue7[recoveredValue12];
            com.spire.presentation.packages.sprlln recoveredValue18 = recoveredValue17;
            java.lang.String recoveredValue19 = "(\u000e1";
            java.lang.String recoveredValue20 = com.spire.presentation.packages.sprhky.spr_u2156__u201C_((java.lang.String)(recoveredValue19));
            boolean recoveredValue21 = ((java.lang.String)(recoveredValue20)).equals((java.lang.Object)(recoveredValue11));
            java.lang.String recoveredValue27;
            joinrecoveredValue22: {
      if ((recoveredValue21 ? 1 : 0) == 0) {
               recoveredValue27 = (java.lang.String)(recoveredValue11);
               break joinrecoveredValue22;
            } else {
               java.lang.String recoveredValue24 = "Url";
               java.lang.String recoveredValue25 = recoveredValue24;
               recoveredValue27 = (java.lang.String)(recoveredValue25);
               break joinrecoveredValue22;
            }
            }
            java.lang.String recoveredValue28 = com.spire.presentation.packages.sprlln.spr_u203C__u2506_((com.spire.presentation.packages.sprlln)(recoveredValue18));
            boolean recoveredValue29 = com.spire.presentation.packages.sprraia.spr_u25A5__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue27), (java.lang.String)(recoveredValue28));
            if ((recoveredValue29 ? 1 : 0) == 0) {
               int recoveredValue30 = recoveredValue12 + (1);
               java.lang.String recoveredValue31 = (java.lang.String)(recoveredValue27);
               int recoveredValue32 = (int)(recoveredValue30);
               int recoveredValue33 = (int)(recoveredValue30);
               recoveredValue11 = recoveredValue31;
               recoveredValue12 = recoveredValue32;
               recoveredValue13 = recoveredValue33;
               continue looprecoveredValue14;
            } else {
               ((com.spire.presentation.packages.sprbin)(arg6)).spr_u2018_ = recoveredValue18;
               com.spire.presentation.packages.sprlln recoveredValue34 = ((com.spire.presentation.packages.sprbin)(arg6)).spr_u2018_;
               java.lang.Object recoveredValue35 = this.spr_u2013__u2506_((com.spire.presentation.packages.sprlln)(recoveredValue34), (java.lang.Object)(arg5));
               ((com.spire.presentation.packages.sprbin)(arg6)).spr_u203C_ = recoveredValue35;
               return;
            }
         }
      }
   }

   private java.lang.Object spr_u2013__u2506_(com.spire.presentation.packages.sprlln arg0, java.lang.Object arg1) {
      com.spire.presentation.packages.sprlln recoveredValue0 = com.spire.presentation.packages.sprlln.spr_u2019_;
      if (((java.lang.Object)(arg0)) == ((java.lang.Object)(recoveredValue0))) {
         java.lang.String recoveredValue1 = "";
         if (!(((java.lang.Object)(arg1)) != ((java.lang.Object)(recoveredValue1)))) {
            return (java.lang.Object)(null);
         }
         return (java.lang.Object)(arg1);
      } else {
         com.spire.presentation.packages.sprlln recoveredValue2 = com.spire.presentation.packages.sprlln.spr_u2122_;
         if (((java.lang.Object)(arg0)) == ((java.lang.Object)(recoveredValue2))) {
            java.lang.String recoveredValue3 = "";
            if (!(((java.lang.Object)(arg1)) != ((java.lang.Object)(recoveredValue3)))) {
               return (java.lang.Object)(null);
            }
            return (java.lang.Object)(arg1);
         } else {
            com.spire.presentation.packages.sprlln recoveredValue4 = com.spire.presentation.packages.sprlln.spr_u2026_;
            if (((java.lang.Object)(arg0)) == ((java.lang.Object)(recoveredValue4))) {
               java.lang.String recoveredValue5 = "";
               if (!(((java.lang.Object)(arg1)) != ((java.lang.Object)(recoveredValue5)))) {
                  return (java.lang.Object)(null);
               }
               return (java.lang.Object)(arg1);
            } else {
               com.spire.presentation.packages.sprlln recoveredValue6 = com.spire.presentation.packages.sprlln.spr_u203C_;
               if (((java.lang.Object)(arg0)) == ((java.lang.Object)(recoveredValue6))) {
                  java.lang.String recoveredValue7 = "";
                  if (!(((java.lang.Object)(arg1)) != ((java.lang.Object)(recoveredValue7)))) {
                     return (java.lang.Object)(null);
                  }
                  return (java.lang.Object)(arg1);
               } else {
                  com.spire.presentation.packages.sprlln recoveredValue8 = com.spire.presentation.packages.sprlln.spr_u00A9_;
                  if (((java.lang.Object)(arg0)) == ((java.lang.Object)(recoveredValue8))) {
                     java.lang.String recoveredValue9 = "";
                     if (!(((java.lang.Object)(arg1)) != ((java.lang.Object)(recoveredValue9)))) {
                        return (java.lang.Object)(null);
                     }
                     return (java.lang.Object)(arg1);
                  } else {
                     com.spire.presentation.packages.sprlln recoveredValue10 = com.spire.presentation.packages.sprlln.spr_u2031_;
                     if (((java.lang.Object)(arg0)) == ((java.lang.Object)(recoveredValue10))) {
                        java.lang.String recoveredValue11 = "";
                        if (!(((java.lang.Object)(arg1)) != ((java.lang.Object)(recoveredValue11)))) {
                           return (java.lang.Object)(null);
                        }
                        return (java.lang.Object)(arg1);
                     } else {
                        com.spire.presentation.packages.sprlln recoveredValue12 = com.spire.presentation.packages.sprlln.spr_u2022_;
                        if (!(((java.lang.Object)(arg0)) != ((java.lang.Object)(recoveredValue12)))) {
                           java.lang.String recoveredValue13 = "";
                           if (!(((java.lang.Object)(arg1)) != ((java.lang.Object)(recoveredValue13)))) {
                              return (java.lang.Object)(null);
                           }
                           return (java.lang.Object)(arg1);
                        }
                        com.spire.presentation.packages.sprlln recoveredValue14 = com.spire.presentation.packages.sprlln.spr_u2021_;
                        if (((java.lang.Object)(arg0)) != ((java.lang.Object)(recoveredValue14))) {
                           com.spire.presentation.packages.sprlln recoveredValue15 = com.spire.presentation.packages.sprlln.spr_u2046_;
                           if (((java.lang.Object)(arg0)) == ((java.lang.Object)(recoveredValue15))) {
                              int recoveredValue16 = 0;
                              double recoveredValue17 = 0.0D;
                              long recoveredValue18 = 0L;
                              int[] recoveredValue19 = new int[1];
                              recoveredValue19[0] = recoveredValue16;
                              int[] recoveredValue20 = recoveredValue19;
                              java.lang.String recoveredValue21 = ((java.lang.Object)(arg1)).toString();
                              boolean recoveredValue22 = com.spire.presentation.packages.sprmija.spr_u258E__u215A_((java.lang.String)(recoveredValue21), (int[])(recoveredValue20));
                              if ((recoveredValue22 ? 1 : 0) == 0) {
                                 int recoveredValue23 = 0;
                                 int recoveredValue24 = recoveredValue20[0];
                                 int recoveredValue25 = recoveredValue24;
                                 if (!(recoveredValue23 == 0)) {
                                    java.lang.Integer recoveredValue26 = java.lang.Integer.valueOf((int)(recoveredValue25));
                                    return (java.lang.Object)(recoveredValue26);
                                 }
                                 long[] recoveredValue27 = new long[1];
                                 recoveredValue27[0] = recoveredValue18;
                                 long[] recoveredValue28 = recoveredValue27;
                                 java.lang.String recoveredValue29 = ((java.lang.Object)(arg1)).toString();
                                 boolean recoveredValue30 = com.spire.presentation.packages.sprraja.spr_u222D__u215A_((java.lang.String)(recoveredValue29), (long[])(recoveredValue28));
                                 if ((recoveredValue30 ? 1 : 0) == 0) {
                                    int recoveredValue31 = 0;
                                    long recoveredValue32 = recoveredValue28[0];
                                    long recoveredValue33 = recoveredValue32;
                                    if (!(recoveredValue31 == 0)) {
                                       java.lang.Long recoveredValue34 = java.lang.Long.valueOf((long)(recoveredValue33));
                                       return (java.lang.Object)(recoveredValue34);
                                    }
                                    double[] recoveredValue35 = new double[1];
                                    recoveredValue35[0] = recoveredValue17;
                                    double[] recoveredValue36 = recoveredValue35;
                                    java.lang.String recoveredValue37 = ((java.lang.Object)(arg1)).toString();
                                    boolean recoveredValue38 = com.spire.presentation.packages.sprssja.spr_u2339__u203B__uFEFF__u2014_((java.lang.String)(recoveredValue37), (double[])(recoveredValue36));
                                    if ((recoveredValue38 ? 1 : 0) == 0) {
                                       int recoveredValue39 = 0;
                                       double recoveredValue40 = recoveredValue36[0];
                                       double recoveredValue41 = recoveredValue40;
                                       if (!(recoveredValue39 == 0)) {
                                          java.lang.Double recoveredValue42 = java.lang.Double.valueOf((double)(recoveredValue41));
                                          return (java.lang.Object)(recoveredValue42);
                                       }
                                       java.lang.String recoveredValue43 = "";
                                       if (!(((java.lang.Object)(arg1)) != ((java.lang.Object)(recoveredValue43)))) {
                                          return (java.lang.Object)(null);
                                       }
                                       return (java.lang.Object)(arg1);
                                    } else {
                                       java.lang.String recoveredValue44 = ((java.lang.Object)(arg1)).toString();
                                       boolean recoveredValue45 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue44));
                                       if ((recoveredValue45 ? 1 : 0) != 0) {
                                          int recoveredValue46 = 0;
                                          double recoveredValue47 = recoveredValue36[0];
                                          double recoveredValue48 = recoveredValue47;
                                          if (!(recoveredValue46 == 0)) {
                                             java.lang.Double recoveredValue49 = java.lang.Double.valueOf((double)(recoveredValue48));
                                             return (java.lang.Object)(recoveredValue49);
                                          }
                                          java.lang.String recoveredValue50 = "";
                                          if (!(((java.lang.Object)(arg1)) != ((java.lang.Object)(recoveredValue50)))) {
                                             return (java.lang.Object)(null);
                                          }
                                          return (java.lang.Object)(arg1);
                                       } else {
                                          int recoveredValue51 = 1;
                                          double recoveredValue52 = recoveredValue36[0];
                                          double recoveredValue53 = recoveredValue52;
                                          if (!(recoveredValue51 == 0)) {
                                             java.lang.Double recoveredValue54 = java.lang.Double.valueOf((double)(recoveredValue53));
                                             return (java.lang.Object)(recoveredValue54);
                                          }
                                          java.lang.String recoveredValue55 = "";
                                          if (!(((java.lang.Object)(arg1)) != ((java.lang.Object)(recoveredValue55)))) {
                                             return (java.lang.Object)(null);
                                          }
                                          return (java.lang.Object)(arg1);
                                       }
                                    }
                                 } else {
                                    java.lang.String recoveredValue56 = ((java.lang.Object)(arg1)).toString();
                                    boolean recoveredValue57 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue56));
                                    if ((recoveredValue57 ? 1 : 0) != 0) {
                                       int recoveredValue58 = 0;
                                       long recoveredValue59 = recoveredValue28[0];
                                       long recoveredValue60 = recoveredValue59;
                                       if (!(recoveredValue58 == 0)) {
                                          java.lang.Long recoveredValue61 = java.lang.Long.valueOf((long)(recoveredValue60));
                                          return (java.lang.Object)(recoveredValue61);
                                       }
                                       double[] recoveredValue62 = new double[1];
                                       recoveredValue62[0] = recoveredValue17;
                                       double[] recoveredValue63 = recoveredValue62;
                                       java.lang.String recoveredValue64 = ((java.lang.Object)(arg1)).toString();
                                       boolean recoveredValue65 = com.spire.presentation.packages.sprssja.spr_u2339__u203B__uFEFF__u2014_((java.lang.String)(recoveredValue64), (double[])(recoveredValue63));
                                       if ((recoveredValue65 ? 1 : 0) == 0) {
                                          int recoveredValue66 = 0;
                                          double recoveredValue67 = recoveredValue63[0];
                                          double recoveredValue68 = recoveredValue67;
                                          if (!(recoveredValue66 == 0)) {
                                             java.lang.Double recoveredValue69 = java.lang.Double.valueOf((double)(recoveredValue68));
                                             return (java.lang.Object)(recoveredValue69);
                                          }
                                          java.lang.String recoveredValue70 = "";
                                          if (!(((java.lang.Object)(arg1)) != ((java.lang.Object)(recoveredValue70)))) {
                                             return (java.lang.Object)(null);
                                          }
                                          return (java.lang.Object)(arg1);
                                       } else {
                                          java.lang.String recoveredValue71 = ((java.lang.Object)(arg1)).toString();
                                          boolean recoveredValue72 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue71));
                                          if ((recoveredValue72 ? 1 : 0) != 0) {
                                             int recoveredValue73 = 0;
                                             double recoveredValue74 = recoveredValue63[0];
                                             double recoveredValue75 = recoveredValue74;
                                             if (!(recoveredValue73 == 0)) {
                                                java.lang.Double recoveredValue76 = java.lang.Double.valueOf((double)(recoveredValue75));
                                                return (java.lang.Object)(recoveredValue76);
                                             }
                                             java.lang.String recoveredValue77 = "";
                                             if (!(((java.lang.Object)(arg1)) != ((java.lang.Object)(recoveredValue77)))) {
                                                return (java.lang.Object)(null);
                                             }
                                             return (java.lang.Object)(arg1);
                                          } else {
                                             int recoveredValue78 = 1;
                                             double recoveredValue79 = recoveredValue63[0];
                                             double recoveredValue80 = recoveredValue79;
                                             if (!(recoveredValue78 == 0)) {
                                                java.lang.Double recoveredValue81 = java.lang.Double.valueOf((double)(recoveredValue80));
                                                return (java.lang.Object)(recoveredValue81);
                                             }
                                             java.lang.String recoveredValue82 = "";
                                             if (!(((java.lang.Object)(arg1)) != ((java.lang.Object)(recoveredValue82)))) {
                                                return (java.lang.Object)(null);
                                             }
                                             return (java.lang.Object)(arg1);
                                          }
                                       }
                                    } else {
                                       int recoveredValue83 = 1;
                                       long recoveredValue84 = recoveredValue28[0];
                                       long recoveredValue85 = recoveredValue84;
                                       if (!(recoveredValue83 == 0)) {
                                          java.lang.Long recoveredValue86 = java.lang.Long.valueOf((long)(recoveredValue85));
                                          return (java.lang.Object)(recoveredValue86);
                                       }
                                       double[] recoveredValue87 = new double[1];
                                       recoveredValue87[0] = recoveredValue17;
                                       double[] recoveredValue88 = recoveredValue87;
                                       java.lang.String recoveredValue89 = ((java.lang.Object)(arg1)).toString();
                                       boolean recoveredValue90 = com.spire.presentation.packages.sprssja.spr_u2339__u203B__uFEFF__u2014_((java.lang.String)(recoveredValue89), (double[])(recoveredValue88));
                                       if ((recoveredValue90 ? 1 : 0) == 0) {
                                          int recoveredValue91 = 0;
                                          double recoveredValue92 = recoveredValue88[0];
                                          double recoveredValue93 = recoveredValue92;
                                          if (!(recoveredValue91 == 0)) {
                                             java.lang.Double recoveredValue94 = java.lang.Double.valueOf((double)(recoveredValue93));
                                             return (java.lang.Object)(recoveredValue94);
                                          }
                                          java.lang.String recoveredValue95 = "";
                                          if (!(((java.lang.Object)(arg1)) != ((java.lang.Object)(recoveredValue95)))) {
                                             return (java.lang.Object)(null);
                                          }
                                          return (java.lang.Object)(arg1);
                                       } else {
                                          java.lang.String recoveredValue96 = ((java.lang.Object)(arg1)).toString();
                                          boolean recoveredValue97 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue96));
                                          if ((recoveredValue97 ? 1 : 0) != 0) {
                                             int recoveredValue98 = 0;
                                             double recoveredValue99 = recoveredValue88[0];
                                             double recoveredValue100 = recoveredValue99;
                                             if (!(recoveredValue98 == 0)) {
                                                java.lang.Double recoveredValue101 = java.lang.Double.valueOf((double)(recoveredValue100));
                                                return (java.lang.Object)(recoveredValue101);
                                             }
                                             java.lang.String recoveredValue102 = "";
                                             if (!(((java.lang.Object)(arg1)) != ((java.lang.Object)(recoveredValue102)))) {
                                                return (java.lang.Object)(null);
                                             }
                                             return (java.lang.Object)(arg1);
                                          } else {
                                             int recoveredValue103 = 1;
                                             double recoveredValue104 = recoveredValue88[0];
                                             double recoveredValue105 = recoveredValue104;
                                             if (!(recoveredValue103 == 0)) {
                                                java.lang.Double recoveredValue106 = java.lang.Double.valueOf((double)(recoveredValue105));
                                                return (java.lang.Object)(recoveredValue106);
                                             }
                                             java.lang.String recoveredValue107 = "";
                                             if (!(((java.lang.Object)(arg1)) != ((java.lang.Object)(recoveredValue107)))) {
                                                return (java.lang.Object)(null);
                                             }
                                             return (java.lang.Object)(arg1);
                                          }
                                       }
                                    }
                                 }
                              } else {
                                 java.lang.String recoveredValue108 = ((java.lang.Object)(arg1)).toString();
                                 boolean recoveredValue109 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue108));
                                 if ((recoveredValue109 ? 1 : 0) != 0) {
                                    int recoveredValue110 = 0;
                                    int recoveredValue111 = recoveredValue20[0];
                                    int recoveredValue112 = recoveredValue111;
                                    if (!(recoveredValue110 == 0)) {
                                       java.lang.Integer recoveredValue113 = java.lang.Integer.valueOf((int)(recoveredValue112));
                                       return (java.lang.Object)(recoveredValue113);
                                    }
                                    long[] recoveredValue114 = new long[1];
                                    recoveredValue114[0] = recoveredValue18;
                                    long[] recoveredValue115 = recoveredValue114;
                                    java.lang.String recoveredValue116 = ((java.lang.Object)(arg1)).toString();
                                    boolean recoveredValue117 = com.spire.presentation.packages.sprraja.spr_u222D__u215A_((java.lang.String)(recoveredValue116), (long[])(recoveredValue115));
                                    if ((recoveredValue117 ? 1 : 0) == 0) {
                                       int recoveredValue118 = 0;
                                       long recoveredValue119 = recoveredValue115[0];
                                       long recoveredValue120 = recoveredValue119;
                                       if (!(recoveredValue118 == 0)) {
                                          java.lang.Long recoveredValue121 = java.lang.Long.valueOf((long)(recoveredValue120));
                                          return (java.lang.Object)(recoveredValue121);
                                       }
                                       double[] recoveredValue122 = new double[1];
                                       recoveredValue122[0] = recoveredValue17;
                                       double[] recoveredValue123 = recoveredValue122;
                                       java.lang.String recoveredValue124 = ((java.lang.Object)(arg1)).toString();
                                       boolean recoveredValue125 = com.spire.presentation.packages.sprssja.spr_u2339__u203B__uFEFF__u2014_((java.lang.String)(recoveredValue124), (double[])(recoveredValue123));
                                       if ((recoveredValue125 ? 1 : 0) == 0) {
                                          int recoveredValue126 = 0;
                                          double recoveredValue127 = recoveredValue123[0];
                                          double recoveredValue128 = recoveredValue127;
                                          if (!(recoveredValue126 == 0)) {
                                             java.lang.Double recoveredValue129 = java.lang.Double.valueOf((double)(recoveredValue128));
                                             return (java.lang.Object)(recoveredValue129);
                                          }
                                          java.lang.String recoveredValue130 = "";
                                          if (!(((java.lang.Object)(arg1)) != ((java.lang.Object)(recoveredValue130)))) {
                                             return (java.lang.Object)(null);
                                          }
                                          return (java.lang.Object)(arg1);
                                       } else {
                                          java.lang.String recoveredValue131 = ((java.lang.Object)(arg1)).toString();
                                          boolean recoveredValue132 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue131));
                                          if ((recoveredValue132 ? 1 : 0) != 0) {
                                             int recoveredValue133 = 0;
                                             double recoveredValue134 = recoveredValue123[0];
                                             double recoveredValue135 = recoveredValue134;
                                             if (!(recoveredValue133 == 0)) {
                                                java.lang.Double recoveredValue136 = java.lang.Double.valueOf((double)(recoveredValue135));
                                                return (java.lang.Object)(recoveredValue136);
                                             }
                                             java.lang.String recoveredValue137 = "";
                                             if (!(((java.lang.Object)(arg1)) != ((java.lang.Object)(recoveredValue137)))) {
                                                return (java.lang.Object)(null);
                                             }
                                             return (java.lang.Object)(arg1);
                                          } else {
                                             int recoveredValue138 = 1;
                                             double recoveredValue139 = recoveredValue123[0];
                                             double recoveredValue140 = recoveredValue139;
                                             if (!(recoveredValue138 == 0)) {
                                                java.lang.Double recoveredValue141 = java.lang.Double.valueOf((double)(recoveredValue140));
                                                return (java.lang.Object)(recoveredValue141);
                                             }
                                             java.lang.String recoveredValue142 = "";
                                             if (!(((java.lang.Object)(arg1)) != ((java.lang.Object)(recoveredValue142)))) {
                                                return (java.lang.Object)(null);
                                             }
                                             return (java.lang.Object)(arg1);
                                          }
                                       }
                                    } else {
                                       java.lang.String recoveredValue143 = ((java.lang.Object)(arg1)).toString();
                                       boolean recoveredValue144 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue143));
                                       if ((recoveredValue144 ? 1 : 0) != 0) {
                                          int recoveredValue145 = 0;
                                          long recoveredValue146 = recoveredValue115[0];
                                          long recoveredValue147 = recoveredValue146;
                                          if (!(recoveredValue145 == 0)) {
                                             java.lang.Long recoveredValue148 = java.lang.Long.valueOf((long)(recoveredValue147));
                                             return (java.lang.Object)(recoveredValue148);
                                          }
                                          double[] recoveredValue149 = new double[1];
                                          recoveredValue149[0] = recoveredValue17;
                                          double[] recoveredValue150 = recoveredValue149;
                                          java.lang.String recoveredValue151 = ((java.lang.Object)(arg1)).toString();
                                          boolean recoveredValue152 = com.spire.presentation.packages.sprssja.spr_u2339__u203B__uFEFF__u2014_((java.lang.String)(recoveredValue151), (double[])(recoveredValue150));
                                          if ((recoveredValue152 ? 1 : 0) == 0) {
                                             int recoveredValue153 = 0;
                                             double recoveredValue154 = recoveredValue150[0];
                                             double recoveredValue155 = recoveredValue154;
                                             if (!(recoveredValue153 == 0)) {
                                                java.lang.Double recoveredValue156 = java.lang.Double.valueOf((double)(recoveredValue155));
                                                return (java.lang.Object)(recoveredValue156);
                                             }
                                             java.lang.String recoveredValue157 = "";
                                             if (!(((java.lang.Object)(arg1)) != ((java.lang.Object)(recoveredValue157)))) {
                                                return (java.lang.Object)(null);
                                             }
                                             return (java.lang.Object)(arg1);
                                          } else {
                                             java.lang.String recoveredValue158 = ((java.lang.Object)(arg1)).toString();
                                             boolean recoveredValue159 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue158));
                                             if ((recoveredValue159 ? 1 : 0) != 0) {
                                                int recoveredValue160 = 0;
                                                double recoveredValue161 = recoveredValue150[0];
                                                double recoveredValue162 = recoveredValue161;
                                                if (!(recoveredValue160 == 0)) {
                                                   java.lang.Double recoveredValue163 = java.lang.Double.valueOf((double)(recoveredValue162));
                                                   return (java.lang.Object)(recoveredValue163);
                                                }
                                                java.lang.String recoveredValue164 = "";
                                                if (!(((java.lang.Object)(arg1)) != ((java.lang.Object)(recoveredValue164)))) {
                                                   return (java.lang.Object)(null);
                                                }
                                                return (java.lang.Object)(arg1);
                                             } else {
                                                int recoveredValue165 = 1;
                                                double recoveredValue166 = recoveredValue150[0];
                                                double recoveredValue167 = recoveredValue166;
                                                if (!(recoveredValue165 == 0)) {
                                                   java.lang.Double recoveredValue168 = java.lang.Double.valueOf((double)(recoveredValue167));
                                                   return (java.lang.Object)(recoveredValue168);
                                                }
                                                java.lang.String recoveredValue169 = "";
                                                if (!(((java.lang.Object)(arg1)) != ((java.lang.Object)(recoveredValue169)))) {
                                                   return (java.lang.Object)(null);
                                                }
                                                return (java.lang.Object)(arg1);
                                             }
                                          }
                                       } else {
                                          int recoveredValue170 = 1;
                                          long recoveredValue171 = recoveredValue115[0];
                                          long recoveredValue172 = recoveredValue171;
                                          if (!(recoveredValue170 == 0)) {
                                             java.lang.Long recoveredValue173 = java.lang.Long.valueOf((long)(recoveredValue172));
                                             return (java.lang.Object)(recoveredValue173);
                                          }
                                          double[] recoveredValue174 = new double[1];
                                          recoveredValue174[0] = recoveredValue17;
                                          double[] recoveredValue175 = recoveredValue174;
                                          java.lang.String recoveredValue176 = ((java.lang.Object)(arg1)).toString();
                                          boolean recoveredValue177 = com.spire.presentation.packages.sprssja.spr_u2339__u203B__uFEFF__u2014_((java.lang.String)(recoveredValue176), (double[])(recoveredValue175));
                                          if ((recoveredValue177 ? 1 : 0) == 0) {
                                             int recoveredValue178 = 0;
                                             double recoveredValue179 = recoveredValue175[0];
                                             double recoveredValue180 = recoveredValue179;
                                             if (!(recoveredValue178 == 0)) {
                                                java.lang.Double recoveredValue181 = java.lang.Double.valueOf((double)(recoveredValue180));
                                                return (java.lang.Object)(recoveredValue181);
                                             }
                                             java.lang.String recoveredValue182 = "";
                                             if (!(((java.lang.Object)(arg1)) != ((java.lang.Object)(recoveredValue182)))) {
                                                return (java.lang.Object)(null);
                                             }
                                             return (java.lang.Object)(arg1);
                                          } else {
                                             java.lang.String recoveredValue183 = ((java.lang.Object)(arg1)).toString();
                                             boolean recoveredValue184 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue183));
                                             if ((recoveredValue184 ? 1 : 0) != 0) {
                                                int recoveredValue185 = 0;
                                                double recoveredValue186 = recoveredValue175[0];
                                                double recoveredValue187 = recoveredValue186;
                                                if (!(recoveredValue185 == 0)) {
                                                   java.lang.Double recoveredValue188 = java.lang.Double.valueOf((double)(recoveredValue187));
                                                   return (java.lang.Object)(recoveredValue188);
                                                }
                                                java.lang.String recoveredValue189 = "";
                                                if (!(((java.lang.Object)(arg1)) != ((java.lang.Object)(recoveredValue189)))) {
                                                   return (java.lang.Object)(null);
                                                }
                                                return (java.lang.Object)(arg1);
                                             } else {
                                                int recoveredValue190 = 1;
                                                double recoveredValue191 = recoveredValue175[0];
                                                double recoveredValue192 = recoveredValue191;
                                                if (!(recoveredValue190 == 0)) {
                                                   java.lang.Double recoveredValue193 = java.lang.Double.valueOf((double)(recoveredValue192));
                                                   return (java.lang.Object)(recoveredValue193);
                                                }
                                                java.lang.String recoveredValue194 = "";
                                                if (!(((java.lang.Object)(arg1)) != ((java.lang.Object)(recoveredValue194)))) {
                                                   return (java.lang.Object)(null);
                                                }
                                                return (java.lang.Object)(arg1);
                                             }
                                          }
                                       }
                                    }
                                 } else {
                                    int recoveredValue195 = 1;
                                    int recoveredValue196 = recoveredValue20[0];
                                    int recoveredValue197 = recoveredValue196;
                                    if (!(recoveredValue195 == 0)) {
                                       java.lang.Integer recoveredValue198 = java.lang.Integer.valueOf((int)(recoveredValue197));
                                       return (java.lang.Object)(recoveredValue198);
                                    }
                                    long[] recoveredValue199 = new long[1];
                                    recoveredValue199[0] = recoveredValue18;
                                    long[] recoveredValue200 = recoveredValue199;
                                    java.lang.String recoveredValue201 = ((java.lang.Object)(arg1)).toString();
                                    boolean recoveredValue202 = com.spire.presentation.packages.sprraja.spr_u222D__u215A_((java.lang.String)(recoveredValue201), (long[])(recoveredValue200));
                                    if ((recoveredValue202 ? 1 : 0) == 0) {
                                       int recoveredValue203 = 0;
                                       long recoveredValue204 = recoveredValue200[0];
                                       long recoveredValue205 = recoveredValue204;
                                       if (!(recoveredValue203 == 0)) {
                                          java.lang.Long recoveredValue206 = java.lang.Long.valueOf((long)(recoveredValue205));
                                          return (java.lang.Object)(recoveredValue206);
                                       }
                                       double[] recoveredValue207 = new double[1];
                                       recoveredValue207[0] = recoveredValue17;
                                       double[] recoveredValue208 = recoveredValue207;
                                       java.lang.String recoveredValue209 = ((java.lang.Object)(arg1)).toString();
                                       boolean recoveredValue210 = com.spire.presentation.packages.sprssja.spr_u2339__u203B__uFEFF__u2014_((java.lang.String)(recoveredValue209), (double[])(recoveredValue208));
                                       if ((recoveredValue210 ? 1 : 0) == 0) {
                                          int recoveredValue211 = 0;
                                          double recoveredValue212 = recoveredValue208[0];
                                          double recoveredValue213 = recoveredValue212;
                                          if (!(recoveredValue211 == 0)) {
                                             java.lang.Double recoveredValue214 = java.lang.Double.valueOf((double)(recoveredValue213));
                                             return (java.lang.Object)(recoveredValue214);
                                          }
                                          java.lang.String recoveredValue215 = "";
                                          if (!(((java.lang.Object)(arg1)) != ((java.lang.Object)(recoveredValue215)))) {
                                             return (java.lang.Object)(null);
                                          }
                                          return (java.lang.Object)(arg1);
                                       } else {
                                          java.lang.String recoveredValue216 = ((java.lang.Object)(arg1)).toString();
                                          boolean recoveredValue217 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue216));
                                          if ((recoveredValue217 ? 1 : 0) != 0) {
                                             int recoveredValue218 = 0;
                                             double recoveredValue219 = recoveredValue208[0];
                                             double recoveredValue220 = recoveredValue219;
                                             if (!(recoveredValue218 == 0)) {
                                                java.lang.Double recoveredValue221 = java.lang.Double.valueOf((double)(recoveredValue220));
                                                return (java.lang.Object)(recoveredValue221);
                                             }
                                             java.lang.String recoveredValue222 = "";
                                             if (!(((java.lang.Object)(arg1)) != ((java.lang.Object)(recoveredValue222)))) {
                                                return (java.lang.Object)(null);
                                             }
                                             return (java.lang.Object)(arg1);
                                          } else {
                                             int recoveredValue223 = 1;
                                             double recoveredValue224 = recoveredValue208[0];
                                             double recoveredValue225 = recoveredValue224;
                                             if (!(recoveredValue223 == 0)) {
                                                java.lang.Double recoveredValue226 = java.lang.Double.valueOf((double)(recoveredValue225));
                                                return (java.lang.Object)(recoveredValue226);
                                             }
                                             java.lang.String recoveredValue227 = "";
                                             if (!(((java.lang.Object)(arg1)) != ((java.lang.Object)(recoveredValue227)))) {
                                                return (java.lang.Object)(null);
                                             }
                                             return (java.lang.Object)(arg1);
                                          }
                                       }
                                    } else {
                                       java.lang.String recoveredValue228 = ((java.lang.Object)(arg1)).toString();
                                       boolean recoveredValue229 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue228));
                                       if ((recoveredValue229 ? 1 : 0) != 0) {
                                          int recoveredValue230 = 0;
                                          long recoveredValue231 = recoveredValue200[0];
                                          long recoveredValue232 = recoveredValue231;
                                          if (!(recoveredValue230 == 0)) {
                                             java.lang.Long recoveredValue233 = java.lang.Long.valueOf((long)(recoveredValue232));
                                             return (java.lang.Object)(recoveredValue233);
                                          }
                                          double[] recoveredValue234 = new double[1];
                                          recoveredValue234[0] = recoveredValue17;
                                          double[] recoveredValue235 = recoveredValue234;
                                          java.lang.String recoveredValue236 = ((java.lang.Object)(arg1)).toString();
                                          boolean recoveredValue237 = com.spire.presentation.packages.sprssja.spr_u2339__u203B__uFEFF__u2014_((java.lang.String)(recoveredValue236), (double[])(recoveredValue235));
                                          if ((recoveredValue237 ? 1 : 0) == 0) {
                                             int recoveredValue238 = 0;
                                             double recoveredValue239 = recoveredValue235[0];
                                             double recoveredValue240 = recoveredValue239;
                                             if (!(recoveredValue238 == 0)) {
                                                java.lang.Double recoveredValue241 = java.lang.Double.valueOf((double)(recoveredValue240));
                                                return (java.lang.Object)(recoveredValue241);
                                             }
                                             java.lang.String recoveredValue242 = "";
                                             if (!(((java.lang.Object)(arg1)) != ((java.lang.Object)(recoveredValue242)))) {
                                                return (java.lang.Object)(null);
                                             }
                                             return (java.lang.Object)(arg1);
                                          } else {
                                             java.lang.String recoveredValue243 = ((java.lang.Object)(arg1)).toString();
                                             boolean recoveredValue244 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue243));
                                             if ((recoveredValue244 ? 1 : 0) != 0) {
                                                int recoveredValue245 = 0;
                                                double recoveredValue246 = recoveredValue235[0];
                                                double recoveredValue247 = recoveredValue246;
                                                if (!(recoveredValue245 == 0)) {
                                                   java.lang.Double recoveredValue248 = java.lang.Double.valueOf((double)(recoveredValue247));
                                                   return (java.lang.Object)(recoveredValue248);
                                                }
                                                java.lang.String recoveredValue249 = "";
                                                if (!(((java.lang.Object)(arg1)) != ((java.lang.Object)(recoveredValue249)))) {
                                                   return (java.lang.Object)(null);
                                                }
                                                return (java.lang.Object)(arg1);
                                             } else {
                                                int recoveredValue250 = 1;
                                                double recoveredValue251 = recoveredValue235[0];
                                                double recoveredValue252 = recoveredValue251;
                                                if (!(recoveredValue250 == 0)) {
                                                   java.lang.Double recoveredValue253 = java.lang.Double.valueOf((double)(recoveredValue252));
                                                   return (java.lang.Object)(recoveredValue253);
                                                }
                                                java.lang.String recoveredValue254 = "";
                                                if (!(((java.lang.Object)(arg1)) != ((java.lang.Object)(recoveredValue254)))) {
                                                   return (java.lang.Object)(null);
                                                }
                                                return (java.lang.Object)(arg1);
                                             }
                                          }
                                       } else {
                                          int recoveredValue255 = 1;
                                          long recoveredValue256 = recoveredValue200[0];
                                          long recoveredValue257 = recoveredValue256;
                                          if (!(recoveredValue255 == 0)) {
                                             java.lang.Long recoveredValue258 = java.lang.Long.valueOf((long)(recoveredValue257));
                                             return (java.lang.Object)(recoveredValue258);
                                          }
                                          double[] recoveredValue259 = new double[1];
                                          recoveredValue259[0] = recoveredValue17;
                                          double[] recoveredValue260 = recoveredValue259;
                                          java.lang.String recoveredValue261 = ((java.lang.Object)(arg1)).toString();
                                          boolean recoveredValue262 = com.spire.presentation.packages.sprssja.spr_u2339__u203B__uFEFF__u2014_((java.lang.String)(recoveredValue261), (double[])(recoveredValue260));
                                          if ((recoveredValue262 ? 1 : 0) == 0) {
                                             int recoveredValue263 = 0;
                                             double recoveredValue264 = recoveredValue260[0];
                                             double recoveredValue265 = recoveredValue264;
                                             if (!(recoveredValue263 == 0)) {
                                                java.lang.Double recoveredValue266 = java.lang.Double.valueOf((double)(recoveredValue265));
                                                return (java.lang.Object)(recoveredValue266);
                                             }
                                             java.lang.String recoveredValue267 = "";
                                             if (!(((java.lang.Object)(arg1)) != ((java.lang.Object)(recoveredValue267)))) {
                                                return (java.lang.Object)(null);
                                             }
                                             return (java.lang.Object)(arg1);
                                          } else {
                                             java.lang.String recoveredValue268 = ((java.lang.Object)(arg1)).toString();
                                             boolean recoveredValue269 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue268));
                                             if ((recoveredValue269 ? 1 : 0) != 0) {
                                                int recoveredValue270 = 0;
                                                double recoveredValue271 = recoveredValue260[0];
                                                double recoveredValue272 = recoveredValue271;
                                                if (!(recoveredValue270 == 0)) {
                                                   java.lang.Double recoveredValue273 = java.lang.Double.valueOf((double)(recoveredValue272));
                                                   return (java.lang.Object)(recoveredValue273);
                                                }
                                                java.lang.String recoveredValue274 = "";
                                                if (!(((java.lang.Object)(arg1)) != ((java.lang.Object)(recoveredValue274)))) {
                                                   return (java.lang.Object)(null);
                                                }
                                                return (java.lang.Object)(arg1);
                                             } else {
                                                int recoveredValue275 = 1;
                                                double recoveredValue276 = recoveredValue260[0];
                                                double recoveredValue277 = recoveredValue276;
                                                if (!(recoveredValue275 == 0)) {
                                                   java.lang.Double recoveredValue278 = java.lang.Double.valueOf((double)(recoveredValue277));
                                                   return (java.lang.Object)(recoveredValue278);
                                                }
                                                java.lang.String recoveredValue279 = "";
                                                if (!(((java.lang.Object)(arg1)) != ((java.lang.Object)(recoveredValue279)))) {
                                                   return (java.lang.Object)(null);
                                                }
                                                return (java.lang.Object)(arg1);
                                             }
                                          }
                                       }
                                    }
                                 }
                              }
                           } else {
                              com.spire.presentation.packages.sprlln recoveredValue280 = com.spire.presentation.packages.sprlln.spr_u201D_;
                              if (!(((java.lang.Object)(arg0)) != ((java.lang.Object)(recoveredValue280)))) {
                                 int recoveredValue281 = 0;
                                 double recoveredValue282 = 0.0D;
                                 long recoveredValue283 = 0L;
                                 int[] recoveredValue284 = new int[1];
                                 recoveredValue284[0] = recoveredValue281;
                                 int[] recoveredValue285 = recoveredValue284;
                                 java.lang.String recoveredValue286 = ((java.lang.Object)(arg1)).toString();
                                 boolean recoveredValue287 = com.spire.presentation.packages.sprmija.spr_u258E__u215A_((java.lang.String)(recoveredValue286), (int[])(recoveredValue285));
                                 if ((recoveredValue287 ? 1 : 0) == 0) {
                                    int recoveredValue288 = 0;
                                    int recoveredValue289 = recoveredValue285[0];
                                    int recoveredValue290 = recoveredValue289;
                                    if (!(recoveredValue288 == 0)) {
                                       java.lang.Integer recoveredValue291 = java.lang.Integer.valueOf((int)(recoveredValue290));
                                       return (java.lang.Object)(recoveredValue291);
                                    }
                                    long[] recoveredValue292 = new long[1];
                                    recoveredValue292[0] = recoveredValue283;
                                    long[] recoveredValue293 = recoveredValue292;
                                    java.lang.String recoveredValue294 = ((java.lang.Object)(arg1)).toString();
                                    boolean recoveredValue295 = com.spire.presentation.packages.sprraja.spr_u222D__u215A_((java.lang.String)(recoveredValue294), (long[])(recoveredValue293));
                                    if ((recoveredValue295 ? 1 : 0) == 0) {
                                       int recoveredValue296 = 0;
                                       long recoveredValue297 = recoveredValue293[0];
                                       long recoveredValue298 = recoveredValue297;
                                       if (!(recoveredValue296 == 0)) {
                                          java.lang.Long recoveredValue299 = java.lang.Long.valueOf((long)(recoveredValue298));
                                          return (java.lang.Object)(recoveredValue299);
                                       }
                                       double[] recoveredValue300 = new double[1];
                                       recoveredValue300[0] = recoveredValue282;
                                       double[] recoveredValue301 = recoveredValue300;
                                       java.lang.String recoveredValue302 = ((java.lang.Object)(arg1)).toString();
                                       boolean recoveredValue303 = com.spire.presentation.packages.sprssja.spr_u2339__u203B__uFEFF__u2014_((java.lang.String)(recoveredValue302), (double[])(recoveredValue301));
                                       if ((recoveredValue303 ? 1 : 0) == 0) {
                                          int recoveredValue304 = 0;
                                          double recoveredValue305 = recoveredValue301[0];
                                          double recoveredValue306 = recoveredValue305;
                                          if (!(recoveredValue304 == 0)) {
                                             java.lang.Double recoveredValue307 = java.lang.Double.valueOf((double)(recoveredValue306));
                                             return (java.lang.Object)(recoveredValue307);
                                          }
                                          java.lang.String recoveredValue308 = "";
                                          if (!(((java.lang.Object)(arg1)) != ((java.lang.Object)(recoveredValue308)))) {
                                             return (java.lang.Object)(null);
                                          }
                                          return (java.lang.Object)(arg1);
                                       } else {
                                          java.lang.String recoveredValue309 = ((java.lang.Object)(arg1)).toString();
                                          boolean recoveredValue310 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue309));
                                          if ((recoveredValue310 ? 1 : 0) != 0) {
                                             int recoveredValue311 = 0;
                                             double recoveredValue312 = recoveredValue301[0];
                                             double recoveredValue313 = recoveredValue312;
                                             if (!(recoveredValue311 == 0)) {
                                                java.lang.Double recoveredValue314 = java.lang.Double.valueOf((double)(recoveredValue313));
                                                return (java.lang.Object)(recoveredValue314);
                                             }
                                             java.lang.String recoveredValue315 = "";
                                             if (!(((java.lang.Object)(arg1)) != ((java.lang.Object)(recoveredValue315)))) {
                                                return (java.lang.Object)(null);
                                             }
                                             return (java.lang.Object)(arg1);
                                          } else {
                                             int recoveredValue316 = 1;
                                             double recoveredValue317 = recoveredValue301[0];
                                             double recoveredValue318 = recoveredValue317;
                                             if (!(recoveredValue316 == 0)) {
                                                java.lang.Double recoveredValue319 = java.lang.Double.valueOf((double)(recoveredValue318));
                                                return (java.lang.Object)(recoveredValue319);
                                             }
                                             java.lang.String recoveredValue320 = "";
                                             if (!(((java.lang.Object)(arg1)) != ((java.lang.Object)(recoveredValue320)))) {
                                                return (java.lang.Object)(null);
                                             }
                                             return (java.lang.Object)(arg1);
                                          }
                                       }
                                    } else {
                                       java.lang.String recoveredValue321 = ((java.lang.Object)(arg1)).toString();
                                       boolean recoveredValue322 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue321));
                                       if ((recoveredValue322 ? 1 : 0) != 0) {
                                          int recoveredValue323 = 0;
                                          long recoveredValue324 = recoveredValue293[0];
                                          long recoveredValue325 = recoveredValue324;
                                          if (!(recoveredValue323 == 0)) {
                                             java.lang.Long recoveredValue326 = java.lang.Long.valueOf((long)(recoveredValue325));
                                             return (java.lang.Object)(recoveredValue326);
                                          }
                                          double[] recoveredValue327 = new double[1];
                                          recoveredValue327[0] = recoveredValue282;
                                          double[] recoveredValue328 = recoveredValue327;
                                          java.lang.String recoveredValue329 = ((java.lang.Object)(arg1)).toString();
                                          boolean recoveredValue330 = com.spire.presentation.packages.sprssja.spr_u2339__u203B__uFEFF__u2014_((java.lang.String)(recoveredValue329), (double[])(recoveredValue328));
                                          if ((recoveredValue330 ? 1 : 0) == 0) {
                                             int recoveredValue331 = 0;
                                             double recoveredValue332 = recoveredValue328[0];
                                             double recoveredValue333 = recoveredValue332;
                                             if (!(recoveredValue331 == 0)) {
                                                java.lang.Double recoveredValue334 = java.lang.Double.valueOf((double)(recoveredValue333));
                                                return (java.lang.Object)(recoveredValue334);
                                             }
                                             java.lang.String recoveredValue335 = "";
                                             if (!(((java.lang.Object)(arg1)) != ((java.lang.Object)(recoveredValue335)))) {
                                                return (java.lang.Object)(null);
                                             }
                                             return (java.lang.Object)(arg1);
                                          } else {
                                             java.lang.String recoveredValue336 = ((java.lang.Object)(arg1)).toString();
                                             boolean recoveredValue337 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue336));
                                             if ((recoveredValue337 ? 1 : 0) != 0) {
                                                int recoveredValue338 = 0;
                                                double recoveredValue339 = recoveredValue328[0];
                                                double recoveredValue340 = recoveredValue339;
                                                if (!(recoveredValue338 == 0)) {
                                                   java.lang.Double recoveredValue341 = java.lang.Double.valueOf((double)(recoveredValue340));
                                                   return (java.lang.Object)(recoveredValue341);
                                                }
                                                java.lang.String recoveredValue342 = "";
                                                if (!(((java.lang.Object)(arg1)) != ((java.lang.Object)(recoveredValue342)))) {
                                                   return (java.lang.Object)(null);
                                                }
                                                return (java.lang.Object)(arg1);
                                             } else {
                                                int recoveredValue343 = 1;
                                                double recoveredValue344 = recoveredValue328[0];
                                                double recoveredValue345 = recoveredValue344;
                                                if (!(recoveredValue343 == 0)) {
                                                   java.lang.Double recoveredValue346 = java.lang.Double.valueOf((double)(recoveredValue345));
                                                   return (java.lang.Object)(recoveredValue346);
                                                }
                                                java.lang.String recoveredValue347 = "";
                                                if (!(((java.lang.Object)(arg1)) != ((java.lang.Object)(recoveredValue347)))) {
                                                   return (java.lang.Object)(null);
                                                }
                                                return (java.lang.Object)(arg1);
                                             }
                                          }
                                       } else {
                                          int recoveredValue348 = 1;
                                          long recoveredValue349 = recoveredValue293[0];
                                          long recoveredValue350 = recoveredValue349;
                                          if (!(recoveredValue348 == 0)) {
                                             java.lang.Long recoveredValue351 = java.lang.Long.valueOf((long)(recoveredValue350));
                                             return (java.lang.Object)(recoveredValue351);
                                          }
                                          double[] recoveredValue352 = new double[1];
                                          recoveredValue352[0] = recoveredValue282;
                                          double[] recoveredValue353 = recoveredValue352;
                                          java.lang.String recoveredValue354 = ((java.lang.Object)(arg1)).toString();
                                          boolean recoveredValue355 = com.spire.presentation.packages.sprssja.spr_u2339__u203B__uFEFF__u2014_((java.lang.String)(recoveredValue354), (double[])(recoveredValue353));
                                          if ((recoveredValue355 ? 1 : 0) == 0) {
                                             int recoveredValue356 = 0;
                                             double recoveredValue357 = recoveredValue353[0];
                                             double recoveredValue358 = recoveredValue357;
                                             if (!(recoveredValue356 == 0)) {
                                                java.lang.Double recoveredValue359 = java.lang.Double.valueOf((double)(recoveredValue358));
                                                return (java.lang.Object)(recoveredValue359);
                                             }
                                             java.lang.String recoveredValue360 = "";
                                             if (!(((java.lang.Object)(arg1)) != ((java.lang.Object)(recoveredValue360)))) {
                                                return (java.lang.Object)(null);
                                             }
                                             return (java.lang.Object)(arg1);
                                          } else {
                                             java.lang.String recoveredValue361 = ((java.lang.Object)(arg1)).toString();
                                             boolean recoveredValue362 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue361));
                                             if ((recoveredValue362 ? 1 : 0) != 0) {
                                                int recoveredValue363 = 0;
                                                double recoveredValue364 = recoveredValue353[0];
                                                double recoveredValue365 = recoveredValue364;
                                                if (!(recoveredValue363 == 0)) {
                                                   java.lang.Double recoveredValue366 = java.lang.Double.valueOf((double)(recoveredValue365));
                                                   return (java.lang.Object)(recoveredValue366);
                                                }
                                                java.lang.String recoveredValue367 = "";
                                                if (!(((java.lang.Object)(arg1)) != ((java.lang.Object)(recoveredValue367)))) {
                                                   return (java.lang.Object)(null);
                                                }
                                                return (java.lang.Object)(arg1);
                                             } else {
                                                int recoveredValue368 = 1;
                                                double recoveredValue369 = recoveredValue353[0];
                                                double recoveredValue370 = recoveredValue369;
                                                if (!(recoveredValue368 == 0)) {
                                                   java.lang.Double recoveredValue371 = java.lang.Double.valueOf((double)(recoveredValue370));
                                                   return (java.lang.Object)(recoveredValue371);
                                                }
                                                java.lang.String recoveredValue372 = "";
                                                if (!(((java.lang.Object)(arg1)) != ((java.lang.Object)(recoveredValue372)))) {
                                                   return (java.lang.Object)(null);
                                                }
                                                return (java.lang.Object)(arg1);
                                             }
                                          }
                                       }
                                    }
                                 } else {
                                    java.lang.String recoveredValue373 = ((java.lang.Object)(arg1)).toString();
                                    boolean recoveredValue374 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue373));
                                    if ((recoveredValue374 ? 1 : 0) != 0) {
                                       int recoveredValue375 = 0;
                                       int recoveredValue376 = recoveredValue285[0];
                                       int recoveredValue377 = recoveredValue376;
                                       if (!(recoveredValue375 == 0)) {
                                          java.lang.Integer recoveredValue378 = java.lang.Integer.valueOf((int)(recoveredValue377));
                                          return (java.lang.Object)(recoveredValue378);
                                       }
                                       long[] recoveredValue379 = new long[1];
                                       recoveredValue379[0] = recoveredValue283;
                                       long[] recoveredValue380 = recoveredValue379;
                                       java.lang.String recoveredValue381 = ((java.lang.Object)(arg1)).toString();
                                       boolean recoveredValue382 = com.spire.presentation.packages.sprraja.spr_u222D__u215A_((java.lang.String)(recoveredValue381), (long[])(recoveredValue380));
                                       if ((recoveredValue382 ? 1 : 0) == 0) {
                                          int recoveredValue383 = 0;
                                          long recoveredValue384 = recoveredValue380[0];
                                          long recoveredValue385 = recoveredValue384;
                                          if (!(recoveredValue383 == 0)) {
                                             java.lang.Long recoveredValue386 = java.lang.Long.valueOf((long)(recoveredValue385));
                                             return (java.lang.Object)(recoveredValue386);
                                          }
                                          double[] recoveredValue387 = new double[1];
                                          recoveredValue387[0] = recoveredValue282;
                                          double[] recoveredValue388 = recoveredValue387;
                                          java.lang.String recoveredValue389 = ((java.lang.Object)(arg1)).toString();
                                          boolean recoveredValue390 = com.spire.presentation.packages.sprssja.spr_u2339__u203B__uFEFF__u2014_((java.lang.String)(recoveredValue389), (double[])(recoveredValue388));
                                          if ((recoveredValue390 ? 1 : 0) == 0) {
                                             int recoveredValue391 = 0;
                                             double recoveredValue392 = recoveredValue388[0];
                                             double recoveredValue393 = recoveredValue392;
                                             if (!(recoveredValue391 == 0)) {
                                                java.lang.Double recoveredValue394 = java.lang.Double.valueOf((double)(recoveredValue393));
                                                return (java.lang.Object)(recoveredValue394);
                                             }
                                             java.lang.String recoveredValue395 = "";
                                             if (!(((java.lang.Object)(arg1)) != ((java.lang.Object)(recoveredValue395)))) {
                                                return (java.lang.Object)(null);
                                             }
                                             return (java.lang.Object)(arg1);
                                          } else {
                                             java.lang.String recoveredValue396 = ((java.lang.Object)(arg1)).toString();
                                             boolean recoveredValue397 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue396));
                                             if ((recoveredValue397 ? 1 : 0) != 0) {
                                                int recoveredValue398 = 0;
                                                double recoveredValue399 = recoveredValue388[0];
                                                double recoveredValue400 = recoveredValue399;
                                                if (!(recoveredValue398 == 0)) {
                                                   java.lang.Double recoveredValue401 = java.lang.Double.valueOf((double)(recoveredValue400));
                                                   return (java.lang.Object)(recoveredValue401);
                                                }
                                                java.lang.String recoveredValue402 = "";
                                                if (!(((java.lang.Object)(arg1)) != ((java.lang.Object)(recoveredValue402)))) {
                                                   return (java.lang.Object)(null);
                                                }
                                                return (java.lang.Object)(arg1);
                                             } else {
                                                int recoveredValue403 = 1;
                                                double recoveredValue404 = recoveredValue388[0];
                                                double recoveredValue405 = recoveredValue404;
                                                if (!(recoveredValue403 == 0)) {
                                                   java.lang.Double recoveredValue406 = java.lang.Double.valueOf((double)(recoveredValue405));
                                                   return (java.lang.Object)(recoveredValue406);
                                                }
                                                java.lang.String recoveredValue407 = "";
                                                if (!(((java.lang.Object)(arg1)) != ((java.lang.Object)(recoveredValue407)))) {
                                                   return (java.lang.Object)(null);
                                                }
                                                return (java.lang.Object)(arg1);
                                             }
                                          }
                                       } else {
                                          java.lang.String recoveredValue408 = ((java.lang.Object)(arg1)).toString();
                                          boolean recoveredValue409 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue408));
                                          if ((recoveredValue409 ? 1 : 0) != 0) {
                                             int recoveredValue410 = 0;
                                             long recoveredValue411 = recoveredValue380[0];
                                             long recoveredValue412 = recoveredValue411;
                                             if (!(recoveredValue410 == 0)) {
                                                java.lang.Long recoveredValue413 = java.lang.Long.valueOf((long)(recoveredValue412));
                                                return (java.lang.Object)(recoveredValue413);
                                             }
                                             double[] recoveredValue414 = new double[1];
                                             recoveredValue414[0] = recoveredValue282;
                                             double[] recoveredValue415 = recoveredValue414;
                                             java.lang.String recoveredValue416 = ((java.lang.Object)(arg1)).toString();
                                             boolean recoveredValue417 = com.spire.presentation.packages.sprssja.spr_u2339__u203B__uFEFF__u2014_((java.lang.String)(recoveredValue416), (double[])(recoveredValue415));
                                             if ((recoveredValue417 ? 1 : 0) == 0) {
                                                int recoveredValue418 = 0;
                                                double recoveredValue419 = recoveredValue415[0];
                                                double recoveredValue420 = recoveredValue419;
                                                if (!(recoveredValue418 == 0)) {
                                                   java.lang.Double recoveredValue421 = java.lang.Double.valueOf((double)(recoveredValue420));
                                                   return (java.lang.Object)(recoveredValue421);
                                                }
                                                java.lang.String recoveredValue422 = "";
                                                if (!(((java.lang.Object)(arg1)) != ((java.lang.Object)(recoveredValue422)))) {
                                                   return (java.lang.Object)(null);
                                                }
                                                return (java.lang.Object)(arg1);
                                             } else {
                                                java.lang.String recoveredValue423 = ((java.lang.Object)(arg1)).toString();
                                                boolean recoveredValue424 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue423));
                                                if ((recoveredValue424 ? 1 : 0) != 0) {
                                                   int recoveredValue425 = 0;
                                                   double recoveredValue426 = recoveredValue415[0];
                                                   double recoveredValue427 = recoveredValue426;
                                                   if (!(recoveredValue425 == 0)) {
                                                      java.lang.Double recoveredValue428 = java.lang.Double.valueOf((double)(recoveredValue427));
                                                      return (java.lang.Object)(recoveredValue428);
                                                   }
                                                   java.lang.String recoveredValue429 = "";
                                                   if (!(((java.lang.Object)(arg1)) != ((java.lang.Object)(recoveredValue429)))) {
                                                      return (java.lang.Object)(null);
                                                   }
                                                   return (java.lang.Object)(arg1);
                                                } else {
                                                   int recoveredValue430 = 1;
                                                   double recoveredValue431 = recoveredValue415[0];
                                                   double recoveredValue432 = recoveredValue431;
                                                   if (!(recoveredValue430 == 0)) {
                                                      java.lang.Double recoveredValue433 = java.lang.Double.valueOf((double)(recoveredValue432));
                                                      return (java.lang.Object)(recoveredValue433);
                                                   }
                                                   java.lang.String recoveredValue434 = "";
                                                   if (!(((java.lang.Object)(arg1)) != ((java.lang.Object)(recoveredValue434)))) {
                                                      return (java.lang.Object)(null);
                                                   }
                                                   return (java.lang.Object)(arg1);
                                                }
                                             }
                                          } else {
                                             int recoveredValue435 = 1;
                                             long recoveredValue436 = recoveredValue380[0];
                                             long recoveredValue437 = recoveredValue436;
                                             if (!(recoveredValue435 == 0)) {
                                                java.lang.Long recoveredValue438 = java.lang.Long.valueOf((long)(recoveredValue437));
                                                return (java.lang.Object)(recoveredValue438);
                                             }
                                             double[] recoveredValue439 = new double[1];
                                             recoveredValue439[0] = recoveredValue282;
                                             double[] recoveredValue440 = recoveredValue439;
                                             java.lang.String recoveredValue441 = ((java.lang.Object)(arg1)).toString();
                                             boolean recoveredValue442 = com.spire.presentation.packages.sprssja.spr_u2339__u203B__uFEFF__u2014_((java.lang.String)(recoveredValue441), (double[])(recoveredValue440));
                                             if ((recoveredValue442 ? 1 : 0) == 0) {
                                                int recoveredValue443 = 0;
                                                double recoveredValue444 = recoveredValue440[0];
                                                double recoveredValue445 = recoveredValue444;
                                                if (!(recoveredValue443 == 0)) {
                                                   java.lang.Double recoveredValue446 = java.lang.Double.valueOf((double)(recoveredValue445));
                                                   return (java.lang.Object)(recoveredValue446);
                                                }
                                                java.lang.String recoveredValue447 = "";
                                                if (!(((java.lang.Object)(arg1)) != ((java.lang.Object)(recoveredValue447)))) {
                                                   return (java.lang.Object)(null);
                                                }
                                                return (java.lang.Object)(arg1);
                                             } else {
                                                java.lang.String recoveredValue448 = ((java.lang.Object)(arg1)).toString();
                                                boolean recoveredValue449 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue448));
                                                if ((recoveredValue449 ? 1 : 0) != 0) {
                                                   int recoveredValue450 = 0;
                                                   double recoveredValue451 = recoveredValue440[0];
                                                   double recoveredValue452 = recoveredValue451;
                                                   if (!(recoveredValue450 == 0)) {
                                                      java.lang.Double recoveredValue453 = java.lang.Double.valueOf((double)(recoveredValue452));
                                                      return (java.lang.Object)(recoveredValue453);
                                                   }
                                                   java.lang.String recoveredValue454 = "";
                                                   if (!(((java.lang.Object)(arg1)) != ((java.lang.Object)(recoveredValue454)))) {
                                                      return (java.lang.Object)(null);
                                                   }
                                                   return (java.lang.Object)(arg1);
                                                } else {
                                                   int recoveredValue455 = 1;
                                                   double recoveredValue456 = recoveredValue440[0];
                                                   double recoveredValue457 = recoveredValue456;
                                                   if (!(recoveredValue455 == 0)) {
                                                      java.lang.Double recoveredValue458 = java.lang.Double.valueOf((double)(recoveredValue457));
                                                      return (java.lang.Object)(recoveredValue458);
                                                   }
                                                   java.lang.String recoveredValue459 = "";
                                                   if (!(((java.lang.Object)(arg1)) != ((java.lang.Object)(recoveredValue459)))) {
                                                      return (java.lang.Object)(null);
                                                   }
                                                   return (java.lang.Object)(arg1);
                                                }
                                             }
                                          }
                                       }
                                    } else {
                                       int recoveredValue460 = 1;
                                       int recoveredValue461 = recoveredValue285[0];
                                       int recoveredValue462 = recoveredValue461;
                                       if (!(recoveredValue460 == 0)) {
                                          java.lang.Integer recoveredValue463 = java.lang.Integer.valueOf((int)(recoveredValue462));
                                          return (java.lang.Object)(recoveredValue463);
                                       }
                                       long[] recoveredValue464 = new long[1];
                                       recoveredValue464[0] = recoveredValue283;
                                       long[] recoveredValue465 = recoveredValue464;
                                       java.lang.String recoveredValue466 = ((java.lang.Object)(arg1)).toString();
                                       boolean recoveredValue467 = com.spire.presentation.packages.sprraja.spr_u222D__u215A_((java.lang.String)(recoveredValue466), (long[])(recoveredValue465));
                                       if ((recoveredValue467 ? 1 : 0) == 0) {
                                          int recoveredValue468 = 0;
                                          long recoveredValue469 = recoveredValue465[0];
                                          long recoveredValue470 = recoveredValue469;
                                          if (!(recoveredValue468 == 0)) {
                                             java.lang.Long recoveredValue471 = java.lang.Long.valueOf((long)(recoveredValue470));
                                             return (java.lang.Object)(recoveredValue471);
                                          }
                                          double[] recoveredValue472 = new double[1];
                                          recoveredValue472[0] = recoveredValue282;
                                          double[] recoveredValue473 = recoveredValue472;
                                          java.lang.String recoveredValue474 = ((java.lang.Object)(arg1)).toString();
                                          boolean recoveredValue475 = com.spire.presentation.packages.sprssja.spr_u2339__u203B__uFEFF__u2014_((java.lang.String)(recoveredValue474), (double[])(recoveredValue473));
                                          if ((recoveredValue475 ? 1 : 0) == 0) {
                                             int recoveredValue476 = 0;
                                             double recoveredValue477 = recoveredValue473[0];
                                             double recoveredValue478 = recoveredValue477;
                                             if (!(recoveredValue476 == 0)) {
                                                java.lang.Double recoveredValue479 = java.lang.Double.valueOf((double)(recoveredValue478));
                                                return (java.lang.Object)(recoveredValue479);
                                             }
                                             java.lang.String recoveredValue480 = "";
                                             if (!(((java.lang.Object)(arg1)) != ((java.lang.Object)(recoveredValue480)))) {
                                                return (java.lang.Object)(null);
                                             }
                                             return (java.lang.Object)(arg1);
                                          } else {
                                             java.lang.String recoveredValue481 = ((java.lang.Object)(arg1)).toString();
                                             boolean recoveredValue482 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue481));
                                             if ((recoveredValue482 ? 1 : 0) != 0) {
                                                int recoveredValue483 = 0;
                                                double recoveredValue484 = recoveredValue473[0];
                                                double recoveredValue485 = recoveredValue484;
                                                if (!(recoveredValue483 == 0)) {
                                                   java.lang.Double recoveredValue486 = java.lang.Double.valueOf((double)(recoveredValue485));
                                                   return (java.lang.Object)(recoveredValue486);
                                                }
                                                java.lang.String recoveredValue487 = "";
                                                if (!(((java.lang.Object)(arg1)) != ((java.lang.Object)(recoveredValue487)))) {
                                                   return (java.lang.Object)(null);
                                                }
                                                return (java.lang.Object)(arg1);
                                             } else {
                                                int recoveredValue488 = 1;
                                                double recoveredValue489 = recoveredValue473[0];
                                                double recoveredValue490 = recoveredValue489;
                                                if (!(recoveredValue488 == 0)) {
                                                   java.lang.Double recoveredValue491 = java.lang.Double.valueOf((double)(recoveredValue490));
                                                   return (java.lang.Object)(recoveredValue491);
                                                }
                                                java.lang.String recoveredValue492 = "";
                                                if (!(((java.lang.Object)(arg1)) != ((java.lang.Object)(recoveredValue492)))) {
                                                   return (java.lang.Object)(null);
                                                }
                                                return (java.lang.Object)(arg1);
                                             }
                                          }
                                       } else {
                                          java.lang.String recoveredValue493 = ((java.lang.Object)(arg1)).toString();
                                          boolean recoveredValue494 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue493));
                                          if ((recoveredValue494 ? 1 : 0) != 0) {
                                             int recoveredValue495 = 0;
                                             long recoveredValue496 = recoveredValue465[0];
                                             long recoveredValue497 = recoveredValue496;
                                             if (!(recoveredValue495 == 0)) {
                                                java.lang.Long recoveredValue498 = java.lang.Long.valueOf((long)(recoveredValue497));
                                                return (java.lang.Object)(recoveredValue498);
                                             }
                                             double[] recoveredValue499 = new double[1];
                                             recoveredValue499[0] = recoveredValue282;
                                             double[] recoveredValue500 = recoveredValue499;
                                             java.lang.String recoveredValue501 = ((java.lang.Object)(arg1)).toString();
                                             boolean recoveredValue502 = com.spire.presentation.packages.sprssja.spr_u2339__u203B__uFEFF__u2014_((java.lang.String)(recoveredValue501), (double[])(recoveredValue500));
                                             if ((recoveredValue502 ? 1 : 0) == 0) {
                                                int recoveredValue503 = 0;
                                                double recoveredValue504 = recoveredValue500[0];
                                                double recoveredValue505 = recoveredValue504;
                                                if (!(recoveredValue503 == 0)) {
                                                   java.lang.Double recoveredValue506 = java.lang.Double.valueOf((double)(recoveredValue505));
                                                   return (java.lang.Object)(recoveredValue506);
                                                }
                                                java.lang.String recoveredValue507 = "";
                                                if (!(((java.lang.Object)(arg1)) != ((java.lang.Object)(recoveredValue507)))) {
                                                   return (java.lang.Object)(null);
                                                }
                                                return (java.lang.Object)(arg1);
                                             } else {
                                                java.lang.String recoveredValue508 = ((java.lang.Object)(arg1)).toString();
                                                boolean recoveredValue509 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue508));
                                                if ((recoveredValue509 ? 1 : 0) != 0) {
                                                   int recoveredValue510 = 0;
                                                   double recoveredValue511 = recoveredValue500[0];
                                                   double recoveredValue512 = recoveredValue511;
                                                   if (!(recoveredValue510 == 0)) {
                                                      java.lang.Double recoveredValue513 = java.lang.Double.valueOf((double)(recoveredValue512));
                                                      return (java.lang.Object)(recoveredValue513);
                                                   }
                                                   java.lang.String recoveredValue514 = "";
                                                   if (!(((java.lang.Object)(arg1)) != ((java.lang.Object)(recoveredValue514)))) {
                                                      return (java.lang.Object)(null);
                                                   }
                                                   return (java.lang.Object)(arg1);
                                                } else {
                                                   int recoveredValue515 = 1;
                                                   double recoveredValue516 = recoveredValue500[0];
                                                   double recoveredValue517 = recoveredValue516;
                                                   if (!(recoveredValue515 == 0)) {
                                                      java.lang.Double recoveredValue518 = java.lang.Double.valueOf((double)(recoveredValue517));
                                                      return (java.lang.Object)(recoveredValue518);
                                                   }
                                                   java.lang.String recoveredValue519 = "";
                                                   if (!(((java.lang.Object)(arg1)) != ((java.lang.Object)(recoveredValue519)))) {
                                                      return (java.lang.Object)(null);
                                                   }
                                                   return (java.lang.Object)(arg1);
                                                }
                                             }
                                          } else {
                                             int recoveredValue520 = 1;
                                             long recoveredValue521 = recoveredValue465[0];
                                             long recoveredValue522 = recoveredValue521;
                                             if (!(recoveredValue520 == 0)) {
                                                java.lang.Long recoveredValue523 = java.lang.Long.valueOf((long)(recoveredValue522));
                                                return (java.lang.Object)(recoveredValue523);
                                             }
                                             double[] recoveredValue524 = new double[1];
                                             recoveredValue524[0] = recoveredValue282;
                                             double[] recoveredValue525 = recoveredValue524;
                                             java.lang.String recoveredValue526 = ((java.lang.Object)(arg1)).toString();
                                             boolean recoveredValue527 = com.spire.presentation.packages.sprssja.spr_u2339__u203B__uFEFF__u2014_((java.lang.String)(recoveredValue526), (double[])(recoveredValue525));
                                             if ((recoveredValue527 ? 1 : 0) == 0) {
                                                int recoveredValue528 = 0;
                                                double recoveredValue529 = recoveredValue525[0];
                                                double recoveredValue530 = recoveredValue529;
                                                if (!(recoveredValue528 == 0)) {
                                                   java.lang.Double recoveredValue531 = java.lang.Double.valueOf((double)(recoveredValue530));
                                                   return (java.lang.Object)(recoveredValue531);
                                                }
                                                java.lang.String recoveredValue532 = "";
                                                if (!(((java.lang.Object)(arg1)) != ((java.lang.Object)(recoveredValue532)))) {
                                                   return (java.lang.Object)(null);
                                                }
                                                return (java.lang.Object)(arg1);
                                             } else {
                                                java.lang.String recoveredValue533 = ((java.lang.Object)(arg1)).toString();
                                                boolean recoveredValue534 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue533));
                                                if ((recoveredValue534 ? 1 : 0) != 0) {
                                                   int recoveredValue535 = 0;
                                                   double recoveredValue536 = recoveredValue525[0];
                                                   double recoveredValue537 = recoveredValue536;
                                                   if (!(recoveredValue535 == 0)) {
                                                      java.lang.Double recoveredValue538 = java.lang.Double.valueOf((double)(recoveredValue537));
                                                      return (java.lang.Object)(recoveredValue538);
                                                   }
                                                   java.lang.String recoveredValue539 = "";
                                                   if (!(((java.lang.Object)(arg1)) != ((java.lang.Object)(recoveredValue539)))) {
                                                      return (java.lang.Object)(null);
                                                   }
                                                   return (java.lang.Object)(arg1);
                                                } else {
                                                   int recoveredValue540 = 1;
                                                   double recoveredValue541 = recoveredValue525[0];
                                                   double recoveredValue542 = recoveredValue541;
                                                   if (!(recoveredValue540 == 0)) {
                                                      java.lang.Double recoveredValue543 = java.lang.Double.valueOf((double)(recoveredValue542));
                                                      return (java.lang.Object)(recoveredValue543);
                                                   }
                                                   java.lang.String recoveredValue544 = "";
                                                   if (!(((java.lang.Object)(arg1)) != ((java.lang.Object)(recoveredValue544)))) {
                                                      return (java.lang.Object)(null);
                                                   }
                                                   return (java.lang.Object)(arg1);
                                                }
                                             }
                                          }
                                       }
                                    }
                                 }
                              }
                              com.spire.presentation.packages.sprlln recoveredValue545 = com.spire.presentation.packages.sprlln.spr_u00AE_;
                              if (((java.lang.Object)(arg0)) != ((java.lang.Object)(recoveredValue545))) {
                                 return (java.lang.Object)(null);
                              } else {
                                 java.lang.String recoveredValue546 = ((java.lang.Object)(arg1)).toString();
                                 boolean recoveredValue547 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue546));
                                 if (!((recoveredValue547 ? 1 : 0) != 0)) {
                                    com.spire.presentation.packages.sprgtja recoveredValue548 = com.spire.presentation.packages.sprpkja.spr_u2556__u2019_((java.lang.Object)(arg1));
                                    return (java.lang.Object)(recoveredValue548);
                                 }
                                 return (java.lang.Object)(null);
                              }
                           }
                        } else {
                           java.lang.String recoveredValue549 = ((java.lang.Object)(arg1)).toString();
                           boolean recoveredValue550 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue549));
                           if (!((recoveredValue550 ? 1 : 0) != 0)) {
                              boolean recoveredValue551 = com.spire.presentation.packages.sprpkja.spr_u253F__u2018_((java.lang.Object)(arg1));
                              java.lang.Boolean recoveredValue552 = java.lang.Boolean.valueOf((boolean)(recoveredValue551));
                              return (java.lang.Object)(recoveredValue552);
                           }
                           return (java.lang.Object)(null);
                        }
                     }
                  }
               }
            }
         }
      }
   }
}
