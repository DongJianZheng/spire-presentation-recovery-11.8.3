package com.spire.presentation.packages;

import java.util.Date;
import java.util.Hashtable;
import java.util.Map;

public class sprjvl implements sprak {
   private final Hashtable spr_u2031_;

   public sprjvl() {
      this.spr_u2031_ = new Hashtable();
   }

   public sprjvl(sprjpm sprjpm) {
      if (sprjpm != null) {
         this.spr_u2031_ = sprjpm.spr_u2046__u222B_/* $VF was: spr⁆∫ */();
      } else {
         this.spr_u2031_ = new Hashtable();
      }
   }

   public java.util.Hashtable spr_u2579__u21A1_(java.util.Map arg0) {
      java.util.Hashtable recoveredValue0 = ((com.spire.presentation.packages.sprjvl)(this)).spr_u2031_;
      java.util.Hashtable recoveredValue1 = com.spire.presentation.packages.sprjvl.spr_u2122__u21A0_((java.util.Hashtable)(recoveredValue0));
      java.util.Hashtable recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprlem recoveredValue3 = com.spire.presentation.packages.sprqy.spr_u2018_;
      boolean recoveredValue4 = ((java.util.Hashtable)(recoveredValue1)).containsKey((java.lang.Object)(recoveredValue3));
      if ((recoveredValue4 ? 1 : 0) != 0) {
         com.spire.presentation.packages.sprlem recoveredValue5 = com.spire.presentation.packages.sprqy.spr_u201C_;
         boolean recoveredValue6 = ((java.util.Hashtable)(recoveredValue2)).containsKey((java.lang.Object)(recoveredValue5));
         if ((recoveredValue6 ? 1 : 0) != 0) {
            com.spire.presentation.packages.sprlem recoveredValue7 = com.spire.presentation.packages.sprqy.spr_u2020_;
            boolean recoveredValue8 = ((java.util.Hashtable)(recoveredValue2)).containsKey((java.lang.Object)(recoveredValue7));
            if ((recoveredValue8 ? 1 : 0) != 0) {
               com.spire.presentation.packages.sprlem recoveredValue9 = com.spire.presentation.packages.sprqy.spr_u2026_;
               boolean recoveredValue10 = ((java.util.Hashtable)(recoveredValue2)).contains((java.lang.Object)(recoveredValue9));
               if ((recoveredValue10 ? 1 : 0) != 0) {
                  return (java.util.Hashtable)(recoveredValue2);
               } else {
                  com.spire.presentation.packages.spruem recoveredValue23 = new com.spire.presentation.packages.spruem((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprqy.spr_u2026_)), (com.spire.presentation.packages.spridn)((new com.spire.presentation.packages.sprocn((com.spire.presentation.packages.sprco)((new com.spire.presentation.packages.sprmmm((com.spire.presentation.packages.sprddm)(((com.spire.presentation.packages.sprddm)((java.lang.Object)((((java.util.Map)(arg0)).get((java.lang.Object)(("digestAlgID")))))))), (int)(1), (com.spire.presentation.packages.sprddm)(((com.spire.presentation.packages.sprddm)((java.lang.Object)((((java.util.Map)(arg0)).get((java.lang.Object)(("signatureAlgID")))))))))))))));
                  com.spire.presentation.packages.spruem recoveredValue24 = recoveredValue23;
                  com.spire.presentation.packages.sprlem recoveredValue25 = ((com.spire.presentation.packages.spruem)(recoveredValue24)).spr_u2509__u21C6_();
                  java.lang.Object recoveredValue26 = ((java.util.Hashtable)(recoveredValue2)).put((java.lang.Object)(recoveredValue25), (java.lang.Object)(recoveredValue24));
                  return (java.util.Hashtable)(recoveredValue2);
               }
            } else {
               java.lang.String recoveredValue27 = "digest";
               java.lang.Object recoveredValue28 = ((java.util.Map)(arg0)).get((java.lang.Object)(recoveredValue27));
               byte[] recoveredValue29 = (byte[])((java.lang.Object)(recoveredValue28));
               byte[] recoveredValue30 = (byte[])((java.lang.Object)(recoveredValue29));
               byte[] recoveredValue31 = recoveredValue30;
               com.spire.presentation.packages.spruem recoveredValue38 = new com.spire.presentation.packages.spruem((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprqy.spr_u2020_)), (com.spire.presentation.packages.spridn)((new com.spire.presentation.packages.sprocn((com.spire.presentation.packages.sprco)((new com.spire.presentation.packages.sprfvg((byte[])(recoveredValue31))))))));
               com.spire.presentation.packages.spruem recoveredValue39 = recoveredValue38;
               com.spire.presentation.packages.sprlem recoveredValue40 = ((com.spire.presentation.packages.spruem)(recoveredValue39)).spr_u2509__u21C6_();
               java.lang.Object recoveredValue41 = ((java.util.Hashtable)(recoveredValue2)).put((java.lang.Object)(recoveredValue40), (java.lang.Object)(recoveredValue39));
               com.spire.presentation.packages.sprlem recoveredValue42 = com.spire.presentation.packages.sprqy.spr_u2026_;
               boolean recoveredValue43 = ((java.util.Hashtable)(recoveredValue2)).contains((java.lang.Object)(recoveredValue42));
               if ((recoveredValue43 ? 1 : 0) != 0) {
                  return (java.util.Hashtable)(recoveredValue2);
               } else {
                  com.spire.presentation.packages.spruem recoveredValue56 = new com.spire.presentation.packages.spruem((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprqy.spr_u2026_)), (com.spire.presentation.packages.spridn)((new com.spire.presentation.packages.sprocn((com.spire.presentation.packages.sprco)((new com.spire.presentation.packages.sprmmm((com.spire.presentation.packages.sprddm)(((com.spire.presentation.packages.sprddm)((java.lang.Object)((((java.util.Map)(arg0)).get((java.lang.Object)(("digestAlgID")))))))), (int)(1), (com.spire.presentation.packages.sprddm)(((com.spire.presentation.packages.sprddm)((java.lang.Object)((((java.util.Map)(arg0)).get((java.lang.Object)(("signatureAlgID")))))))))))))));
                  com.spire.presentation.packages.spruem recoveredValue57 = recoveredValue56;
                  com.spire.presentation.packages.sprlem recoveredValue58 = ((com.spire.presentation.packages.spruem)(recoveredValue57)).spr_u2509__u21C6_();
                  java.lang.Object recoveredValue59 = ((java.util.Hashtable)(recoveredValue2)).put((java.lang.Object)(recoveredValue58), (java.lang.Object)(recoveredValue57));
                  return (java.util.Hashtable)(recoveredValue2);
               }
            }
         } else {
            java.util.Date recoveredValue61 = new java.util.Date();
            java.util.Date recoveredValue62 = recoveredValue61;
            com.spire.presentation.packages.spruem recoveredValue69 = new com.spire.presentation.packages.spruem((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprqy.spr_u201C_)), (com.spire.presentation.packages.spridn)((new com.spire.presentation.packages.sprocn((com.spire.presentation.packages.sprco)((new com.spire.presentation.packages.sprstm((java.util.Date)(recoveredValue62))))))));
            com.spire.presentation.packages.spruem recoveredValue70 = recoveredValue69;
            com.spire.presentation.packages.sprlem recoveredValue71 = ((com.spire.presentation.packages.spruem)(recoveredValue70)).spr_u2509__u21C6_();
            java.lang.Object recoveredValue72 = ((java.util.Hashtable)(recoveredValue2)).put((java.lang.Object)(recoveredValue71), (java.lang.Object)(recoveredValue70));
            com.spire.presentation.packages.sprlem recoveredValue73 = com.spire.presentation.packages.sprqy.spr_u2020_;
            boolean recoveredValue74 = ((java.util.Hashtable)(recoveredValue2)).containsKey((java.lang.Object)(recoveredValue73));
            if ((recoveredValue74 ? 1 : 0) != 0) {
               com.spire.presentation.packages.sprlem recoveredValue75 = com.spire.presentation.packages.sprqy.spr_u2026_;
               boolean recoveredValue76 = ((java.util.Hashtable)(recoveredValue2)).contains((java.lang.Object)(recoveredValue75));
               if ((recoveredValue76 ? 1 : 0) != 0) {
                  return (java.util.Hashtable)(recoveredValue2);
               } else {
                  com.spire.presentation.packages.spruem recoveredValue89 = new com.spire.presentation.packages.spruem((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprqy.spr_u2026_)), (com.spire.presentation.packages.spridn)((new com.spire.presentation.packages.sprocn((com.spire.presentation.packages.sprco)((new com.spire.presentation.packages.sprmmm((com.spire.presentation.packages.sprddm)(((com.spire.presentation.packages.sprddm)((java.lang.Object)((((java.util.Map)(arg0)).get((java.lang.Object)(("digestAlgID")))))))), (int)(1), (com.spire.presentation.packages.sprddm)(((com.spire.presentation.packages.sprddm)((java.lang.Object)((((java.util.Map)(arg0)).get((java.lang.Object)(("signatureAlgID")))))))))))))));
                  com.spire.presentation.packages.spruem recoveredValue90 = recoveredValue89;
                  com.spire.presentation.packages.sprlem recoveredValue91 = ((com.spire.presentation.packages.spruem)(recoveredValue90)).spr_u2509__u21C6_();
                  java.lang.Object recoveredValue92 = ((java.util.Hashtable)(recoveredValue2)).put((java.lang.Object)(recoveredValue91), (java.lang.Object)(recoveredValue90));
                  return (java.util.Hashtable)(recoveredValue2);
               }
            } else {
               java.lang.String recoveredValue93 = "digest";
               java.lang.Object recoveredValue94 = ((java.util.Map)(arg0)).get((java.lang.Object)(recoveredValue93));
               byte[] recoveredValue95 = (byte[])((java.lang.Object)(recoveredValue94));
               byte[] recoveredValue96 = (byte[])((java.lang.Object)(recoveredValue95));
               byte[] recoveredValue97 = recoveredValue96;
               com.spire.presentation.packages.spruem recoveredValue104 = new com.spire.presentation.packages.spruem((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprqy.spr_u2020_)), (com.spire.presentation.packages.spridn)((new com.spire.presentation.packages.sprocn((com.spire.presentation.packages.sprco)((new com.spire.presentation.packages.sprfvg((byte[])(recoveredValue97))))))));
               com.spire.presentation.packages.spruem recoveredValue105 = recoveredValue104;
               com.spire.presentation.packages.sprlem recoveredValue106 = ((com.spire.presentation.packages.spruem)(recoveredValue105)).spr_u2509__u21C6_();
               java.lang.Object recoveredValue107 = ((java.util.Hashtable)(recoveredValue2)).put((java.lang.Object)(recoveredValue106), (java.lang.Object)(recoveredValue105));
               com.spire.presentation.packages.sprlem recoveredValue108 = com.spire.presentation.packages.sprqy.spr_u2026_;
               boolean recoveredValue109 = ((java.util.Hashtable)(recoveredValue2)).contains((java.lang.Object)(recoveredValue108));
               if ((recoveredValue109 ? 1 : 0) != 0) {
                  return (java.util.Hashtable)(recoveredValue2);
               } else {
                  com.spire.presentation.packages.spruem recoveredValue122 = new com.spire.presentation.packages.spruem((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprqy.spr_u2026_)), (com.spire.presentation.packages.spridn)((new com.spire.presentation.packages.sprocn((com.spire.presentation.packages.sprco)((new com.spire.presentation.packages.sprmmm((com.spire.presentation.packages.sprddm)(((com.spire.presentation.packages.sprddm)((java.lang.Object)((((java.util.Map)(arg0)).get((java.lang.Object)(("digestAlgID")))))))), (int)(1), (com.spire.presentation.packages.sprddm)(((com.spire.presentation.packages.sprddm)((java.lang.Object)((((java.util.Map)(arg0)).get((java.lang.Object)(("signatureAlgID")))))))))))))));
                  com.spire.presentation.packages.spruem recoveredValue123 = recoveredValue122;
                  com.spire.presentation.packages.sprlem recoveredValue124 = ((com.spire.presentation.packages.spruem)(recoveredValue123)).spr_u2509__u21C6_();
                  java.lang.Object recoveredValue125 = ((java.util.Hashtable)(recoveredValue2)).put((java.lang.Object)(recoveredValue124), (java.lang.Object)(recoveredValue123));
                  return (java.util.Hashtable)(recoveredValue2);
               }
            }
         }
      } else {
         java.lang.String recoveredValue126 = "contentType";
         java.lang.Object recoveredValue127 = ((java.util.Map)(arg0)).get((java.lang.Object)(recoveredValue126));
         com.spire.presentation.packages.sprlem recoveredValue128 = com.spire.presentation.packages.sprlem.spr_u2531__u201C_((java.lang.Object)(recoveredValue127));
         com.spire.presentation.packages.sprlem recoveredValue129 = recoveredValue128;
         if (recoveredValue128 == null) {
            com.spire.presentation.packages.sprlem recoveredValue130 = com.spire.presentation.packages.sprqy.spr_u201C_;
            boolean recoveredValue131 = ((java.util.Hashtable)(recoveredValue2)).containsKey((java.lang.Object)(recoveredValue130));
            if ((recoveredValue131 ? 1 : 0) != 0) {
               com.spire.presentation.packages.sprlem recoveredValue132 = com.spire.presentation.packages.sprqy.spr_u2020_;
               boolean recoveredValue133 = ((java.util.Hashtable)(recoveredValue2)).containsKey((java.lang.Object)(recoveredValue132));
               if ((recoveredValue133 ? 1 : 0) != 0) {
                  com.spire.presentation.packages.sprlem recoveredValue134 = com.spire.presentation.packages.sprqy.spr_u2026_;
                  boolean recoveredValue135 = ((java.util.Hashtable)(recoveredValue2)).contains((java.lang.Object)(recoveredValue134));
                  if ((recoveredValue135 ? 1 : 0) != 0) {
                     return (java.util.Hashtable)(recoveredValue2);
                  } else {
                     com.spire.presentation.packages.spruem recoveredValue148 = new com.spire.presentation.packages.spruem((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprqy.spr_u2026_)), (com.spire.presentation.packages.spridn)((new com.spire.presentation.packages.sprocn((com.spire.presentation.packages.sprco)((new com.spire.presentation.packages.sprmmm((com.spire.presentation.packages.sprddm)(((com.spire.presentation.packages.sprddm)((java.lang.Object)((((java.util.Map)(arg0)).get((java.lang.Object)(("digestAlgID")))))))), (int)(1), (com.spire.presentation.packages.sprddm)(((com.spire.presentation.packages.sprddm)((java.lang.Object)((((java.util.Map)(arg0)).get((java.lang.Object)(("signatureAlgID")))))))))))))));
                     com.spire.presentation.packages.spruem recoveredValue149 = recoveredValue148;
                     com.spire.presentation.packages.sprlem recoveredValue150 = ((com.spire.presentation.packages.spruem)(recoveredValue149)).spr_u2509__u21C6_();
                     java.lang.Object recoveredValue151 = ((java.util.Hashtable)(recoveredValue2)).put((java.lang.Object)(recoveredValue150), (java.lang.Object)(recoveredValue149));
                     return (java.util.Hashtable)(recoveredValue2);
                  }
               } else {
                  java.lang.String recoveredValue152 = "digest";
                  java.lang.Object recoveredValue153 = ((java.util.Map)(arg0)).get((java.lang.Object)(recoveredValue152));
                  byte[] recoveredValue154 = (byte[])((java.lang.Object)(recoveredValue153));
                  byte[] recoveredValue155 = (byte[])((java.lang.Object)(recoveredValue154));
                  byte[] recoveredValue156 = recoveredValue155;
                  com.spire.presentation.packages.spruem recoveredValue163 = new com.spire.presentation.packages.spruem((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprqy.spr_u2020_)), (com.spire.presentation.packages.spridn)((new com.spire.presentation.packages.sprocn((com.spire.presentation.packages.sprco)((new com.spire.presentation.packages.sprfvg((byte[])(recoveredValue156))))))));
                  com.spire.presentation.packages.spruem recoveredValue164 = recoveredValue163;
                  com.spire.presentation.packages.sprlem recoveredValue165 = ((com.spire.presentation.packages.spruem)(recoveredValue164)).spr_u2509__u21C6_();
                  java.lang.Object recoveredValue166 = ((java.util.Hashtable)(recoveredValue2)).put((java.lang.Object)(recoveredValue165), (java.lang.Object)(recoveredValue164));
                  com.spire.presentation.packages.sprlem recoveredValue167 = com.spire.presentation.packages.sprqy.spr_u2026_;
                  boolean recoveredValue168 = ((java.util.Hashtable)(recoveredValue2)).contains((java.lang.Object)(recoveredValue167));
                  if ((recoveredValue168 ? 1 : 0) != 0) {
                     return (java.util.Hashtable)(recoveredValue2);
                  } else {
                     com.spire.presentation.packages.spruem recoveredValue181 = new com.spire.presentation.packages.spruem((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprqy.spr_u2026_)), (com.spire.presentation.packages.spridn)((new com.spire.presentation.packages.sprocn((com.spire.presentation.packages.sprco)((new com.spire.presentation.packages.sprmmm((com.spire.presentation.packages.sprddm)(((com.spire.presentation.packages.sprddm)((java.lang.Object)((((java.util.Map)(arg0)).get((java.lang.Object)(("digestAlgID")))))))), (int)(1), (com.spire.presentation.packages.sprddm)(((com.spire.presentation.packages.sprddm)((java.lang.Object)((((java.util.Map)(arg0)).get((java.lang.Object)(("signatureAlgID")))))))))))))));
                     com.spire.presentation.packages.spruem recoveredValue182 = recoveredValue181;
                     com.spire.presentation.packages.sprlem recoveredValue183 = ((com.spire.presentation.packages.spruem)(recoveredValue182)).spr_u2509__u21C6_();
                     java.lang.Object recoveredValue184 = ((java.util.Hashtable)(recoveredValue2)).put((java.lang.Object)(recoveredValue183), (java.lang.Object)(recoveredValue182));
                     return (java.util.Hashtable)(recoveredValue2);
                  }
               }
            } else {
               java.util.Date recoveredValue186 = new java.util.Date();
               java.util.Date recoveredValue187 = recoveredValue186;
               com.spire.presentation.packages.spruem recoveredValue194 = new com.spire.presentation.packages.spruem((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprqy.spr_u201C_)), (com.spire.presentation.packages.spridn)((new com.spire.presentation.packages.sprocn((com.spire.presentation.packages.sprco)((new com.spire.presentation.packages.sprstm((java.util.Date)(recoveredValue187))))))));
               com.spire.presentation.packages.spruem recoveredValue195 = recoveredValue194;
               com.spire.presentation.packages.sprlem recoveredValue196 = ((com.spire.presentation.packages.spruem)(recoveredValue195)).spr_u2509__u21C6_();
               java.lang.Object recoveredValue197 = ((java.util.Hashtable)(recoveredValue2)).put((java.lang.Object)(recoveredValue196), (java.lang.Object)(recoveredValue195));
               com.spire.presentation.packages.sprlem recoveredValue198 = com.spire.presentation.packages.sprqy.spr_u2020_;
               boolean recoveredValue199 = ((java.util.Hashtable)(recoveredValue2)).containsKey((java.lang.Object)(recoveredValue198));
               if ((recoveredValue199 ? 1 : 0) != 0) {
                  com.spire.presentation.packages.sprlem recoveredValue200 = com.spire.presentation.packages.sprqy.spr_u2026_;
                  boolean recoveredValue201 = ((java.util.Hashtable)(recoveredValue2)).contains((java.lang.Object)(recoveredValue200));
                  if ((recoveredValue201 ? 1 : 0) != 0) {
                     return (java.util.Hashtable)(recoveredValue2);
                  } else {
                     com.spire.presentation.packages.spruem recoveredValue214 = new com.spire.presentation.packages.spruem((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprqy.spr_u2026_)), (com.spire.presentation.packages.spridn)((new com.spire.presentation.packages.sprocn((com.spire.presentation.packages.sprco)((new com.spire.presentation.packages.sprmmm((com.spire.presentation.packages.sprddm)(((com.spire.presentation.packages.sprddm)((java.lang.Object)((((java.util.Map)(arg0)).get((java.lang.Object)(("digestAlgID")))))))), (int)(1), (com.spire.presentation.packages.sprddm)(((com.spire.presentation.packages.sprddm)((java.lang.Object)((((java.util.Map)(arg0)).get((java.lang.Object)(("signatureAlgID")))))))))))))));
                     com.spire.presentation.packages.spruem recoveredValue215 = recoveredValue214;
                     com.spire.presentation.packages.sprlem recoveredValue216 = ((com.spire.presentation.packages.spruem)(recoveredValue215)).spr_u2509__u21C6_();
                     java.lang.Object recoveredValue217 = ((java.util.Hashtable)(recoveredValue2)).put((java.lang.Object)(recoveredValue216), (java.lang.Object)(recoveredValue215));
                     return (java.util.Hashtable)(recoveredValue2);
                  }
               } else {
                  java.lang.String recoveredValue218 = "digest";
                  java.lang.Object recoveredValue219 = ((java.util.Map)(arg0)).get((java.lang.Object)(recoveredValue218));
                  byte[] recoveredValue220 = (byte[])((java.lang.Object)(recoveredValue219));
                  byte[] recoveredValue221 = (byte[])((java.lang.Object)(recoveredValue220));
                  byte[] recoveredValue222 = recoveredValue221;
                  com.spire.presentation.packages.spruem recoveredValue229 = new com.spire.presentation.packages.spruem((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprqy.spr_u2020_)), (com.spire.presentation.packages.spridn)((new com.spire.presentation.packages.sprocn((com.spire.presentation.packages.sprco)((new com.spire.presentation.packages.sprfvg((byte[])(recoveredValue222))))))));
                  com.spire.presentation.packages.spruem recoveredValue230 = recoveredValue229;
                  com.spire.presentation.packages.sprlem recoveredValue231 = ((com.spire.presentation.packages.spruem)(recoveredValue230)).spr_u2509__u21C6_();
                  java.lang.Object recoveredValue232 = ((java.util.Hashtable)(recoveredValue2)).put((java.lang.Object)(recoveredValue231), (java.lang.Object)(recoveredValue230));
                  com.spire.presentation.packages.sprlem recoveredValue233 = com.spire.presentation.packages.sprqy.spr_u2026_;
                  boolean recoveredValue234 = ((java.util.Hashtable)(recoveredValue2)).contains((java.lang.Object)(recoveredValue233));
                  if ((recoveredValue234 ? 1 : 0) != 0) {
                     return (java.util.Hashtable)(recoveredValue2);
                  } else {
                     com.spire.presentation.packages.spruem recoveredValue247 = new com.spire.presentation.packages.spruem((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprqy.spr_u2026_)), (com.spire.presentation.packages.spridn)((new com.spire.presentation.packages.sprocn((com.spire.presentation.packages.sprco)((new com.spire.presentation.packages.sprmmm((com.spire.presentation.packages.sprddm)(((com.spire.presentation.packages.sprddm)((java.lang.Object)((((java.util.Map)(arg0)).get((java.lang.Object)(("digestAlgID")))))))), (int)(1), (com.spire.presentation.packages.sprddm)(((com.spire.presentation.packages.sprddm)((java.lang.Object)((((java.util.Map)(arg0)).get((java.lang.Object)(("signatureAlgID")))))))))))))));
                     com.spire.presentation.packages.spruem recoveredValue248 = recoveredValue247;
                     com.spire.presentation.packages.sprlem recoveredValue249 = ((com.spire.presentation.packages.spruem)(recoveredValue248)).spr_u2509__u21C6_();
                     java.lang.Object recoveredValue250 = ((java.util.Hashtable)(recoveredValue2)).put((java.lang.Object)(recoveredValue249), (java.lang.Object)(recoveredValue248));
                     return (java.util.Hashtable)(recoveredValue2);
                  }
               }
            }
         } else {
            com.spire.presentation.packages.spruem recoveredValue255 = new com.spire.presentation.packages.spruem((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprqy.spr_u2018_)), (com.spire.presentation.packages.spridn)((new com.spire.presentation.packages.sprocn((com.spire.presentation.packages.sprco)(recoveredValue129)))));
            com.spire.presentation.packages.spruem recoveredValue256 = recoveredValue255;
            com.spire.presentation.packages.sprlem recoveredValue257 = ((com.spire.presentation.packages.spruem)(recoveredValue256)).spr_u2509__u21C6_();
            java.lang.Object recoveredValue258 = ((java.util.Hashtable)(recoveredValue2)).put((java.lang.Object)(recoveredValue257), (java.lang.Object)(recoveredValue256));
            com.spire.presentation.packages.sprlem recoveredValue259 = com.spire.presentation.packages.sprqy.spr_u201C_;
            boolean recoveredValue260 = ((java.util.Hashtable)(recoveredValue2)).containsKey((java.lang.Object)(recoveredValue259));
            if ((recoveredValue260 ? 1 : 0) != 0) {
               com.spire.presentation.packages.sprlem recoveredValue261 = com.spire.presentation.packages.sprqy.spr_u2020_;
               boolean recoveredValue262 = ((java.util.Hashtable)(recoveredValue2)).containsKey((java.lang.Object)(recoveredValue261));
               if ((recoveredValue262 ? 1 : 0) != 0) {
                  com.spire.presentation.packages.sprlem recoveredValue263 = com.spire.presentation.packages.sprqy.spr_u2026_;
                  boolean recoveredValue264 = ((java.util.Hashtable)(recoveredValue2)).contains((java.lang.Object)(recoveredValue263));
                  if ((recoveredValue264 ? 1 : 0) != 0) {
                     return (java.util.Hashtable)(recoveredValue2);
                  } else {
                     com.spire.presentation.packages.spruem recoveredValue277 = new com.spire.presentation.packages.spruem((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprqy.spr_u2026_)), (com.spire.presentation.packages.spridn)((new com.spire.presentation.packages.sprocn((com.spire.presentation.packages.sprco)((new com.spire.presentation.packages.sprmmm((com.spire.presentation.packages.sprddm)(((com.spire.presentation.packages.sprddm)((java.lang.Object)((((java.util.Map)(arg0)).get((java.lang.Object)(("digestAlgID")))))))), (int)(1), (com.spire.presentation.packages.sprddm)(((com.spire.presentation.packages.sprddm)((java.lang.Object)((((java.util.Map)(arg0)).get((java.lang.Object)(("signatureAlgID")))))))))))))));
                     com.spire.presentation.packages.spruem recoveredValue278 = recoveredValue277;
                     com.spire.presentation.packages.sprlem recoveredValue279 = ((com.spire.presentation.packages.spruem)(recoveredValue278)).spr_u2509__u21C6_();
                     java.lang.Object recoveredValue280 = ((java.util.Hashtable)(recoveredValue2)).put((java.lang.Object)(recoveredValue279), (java.lang.Object)(recoveredValue278));
                     return (java.util.Hashtable)(recoveredValue2);
                  }
               } else {
                  java.lang.String recoveredValue281 = "digest";
                  java.lang.Object recoveredValue282 = ((java.util.Map)(arg0)).get((java.lang.Object)(recoveredValue281));
                  byte[] recoveredValue283 = (byte[])((java.lang.Object)(recoveredValue282));
                  byte[] recoveredValue284 = (byte[])((java.lang.Object)(recoveredValue283));
                  byte[] recoveredValue285 = recoveredValue284;
                  com.spire.presentation.packages.spruem recoveredValue292 = new com.spire.presentation.packages.spruem((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprqy.spr_u2020_)), (com.spire.presentation.packages.spridn)((new com.spire.presentation.packages.sprocn((com.spire.presentation.packages.sprco)((new com.spire.presentation.packages.sprfvg((byte[])(recoveredValue285))))))));
                  com.spire.presentation.packages.spruem recoveredValue293 = recoveredValue292;
                  com.spire.presentation.packages.sprlem recoveredValue294 = ((com.spire.presentation.packages.spruem)(recoveredValue293)).spr_u2509__u21C6_();
                  java.lang.Object recoveredValue295 = ((java.util.Hashtable)(recoveredValue2)).put((java.lang.Object)(recoveredValue294), (java.lang.Object)(recoveredValue293));
                  com.spire.presentation.packages.sprlem recoveredValue296 = com.spire.presentation.packages.sprqy.spr_u2026_;
                  boolean recoveredValue297 = ((java.util.Hashtable)(recoveredValue2)).contains((java.lang.Object)(recoveredValue296));
                  if ((recoveredValue297 ? 1 : 0) != 0) {
                     return (java.util.Hashtable)(recoveredValue2);
                  } else {
                     com.spire.presentation.packages.spruem recoveredValue310 = new com.spire.presentation.packages.spruem((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprqy.spr_u2026_)), (com.spire.presentation.packages.spridn)((new com.spire.presentation.packages.sprocn((com.spire.presentation.packages.sprco)((new com.spire.presentation.packages.sprmmm((com.spire.presentation.packages.sprddm)(((com.spire.presentation.packages.sprddm)((java.lang.Object)((((java.util.Map)(arg0)).get((java.lang.Object)(("digestAlgID")))))))), (int)(1), (com.spire.presentation.packages.sprddm)(((com.spire.presentation.packages.sprddm)((java.lang.Object)((((java.util.Map)(arg0)).get((java.lang.Object)(("signatureAlgID")))))))))))))));
                     com.spire.presentation.packages.spruem recoveredValue311 = recoveredValue310;
                     com.spire.presentation.packages.sprlem recoveredValue312 = ((com.spire.presentation.packages.spruem)(recoveredValue311)).spr_u2509__u21C6_();
                     java.lang.Object recoveredValue313 = ((java.util.Hashtable)(recoveredValue2)).put((java.lang.Object)(recoveredValue312), (java.lang.Object)(recoveredValue311));
                     return (java.util.Hashtable)(recoveredValue2);
                  }
               }
            } else {
               java.util.Date recoveredValue315 = new java.util.Date();
               java.util.Date recoveredValue316 = recoveredValue315;
               com.spire.presentation.packages.spruem recoveredValue323 = new com.spire.presentation.packages.spruem((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprqy.spr_u201C_)), (com.spire.presentation.packages.spridn)((new com.spire.presentation.packages.sprocn((com.spire.presentation.packages.sprco)((new com.spire.presentation.packages.sprstm((java.util.Date)(recoveredValue316))))))));
               com.spire.presentation.packages.spruem recoveredValue324 = recoveredValue323;
               com.spire.presentation.packages.sprlem recoveredValue325 = ((com.spire.presentation.packages.spruem)(recoveredValue324)).spr_u2509__u21C6_();
               java.lang.Object recoveredValue326 = ((java.util.Hashtable)(recoveredValue2)).put((java.lang.Object)(recoveredValue325), (java.lang.Object)(recoveredValue324));
               com.spire.presentation.packages.sprlem recoveredValue327 = com.spire.presentation.packages.sprqy.spr_u2020_;
               boolean recoveredValue328 = ((java.util.Hashtable)(recoveredValue2)).containsKey((java.lang.Object)(recoveredValue327));
               if ((recoveredValue328 ? 1 : 0) != 0) {
                  com.spire.presentation.packages.sprlem recoveredValue329 = com.spire.presentation.packages.sprqy.spr_u2026_;
                  boolean recoveredValue330 = ((java.util.Hashtable)(recoveredValue2)).contains((java.lang.Object)(recoveredValue329));
                  if ((recoveredValue330 ? 1 : 0) != 0) {
                     return (java.util.Hashtable)(recoveredValue2);
                  } else {
                     com.spire.presentation.packages.spruem recoveredValue343 = new com.spire.presentation.packages.spruem((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprqy.spr_u2026_)), (com.spire.presentation.packages.spridn)((new com.spire.presentation.packages.sprocn((com.spire.presentation.packages.sprco)((new com.spire.presentation.packages.sprmmm((com.spire.presentation.packages.sprddm)(((com.spire.presentation.packages.sprddm)((java.lang.Object)((((java.util.Map)(arg0)).get((java.lang.Object)(("digestAlgID")))))))), (int)(1), (com.spire.presentation.packages.sprddm)(((com.spire.presentation.packages.sprddm)((java.lang.Object)((((java.util.Map)(arg0)).get((java.lang.Object)(("signatureAlgID")))))))))))))));
                     com.spire.presentation.packages.spruem recoveredValue344 = recoveredValue343;
                     com.spire.presentation.packages.sprlem recoveredValue345 = ((com.spire.presentation.packages.spruem)(recoveredValue344)).spr_u2509__u21C6_();
                     java.lang.Object recoveredValue346 = ((java.util.Hashtable)(recoveredValue2)).put((java.lang.Object)(recoveredValue345), (java.lang.Object)(recoveredValue344));
                     return (java.util.Hashtable)(recoveredValue2);
                  }
               } else {
                  java.lang.String recoveredValue347 = "digest";
                  java.lang.Object recoveredValue348 = ((java.util.Map)(arg0)).get((java.lang.Object)(recoveredValue347));
                  byte[] recoveredValue349 = (byte[])((java.lang.Object)(recoveredValue348));
                  byte[] recoveredValue350 = (byte[])((java.lang.Object)(recoveredValue349));
                  byte[] recoveredValue351 = recoveredValue350;
                  com.spire.presentation.packages.spruem recoveredValue358 = new com.spire.presentation.packages.spruem((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprqy.spr_u2020_)), (com.spire.presentation.packages.spridn)((new com.spire.presentation.packages.sprocn((com.spire.presentation.packages.sprco)((new com.spire.presentation.packages.sprfvg((byte[])(recoveredValue351))))))));
                  com.spire.presentation.packages.spruem recoveredValue359 = recoveredValue358;
                  com.spire.presentation.packages.sprlem recoveredValue360 = ((com.spire.presentation.packages.spruem)(recoveredValue359)).spr_u2509__u21C6_();
                  java.lang.Object recoveredValue361 = ((java.util.Hashtable)(recoveredValue2)).put((java.lang.Object)(recoveredValue360), (java.lang.Object)(recoveredValue359));
                  com.spire.presentation.packages.sprlem recoveredValue362 = com.spire.presentation.packages.sprqy.spr_u2026_;
                  boolean recoveredValue363 = ((java.util.Hashtable)(recoveredValue2)).contains((java.lang.Object)(recoveredValue362));
                  if ((recoveredValue363 ? 1 : 0) != 0) {
                     return (java.util.Hashtable)(recoveredValue2);
                  } else {
                     com.spire.presentation.packages.spruem recoveredValue376 = new com.spire.presentation.packages.spruem((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprqy.spr_u2026_)), (com.spire.presentation.packages.spridn)((new com.spire.presentation.packages.sprocn((com.spire.presentation.packages.sprco)((new com.spire.presentation.packages.sprmmm((com.spire.presentation.packages.sprddm)(((com.spire.presentation.packages.sprddm)((java.lang.Object)((((java.util.Map)(arg0)).get((java.lang.Object)(("digestAlgID")))))))), (int)(1), (com.spire.presentation.packages.sprddm)(((com.spire.presentation.packages.sprddm)((java.lang.Object)((((java.util.Map)(arg0)).get((java.lang.Object)(("signatureAlgID")))))))))))))));
                     com.spire.presentation.packages.spruem recoveredValue377 = recoveredValue376;
                     com.spire.presentation.packages.sprlem recoveredValue378 = ((com.spire.presentation.packages.spruem)(recoveredValue377)).spr_u2509__u21C6_();
                     java.lang.Object recoveredValue379 = ((java.util.Hashtable)(recoveredValue2)).put((java.lang.Object)(recoveredValue378), (java.lang.Object)(recoveredValue377));
                     return (java.util.Hashtable)(recoveredValue2);
                  }
               }
            }
         }
      }
   }

   @Override
   public sprjpm spr_u2242_/* $VF was: spr≂ */(Map map) {
      return new sprjpm(this.spr_u2579__u21A1_/* $VF was: spr╹↡ */(map));
   }

   private static java.util.Hashtable spr_u2122__u21A0_(java.util.Hashtable arg0) {
      java.util.Hashtable recoveredValue1 = new java.util.Hashtable();
      java.util.Hashtable recoveredValue2 = recoveredValue1;
      java.util.Enumeration recoveredValue3 = ((java.util.Hashtable)(arg0)).keys();
      java.util.Enumeration recoveredValue4 = recoveredValue3;
      java.util.Enumeration recoveredValue5 = (java.util.Enumeration)(recoveredValue3);
      looprecoveredValue6: while (true) {
         boolean recoveredValue7 = ((java.util.Enumeration)(recoveredValue5)).hasMoreElements();
         if ((recoveredValue7 ? 1 : 0) == 0) {
            return (java.util.Hashtable)(recoveredValue2);
         } else {
            java.lang.Object recoveredValue8 = ((java.util.Enumeration)(recoveredValue4)).nextElement();
            java.lang.Object recoveredValue9 = recoveredValue8;
            java.lang.Object recoveredValue10 = ((java.util.Hashtable)(arg0)).get((java.lang.Object)(recoveredValue9));
            java.lang.Object recoveredValue11 = ((java.util.Hashtable)(recoveredValue2)).put((java.lang.Object)(recoveredValue9), (java.lang.Object)(recoveredValue10));
            java.util.Enumeration recoveredValue12 = (java.util.Enumeration)(recoveredValue4);
            recoveredValue5 = recoveredValue12;
            continue looprecoveredValue6;
         }
      }
   }
}
