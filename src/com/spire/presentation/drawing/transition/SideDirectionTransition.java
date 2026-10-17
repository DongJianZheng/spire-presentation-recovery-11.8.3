package com.spire.presentation.drawing.transition;

import com.spire.presentation.packages.sprhfr;
import com.spire.presentation.packages.sprhzq;
import com.spire.presentation.packages.sprnxy;
import com.spire.presentation.packages.sprusca;
import java.lang.reflect.InvocationTargetException;

public class SideDirectionTransition extends Transition {
   private static final sprusca spr_u201D_;
   private TransitionSideDirectionType spr_u2031_ = TransitionSideDirectionType.LEFT;

   public void setDirection(TransitionSideDirectionType transitionsidedirectiontype) {
      this.spr_u2031_ = transitionsidedirectiontype;
   }

   public TransitionSideDirectionType getDirection() {
      return this.spr_u2031_;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public SideDirectionTransition(TransitionType transitiontype) {
      super(transitiontype);
      switch (sprhzq.spr_u2031_[transitiontype.ordinal()]) {
         case 1:
         case 2:
         case 3:
         case 4:
         case 5:
         case 6:

            super.spr_u201D_ = "http://schemas.microsoft.com/office/powerpoint/2010/main";
            return;
         default:
            super.spr_u201D_ = sprnxy.spr_u201D_;
      }
   }

   @Override
   public void spr_u2504__u2538_(com.spire.presentation.packages.sprhfr arg0) {
      java.lang.String recoveredValue0 = "dir";
      java.lang.String recoveredValue1 = "";
      java.lang.String recoveredValue2 = "l";
      java.lang.String recoveredValue3 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u258A__u253B_((java.lang.String)(recoveredValue0), (java.lang.String)(recoveredValue1), (java.lang.String)(recoveredValue2));
      java.lang.String recoveredValue4 = recoveredValue3;
      com.spire.presentation.packages.sprusca recoveredValue5 = com.spire.presentation.drawing.transition.SideDirectionTransition.spr_u201D_;
      int recoveredValue6 = ((com.spire.presentation.packages.sprusca)(recoveredValue5)).spr_u2327__u2157_((java.lang.String)(recoveredValue4));
      switch (recoveredValue6) {
         case 0: {
         com.spire.presentation.drawing.transition.SideDirectionTransition recoveredValue7 = (com.spire.presentation.drawing.transition.SideDirectionTransition)(this);
         looprecoveredValue8: while (true) {
            if (0 != 0) {
               com.spire.presentation.drawing.transition.SideDirectionTransition recoveredValue9 = (com.spire.presentation.drawing.transition.SideDirectionTransition)(recoveredValue7);
               recoveredValue7 = recoveredValue9;
               continue looprecoveredValue8;
            } else {
               com.spire.presentation.drawing.transition.TransitionSideDirectionType recoveredValue10 = com.spire.presentation.drawing.transition.TransitionSideDirectionType.LEFT;
               ((com.spire.presentation.drawing.transition.SideDirectionTransition)(recoveredValue7)).spr_u2031_ = recoveredValue10;
               com.spire.presentation.drawing.transition.TransitionType recoveredValue11 = ((com.spire.presentation.drawing.transition.Transition)(recoveredValue7)).spr_u2031_;
               com.spire.presentation.drawing.transition.TransitionType recoveredValue12 = com.spire.presentation.drawing.transition.TransitionType.CUBE;
               if (((java.lang.Object)(recoveredValue11)) != ((java.lang.Object)(recoveredValue12))) {
                  return;
               } else {
                  java.lang.String recoveredValue13 = "isInverted";
                  java.lang.String recoveredValue14 = "";
                  java.lang.String recoveredValue15 = "0";
                  java.lang.String recoveredValue16 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u258A__u253B_((java.lang.String)(recoveredValue13), (java.lang.String)(recoveredValue14), (java.lang.String)(recoveredValue15));
                  java.lang.String recoveredValue17 = recoveredValue16;
                  java.lang.String recoveredValue18 = "isContent";
                  java.lang.String recoveredValue19 = "";
                  java.lang.String recoveredValue20 = "0";
                  java.lang.String recoveredValue21 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u258A__u253B_((java.lang.String)(recoveredValue18), (java.lang.String)(recoveredValue19), (java.lang.String)(recoveredValue20));
                  java.lang.String recoveredValue22 = recoveredValue21;
                  java.lang.String recoveredValue23 = "1";
                  boolean recoveredValue24 = ((java.lang.String)(recoveredValue23)).equals((java.lang.Object)(recoveredValue17));
                  if ((recoveredValue24 ? 1 : 0) == 0) {
                     java.lang.String recoveredValue25 = "1";
                     boolean recoveredValue26 = ((java.lang.String)(recoveredValue25)).equals((java.lang.Object)(recoveredValue17));
                     if (!((recoveredValue26 ? 1 : 0) == 0)) {
                        com.spire.presentation.drawing.transition.TransitionType recoveredValue27 = com.spire.presentation.drawing.transition.TransitionType.BOX;
                        ((com.spire.presentation.drawing.transition.Transition)(this)).spr_u2031_ = recoveredValue27;
                        return;
                     }
                     java.lang.String recoveredValue28 = "1";
                     boolean recoveredValue29 = ((java.lang.String)(recoveredValue28)).equals((java.lang.Object)(recoveredValue22));
                     if ((recoveredValue29 ? 1 : 0) == 0) {
                        return;
                     } else {
                        com.spire.presentation.drawing.transition.TransitionType recoveredValue30 = com.spire.presentation.drawing.transition.TransitionType.ROTATE;
                        ((com.spire.presentation.drawing.transition.Transition)(this)).spr_u2031_ = recoveredValue30;
                        return;
                     }
                  } else {
                     java.lang.String recoveredValue31 = "1";
                     boolean recoveredValue32 = ((java.lang.String)(recoveredValue31)).equals((java.lang.Object)(recoveredValue22));
                     if (!((recoveredValue32 ? 1 : 0) == 0)) {
                        com.spire.presentation.drawing.transition.TransitionType recoveredValue33 = com.spire.presentation.drawing.transition.TransitionType.ORBIT;
                        ((com.spire.presentation.drawing.transition.Transition)(this)).spr_u2031_ = recoveredValue33;
                        return;
                     }
                     java.lang.String recoveredValue34 = "1";
                     boolean recoveredValue35 = ((java.lang.String)(recoveredValue34)).equals((java.lang.Object)(recoveredValue17));
                     if (!((recoveredValue35 ? 1 : 0) == 0)) {
                        com.spire.presentation.drawing.transition.TransitionType recoveredValue36 = com.spire.presentation.drawing.transition.TransitionType.BOX;
                        ((com.spire.presentation.drawing.transition.Transition)(this)).spr_u2031_ = recoveredValue36;
                        return;
                     }
                     java.lang.String recoveredValue37 = "1";
                     boolean recoveredValue38 = ((java.lang.String)(recoveredValue37)).equals((java.lang.Object)(recoveredValue22));
                     if ((recoveredValue38 ? 1 : 0) == 0) {
                        return;
                     } else {
                        com.spire.presentation.drawing.transition.TransitionType recoveredValue39 = com.spire.presentation.drawing.transition.TransitionType.ROTATE;
                        ((com.spire.presentation.drawing.transition.Transition)(this)).spr_u2031_ = recoveredValue39;
                        return;
                     }
                  }
               }
            }
         }
         }
         case 1: {
         com.spire.presentation.drawing.transition.TransitionSideDirectionType recoveredValue40 = com.spire.presentation.drawing.transition.TransitionSideDirectionType.RIGHT;
         ((com.spire.presentation.drawing.transition.SideDirectionTransition)(this)).spr_u2031_ = recoveredValue40;
         com.spire.presentation.drawing.transition.TransitionType recoveredValue41 = ((com.spire.presentation.drawing.transition.Transition)(this)).spr_u2031_;
         com.spire.presentation.drawing.transition.TransitionType recoveredValue42 = com.spire.presentation.drawing.transition.TransitionType.CUBE;
         if (((java.lang.Object)(recoveredValue41)) != ((java.lang.Object)(recoveredValue42))) {
            return;
         } else {
            java.lang.String recoveredValue43 = "isInverted";
            java.lang.String recoveredValue44 = "";
            java.lang.String recoveredValue45 = "0";
            java.lang.String recoveredValue46 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u258A__u253B_((java.lang.String)(recoveredValue43), (java.lang.String)(recoveredValue44), (java.lang.String)(recoveredValue45));
            java.lang.String recoveredValue47 = recoveredValue46;
            java.lang.String recoveredValue48 = "isContent";
            java.lang.String recoveredValue49 = "";
            java.lang.String recoveredValue50 = "0";
            java.lang.String recoveredValue51 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u258A__u253B_((java.lang.String)(recoveredValue48), (java.lang.String)(recoveredValue49), (java.lang.String)(recoveredValue50));
            java.lang.String recoveredValue52 = recoveredValue51;
            java.lang.String recoveredValue53 = "1";
            boolean recoveredValue54 = ((java.lang.String)(recoveredValue53)).equals((java.lang.Object)(recoveredValue47));
            if ((recoveredValue54 ? 1 : 0) == 0) {
               java.lang.String recoveredValue55 = "1";
               boolean recoveredValue56 = ((java.lang.String)(recoveredValue55)).equals((java.lang.Object)(recoveredValue47));
               if (!((recoveredValue56 ? 1 : 0) == 0)) {
                  com.spire.presentation.drawing.transition.TransitionType recoveredValue57 = com.spire.presentation.drawing.transition.TransitionType.BOX;
                  ((com.spire.presentation.drawing.transition.Transition)(this)).spr_u2031_ = recoveredValue57;
                  return;
               }
               java.lang.String recoveredValue58 = "1";
               boolean recoveredValue59 = ((java.lang.String)(recoveredValue58)).equals((java.lang.Object)(recoveredValue52));
               if ((recoveredValue59 ? 1 : 0) == 0) {
                  return;
               } else {
                  com.spire.presentation.drawing.transition.TransitionType recoveredValue60 = com.spire.presentation.drawing.transition.TransitionType.ROTATE;
                  ((com.spire.presentation.drawing.transition.Transition)(this)).spr_u2031_ = recoveredValue60;
                  return;
               }
            } else {
               java.lang.String recoveredValue61 = "1";
               boolean recoveredValue62 = ((java.lang.String)(recoveredValue61)).equals((java.lang.Object)(recoveredValue52));
               if (!((recoveredValue62 ? 1 : 0) == 0)) {
                  com.spire.presentation.drawing.transition.TransitionType recoveredValue63 = com.spire.presentation.drawing.transition.TransitionType.ORBIT;
                  ((com.spire.presentation.drawing.transition.Transition)(this)).spr_u2031_ = recoveredValue63;
                  return;
               }
               java.lang.String recoveredValue64 = "1";
               boolean recoveredValue65 = ((java.lang.String)(recoveredValue64)).equals((java.lang.Object)(recoveredValue47));
               if (!((recoveredValue65 ? 1 : 0) == 0)) {
                  com.spire.presentation.drawing.transition.TransitionType recoveredValue66 = com.spire.presentation.drawing.transition.TransitionType.BOX;
                  ((com.spire.presentation.drawing.transition.Transition)(this)).spr_u2031_ = recoveredValue66;
                  return;
               }
               java.lang.String recoveredValue67 = "1";
               boolean recoveredValue68 = ((java.lang.String)(recoveredValue67)).equals((java.lang.Object)(recoveredValue52));
               if ((recoveredValue68 ? 1 : 0) == 0) {
                  return;
               } else {
                  com.spire.presentation.drawing.transition.TransitionType recoveredValue69 = com.spire.presentation.drawing.transition.TransitionType.ROTATE;
                  ((com.spire.presentation.drawing.transition.Transition)(this)).spr_u2031_ = recoveredValue69;
                  return;
               }
            }
         }
         }
         case 2: {
         com.spire.presentation.drawing.transition.TransitionSideDirectionType recoveredValue70 = com.spire.presentation.drawing.transition.TransitionSideDirectionType.UP;
         ((com.spire.presentation.drawing.transition.SideDirectionTransition)(this)).spr_u2031_ = recoveredValue70;
         com.spire.presentation.drawing.transition.TransitionType recoveredValue71 = ((com.spire.presentation.drawing.transition.Transition)(this)).spr_u2031_;
         com.spire.presentation.drawing.transition.TransitionType recoveredValue72 = com.spire.presentation.drawing.transition.TransitionType.CUBE;
         if (((java.lang.Object)(recoveredValue71)) != ((java.lang.Object)(recoveredValue72))) {
            return;
         } else {
            java.lang.String recoveredValue73 = "isInverted";
            java.lang.String recoveredValue74 = "";
            java.lang.String recoveredValue75 = "0";
            java.lang.String recoveredValue76 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u258A__u253B_((java.lang.String)(recoveredValue73), (java.lang.String)(recoveredValue74), (java.lang.String)(recoveredValue75));
            java.lang.String recoveredValue77 = recoveredValue76;
            java.lang.String recoveredValue78 = "isContent";
            java.lang.String recoveredValue79 = "";
            java.lang.String recoveredValue80 = "0";
            java.lang.String recoveredValue81 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u258A__u253B_((java.lang.String)(recoveredValue78), (java.lang.String)(recoveredValue79), (java.lang.String)(recoveredValue80));
            java.lang.String recoveredValue82 = recoveredValue81;
            java.lang.String recoveredValue83 = "1";
            boolean recoveredValue84 = ((java.lang.String)(recoveredValue83)).equals((java.lang.Object)(recoveredValue77));
            if ((recoveredValue84 ? 1 : 0) == 0) {
               java.lang.String recoveredValue85 = "1";
               boolean recoveredValue86 = ((java.lang.String)(recoveredValue85)).equals((java.lang.Object)(recoveredValue77));
               if (!((recoveredValue86 ? 1 : 0) == 0)) {
                  com.spire.presentation.drawing.transition.TransitionType recoveredValue87 = com.spire.presentation.drawing.transition.TransitionType.BOX;
                  ((com.spire.presentation.drawing.transition.Transition)(this)).spr_u2031_ = recoveredValue87;
                  return;
               }
               java.lang.String recoveredValue88 = "1";
               boolean recoveredValue89 = ((java.lang.String)(recoveredValue88)).equals((java.lang.Object)(recoveredValue82));
               if ((recoveredValue89 ? 1 : 0) == 0) {
                  return;
               } else {
                  com.spire.presentation.drawing.transition.TransitionType recoveredValue90 = com.spire.presentation.drawing.transition.TransitionType.ROTATE;
                  ((com.spire.presentation.drawing.transition.Transition)(this)).spr_u2031_ = recoveredValue90;
                  return;
               }
            } else {
               java.lang.String recoveredValue91 = "1";
               boolean recoveredValue92 = ((java.lang.String)(recoveredValue91)).equals((java.lang.Object)(recoveredValue82));
               if (!((recoveredValue92 ? 1 : 0) == 0)) {
                  com.spire.presentation.drawing.transition.TransitionType recoveredValue93 = com.spire.presentation.drawing.transition.TransitionType.ORBIT;
                  ((com.spire.presentation.drawing.transition.Transition)(this)).spr_u2031_ = recoveredValue93;
                  return;
               }
               java.lang.String recoveredValue94 = "1";
               boolean recoveredValue95 = ((java.lang.String)(recoveredValue94)).equals((java.lang.Object)(recoveredValue77));
               if (!((recoveredValue95 ? 1 : 0) == 0)) {
                  com.spire.presentation.drawing.transition.TransitionType recoveredValue96 = com.spire.presentation.drawing.transition.TransitionType.BOX;
                  ((com.spire.presentation.drawing.transition.Transition)(this)).spr_u2031_ = recoveredValue96;
                  return;
               }
               java.lang.String recoveredValue97 = "1";
               boolean recoveredValue98 = ((java.lang.String)(recoveredValue97)).equals((java.lang.Object)(recoveredValue82));
               if ((recoveredValue98 ? 1 : 0) == 0) {
                  return;
               } else {
                  com.spire.presentation.drawing.transition.TransitionType recoveredValue99 = com.spire.presentation.drawing.transition.TransitionType.ROTATE;
                  ((com.spire.presentation.drawing.transition.Transition)(this)).spr_u2031_ = recoveredValue99;
                  return;
               }
            }
         }
         }
         case 3: {
         com.spire.presentation.drawing.transition.TransitionSideDirectionType recoveredValue100 = com.spire.presentation.drawing.transition.TransitionSideDirectionType.DOWN;
         ((com.spire.presentation.drawing.transition.SideDirectionTransition)(this)).spr_u2031_ = recoveredValue100;
         com.spire.presentation.drawing.transition.TransitionType recoveredValue101 = ((com.spire.presentation.drawing.transition.Transition)(this)).spr_u2031_;
         com.spire.presentation.drawing.transition.TransitionType recoveredValue102 = com.spire.presentation.drawing.transition.TransitionType.CUBE;
         if (((java.lang.Object)(recoveredValue101)) != ((java.lang.Object)(recoveredValue102))) {
            return;
         } else {
            java.lang.String recoveredValue103 = "isInverted";
            java.lang.String recoveredValue104 = "";
            java.lang.String recoveredValue105 = "0";
            java.lang.String recoveredValue106 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u258A__u253B_((java.lang.String)(recoveredValue103), (java.lang.String)(recoveredValue104), (java.lang.String)(recoveredValue105));
            java.lang.String recoveredValue107 = recoveredValue106;
            java.lang.String recoveredValue108 = "isContent";
            java.lang.String recoveredValue109 = "";
            java.lang.String recoveredValue110 = "0";
            java.lang.String recoveredValue111 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u258A__u253B_((java.lang.String)(recoveredValue108), (java.lang.String)(recoveredValue109), (java.lang.String)(recoveredValue110));
            java.lang.String recoveredValue112 = recoveredValue111;
            java.lang.String recoveredValue113 = "1";
            boolean recoveredValue114 = ((java.lang.String)(recoveredValue113)).equals((java.lang.Object)(recoveredValue107));
            if ((recoveredValue114 ? 1 : 0) == 0) {
               java.lang.String recoveredValue115 = "1";
               boolean recoveredValue116 = ((java.lang.String)(recoveredValue115)).equals((java.lang.Object)(recoveredValue107));
               if (!((recoveredValue116 ? 1 : 0) == 0)) {
                  com.spire.presentation.drawing.transition.TransitionType recoveredValue117 = com.spire.presentation.drawing.transition.TransitionType.BOX;
                  ((com.spire.presentation.drawing.transition.Transition)(this)).spr_u2031_ = recoveredValue117;
                  return;
               }
               java.lang.String recoveredValue118 = "1";
               boolean recoveredValue119 = ((java.lang.String)(recoveredValue118)).equals((java.lang.Object)(recoveredValue112));
               if ((recoveredValue119 ? 1 : 0) == 0) {
                  return;
               } else {
                  com.spire.presentation.drawing.transition.TransitionType recoveredValue120 = com.spire.presentation.drawing.transition.TransitionType.ROTATE;
                  ((com.spire.presentation.drawing.transition.Transition)(this)).spr_u2031_ = recoveredValue120;
                  return;
               }
            } else {
               java.lang.String recoveredValue121 = "1";
               boolean recoveredValue122 = ((java.lang.String)(recoveredValue121)).equals((java.lang.Object)(recoveredValue112));
               if (!((recoveredValue122 ? 1 : 0) == 0)) {
                  com.spire.presentation.drawing.transition.TransitionType recoveredValue123 = com.spire.presentation.drawing.transition.TransitionType.ORBIT;
                  ((com.spire.presentation.drawing.transition.Transition)(this)).spr_u2031_ = recoveredValue123;
                  return;
               }
               java.lang.String recoveredValue124 = "1";
               boolean recoveredValue125 = ((java.lang.String)(recoveredValue124)).equals((java.lang.Object)(recoveredValue107));
               if (!((recoveredValue125 ? 1 : 0) == 0)) {
                  com.spire.presentation.drawing.transition.TransitionType recoveredValue126 = com.spire.presentation.drawing.transition.TransitionType.BOX;
                  ((com.spire.presentation.drawing.transition.Transition)(this)).spr_u2031_ = recoveredValue126;
                  return;
               }
               java.lang.String recoveredValue127 = "1";
               boolean recoveredValue128 = ((java.lang.String)(recoveredValue127)).equals((java.lang.Object)(recoveredValue112));
               if ((recoveredValue128 ? 1 : 0) == 0) {
                  return;
               } else {
                  com.spire.presentation.drawing.transition.TransitionType recoveredValue129 = com.spire.presentation.drawing.transition.TransitionType.ROTATE;
                  ((com.spire.presentation.drawing.transition.Transition)(this)).spr_u2031_ = recoveredValue129;
                  return;
               }
            }
         }
         }
         default: {
         com.spire.presentation.drawing.transition.TransitionType recoveredValue130 = ((com.spire.presentation.drawing.transition.Transition)(this)).spr_u2031_;
         com.spire.presentation.drawing.transition.TransitionType recoveredValue131 = com.spire.presentation.drawing.transition.TransitionType.CUBE;
         if (((java.lang.Object)(recoveredValue130)) != ((java.lang.Object)(recoveredValue131))) {
            return;
         } else {
            java.lang.String recoveredValue132 = "isInverted";
            java.lang.String recoveredValue133 = "";
            java.lang.String recoveredValue134 = "0";
            java.lang.String recoveredValue135 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u258A__u253B_((java.lang.String)(recoveredValue132), (java.lang.String)(recoveredValue133), (java.lang.String)(recoveredValue134));
            java.lang.String recoveredValue136 = recoveredValue135;
            java.lang.String recoveredValue137 = "isContent";
            java.lang.String recoveredValue138 = "";
            java.lang.String recoveredValue139 = "0";
            java.lang.String recoveredValue140 = ((com.spire.presentation.packages.sprhfr)(arg0)).spr_u258A__u253B_((java.lang.String)(recoveredValue137), (java.lang.String)(recoveredValue138), (java.lang.String)(recoveredValue139));
            java.lang.String recoveredValue141 = recoveredValue140;
            java.lang.String recoveredValue142 = "1";
            boolean recoveredValue143 = ((java.lang.String)(recoveredValue142)).equals((java.lang.Object)(recoveredValue136));
            if ((recoveredValue143 ? 1 : 0) == 0) {
               java.lang.String recoveredValue144 = "1";
               boolean recoveredValue145 = ((java.lang.String)(recoveredValue144)).equals((java.lang.Object)(recoveredValue136));
               if (!((recoveredValue145 ? 1 : 0) == 0)) {
                  com.spire.presentation.drawing.transition.TransitionType recoveredValue146 = com.spire.presentation.drawing.transition.TransitionType.BOX;
                  ((com.spire.presentation.drawing.transition.Transition)(this)).spr_u2031_ = recoveredValue146;
                  return;
               }
               java.lang.String recoveredValue147 = "1";
               boolean recoveredValue148 = ((java.lang.String)(recoveredValue147)).equals((java.lang.Object)(recoveredValue141));
               if ((recoveredValue148 ? 1 : 0) == 0) {
                  return;
               } else {
                  com.spire.presentation.drawing.transition.TransitionType recoveredValue149 = com.spire.presentation.drawing.transition.TransitionType.ROTATE;
                  ((com.spire.presentation.drawing.transition.Transition)(this)).spr_u2031_ = recoveredValue149;
                  return;
               }
            } else {
               java.lang.String recoveredValue150 = "1";
               boolean recoveredValue151 = ((java.lang.String)(recoveredValue150)).equals((java.lang.Object)(recoveredValue141));
               if (!((recoveredValue151 ? 1 : 0) == 0)) {
                  com.spire.presentation.drawing.transition.TransitionType recoveredValue152 = com.spire.presentation.drawing.transition.TransitionType.ORBIT;
                  ((com.spire.presentation.drawing.transition.Transition)(this)).spr_u2031_ = recoveredValue152;
                  return;
               }
               java.lang.String recoveredValue153 = "1";
               boolean recoveredValue154 = ((java.lang.String)(recoveredValue153)).equals((java.lang.Object)(recoveredValue136));
               if (!((recoveredValue154 ? 1 : 0) == 0)) {
                  com.spire.presentation.drawing.transition.TransitionType recoveredValue155 = com.spire.presentation.drawing.transition.TransitionType.BOX;
                  ((com.spire.presentation.drawing.transition.Transition)(this)).spr_u2031_ = recoveredValue155;
                  return;
               }
               java.lang.String recoveredValue156 = "1";
               boolean recoveredValue157 = ((java.lang.String)(recoveredValue156)).equals((java.lang.Object)(recoveredValue141));
               if ((recoveredValue157 ? 1 : 0) == 0) {
                  return;
               } else {
                  com.spire.presentation.drawing.transition.TransitionType recoveredValue158 = com.spire.presentation.drawing.transition.TransitionType.ROTATE;
                  ((com.spire.presentation.drawing.transition.Transition)(this)).spr_u2031_ = recoveredValue158;
                  return;
               }
            }
         }
         }
      }
   }

   static {
      String[] astring = new String[4];
      boolean flag = true;
      astring[0] = "l";
      astring[1] = "r";
      astring[2] = "u";
      astring[3] = "d";
      spr_u201D_ = new sprusca(astring);
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      sprhfr sprhfrx = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */(spr_u251B__u2538_/* $VF was: spr┛┸ */(super.spr_u2031_), super.spr_u201D_);
      switch (sprhzq.spr_u201D_[this.spr_u2031_.ordinal()]) {
         case 1:

            sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("dir", "l");
            break;
         case 2:
            sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("dir", "r");
            break;
         case 3:
            sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("dir", "u");
            break;
         case 4:
            sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("dir", "d");
      }

      switch (sprhzq.spr_u2031_[this.spr_u2031_.ordinal()]) {
         case 2:

            sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("isInverted", "1");
            return;
         case 3:
         default:
            return;
         case 4:
            sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("isInverted", "1");
            sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("isContent", "1");
            return;
         case 5:
            sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("isContent", "1");
      }
   }
}
