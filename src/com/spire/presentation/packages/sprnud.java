package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;
import java.util.Iterator;

public class sprnud extends sprgzd {
   private int spr_u203C_;
   public boolean spr_u201D_;
   public sprha spr_u2031_;

   public java.io.OutputStream spr_u2526__u21A1_(com.spire.presentation.packages.sprtzd arg0, java.io.OutputStream arg1, com.spire.presentation.packages.sprha arg2, com.spire.presentation.packages.sprpa arg3) throws com.spire.presentation.packages.sprlqd {
      ((com.spire.presentation.packages.sprnud)(this)).spr_u2031_ = arg2;
      try {
         com.spire.presentation.packages.sprlre recoveredValue1 = new com.spire.presentation.packages.sprlre();
         com.spire.presentation.packages.sprlre recoveredValue2 = recoveredValue1;
         java.util.List recoveredValue3 = ((com.spire.presentation.packages.sprswd)(this)).spr_u2013_;
         java.util.Iterator recoveredValue4 = ((java.util.List)(recoveredValue3)).iterator();
         java.util.Iterator recoveredValue5 = recoveredValue4;
         java.util.Iterator recoveredValue6 = (java.util.Iterator)(recoveredValue4);
         looprecoveredValue7: while (true) {
            boolean recoveredValue8 = ((java.util.Iterator)(recoveredValue6)).hasNext();
            if ((recoveredValue8 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprhoe recoveredValue10 = new com.spire.presentation.packages.sprhoe((java.io.OutputStream)(arg1));
               com.spire.presentation.packages.sprhoe recoveredValue11 = recoveredValue10;
               com.spire.presentation.packages.sprtzd recoveredValue12 = com.spire.presentation.packages.sprgl.spr_u201C_;
               ((com.spire.presentation.packages.sprhoe)(recoveredValue10)).spr_u2585__u21C6_((com.spire.presentation.packages.spra)(recoveredValue12));
               com.spire.presentation.packages.sprhoe recoveredValue15 = new com.spire.presentation.packages.sprhoe((java.io.OutputStream)((((com.spire.presentation.packages.sprhoe)(recoveredValue11)).spr_u2578__u21C6_())), (int)(0), (boolean)(((1 & 1) != 0)));
               com.spire.presentation.packages.sprhoe recoveredValue16 = recoveredValue15;
               com.spire.presentation.packages.sprooe recoveredValue21 = new com.spire.presentation.packages.sprooe((long)(((long)((com.spire.presentation.packages.sprlle.spr_u3027__u21C6_((com.spire.presentation.packages.sprrve)((((com.spire.presentation.packages.sprswd)(this)).spr_u2023_))))))));
               ((com.spire.presentation.packages.sprhoe)(recoveredValue16)).spr_u2585__u21C6_((com.spire.presentation.packages.spra)(recoveredValue21));
               com.spire.presentation.packages.sprrve recoveredValue22 = ((com.spire.presentation.packages.sprswd)(this)).spr_u2023_;
               if (recoveredValue22 == null) {
                  boolean recoveredValue23 = ((com.spire.presentation.packages.sprnud)(this)).spr_u201D_;
                  if ((recoveredValue23 ? 1 : 0) == 0) {
                     java.io.OutputStream recoveredValue24 = ((com.spire.presentation.packages.sprhoe)(recoveredValue16)).spr_u2578__u21C6_();
                     com.spire.presentation.packages.sprcwe recoveredValue26 = new com.spire.presentation.packages.sprcwe((com.spire.presentation.packages.sprlre)(recoveredValue2));
                     byte[] recoveredValue27 = ((com.spire.presentation.packages.sprcwe)(recoveredValue26)).spr_u2018_();
                     ((java.io.OutputStream)(recoveredValue24)).write((byte[])(recoveredValue27));
                     com.spire.presentation.packages.sprije recoveredValue28 = ((com.spire.presentation.packages.sprha)(arg2)).spr_u250C_();
                     com.spire.presentation.packages.sprije recoveredValue29 = recoveredValue28;
                     java.io.OutputStream recoveredValue30 = ((com.spire.presentation.packages.sprhoe)(recoveredValue16)).spr_u2578__u21C6_();
                     byte[] recoveredValue31 = ((com.spire.presentation.packages.sprije)(recoveredValue29)).spr_u2018_();
                     ((java.io.OutputStream)(recoveredValue30)).write((byte[])(recoveredValue31));
                     if (arg3 == null) {
                        com.spire.presentation.packages.sprhoe recoveredValue34 = new com.spire.presentation.packages.sprhoe((java.io.OutputStream)((((com.spire.presentation.packages.sprhoe)(recoveredValue16)).spr_u2578__u21C6_())));
                        com.spire.presentation.packages.sprhoe recoveredValue35 = recoveredValue34;
                        ((com.spire.presentation.packages.sprhoe)(recoveredValue34)).spr_u2585__u21C6_((com.spire.presentation.packages.spra)(arg0));
                        java.io.OutputStream recoveredValue36 = ((com.spire.presentation.packages.sprhoe)(recoveredValue34)).spr_u2578__u21C6_();
                        int recoveredValue37 = ((com.spire.presentation.packages.sprnud)(this)).spr_u203C_;
                        java.io.OutputStream recoveredValue38 = com.spire.presentation.packages.sprerd.spr_u251F__u21A0_((java.io.OutputStream)(recoveredValue36), (int)(0), (boolean)(((0 & 1) != 0)), (int)(recoveredValue37));
                        java.io.OutputStream recoveredValue39 = recoveredValue38;
                        if (arg3 == null) {
                           com.spire.presentation.packages.spruva recoveredValue42 = new com.spire.presentation.packages.spruva((java.io.OutputStream)(recoveredValue39), (java.io.OutputStream)((((com.spire.presentation.packages.sprha)(arg2)).spr_u233C_())));
                           com.spire.presentation.packages.spruva recoveredValue43 = recoveredValue42;
                           com.spire.presentation.packages.sprdyd recoveredValue45 = new com.spire.presentation.packages.sprdyd((com.spire.presentation.packages.sprnud)(this), (com.spire.presentation.packages.sprha)(arg2), (com.spire.presentation.packages.sprpa)(arg3), (com.spire.presentation.packages.sprtzd)(arg0), (java.io.OutputStream)(recoveredValue43), (com.spire.presentation.packages.sprhoe)(recoveredValue11), (com.spire.presentation.packages.sprhoe)(recoveredValue16), (com.spire.presentation.packages.sprhoe)(recoveredValue35));
                           return (java.io.OutputStream)(recoveredValue45);
                        } else {
                           com.spire.presentation.packages.spruva recoveredValue47 = new com.spire.presentation.packages.spruva((java.io.OutputStream)(recoveredValue39), (java.io.OutputStream)((((com.spire.presentation.packages.sprpa)(arg3)).spr_u233C_())));
                           com.spire.presentation.packages.spruva recoveredValue48 = recoveredValue47;
                           com.spire.presentation.packages.sprdyd recoveredValue50 = new com.spire.presentation.packages.sprdyd((com.spire.presentation.packages.sprnud)(this), (com.spire.presentation.packages.sprha)(arg2), (com.spire.presentation.packages.sprpa)(arg3), (com.spire.presentation.packages.sprtzd)(arg0), (java.io.OutputStream)(recoveredValue48), (com.spire.presentation.packages.sprhoe)(recoveredValue11), (com.spire.presentation.packages.sprhoe)(recoveredValue16), (com.spire.presentation.packages.sprhoe)(recoveredValue35));
                           return (java.io.OutputStream)(recoveredValue50);
                        }
                     } else {
                        com.spire.presentation.packages.sprhse recoveredValue53 = new com.spire.presentation.packages.sprhse((boolean)(((0 & 1) != 0)), (int)(1), (com.spire.presentation.packages.spra)((((com.spire.presentation.packages.sprpa)(arg3)).spr_u250C_())));
                        ((com.spire.presentation.packages.sprhoe)(recoveredValue16)).spr_u2585__u21C6_((com.spire.presentation.packages.spra)(recoveredValue53));
                        com.spire.presentation.packages.sprhoe recoveredValue56 = new com.spire.presentation.packages.sprhoe((java.io.OutputStream)((((com.spire.presentation.packages.sprhoe)(recoveredValue16)).spr_u2578__u21C6_())));
                        com.spire.presentation.packages.sprhoe recoveredValue57 = recoveredValue56;
                        ((com.spire.presentation.packages.sprhoe)(recoveredValue56)).spr_u2585__u21C6_((com.spire.presentation.packages.spra)(arg0));
                        java.io.OutputStream recoveredValue58 = ((com.spire.presentation.packages.sprhoe)(recoveredValue56)).spr_u2578__u21C6_();
                        int recoveredValue59 = ((com.spire.presentation.packages.sprnud)(this)).spr_u203C_;
                        java.io.OutputStream recoveredValue60 = com.spire.presentation.packages.sprerd.spr_u251F__u21A0_((java.io.OutputStream)(recoveredValue58), (int)(0), (boolean)(((0 & 1) != 0)), (int)(recoveredValue59));
                        java.io.OutputStream recoveredValue61 = recoveredValue60;
                        if (arg3 == null) {
                           com.spire.presentation.packages.spruva recoveredValue64 = new com.spire.presentation.packages.spruva((java.io.OutputStream)(recoveredValue61), (java.io.OutputStream)((((com.spire.presentation.packages.sprha)(arg2)).spr_u233C_())));
                           com.spire.presentation.packages.spruva recoveredValue65 = recoveredValue64;
                           com.spire.presentation.packages.sprdyd recoveredValue67 = new com.spire.presentation.packages.sprdyd((com.spire.presentation.packages.sprnud)(this), (com.spire.presentation.packages.sprha)(arg2), (com.spire.presentation.packages.sprpa)(arg3), (com.spire.presentation.packages.sprtzd)(arg0), (java.io.OutputStream)(recoveredValue65), (com.spire.presentation.packages.sprhoe)(recoveredValue11), (com.spire.presentation.packages.sprhoe)(recoveredValue16), (com.spire.presentation.packages.sprhoe)(recoveredValue57));
                           return (java.io.OutputStream)(recoveredValue67);
                        } else {
                           com.spire.presentation.packages.spruva recoveredValue69 = new com.spire.presentation.packages.spruva((java.io.OutputStream)(recoveredValue61), (java.io.OutputStream)((((com.spire.presentation.packages.sprpa)(arg3)).spr_u233C_())));
                           com.spire.presentation.packages.spruva recoveredValue70 = recoveredValue69;
                           com.spire.presentation.packages.sprdyd recoveredValue72 = new com.spire.presentation.packages.sprdyd((com.spire.presentation.packages.sprnud)(this), (com.spire.presentation.packages.sprha)(arg2), (com.spire.presentation.packages.sprpa)(arg3), (com.spire.presentation.packages.sprtzd)(arg0), (java.io.OutputStream)(recoveredValue70), (com.spire.presentation.packages.sprhoe)(recoveredValue11), (com.spire.presentation.packages.sprhoe)(recoveredValue16), (com.spire.presentation.packages.sprhoe)(recoveredValue57));
                           return (java.io.OutputStream)(recoveredValue72);
                        }
                     }
                  } else {
                     java.io.OutputStream recoveredValue73 = ((com.spire.presentation.packages.sprhoe)(recoveredValue16)).spr_u2578__u21C6_();
                     com.spire.presentation.packages.sprgve recoveredValue75 = new com.spire.presentation.packages.sprgve((com.spire.presentation.packages.sprlre)(recoveredValue2));
                     byte[] recoveredValue76 = ((com.spire.presentation.packages.sprgve)(recoveredValue75)).spr_u2018_();
                     ((java.io.OutputStream)(recoveredValue73)).write((byte[])(recoveredValue76));
                     com.spire.presentation.packages.sprije recoveredValue77 = ((com.spire.presentation.packages.sprha)(arg2)).spr_u250C_();
                     com.spire.presentation.packages.sprije recoveredValue78 = recoveredValue77;
                     java.io.OutputStream recoveredValue79 = ((com.spire.presentation.packages.sprhoe)(recoveredValue16)).spr_u2578__u21C6_();
                     byte[] recoveredValue80 = ((com.spire.presentation.packages.sprije)(recoveredValue78)).spr_u2018_();
                     ((java.io.OutputStream)(recoveredValue79)).write((byte[])(recoveredValue80));
                     if (arg3 == null) {
                        com.spire.presentation.packages.sprhoe recoveredValue83 = new com.spire.presentation.packages.sprhoe((java.io.OutputStream)((((com.spire.presentation.packages.sprhoe)(recoveredValue16)).spr_u2578__u21C6_())));
                        com.spire.presentation.packages.sprhoe recoveredValue84 = recoveredValue83;
                        ((com.spire.presentation.packages.sprhoe)(recoveredValue83)).spr_u2585__u21C6_((com.spire.presentation.packages.spra)(arg0));
                        java.io.OutputStream recoveredValue85 = ((com.spire.presentation.packages.sprhoe)(recoveredValue83)).spr_u2578__u21C6_();
                        int recoveredValue86 = ((com.spire.presentation.packages.sprnud)(this)).spr_u203C_;
                        java.io.OutputStream recoveredValue87 = com.spire.presentation.packages.sprerd.spr_u251F__u21A0_((java.io.OutputStream)(recoveredValue85), (int)(0), (boolean)(((0 & 1) != 0)), (int)(recoveredValue86));
                        java.io.OutputStream recoveredValue88 = recoveredValue87;
                        if (arg3 == null) {
                           com.spire.presentation.packages.spruva recoveredValue91 = new com.spire.presentation.packages.spruva((java.io.OutputStream)(recoveredValue88), (java.io.OutputStream)((((com.spire.presentation.packages.sprha)(arg2)).spr_u233C_())));
                           com.spire.presentation.packages.spruva recoveredValue92 = recoveredValue91;
                           com.spire.presentation.packages.sprdyd recoveredValue94 = new com.spire.presentation.packages.sprdyd((com.spire.presentation.packages.sprnud)(this), (com.spire.presentation.packages.sprha)(arg2), (com.spire.presentation.packages.sprpa)(arg3), (com.spire.presentation.packages.sprtzd)(arg0), (java.io.OutputStream)(recoveredValue92), (com.spire.presentation.packages.sprhoe)(recoveredValue11), (com.spire.presentation.packages.sprhoe)(recoveredValue16), (com.spire.presentation.packages.sprhoe)(recoveredValue84));
                           return (java.io.OutputStream)(recoveredValue94);
                        } else {
                           com.spire.presentation.packages.spruva recoveredValue96 = new com.spire.presentation.packages.spruva((java.io.OutputStream)(recoveredValue88), (java.io.OutputStream)((((com.spire.presentation.packages.sprpa)(arg3)).spr_u233C_())));
                           com.spire.presentation.packages.spruva recoveredValue97 = recoveredValue96;
                           com.spire.presentation.packages.sprdyd recoveredValue99 = new com.spire.presentation.packages.sprdyd((com.spire.presentation.packages.sprnud)(this), (com.spire.presentation.packages.sprha)(arg2), (com.spire.presentation.packages.sprpa)(arg3), (com.spire.presentation.packages.sprtzd)(arg0), (java.io.OutputStream)(recoveredValue97), (com.spire.presentation.packages.sprhoe)(recoveredValue11), (com.spire.presentation.packages.sprhoe)(recoveredValue16), (com.spire.presentation.packages.sprhoe)(recoveredValue84));
                           return (java.io.OutputStream)(recoveredValue99);
                        }
                     } else {
                        com.spire.presentation.packages.sprhse recoveredValue102 = new com.spire.presentation.packages.sprhse((boolean)(((0 & 1) != 0)), (int)(1), (com.spire.presentation.packages.spra)((((com.spire.presentation.packages.sprpa)(arg3)).spr_u250C_())));
                        ((com.spire.presentation.packages.sprhoe)(recoveredValue16)).spr_u2585__u21C6_((com.spire.presentation.packages.spra)(recoveredValue102));
                        com.spire.presentation.packages.sprhoe recoveredValue105 = new com.spire.presentation.packages.sprhoe((java.io.OutputStream)((((com.spire.presentation.packages.sprhoe)(recoveredValue16)).spr_u2578__u21C6_())));
                        com.spire.presentation.packages.sprhoe recoveredValue106 = recoveredValue105;
                        ((com.spire.presentation.packages.sprhoe)(recoveredValue105)).spr_u2585__u21C6_((com.spire.presentation.packages.spra)(arg0));
                        java.io.OutputStream recoveredValue107 = ((com.spire.presentation.packages.sprhoe)(recoveredValue105)).spr_u2578__u21C6_();
                        int recoveredValue108 = ((com.spire.presentation.packages.sprnud)(this)).spr_u203C_;
                        java.io.OutputStream recoveredValue109 = com.spire.presentation.packages.sprerd.spr_u251F__u21A0_((java.io.OutputStream)(recoveredValue107), (int)(0), (boolean)(((0 & 1) != 0)), (int)(recoveredValue108));
                        java.io.OutputStream recoveredValue110 = recoveredValue109;
                        if (arg3 == null) {
                           com.spire.presentation.packages.spruva recoveredValue113 = new com.spire.presentation.packages.spruva((java.io.OutputStream)(recoveredValue110), (java.io.OutputStream)((((com.spire.presentation.packages.sprha)(arg2)).spr_u233C_())));
                           com.spire.presentation.packages.spruva recoveredValue114 = recoveredValue113;
                           com.spire.presentation.packages.sprdyd recoveredValue116 = new com.spire.presentation.packages.sprdyd((com.spire.presentation.packages.sprnud)(this), (com.spire.presentation.packages.sprha)(arg2), (com.spire.presentation.packages.sprpa)(arg3), (com.spire.presentation.packages.sprtzd)(arg0), (java.io.OutputStream)(recoveredValue114), (com.spire.presentation.packages.sprhoe)(recoveredValue11), (com.spire.presentation.packages.sprhoe)(recoveredValue16), (com.spire.presentation.packages.sprhoe)(recoveredValue106));
                           return (java.io.OutputStream)(recoveredValue116);
                        } else {
                           com.spire.presentation.packages.spruva recoveredValue118 = new com.spire.presentation.packages.spruva((java.io.OutputStream)(recoveredValue110), (java.io.OutputStream)((((com.spire.presentation.packages.sprpa)(arg3)).spr_u233C_())));
                           com.spire.presentation.packages.spruva recoveredValue119 = recoveredValue118;
                           com.spire.presentation.packages.sprdyd recoveredValue121 = new com.spire.presentation.packages.sprdyd((com.spire.presentation.packages.sprnud)(this), (com.spire.presentation.packages.sprha)(arg2), (com.spire.presentation.packages.sprpa)(arg3), (com.spire.presentation.packages.sprtzd)(arg0), (java.io.OutputStream)(recoveredValue119), (com.spire.presentation.packages.sprhoe)(recoveredValue11), (com.spire.presentation.packages.sprhoe)(recoveredValue16), (com.spire.presentation.packages.sprhoe)(recoveredValue106));
                           return (java.io.OutputStream)(recoveredValue121);
                        }
                     }
                  }
               } else {
                  com.spire.presentation.packages.sprhse recoveredValue124 = new com.spire.presentation.packages.sprhse((boolean)(((0 & 1) != 0)), (int)(0), (com.spire.presentation.packages.spra)((((com.spire.presentation.packages.sprswd)(this)).spr_u2023_)));
                  ((com.spire.presentation.packages.sprhoe)(recoveredValue16)).spr_u2585__u21C6_((com.spire.presentation.packages.spra)(recoveredValue124));
                  boolean recoveredValue125 = ((com.spire.presentation.packages.sprnud)(this)).spr_u201D_;
                  if ((recoveredValue125 ? 1 : 0) == 0) {
                     java.io.OutputStream recoveredValue126 = ((com.spire.presentation.packages.sprhoe)(recoveredValue16)).spr_u2578__u21C6_();
                     com.spire.presentation.packages.sprcwe recoveredValue128 = new com.spire.presentation.packages.sprcwe((com.spire.presentation.packages.sprlre)(recoveredValue2));
                     byte[] recoveredValue129 = ((com.spire.presentation.packages.sprcwe)(recoveredValue128)).spr_u2018_();
                     ((java.io.OutputStream)(recoveredValue126)).write((byte[])(recoveredValue129));
                     com.spire.presentation.packages.sprije recoveredValue130 = ((com.spire.presentation.packages.sprha)(arg2)).spr_u250C_();
                     com.spire.presentation.packages.sprije recoveredValue131 = recoveredValue130;
                     java.io.OutputStream recoveredValue132 = ((com.spire.presentation.packages.sprhoe)(recoveredValue16)).spr_u2578__u21C6_();
                     byte[] recoveredValue133 = ((com.spire.presentation.packages.sprije)(recoveredValue131)).spr_u2018_();
                     ((java.io.OutputStream)(recoveredValue132)).write((byte[])(recoveredValue133));
                     if (arg3 == null) {
                        com.spire.presentation.packages.sprhoe recoveredValue136 = new com.spire.presentation.packages.sprhoe((java.io.OutputStream)((((com.spire.presentation.packages.sprhoe)(recoveredValue16)).spr_u2578__u21C6_())));
                        com.spire.presentation.packages.sprhoe recoveredValue137 = recoveredValue136;
                        ((com.spire.presentation.packages.sprhoe)(recoveredValue136)).spr_u2585__u21C6_((com.spire.presentation.packages.spra)(arg0));
                        java.io.OutputStream recoveredValue138 = ((com.spire.presentation.packages.sprhoe)(recoveredValue136)).spr_u2578__u21C6_();
                        int recoveredValue139 = ((com.spire.presentation.packages.sprnud)(this)).spr_u203C_;
                        java.io.OutputStream recoveredValue140 = com.spire.presentation.packages.sprerd.spr_u251F__u21A0_((java.io.OutputStream)(recoveredValue138), (int)(0), (boolean)(((0 & 1) != 0)), (int)(recoveredValue139));
                        java.io.OutputStream recoveredValue141 = recoveredValue140;
                        if (arg3 == null) {
                           com.spire.presentation.packages.spruva recoveredValue144 = new com.spire.presentation.packages.spruva((java.io.OutputStream)(recoveredValue141), (java.io.OutputStream)((((com.spire.presentation.packages.sprha)(arg2)).spr_u233C_())));
                           com.spire.presentation.packages.spruva recoveredValue145 = recoveredValue144;
                           com.spire.presentation.packages.sprdyd recoveredValue147 = new com.spire.presentation.packages.sprdyd((com.spire.presentation.packages.sprnud)(this), (com.spire.presentation.packages.sprha)(arg2), (com.spire.presentation.packages.sprpa)(arg3), (com.spire.presentation.packages.sprtzd)(arg0), (java.io.OutputStream)(recoveredValue145), (com.spire.presentation.packages.sprhoe)(recoveredValue11), (com.spire.presentation.packages.sprhoe)(recoveredValue16), (com.spire.presentation.packages.sprhoe)(recoveredValue137));
                           return (java.io.OutputStream)(recoveredValue147);
                        } else {
                           com.spire.presentation.packages.spruva recoveredValue149 = new com.spire.presentation.packages.spruva((java.io.OutputStream)(recoveredValue141), (java.io.OutputStream)((((com.spire.presentation.packages.sprpa)(arg3)).spr_u233C_())));
                           com.spire.presentation.packages.spruva recoveredValue150 = recoveredValue149;
                           com.spire.presentation.packages.sprdyd recoveredValue152 = new com.spire.presentation.packages.sprdyd((com.spire.presentation.packages.sprnud)(this), (com.spire.presentation.packages.sprha)(arg2), (com.spire.presentation.packages.sprpa)(arg3), (com.spire.presentation.packages.sprtzd)(arg0), (java.io.OutputStream)(recoveredValue150), (com.spire.presentation.packages.sprhoe)(recoveredValue11), (com.spire.presentation.packages.sprhoe)(recoveredValue16), (com.spire.presentation.packages.sprhoe)(recoveredValue137));
                           return (java.io.OutputStream)(recoveredValue152);
                        }
                     } else {
                        com.spire.presentation.packages.sprhse recoveredValue155 = new com.spire.presentation.packages.sprhse((boolean)(((0 & 1) != 0)), (int)(1), (com.spire.presentation.packages.spra)((((com.spire.presentation.packages.sprpa)(arg3)).spr_u250C_())));
                        ((com.spire.presentation.packages.sprhoe)(recoveredValue16)).spr_u2585__u21C6_((com.spire.presentation.packages.spra)(recoveredValue155));
                        com.spire.presentation.packages.sprhoe recoveredValue158 = new com.spire.presentation.packages.sprhoe((java.io.OutputStream)((((com.spire.presentation.packages.sprhoe)(recoveredValue16)).spr_u2578__u21C6_())));
                        com.spire.presentation.packages.sprhoe recoveredValue159 = recoveredValue158;
                        ((com.spire.presentation.packages.sprhoe)(recoveredValue158)).spr_u2585__u21C6_((com.spire.presentation.packages.spra)(arg0));
                        java.io.OutputStream recoveredValue160 = ((com.spire.presentation.packages.sprhoe)(recoveredValue158)).spr_u2578__u21C6_();
                        int recoveredValue161 = ((com.spire.presentation.packages.sprnud)(this)).spr_u203C_;
                        java.io.OutputStream recoveredValue162 = com.spire.presentation.packages.sprerd.spr_u251F__u21A0_((java.io.OutputStream)(recoveredValue160), (int)(0), (boolean)(((0 & 1) != 0)), (int)(recoveredValue161));
                        java.io.OutputStream recoveredValue163 = recoveredValue162;
                        if (arg3 == null) {
                           com.spire.presentation.packages.spruva recoveredValue166 = new com.spire.presentation.packages.spruva((java.io.OutputStream)(recoveredValue163), (java.io.OutputStream)((((com.spire.presentation.packages.sprha)(arg2)).spr_u233C_())));
                           com.spire.presentation.packages.spruva recoveredValue167 = recoveredValue166;
                           com.spire.presentation.packages.sprdyd recoveredValue169 = new com.spire.presentation.packages.sprdyd((com.spire.presentation.packages.sprnud)(this), (com.spire.presentation.packages.sprha)(arg2), (com.spire.presentation.packages.sprpa)(arg3), (com.spire.presentation.packages.sprtzd)(arg0), (java.io.OutputStream)(recoveredValue167), (com.spire.presentation.packages.sprhoe)(recoveredValue11), (com.spire.presentation.packages.sprhoe)(recoveredValue16), (com.spire.presentation.packages.sprhoe)(recoveredValue159));
                           return (java.io.OutputStream)(recoveredValue169);
                        } else {
                           com.spire.presentation.packages.spruva recoveredValue171 = new com.spire.presentation.packages.spruva((java.io.OutputStream)(recoveredValue163), (java.io.OutputStream)((((com.spire.presentation.packages.sprpa)(arg3)).spr_u233C_())));
                           com.spire.presentation.packages.spruva recoveredValue172 = recoveredValue171;
                           com.spire.presentation.packages.sprdyd recoveredValue174 = new com.spire.presentation.packages.sprdyd((com.spire.presentation.packages.sprnud)(this), (com.spire.presentation.packages.sprha)(arg2), (com.spire.presentation.packages.sprpa)(arg3), (com.spire.presentation.packages.sprtzd)(arg0), (java.io.OutputStream)(recoveredValue172), (com.spire.presentation.packages.sprhoe)(recoveredValue11), (com.spire.presentation.packages.sprhoe)(recoveredValue16), (com.spire.presentation.packages.sprhoe)(recoveredValue159));
                           return (java.io.OutputStream)(recoveredValue174);
                        }
                     }
                  } else {
                     java.io.OutputStream recoveredValue175 = ((com.spire.presentation.packages.sprhoe)(recoveredValue16)).spr_u2578__u21C6_();
                     com.spire.presentation.packages.sprgve recoveredValue177 = new com.spire.presentation.packages.sprgve((com.spire.presentation.packages.sprlre)(recoveredValue2));
                     byte[] recoveredValue178 = ((com.spire.presentation.packages.sprgve)(recoveredValue177)).spr_u2018_();
                     ((java.io.OutputStream)(recoveredValue175)).write((byte[])(recoveredValue178));
                     com.spire.presentation.packages.sprije recoveredValue179 = ((com.spire.presentation.packages.sprha)(arg2)).spr_u250C_();
                     com.spire.presentation.packages.sprije recoveredValue180 = recoveredValue179;
                     java.io.OutputStream recoveredValue181 = ((com.spire.presentation.packages.sprhoe)(recoveredValue16)).spr_u2578__u21C6_();
                     byte[] recoveredValue182 = ((com.spire.presentation.packages.sprije)(recoveredValue180)).spr_u2018_();
                     ((java.io.OutputStream)(recoveredValue181)).write((byte[])(recoveredValue182));
                     if (arg3 == null) {
                        com.spire.presentation.packages.sprhoe recoveredValue185 = new com.spire.presentation.packages.sprhoe((java.io.OutputStream)((((com.spire.presentation.packages.sprhoe)(recoveredValue16)).spr_u2578__u21C6_())));
                        com.spire.presentation.packages.sprhoe recoveredValue186 = recoveredValue185;
                        ((com.spire.presentation.packages.sprhoe)(recoveredValue185)).spr_u2585__u21C6_((com.spire.presentation.packages.spra)(arg0));
                        java.io.OutputStream recoveredValue187 = ((com.spire.presentation.packages.sprhoe)(recoveredValue185)).spr_u2578__u21C6_();
                        int recoveredValue188 = ((com.spire.presentation.packages.sprnud)(this)).spr_u203C_;
                        java.io.OutputStream recoveredValue189 = com.spire.presentation.packages.sprerd.spr_u251F__u21A0_((java.io.OutputStream)(recoveredValue187), (int)(0), (boolean)(((0 & 1) != 0)), (int)(recoveredValue188));
                        java.io.OutputStream recoveredValue190 = recoveredValue189;
                        if (arg3 == null) {
                           com.spire.presentation.packages.spruva recoveredValue193 = new com.spire.presentation.packages.spruva((java.io.OutputStream)(recoveredValue190), (java.io.OutputStream)((((com.spire.presentation.packages.sprha)(arg2)).spr_u233C_())));
                           com.spire.presentation.packages.spruva recoveredValue194 = recoveredValue193;
                           com.spire.presentation.packages.sprdyd recoveredValue196 = new com.spire.presentation.packages.sprdyd((com.spire.presentation.packages.sprnud)(this), (com.spire.presentation.packages.sprha)(arg2), (com.spire.presentation.packages.sprpa)(arg3), (com.spire.presentation.packages.sprtzd)(arg0), (java.io.OutputStream)(recoveredValue194), (com.spire.presentation.packages.sprhoe)(recoveredValue11), (com.spire.presentation.packages.sprhoe)(recoveredValue16), (com.spire.presentation.packages.sprhoe)(recoveredValue186));
                           return (java.io.OutputStream)(recoveredValue196);
                        } else {
                           com.spire.presentation.packages.spruva recoveredValue198 = new com.spire.presentation.packages.spruva((java.io.OutputStream)(recoveredValue190), (java.io.OutputStream)((((com.spire.presentation.packages.sprpa)(arg3)).spr_u233C_())));
                           com.spire.presentation.packages.spruva recoveredValue199 = recoveredValue198;
                           com.spire.presentation.packages.sprdyd recoveredValue201 = new com.spire.presentation.packages.sprdyd((com.spire.presentation.packages.sprnud)(this), (com.spire.presentation.packages.sprha)(arg2), (com.spire.presentation.packages.sprpa)(arg3), (com.spire.presentation.packages.sprtzd)(arg0), (java.io.OutputStream)(recoveredValue199), (com.spire.presentation.packages.sprhoe)(recoveredValue11), (com.spire.presentation.packages.sprhoe)(recoveredValue16), (com.spire.presentation.packages.sprhoe)(recoveredValue186));
                           return (java.io.OutputStream)(recoveredValue201);
                        }
                     } else {
                        com.spire.presentation.packages.sprhse recoveredValue204 = new com.spire.presentation.packages.sprhse((boolean)(((0 & 1) != 0)), (int)(1), (com.spire.presentation.packages.spra)((((com.spire.presentation.packages.sprpa)(arg3)).spr_u250C_())));
                        ((com.spire.presentation.packages.sprhoe)(recoveredValue16)).spr_u2585__u21C6_((com.spire.presentation.packages.spra)(recoveredValue204));
                        com.spire.presentation.packages.sprhoe recoveredValue207 = new com.spire.presentation.packages.sprhoe((java.io.OutputStream)((((com.spire.presentation.packages.sprhoe)(recoveredValue16)).spr_u2578__u21C6_())));
                        com.spire.presentation.packages.sprhoe recoveredValue208 = recoveredValue207;
                        ((com.spire.presentation.packages.sprhoe)(recoveredValue207)).spr_u2585__u21C6_((com.spire.presentation.packages.spra)(arg0));
                        java.io.OutputStream recoveredValue209 = ((com.spire.presentation.packages.sprhoe)(recoveredValue207)).spr_u2578__u21C6_();
                        int recoveredValue210 = ((com.spire.presentation.packages.sprnud)(this)).spr_u203C_;
                        java.io.OutputStream recoveredValue211 = com.spire.presentation.packages.sprerd.spr_u251F__u21A0_((java.io.OutputStream)(recoveredValue209), (int)(0), (boolean)(((0 & 1) != 0)), (int)(recoveredValue210));
                        java.io.OutputStream recoveredValue212 = recoveredValue211;
                        if (arg3 == null) {
                           com.spire.presentation.packages.spruva recoveredValue215 = new com.spire.presentation.packages.spruva((java.io.OutputStream)(recoveredValue212), (java.io.OutputStream)((((com.spire.presentation.packages.sprha)(arg2)).spr_u233C_())));
                           com.spire.presentation.packages.spruva recoveredValue216 = recoveredValue215;
                           com.spire.presentation.packages.sprdyd recoveredValue218 = new com.spire.presentation.packages.sprdyd((com.spire.presentation.packages.sprnud)(this), (com.spire.presentation.packages.sprha)(arg2), (com.spire.presentation.packages.sprpa)(arg3), (com.spire.presentation.packages.sprtzd)(arg0), (java.io.OutputStream)(recoveredValue216), (com.spire.presentation.packages.sprhoe)(recoveredValue11), (com.spire.presentation.packages.sprhoe)(recoveredValue16), (com.spire.presentation.packages.sprhoe)(recoveredValue208));
                           return (java.io.OutputStream)(recoveredValue218);
                        } else {
                           com.spire.presentation.packages.spruva recoveredValue220 = new com.spire.presentation.packages.spruva((java.io.OutputStream)(recoveredValue212), (java.io.OutputStream)((((com.spire.presentation.packages.sprpa)(arg3)).spr_u233C_())));
                           com.spire.presentation.packages.spruva recoveredValue221 = recoveredValue220;
                           com.spire.presentation.packages.sprdyd recoveredValue223 = new com.spire.presentation.packages.sprdyd((com.spire.presentation.packages.sprnud)(this), (com.spire.presentation.packages.sprha)(arg2), (com.spire.presentation.packages.sprpa)(arg3), (com.spire.presentation.packages.sprtzd)(arg0), (java.io.OutputStream)(recoveredValue221), (com.spire.presentation.packages.sprhoe)(recoveredValue11), (com.spire.presentation.packages.sprhoe)(recoveredValue16), (com.spire.presentation.packages.sprhoe)(recoveredValue208));
                           return (java.io.OutputStream)(recoveredValue223);
                        }
                     }
                  }
               }
            } else {
               java.lang.Object recoveredValue224 = ((java.util.Iterator)(recoveredValue5)).next();
               com.spire.presentation.packages.sprvn recoveredValue225 = (com.spire.presentation.packages.sprvn)((java.lang.Object)(recoveredValue224));
               com.spire.presentation.packages.sprvn recoveredValue226 = recoveredValue225;
               com.spire.presentation.packages.spreya recoveredValue227 = ((com.spire.presentation.packages.sprha)(arg2)).spr_u2447_();
               com.spire.presentation.packages.sprnue recoveredValue228 = ((com.spire.presentation.packages.sprvn)(recoveredValue226)).spr_u2595__uFEFF__u2014_((com.spire.presentation.packages.spreya)(recoveredValue227));
               ((com.spire.presentation.packages.sprlre)(recoveredValue2)).spr_u2557__u222B_((com.spire.presentation.packages.spra)(recoveredValue228));
               java.util.Iterator recoveredValue229 = (java.util.Iterator)(recoveredValue5);
               recoveredValue6 = recoveredValue229;
               continue looprecoveredValue7;
            }
         }
      } catch (java.io.IOException recoveredValue230) {
         com.spire.presentation.packages.sprlqd recoveredValue234 = new com.spire.presentation.packages.sprlqd((java.lang.String)((com.spire.presentation.packages.sprmfaa.spr_u2156__u201C_((java.lang.String)(("uist`ey~~1tts~tx~v0p|v\u007fcyex|0aqcq|ueucc?"))))), (java.lang.Exception)(recoveredValue230));
         throw recoveredValue234;
      }
   }

   public void spr_u253B__u21A1_/* $VF was: spr┻↡ */(int i) {
      this.spr_u203C_ = i;
   }

   public OutputStream spr_u2557__u21A1_/* $VF was: spr╗↡ */(sprtzd sprtzd, OutputStream outputstream, sprha sprha) throws sprlqd {
      return this.spr_u2526__u21A1_/* $VF was: spr┦↡ */(sprtzd, outputstream, sprha, null);
   }

   public void spr_u25CD__u21A0_/* $VF was: spr◍↠ */(boolean i) {
      this.spr_u201D_ = (boolean)i;
   }

   public OutputStream spr_u2582__u21A0_/* $VF was: spr▂↠ */(OutputStream outputstream, sprha sprha) throws sprlqd {
      return this.spr_u2557__u21A1_/* $VF was: spr╗↡ */(sprgl.spr_u2019_, outputstream, sprha);
   }

   public OutputStream spr_u2538__u21A1_/* $VF was: spr┸↡ */(OutputStream outputstream, sprha sprha, sprpa sprpa) throws sprlqd {
      return this.spr_u2526__u21A1_/* $VF was: spr┦↡ */(sprgl.spr_u2019_, outputstream, sprha, sprpa);
   }


   public sprnud() {
      super();
      return;
   }
}
