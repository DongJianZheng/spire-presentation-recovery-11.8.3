package com.spire.presentation.packages;


import com.spire.presentation.packages.spra;
import com.spire.presentation.packages.spraa;
import com.spire.presentation.packages.sprao;
import com.spire.presentation.packages.sprate;
import com.spire.presentation.packages.spraud;
import com.spire.presentation.packages.sprbl;
import com.spire.presentation.packages.sprbsa;
import com.spire.presentation.packages.sprcwe;
import com.spire.presentation.packages.sprdpe;
import com.spire.presentation.packages.sprerd;
import com.spire.presentation.packages.sprere;
import com.spire.presentation.packages.sprfve;
import com.spire.presentation.packages.sprfya;
import com.spire.presentation.packages.sprgl;
import com.spire.presentation.packages.sprgre;
import com.spire.presentation.packages.sprhme;
import com.spire.presentation.packages.sprhoe;
import com.spire.presentation.packages.sprhse;
import com.spire.presentation.packages.sprhvd;
import com.spire.presentation.packages.sprije;
import com.spire.presentation.packages.sprkwe;
import com.spire.presentation.packages.sprlqd;
import com.spire.presentation.packages.sprlre;
import com.spire.presentation.packages.sprmpd;
import com.spire.presentation.packages.spro;
import com.spire.presentation.packages.sprone;
import com.spire.presentation.packages.sprpa;
import com.spire.presentation.packages.sprpod;
import com.spire.presentation.packages.sprtzd;
import com.spire.presentation.packages.spruua;
import com.spire.presentation.packages.sprwf;
import com.spire.presentation.packages.sprwvd;
import com.spire.presentation.packages.sprzwq;
import java.util.List;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class sprnpd extends spruua {
   private sprere spr_u2019_;
   private Map spr_u00B6_;
   private sprwvd spr_u201C_;
   private sprhvd spr_u2018_;
   private sprere spr_u2020_;
   private static final spraud spr_u2026_ = spraud.spr_u201D_;
   private sprhme spr_u203C_;
   private boolean spr_u201D_;
   private sprtzd spr_u2031_;

   public sprhvd spr_u2508__u21A0_/* $VF was: spr┈↠ */() {
      if (this.spr_u2018_ == null) {
         return null;
      }

      InputStream inputstream = sprerd.spr_u2539__u21A0_/* $VF was: spr┹↠ */(this.spr_u00B6_.values(), this.spr_u2018_.spr_u232D__u21A0_/* $VF was: spr⌭↠ */());
      return new sprhvd(this.spr_u2018_.spr_u322C__u20DD__uFEFF__u2014_/* $VF was: spr㈬⃝﻿— */(), inputstream);
   }

   public sprnpd(spraa spraa, byte[] abyte) throws sprlqd {
      this(spraa, new ByteArrayInputStream(abyte));
   }

   public int spr_u201D_/* $VF was: spr” */() {
      return this.spr_u203C_.spr_u201D_/* $VF was: spr” */().spr_u2540_/* $VF was: spr╀ */().intValue();
   }

   public sprnpd(spraa spraa, sprhvd sprhvd, InputStream inputstream) throws sprlqd {
      super(inputstream);

      try {
         this.spr_u2018_ = sprhvd;
         this.spr_u203C_ = sprhme.spr_u2531__u201C_/* $VF was: spr┱“ */(super.spr_u2031_.spr_u2591__u222B_/* $VF was: spr░∫ */(16));
         this.spr_u00B6_ = new HashMap();
         sprbl sprbl = this.spr_u203C_.spr_u25A8__u21C7_/* $VF was: spr▨⇇ */();

         spra spra;
         while ((spra = sprbl.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */()) != null) {
            sprije sprije = com.spire.presentation.packages.sprije.spr_u2531__u201C_/* $VF was: spr┱“ */(spra);

            try {
               sprpa sprpa;
               if ((sprpa = spraa.spr_u2446_/* $VF was: spr⑆ */(sprije)) != null) {
                  this.spr_u00B6_.put(sprije.spr_u250F_/* $VF was: spr┏ */(), sprpa);
               }
            } catch (sprfya sprfya) {
            }
         }

         sprgre sprgre;
         sprhvd sprhvdx;
         label37: {
            sprwf sprwf;
            if ((sprwf = (sprwf)(sprgre = this.spr_u203C_.spr_u2579__u21C6_/* $VF was: spr╹⇆ */()).spr_u2591__u222B_/* $VF was: spr░∫ */(4)) != null) {
               sprhvd sprhvdxx = new sprhvd(sprgre.spr_u322C__u20DD__uFEFF__u2014_/* $VF was: spr㈬⃝﻿— */().spr_u2539__u2018_/* $VF was: spr┹‘ */(), sprwf.spr_u2578__uFEFF__u2014_/* $VF was: spr╸﻿— */());
               if (this.spr_u2018_ == null) {
                  sprhvdx = sprhvd;
                  this.spr_u2018_ = sprhvdxx;
                  break label37;
               }

               sprhvdxx.spr_u252E__u21A1_/* $VF was: spr┮↡ */();
            }

            sprhvdx = sprhvd;
         }

         if (sprhvdx == null) {
            this.spr_u2031_ = sprgre.spr_u322C__u20DD__uFEFF__u2014_/* $VF was: spr㈬⃝﻿— */();
         } else {
            this.spr_u2031_ = this.spr_u2018_.spr_u322C__u20DD__uFEFF__u2014_/* $VF was: spr㈬⃝﻿— */();
         }
      } catch (IOException ioexception) {
         throw new sprlqd(
            new StringBuilder().insert(0, sprmpd.spr_u2156__u201C_/* $VF was: spr⅖“ */("M@\u0004J\\LA_PFKA\u001e\u000f")).append(ioexception.getMessage()).toString(),
            ioexception
         );
      }
   }

   public sprnpd(spraa spraa, sprhvd sprhvd, byte[] abyte) throws sprlqd {
      this(spraa, sprhvd, new ByteArrayInputStream(abyte));
   }

   public spro spr_u233B__u2021_/* $VF was: spr⌻‡ */() throws sprlqd {
      this.spr_u2520__u21A0_/* $VF was: spr┠↠ */();
      return spr_u2026_.spr_u258D__u21A1_/* $VF was: spr▍↡ */(this.spr_u2020_);
   }

      public static java.io.OutputStream spr_u2447__u21A0_(java.io.InputStream arg0, com.spire.presentation.packages.spro arg1, com.spire.presentation.packages.spro arg2, com.spire.presentation.packages.spro arg3, java.io.OutputStream arg4) throws com.spire.presentation.packages.sprlqd, java.io.IOException {
      com.spire.presentation.packages.sprkwe recoveredValue1 = new com.spire.presentation.packages.sprkwe((java.io.InputStream)(arg0));
      com.spire.presentation.packages.sprkwe recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprgre recoveredValue6 = new com.spire.presentation.packages.sprgre((com.spire.presentation.packages.sprao)(((com.spire.presentation.packages.sprao)((java.lang.Object)((((com.spire.presentation.packages.sprkwe)(recoveredValue2)).spr_u2500__uFEFF__u2014_()))))));
      com.spire.presentation.packages.spra recoveredValue7 = ((com.spire.presentation.packages.sprgre)(recoveredValue6)).spr_u2591__u222B_((int)(16));
      com.spire.presentation.packages.sprhme recoveredValue8 = com.spire.presentation.packages.sprhme.spr_u2531__u201C_((java.lang.Object)(recoveredValue7));
      com.spire.presentation.packages.sprhme recoveredValue9 = recoveredValue8;
      com.spire.presentation.packages.sprhoe recoveredValue11 = new com.spire.presentation.packages.sprhoe((java.io.OutputStream)(arg4));
      com.spire.presentation.packages.sprhoe recoveredValue12 = recoveredValue11;
      com.spire.presentation.packages.sprtzd recoveredValue13 = com.spire.presentation.packages.sprgl.spr_u201D_;
      ((com.spire.presentation.packages.sprhoe)(recoveredValue11)).spr_u2585__u21C6_((com.spire.presentation.packages.spra)(recoveredValue13));
      com.spire.presentation.packages.sprhoe recoveredValue16 = new com.spire.presentation.packages.sprhoe((java.io.OutputStream)((((com.spire.presentation.packages.sprhoe)(recoveredValue12)).spr_u2578__u21C6_())), (int)(0), (boolean)(((1 & 1) != 0)));
      com.spire.presentation.packages.sprhoe recoveredValue17 = recoveredValue16;
      com.spire.presentation.packages.sprooe recoveredValue18 = ((com.spire.presentation.packages.sprhme)(recoveredValue9)).spr_u201D_();
      ((com.spire.presentation.packages.sprhoe)(recoveredValue16)).spr_u2585__u21C6_((com.spire.presentation.packages.spra)(recoveredValue18));
      java.io.OutputStream recoveredValue19 = ((com.spire.presentation.packages.sprhoe)(recoveredValue16)).spr_u2578__u21C6_();
      com.spire.presentation.packages.sprbl recoveredValue20 = ((com.spire.presentation.packages.sprhme)(recoveredValue9)).spr_u25A8__u21C7_();
      com.spire.presentation.packages.sprvva recoveredValue21 = ((com.spire.presentation.packages.sprbl)(recoveredValue20)).spr_u201C_();
      byte[] recoveredValue22 = ((com.spire.presentation.packages.sprvva)(recoveredValue21)).spr_u2018_();
      ((java.io.OutputStream)(recoveredValue19)).write((byte[])(recoveredValue22));
      com.spire.presentation.packages.sprgre recoveredValue23 = ((com.spire.presentation.packages.sprhme)(recoveredValue9)).spr_u2579__u21C6_();
      com.spire.presentation.packages.sprgre recoveredValue24 = recoveredValue23;
      com.spire.presentation.packages.sprhoe recoveredValue27 = new com.spire.presentation.packages.sprhoe((java.io.OutputStream)((((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u2578__u21C6_())));
      com.spire.presentation.packages.sprhoe recoveredValue28 = recoveredValue27;
      com.spire.presentation.packages.sprtzd recoveredValue29 = ((com.spire.presentation.packages.sprgre)(recoveredValue24)).spr_u322C__u20DD__uFEFF__u2014_();
      ((com.spire.presentation.packages.sprhoe)(recoveredValue28)).spr_u2585__u21C6_((com.spire.presentation.packages.spra)(recoveredValue29));
      java.io.OutputStream recoveredValue30 = ((com.spire.presentation.packages.sprhoe)(recoveredValue28)).spr_u2578__u21C6_();
      com.spire.presentation.packages.sprnpd.spr_u2103__u21A1_((com.spire.presentation.packages.sprgre)(recoveredValue24), (java.io.OutputStream)(recoveredValue30));
      ((com.spire.presentation.packages.sprhoe)(recoveredValue28)).spr_u222C__uFEFF__u2014_();
      com.spire.presentation.packages.sprbl recoveredValue31 = ((com.spire.presentation.packages.sprhme)(recoveredValue9)).spr_u233B__u2021_();
      com.spire.presentation.packages.sprere recoveredValue32 = com.spire.presentation.packages.sprnpd.spr_u2590__u21A1_((com.spire.presentation.packages.sprbl)(recoveredValue31));
      com.spire.presentation.packages.sprbl recoveredValue33 = ((com.spire.presentation.packages.sprhme)(recoveredValue9)).spr_u2521__u21C7_();
      com.spire.presentation.packages.sprere recoveredValue34 = com.spire.presentation.packages.sprnpd.spr_u2590__u21A1_((com.spire.presentation.packages.sprbl)(recoveredValue33));
      if (arg1 != null) {
         java.util.ArrayList recoveredValue36 = new java.util.ArrayList();
         java.util.ArrayList recoveredValue37 = recoveredValue36;
         if (arg1 == null) {
            if (arg3 == null) {
               com.spire.presentation.packages.sprere recoveredValue38 = com.spire.presentation.packages.sprerd.spr_u25D0__u21A0_((java.util.List)(recoveredValue37));
               com.spire.presentation.packages.sprere recoveredValue39 = recoveredValue38;
               int recoveredValue40 = ((com.spire.presentation.packages.sprere)(recoveredValue38)).spr_u2339_();
               if (recoveredValue40 <= 0) {
                  if (arg2 == null) {
                     java.io.OutputStream recoveredValue41 = ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u2578__u21C6_();
                     com.spire.presentation.packages.sprbl recoveredValue42 = ((com.spire.presentation.packages.sprhme)(recoveredValue9)).spr_u25A8__u21A1_();
                     com.spire.presentation.packages.sprvva recoveredValue43 = ((com.spire.presentation.packages.sprbl)(recoveredValue42)).spr_u201C_();
                     byte[] recoveredValue44 = ((com.spire.presentation.packages.sprvva)(recoveredValue43)).spr_u2018_();
                     ((java.io.OutputStream)(recoveredValue41)).write((byte[])(recoveredValue44));
                     ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                     ((com.spire.presentation.packages.sprhoe)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                     return (java.io.OutputStream)(arg4);
                  } else {
                     java.util.List recoveredValue45 = com.spire.presentation.packages.sprerd.spr_u257F__u21A0_((com.spire.presentation.packages.spro)(arg2));
                     com.spire.presentation.packages.sprere recoveredValue46 = com.spire.presentation.packages.sprerd.spr_u25D0__u21A0_((java.util.List)(recoveredValue45));
                     com.spire.presentation.packages.sprere recoveredValue47 = recoveredValue46;
                     int recoveredValue48 = ((com.spire.presentation.packages.sprere)(recoveredValue46)).spr_u2339_();
                     if (recoveredValue48 <= 0) {
                        java.io.OutputStream recoveredValue49 = ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u2578__u21C6_();
                        com.spire.presentation.packages.sprbl recoveredValue50 = ((com.spire.presentation.packages.sprhme)(recoveredValue9)).spr_u25A8__u21A1_();
                        com.spire.presentation.packages.sprvva recoveredValue51 = ((com.spire.presentation.packages.sprbl)(recoveredValue50)).spr_u201C_();
                        byte[] recoveredValue52 = ((com.spire.presentation.packages.sprvva)(recoveredValue51)).spr_u2018_();
                        ((java.io.OutputStream)(recoveredValue49)).write((byte[])(recoveredValue52));
                        ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                        ((com.spire.presentation.packages.sprhoe)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                        return (java.io.OutputStream)(arg4);
                     } else {
                        java.io.OutputStream recoveredValue53 = ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u2578__u21C6_();
                        com.spire.presentation.packages.sprhse recoveredValue55 = new com.spire.presentation.packages.sprhse((boolean)(((0 & 1) != 0)), (int)(1), (com.spire.presentation.packages.spra)(recoveredValue47));
                        byte[] recoveredValue56 = ((com.spire.presentation.packages.sprhse)(recoveredValue55)).spr_u2018_();
                        ((java.io.OutputStream)(recoveredValue53)).write((byte[])(recoveredValue56));
                        java.io.OutputStream recoveredValue57 = ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u2578__u21C6_();
                        com.spire.presentation.packages.sprbl recoveredValue58 = ((com.spire.presentation.packages.sprhme)(recoveredValue9)).spr_u25A8__u21A1_();
                        com.spire.presentation.packages.sprvva recoveredValue59 = ((com.spire.presentation.packages.sprbl)(recoveredValue58)).spr_u201C_();
                        byte[] recoveredValue60 = ((com.spire.presentation.packages.sprvva)(recoveredValue59)).spr_u2018_();
                        ((java.io.OutputStream)(recoveredValue57)).write((byte[])(recoveredValue60));
                        ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                        ((com.spire.presentation.packages.sprhoe)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                        return (java.io.OutputStream)(arg4);
                     }
                  }
               } else {
                  java.io.OutputStream recoveredValue61 = ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u2578__u21C6_();
                  com.spire.presentation.packages.sprhse recoveredValue63 = new com.spire.presentation.packages.sprhse((boolean)(((0 & 1) != 0)), (int)(0), (com.spire.presentation.packages.spra)(recoveredValue39));
                  byte[] recoveredValue64 = ((com.spire.presentation.packages.sprhse)(recoveredValue63)).spr_u2018_();
                  ((java.io.OutputStream)(recoveredValue61)).write((byte[])(recoveredValue64));
                  if (arg2 == null) {
                     java.io.OutputStream recoveredValue65 = ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u2578__u21C6_();
                     com.spire.presentation.packages.sprbl recoveredValue66 = ((com.spire.presentation.packages.sprhme)(recoveredValue9)).spr_u25A8__u21A1_();
                     com.spire.presentation.packages.sprvva recoveredValue67 = ((com.spire.presentation.packages.sprbl)(recoveredValue66)).spr_u201C_();
                     byte[] recoveredValue68 = ((com.spire.presentation.packages.sprvva)(recoveredValue67)).spr_u2018_();
                     ((java.io.OutputStream)(recoveredValue65)).write((byte[])(recoveredValue68));
                     ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                     ((com.spire.presentation.packages.sprhoe)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                     return (java.io.OutputStream)(arg4);
                  } else {
                     java.util.List recoveredValue69 = com.spire.presentation.packages.sprerd.spr_u257F__u21A0_((com.spire.presentation.packages.spro)(arg2));
                     com.spire.presentation.packages.sprere recoveredValue70 = com.spire.presentation.packages.sprerd.spr_u25D0__u21A0_((java.util.List)(recoveredValue69));
                     com.spire.presentation.packages.sprere recoveredValue71 = recoveredValue70;
                     int recoveredValue72 = ((com.spire.presentation.packages.sprere)(recoveredValue70)).spr_u2339_();
                     if (recoveredValue72 <= 0) {
                        java.io.OutputStream recoveredValue73 = ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u2578__u21C6_();
                        com.spire.presentation.packages.sprbl recoveredValue74 = ((com.spire.presentation.packages.sprhme)(recoveredValue9)).spr_u25A8__u21A1_();
                        com.spire.presentation.packages.sprvva recoveredValue75 = ((com.spire.presentation.packages.sprbl)(recoveredValue74)).spr_u201C_();
                        byte[] recoveredValue76 = ((com.spire.presentation.packages.sprvva)(recoveredValue75)).spr_u2018_();
                        ((java.io.OutputStream)(recoveredValue73)).write((byte[])(recoveredValue76));
                        ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                        ((com.spire.presentation.packages.sprhoe)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                        return (java.io.OutputStream)(arg4);
                     } else {
                        java.io.OutputStream recoveredValue77 = ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u2578__u21C6_();
                        com.spire.presentation.packages.sprhse recoveredValue79 = new com.spire.presentation.packages.sprhse((boolean)(((0 & 1) != 0)), (int)(1), (com.spire.presentation.packages.spra)(recoveredValue71));
                        byte[] recoveredValue80 = ((com.spire.presentation.packages.sprhse)(recoveredValue79)).spr_u2018_();
                        ((java.io.OutputStream)(recoveredValue77)).write((byte[])(recoveredValue80));
                        java.io.OutputStream recoveredValue81 = ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u2578__u21C6_();
                        com.spire.presentation.packages.sprbl recoveredValue82 = ((com.spire.presentation.packages.sprhme)(recoveredValue9)).spr_u25A8__u21A1_();
                        com.spire.presentation.packages.sprvva recoveredValue83 = ((com.spire.presentation.packages.sprbl)(recoveredValue82)).spr_u201C_();
                        byte[] recoveredValue84 = ((com.spire.presentation.packages.sprvva)(recoveredValue83)).spr_u2018_();
                        ((java.io.OutputStream)(recoveredValue81)).write((byte[])(recoveredValue84));
                        ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                        ((com.spire.presentation.packages.sprhoe)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                        return (java.io.OutputStream)(arg4);
                     }
                  }
               }
            } else {
               java.util.List recoveredValue85 = com.spire.presentation.packages.sprerd.spr_u257D__u21A1_((com.spire.presentation.packages.spro)(arg3));
               boolean recoveredValue86 = ((java.util.List)(recoveredValue37)).addAll((java.util.Collection)(recoveredValue85));
               com.spire.presentation.packages.sprere recoveredValue87 = com.spire.presentation.packages.sprerd.spr_u25D0__u21A0_((java.util.List)(recoveredValue37));
               com.spire.presentation.packages.sprere recoveredValue88 = recoveredValue87;
               int recoveredValue89 = ((com.spire.presentation.packages.sprere)(recoveredValue87)).spr_u2339_();
               if (recoveredValue89 <= 0) {
                  if (arg2 == null) {
                     java.io.OutputStream recoveredValue90 = ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u2578__u21C6_();
                     com.spire.presentation.packages.sprbl recoveredValue91 = ((com.spire.presentation.packages.sprhme)(recoveredValue9)).spr_u25A8__u21A1_();
                     com.spire.presentation.packages.sprvva recoveredValue92 = ((com.spire.presentation.packages.sprbl)(recoveredValue91)).spr_u201C_();
                     byte[] recoveredValue93 = ((com.spire.presentation.packages.sprvva)(recoveredValue92)).spr_u2018_();
                     ((java.io.OutputStream)(recoveredValue90)).write((byte[])(recoveredValue93));
                     ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                     ((com.spire.presentation.packages.sprhoe)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                     return (java.io.OutputStream)(arg4);
                  } else {
                     java.util.List recoveredValue94 = com.spire.presentation.packages.sprerd.spr_u257F__u21A0_((com.spire.presentation.packages.spro)(arg2));
                     com.spire.presentation.packages.sprere recoveredValue95 = com.spire.presentation.packages.sprerd.spr_u25D0__u21A0_((java.util.List)(recoveredValue94));
                     com.spire.presentation.packages.sprere recoveredValue96 = recoveredValue95;
                     int recoveredValue97 = ((com.spire.presentation.packages.sprere)(recoveredValue95)).spr_u2339_();
                     if (recoveredValue97 <= 0) {
                        java.io.OutputStream recoveredValue98 = ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u2578__u21C6_();
                        com.spire.presentation.packages.sprbl recoveredValue99 = ((com.spire.presentation.packages.sprhme)(recoveredValue9)).spr_u25A8__u21A1_();
                        com.spire.presentation.packages.sprvva recoveredValue100 = ((com.spire.presentation.packages.sprbl)(recoveredValue99)).spr_u201C_();
                        byte[] recoveredValue101 = ((com.spire.presentation.packages.sprvva)(recoveredValue100)).spr_u2018_();
                        ((java.io.OutputStream)(recoveredValue98)).write((byte[])(recoveredValue101));
                        ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                        ((com.spire.presentation.packages.sprhoe)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                        return (java.io.OutputStream)(arg4);
                     } else {
                        java.io.OutputStream recoveredValue102 = ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u2578__u21C6_();
                        com.spire.presentation.packages.sprhse recoveredValue104 = new com.spire.presentation.packages.sprhse((boolean)(((0 & 1) != 0)), (int)(1), (com.spire.presentation.packages.spra)(recoveredValue96));
                        byte[] recoveredValue105 = ((com.spire.presentation.packages.sprhse)(recoveredValue104)).spr_u2018_();
                        ((java.io.OutputStream)(recoveredValue102)).write((byte[])(recoveredValue105));
                        java.io.OutputStream recoveredValue106 = ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u2578__u21C6_();
                        com.spire.presentation.packages.sprbl recoveredValue107 = ((com.spire.presentation.packages.sprhme)(recoveredValue9)).spr_u25A8__u21A1_();
                        com.spire.presentation.packages.sprvva recoveredValue108 = ((com.spire.presentation.packages.sprbl)(recoveredValue107)).spr_u201C_();
                        byte[] recoveredValue109 = ((com.spire.presentation.packages.sprvva)(recoveredValue108)).spr_u2018_();
                        ((java.io.OutputStream)(recoveredValue106)).write((byte[])(recoveredValue109));
                        ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                        ((com.spire.presentation.packages.sprhoe)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                        return (java.io.OutputStream)(arg4);
                     }
                  }
               } else {
                  java.io.OutputStream recoveredValue110 = ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u2578__u21C6_();
                  com.spire.presentation.packages.sprhse recoveredValue112 = new com.spire.presentation.packages.sprhse((boolean)(((0 & 1) != 0)), (int)(0), (com.spire.presentation.packages.spra)(recoveredValue88));
                  byte[] recoveredValue113 = ((com.spire.presentation.packages.sprhse)(recoveredValue112)).spr_u2018_();
                  ((java.io.OutputStream)(recoveredValue110)).write((byte[])(recoveredValue113));
                  if (arg2 == null) {
                     java.io.OutputStream recoveredValue114 = ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u2578__u21C6_();
                     com.spire.presentation.packages.sprbl recoveredValue115 = ((com.spire.presentation.packages.sprhme)(recoveredValue9)).spr_u25A8__u21A1_();
                     com.spire.presentation.packages.sprvva recoveredValue116 = ((com.spire.presentation.packages.sprbl)(recoveredValue115)).spr_u201C_();
                     byte[] recoveredValue117 = ((com.spire.presentation.packages.sprvva)(recoveredValue116)).spr_u2018_();
                     ((java.io.OutputStream)(recoveredValue114)).write((byte[])(recoveredValue117));
                     ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                     ((com.spire.presentation.packages.sprhoe)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                     return (java.io.OutputStream)(arg4);
                  } else {
                     java.util.List recoveredValue118 = com.spire.presentation.packages.sprerd.spr_u257F__u21A0_((com.spire.presentation.packages.spro)(arg2));
                     com.spire.presentation.packages.sprere recoveredValue119 = com.spire.presentation.packages.sprerd.spr_u25D0__u21A0_((java.util.List)(recoveredValue118));
                     com.spire.presentation.packages.sprere recoveredValue120 = recoveredValue119;
                     int recoveredValue121 = ((com.spire.presentation.packages.sprere)(recoveredValue119)).spr_u2339_();
                     if (recoveredValue121 <= 0) {
                        java.io.OutputStream recoveredValue122 = ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u2578__u21C6_();
                        com.spire.presentation.packages.sprbl recoveredValue123 = ((com.spire.presentation.packages.sprhme)(recoveredValue9)).spr_u25A8__u21A1_();
                        com.spire.presentation.packages.sprvva recoveredValue124 = ((com.spire.presentation.packages.sprbl)(recoveredValue123)).spr_u201C_();
                        byte[] recoveredValue125 = ((com.spire.presentation.packages.sprvva)(recoveredValue124)).spr_u2018_();
                        ((java.io.OutputStream)(recoveredValue122)).write((byte[])(recoveredValue125));
                        ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                        ((com.spire.presentation.packages.sprhoe)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                        return (java.io.OutputStream)(arg4);
                     } else {
                        java.io.OutputStream recoveredValue126 = ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u2578__u21C6_();
                        com.spire.presentation.packages.sprhse recoveredValue128 = new com.spire.presentation.packages.sprhse((boolean)(((0 & 1) != 0)), (int)(1), (com.spire.presentation.packages.spra)(recoveredValue120));
                        byte[] recoveredValue129 = ((com.spire.presentation.packages.sprhse)(recoveredValue128)).spr_u2018_();
                        ((java.io.OutputStream)(recoveredValue126)).write((byte[])(recoveredValue129));
                        java.io.OutputStream recoveredValue130 = ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u2578__u21C6_();
                        com.spire.presentation.packages.sprbl recoveredValue131 = ((com.spire.presentation.packages.sprhme)(recoveredValue9)).spr_u25A8__u21A1_();
                        com.spire.presentation.packages.sprvva recoveredValue132 = ((com.spire.presentation.packages.sprbl)(recoveredValue131)).spr_u201C_();
                        byte[] recoveredValue133 = ((com.spire.presentation.packages.sprvva)(recoveredValue132)).spr_u2018_();
                        ((java.io.OutputStream)(recoveredValue130)).write((byte[])(recoveredValue133));
                        ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                        ((com.spire.presentation.packages.sprhoe)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                        return (java.io.OutputStream)(arg4);
                     }
                  }
               }
            }
         } else {
            java.util.List recoveredValue134 = com.spire.presentation.packages.sprerd.spr_u2242__u21A0_((com.spire.presentation.packages.spro)(arg1));
            boolean recoveredValue135 = ((java.util.List)(recoveredValue37)).addAll((java.util.Collection)(recoveredValue134));
            if (arg3 == null) {
               com.spire.presentation.packages.sprere recoveredValue136 = com.spire.presentation.packages.sprerd.spr_u25D0__u21A0_((java.util.List)(recoveredValue37));
               com.spire.presentation.packages.sprere recoveredValue137 = recoveredValue136;
               int recoveredValue138 = ((com.spire.presentation.packages.sprere)(recoveredValue136)).spr_u2339_();
               if (recoveredValue138 <= 0) {
                  if (arg2 == null) {
                     java.io.OutputStream recoveredValue139 = ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u2578__u21C6_();
                     com.spire.presentation.packages.sprbl recoveredValue140 = ((com.spire.presentation.packages.sprhme)(recoveredValue9)).spr_u25A8__u21A1_();
                     com.spire.presentation.packages.sprvva recoveredValue141 = ((com.spire.presentation.packages.sprbl)(recoveredValue140)).spr_u201C_();
                     byte[] recoveredValue142 = ((com.spire.presentation.packages.sprvva)(recoveredValue141)).spr_u2018_();
                     ((java.io.OutputStream)(recoveredValue139)).write((byte[])(recoveredValue142));
                     ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                     ((com.spire.presentation.packages.sprhoe)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                     return (java.io.OutputStream)(arg4);
                  } else {
                     java.util.List recoveredValue143 = com.spire.presentation.packages.sprerd.spr_u257F__u21A0_((com.spire.presentation.packages.spro)(arg2));
                     com.spire.presentation.packages.sprere recoveredValue144 = com.spire.presentation.packages.sprerd.spr_u25D0__u21A0_((java.util.List)(recoveredValue143));
                     com.spire.presentation.packages.sprere recoveredValue145 = recoveredValue144;
                     int recoveredValue146 = ((com.spire.presentation.packages.sprere)(recoveredValue144)).spr_u2339_();
                     if (recoveredValue146 <= 0) {
                        java.io.OutputStream recoveredValue147 = ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u2578__u21C6_();
                        com.spire.presentation.packages.sprbl recoveredValue148 = ((com.spire.presentation.packages.sprhme)(recoveredValue9)).spr_u25A8__u21A1_();
                        com.spire.presentation.packages.sprvva recoveredValue149 = ((com.spire.presentation.packages.sprbl)(recoveredValue148)).spr_u201C_();
                        byte[] recoveredValue150 = ((com.spire.presentation.packages.sprvva)(recoveredValue149)).spr_u2018_();
                        ((java.io.OutputStream)(recoveredValue147)).write((byte[])(recoveredValue150));
                        ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                        ((com.spire.presentation.packages.sprhoe)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                        return (java.io.OutputStream)(arg4);
                     } else {
                        java.io.OutputStream recoveredValue151 = ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u2578__u21C6_();
                        com.spire.presentation.packages.sprhse recoveredValue153 = new com.spire.presentation.packages.sprhse((boolean)(((0 & 1) != 0)), (int)(1), (com.spire.presentation.packages.spra)(recoveredValue145));
                        byte[] recoveredValue154 = ((com.spire.presentation.packages.sprhse)(recoveredValue153)).spr_u2018_();
                        ((java.io.OutputStream)(recoveredValue151)).write((byte[])(recoveredValue154));
                        java.io.OutputStream recoveredValue155 = ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u2578__u21C6_();
                        com.spire.presentation.packages.sprbl recoveredValue156 = ((com.spire.presentation.packages.sprhme)(recoveredValue9)).spr_u25A8__u21A1_();
                        com.spire.presentation.packages.sprvva recoveredValue157 = ((com.spire.presentation.packages.sprbl)(recoveredValue156)).spr_u201C_();
                        byte[] recoveredValue158 = ((com.spire.presentation.packages.sprvva)(recoveredValue157)).spr_u2018_();
                        ((java.io.OutputStream)(recoveredValue155)).write((byte[])(recoveredValue158));
                        ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                        ((com.spire.presentation.packages.sprhoe)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                        return (java.io.OutputStream)(arg4);
                     }
                  }
               } else {
                  java.io.OutputStream recoveredValue159 = ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u2578__u21C6_();
                  com.spire.presentation.packages.sprhse recoveredValue161 = new com.spire.presentation.packages.sprhse((boolean)(((0 & 1) != 0)), (int)(0), (com.spire.presentation.packages.spra)(recoveredValue137));
                  byte[] recoveredValue162 = ((com.spire.presentation.packages.sprhse)(recoveredValue161)).spr_u2018_();
                  ((java.io.OutputStream)(recoveredValue159)).write((byte[])(recoveredValue162));
                  if (arg2 == null) {
                     java.io.OutputStream recoveredValue163 = ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u2578__u21C6_();
                     com.spire.presentation.packages.sprbl recoveredValue164 = ((com.spire.presentation.packages.sprhme)(recoveredValue9)).spr_u25A8__u21A1_();
                     com.spire.presentation.packages.sprvva recoveredValue165 = ((com.spire.presentation.packages.sprbl)(recoveredValue164)).spr_u201C_();
                     byte[] recoveredValue166 = ((com.spire.presentation.packages.sprvva)(recoveredValue165)).spr_u2018_();
                     ((java.io.OutputStream)(recoveredValue163)).write((byte[])(recoveredValue166));
                     ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                     ((com.spire.presentation.packages.sprhoe)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                     return (java.io.OutputStream)(arg4);
                  } else {
                     java.util.List recoveredValue167 = com.spire.presentation.packages.sprerd.spr_u257F__u21A0_((com.spire.presentation.packages.spro)(arg2));
                     com.spire.presentation.packages.sprere recoveredValue168 = com.spire.presentation.packages.sprerd.spr_u25D0__u21A0_((java.util.List)(recoveredValue167));
                     com.spire.presentation.packages.sprere recoveredValue169 = recoveredValue168;
                     int recoveredValue170 = ((com.spire.presentation.packages.sprere)(recoveredValue168)).spr_u2339_();
                     if (recoveredValue170 <= 0) {
                        java.io.OutputStream recoveredValue171 = ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u2578__u21C6_();
                        com.spire.presentation.packages.sprbl recoveredValue172 = ((com.spire.presentation.packages.sprhme)(recoveredValue9)).spr_u25A8__u21A1_();
                        com.spire.presentation.packages.sprvva recoveredValue173 = ((com.spire.presentation.packages.sprbl)(recoveredValue172)).spr_u201C_();
                        byte[] recoveredValue174 = ((com.spire.presentation.packages.sprvva)(recoveredValue173)).spr_u2018_();
                        ((java.io.OutputStream)(recoveredValue171)).write((byte[])(recoveredValue174));
                        ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                        ((com.spire.presentation.packages.sprhoe)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                        return (java.io.OutputStream)(arg4);
                     } else {
                        java.io.OutputStream recoveredValue175 = ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u2578__u21C6_();
                        com.spire.presentation.packages.sprhse recoveredValue177 = new com.spire.presentation.packages.sprhse((boolean)(((0 & 1) != 0)), (int)(1), (com.spire.presentation.packages.spra)(recoveredValue169));
                        byte[] recoveredValue178 = ((com.spire.presentation.packages.sprhse)(recoveredValue177)).spr_u2018_();
                        ((java.io.OutputStream)(recoveredValue175)).write((byte[])(recoveredValue178));
                        java.io.OutputStream recoveredValue179 = ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u2578__u21C6_();
                        com.spire.presentation.packages.sprbl recoveredValue180 = ((com.spire.presentation.packages.sprhme)(recoveredValue9)).spr_u25A8__u21A1_();
                        com.spire.presentation.packages.sprvva recoveredValue181 = ((com.spire.presentation.packages.sprbl)(recoveredValue180)).spr_u201C_();
                        byte[] recoveredValue182 = ((com.spire.presentation.packages.sprvva)(recoveredValue181)).spr_u2018_();
                        ((java.io.OutputStream)(recoveredValue179)).write((byte[])(recoveredValue182));
                        ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                        ((com.spire.presentation.packages.sprhoe)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                        return (java.io.OutputStream)(arg4);
                     }
                  }
               }
            } else {
               java.util.List recoveredValue183 = com.spire.presentation.packages.sprerd.spr_u257D__u21A1_((com.spire.presentation.packages.spro)(arg3));
               boolean recoveredValue184 = ((java.util.List)(recoveredValue37)).addAll((java.util.Collection)(recoveredValue183));
               com.spire.presentation.packages.sprere recoveredValue185 = com.spire.presentation.packages.sprerd.spr_u25D0__u21A0_((java.util.List)(recoveredValue37));
               com.spire.presentation.packages.sprere recoveredValue186 = recoveredValue185;
               int recoveredValue187 = ((com.spire.presentation.packages.sprere)(recoveredValue185)).spr_u2339_();
               if (recoveredValue187 <= 0) {
                  if (arg2 == null) {
                     java.io.OutputStream recoveredValue188 = ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u2578__u21C6_();
                     com.spire.presentation.packages.sprbl recoveredValue189 = ((com.spire.presentation.packages.sprhme)(recoveredValue9)).spr_u25A8__u21A1_();
                     com.spire.presentation.packages.sprvva recoveredValue190 = ((com.spire.presentation.packages.sprbl)(recoveredValue189)).spr_u201C_();
                     byte[] recoveredValue191 = ((com.spire.presentation.packages.sprvva)(recoveredValue190)).spr_u2018_();
                     ((java.io.OutputStream)(recoveredValue188)).write((byte[])(recoveredValue191));
                     ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                     ((com.spire.presentation.packages.sprhoe)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                     return (java.io.OutputStream)(arg4);
                  } else {
                     java.util.List recoveredValue192 = com.spire.presentation.packages.sprerd.spr_u257F__u21A0_((com.spire.presentation.packages.spro)(arg2));
                     com.spire.presentation.packages.sprere recoveredValue193 = com.spire.presentation.packages.sprerd.spr_u25D0__u21A0_((java.util.List)(recoveredValue192));
                     com.spire.presentation.packages.sprere recoveredValue194 = recoveredValue193;
                     int recoveredValue195 = ((com.spire.presentation.packages.sprere)(recoveredValue193)).spr_u2339_();
                     if (recoveredValue195 <= 0) {
                        java.io.OutputStream recoveredValue196 = ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u2578__u21C6_();
                        com.spire.presentation.packages.sprbl recoveredValue197 = ((com.spire.presentation.packages.sprhme)(recoveredValue9)).spr_u25A8__u21A1_();
                        com.spire.presentation.packages.sprvva recoveredValue198 = ((com.spire.presentation.packages.sprbl)(recoveredValue197)).spr_u201C_();
                        byte[] recoveredValue199 = ((com.spire.presentation.packages.sprvva)(recoveredValue198)).spr_u2018_();
                        ((java.io.OutputStream)(recoveredValue196)).write((byte[])(recoveredValue199));
                        ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                        ((com.spire.presentation.packages.sprhoe)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                        return (java.io.OutputStream)(arg4);
                     } else {
                        java.io.OutputStream recoveredValue200 = ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u2578__u21C6_();
                        com.spire.presentation.packages.sprhse recoveredValue202 = new com.spire.presentation.packages.sprhse((boolean)(((0 & 1) != 0)), (int)(1), (com.spire.presentation.packages.spra)(recoveredValue194));
                        byte[] recoveredValue203 = ((com.spire.presentation.packages.sprhse)(recoveredValue202)).spr_u2018_();
                        ((java.io.OutputStream)(recoveredValue200)).write((byte[])(recoveredValue203));
                        java.io.OutputStream recoveredValue204 = ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u2578__u21C6_();
                        com.spire.presentation.packages.sprbl recoveredValue205 = ((com.spire.presentation.packages.sprhme)(recoveredValue9)).spr_u25A8__u21A1_();
                        com.spire.presentation.packages.sprvva recoveredValue206 = ((com.spire.presentation.packages.sprbl)(recoveredValue205)).spr_u201C_();
                        byte[] recoveredValue207 = ((com.spire.presentation.packages.sprvva)(recoveredValue206)).spr_u2018_();
                        ((java.io.OutputStream)(recoveredValue204)).write((byte[])(recoveredValue207));
                        ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                        ((com.spire.presentation.packages.sprhoe)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                        return (java.io.OutputStream)(arg4);
                     }
                  }
               } else {
                  java.io.OutputStream recoveredValue208 = ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u2578__u21C6_();
                  com.spire.presentation.packages.sprhse recoveredValue210 = new com.spire.presentation.packages.sprhse((boolean)(((0 & 1) != 0)), (int)(0), (com.spire.presentation.packages.spra)(recoveredValue186));
                  byte[] recoveredValue211 = ((com.spire.presentation.packages.sprhse)(recoveredValue210)).spr_u2018_();
                  ((java.io.OutputStream)(recoveredValue208)).write((byte[])(recoveredValue211));
                  if (arg2 == null) {
                     java.io.OutputStream recoveredValue212 = ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u2578__u21C6_();
                     com.spire.presentation.packages.sprbl recoveredValue213 = ((com.spire.presentation.packages.sprhme)(recoveredValue9)).spr_u25A8__u21A1_();
                     com.spire.presentation.packages.sprvva recoveredValue214 = ((com.spire.presentation.packages.sprbl)(recoveredValue213)).spr_u201C_();
                     byte[] recoveredValue215 = ((com.spire.presentation.packages.sprvva)(recoveredValue214)).spr_u2018_();
                     ((java.io.OutputStream)(recoveredValue212)).write((byte[])(recoveredValue215));
                     ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                     ((com.spire.presentation.packages.sprhoe)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                     return (java.io.OutputStream)(arg4);
                  } else {
                     java.util.List recoveredValue216 = com.spire.presentation.packages.sprerd.spr_u257F__u21A0_((com.spire.presentation.packages.spro)(arg2));
                     com.spire.presentation.packages.sprere recoveredValue217 = com.spire.presentation.packages.sprerd.spr_u25D0__u21A0_((java.util.List)(recoveredValue216));
                     com.spire.presentation.packages.sprere recoveredValue218 = recoveredValue217;
                     int recoveredValue219 = ((com.spire.presentation.packages.sprere)(recoveredValue217)).spr_u2339_();
                     if (recoveredValue219 <= 0) {
                        java.io.OutputStream recoveredValue220 = ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u2578__u21C6_();
                        com.spire.presentation.packages.sprbl recoveredValue221 = ((com.spire.presentation.packages.sprhme)(recoveredValue9)).spr_u25A8__u21A1_();
                        com.spire.presentation.packages.sprvva recoveredValue222 = ((com.spire.presentation.packages.sprbl)(recoveredValue221)).spr_u201C_();
                        byte[] recoveredValue223 = ((com.spire.presentation.packages.sprvva)(recoveredValue222)).spr_u2018_();
                        ((java.io.OutputStream)(recoveredValue220)).write((byte[])(recoveredValue223));
                        ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                        ((com.spire.presentation.packages.sprhoe)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                        return (java.io.OutputStream)(arg4);
                     } else {
                        java.io.OutputStream recoveredValue224 = ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u2578__u21C6_();
                        com.spire.presentation.packages.sprhse recoveredValue226 = new com.spire.presentation.packages.sprhse((boolean)(((0 & 1) != 0)), (int)(1), (com.spire.presentation.packages.spra)(recoveredValue218));
                        byte[] recoveredValue227 = ((com.spire.presentation.packages.sprhse)(recoveredValue226)).spr_u2018_();
                        ((java.io.OutputStream)(recoveredValue224)).write((byte[])(recoveredValue227));
                        java.io.OutputStream recoveredValue228 = ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u2578__u21C6_();
                        com.spire.presentation.packages.sprbl recoveredValue229 = ((com.spire.presentation.packages.sprhme)(recoveredValue9)).spr_u25A8__u21A1_();
                        com.spire.presentation.packages.sprvva recoveredValue230 = ((com.spire.presentation.packages.sprbl)(recoveredValue229)).spr_u201C_();
                        byte[] recoveredValue231 = ((com.spire.presentation.packages.sprvva)(recoveredValue230)).spr_u2018_();
                        ((java.io.OutputStream)(recoveredValue228)).write((byte[])(recoveredValue231));
                        ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                        ((com.spire.presentation.packages.sprhoe)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                        return (java.io.OutputStream)(arg4);
                     }
                  }
               }
            }
         }
      } else {
         if (arg3 == null) {
            if (arg2 == null) {
               java.io.OutputStream recoveredValue232 = ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u2578__u21C6_();
               com.spire.presentation.packages.sprbl recoveredValue233 = ((com.spire.presentation.packages.sprhme)(recoveredValue9)).spr_u25A8__u21A1_();
               com.spire.presentation.packages.sprvva recoveredValue234 = ((com.spire.presentation.packages.sprbl)(recoveredValue233)).spr_u201C_();
               byte[] recoveredValue235 = ((com.spire.presentation.packages.sprvva)(recoveredValue234)).spr_u2018_();
               ((java.io.OutputStream)(recoveredValue232)).write((byte[])(recoveredValue235));
               ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
               ((com.spire.presentation.packages.sprhoe)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
               return (java.io.OutputStream)(arg4);
            } else {
               java.util.List recoveredValue236 = com.spire.presentation.packages.sprerd.spr_u257F__u21A0_((com.spire.presentation.packages.spro)(arg2));
               com.spire.presentation.packages.sprere recoveredValue237 = com.spire.presentation.packages.sprerd.spr_u25D0__u21A0_((java.util.List)(recoveredValue236));
               com.spire.presentation.packages.sprere recoveredValue238 = recoveredValue237;
               int recoveredValue239 = ((com.spire.presentation.packages.sprere)(recoveredValue237)).spr_u2339_();
               if (recoveredValue239 <= 0) {
                  java.io.OutputStream recoveredValue240 = ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u2578__u21C6_();
                  com.spire.presentation.packages.sprbl recoveredValue241 = ((com.spire.presentation.packages.sprhme)(recoveredValue9)).spr_u25A8__u21A1_();
                  com.spire.presentation.packages.sprvva recoveredValue242 = ((com.spire.presentation.packages.sprbl)(recoveredValue241)).spr_u201C_();
                  byte[] recoveredValue243 = ((com.spire.presentation.packages.sprvva)(recoveredValue242)).spr_u2018_();
                  ((java.io.OutputStream)(recoveredValue240)).write((byte[])(recoveredValue243));
                  ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                  ((com.spire.presentation.packages.sprhoe)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                  return (java.io.OutputStream)(arg4);
               } else {
                  java.io.OutputStream recoveredValue244 = ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u2578__u21C6_();
                  com.spire.presentation.packages.sprhse recoveredValue246 = new com.spire.presentation.packages.sprhse((boolean)(((0 & 1) != 0)), (int)(1), (com.spire.presentation.packages.spra)(recoveredValue238));
                  byte[] recoveredValue247 = ((com.spire.presentation.packages.sprhse)(recoveredValue246)).spr_u2018_();
                  ((java.io.OutputStream)(recoveredValue244)).write((byte[])(recoveredValue247));
                  java.io.OutputStream recoveredValue248 = ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u2578__u21C6_();
                  com.spire.presentation.packages.sprbl recoveredValue249 = ((com.spire.presentation.packages.sprhme)(recoveredValue9)).spr_u25A8__u21A1_();
                  com.spire.presentation.packages.sprvva recoveredValue250 = ((com.spire.presentation.packages.sprbl)(recoveredValue249)).spr_u201C_();
                  byte[] recoveredValue251 = ((com.spire.presentation.packages.sprvva)(recoveredValue250)).spr_u2018_();
                  ((java.io.OutputStream)(recoveredValue248)).write((byte[])(recoveredValue251));
                  ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                  ((com.spire.presentation.packages.sprhoe)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                  return (java.io.OutputStream)(arg4);
               }
            }
         } else {
            java.util.ArrayList recoveredValue253 = new java.util.ArrayList();
            java.util.ArrayList recoveredValue254 = recoveredValue253;
            if (arg1 == null) {
               if (arg3 == null) {
                  com.spire.presentation.packages.sprere recoveredValue255 = com.spire.presentation.packages.sprerd.spr_u25D0__u21A0_((java.util.List)(recoveredValue254));
                  com.spire.presentation.packages.sprere recoveredValue256 = recoveredValue255;
                  int recoveredValue257 = ((com.spire.presentation.packages.sprere)(recoveredValue255)).spr_u2339_();
                  if (recoveredValue257 <= 0) {
                     if (arg2 == null) {
                        java.io.OutputStream recoveredValue258 = ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u2578__u21C6_();
                        com.spire.presentation.packages.sprbl recoveredValue259 = ((com.spire.presentation.packages.sprhme)(recoveredValue9)).spr_u25A8__u21A1_();
                        com.spire.presentation.packages.sprvva recoveredValue260 = ((com.spire.presentation.packages.sprbl)(recoveredValue259)).spr_u201C_();
                        byte[] recoveredValue261 = ((com.spire.presentation.packages.sprvva)(recoveredValue260)).spr_u2018_();
                        ((java.io.OutputStream)(recoveredValue258)).write((byte[])(recoveredValue261));
                        ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                        ((com.spire.presentation.packages.sprhoe)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                        return (java.io.OutputStream)(arg4);
                     } else {
                        java.util.List recoveredValue262 = com.spire.presentation.packages.sprerd.spr_u257F__u21A0_((com.spire.presentation.packages.spro)(arg2));
                        com.spire.presentation.packages.sprere recoveredValue263 = com.spire.presentation.packages.sprerd.spr_u25D0__u21A0_((java.util.List)(recoveredValue262));
                        com.spire.presentation.packages.sprere recoveredValue264 = recoveredValue263;
                        int recoveredValue265 = ((com.spire.presentation.packages.sprere)(recoveredValue263)).spr_u2339_();
                        if (recoveredValue265 <= 0) {
                           java.io.OutputStream recoveredValue266 = ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u2578__u21C6_();
                           com.spire.presentation.packages.sprbl recoveredValue267 = ((com.spire.presentation.packages.sprhme)(recoveredValue9)).spr_u25A8__u21A1_();
                           com.spire.presentation.packages.sprvva recoveredValue268 = ((com.spire.presentation.packages.sprbl)(recoveredValue267)).spr_u201C_();
                           byte[] recoveredValue269 = ((com.spire.presentation.packages.sprvva)(recoveredValue268)).spr_u2018_();
                           ((java.io.OutputStream)(recoveredValue266)).write((byte[])(recoveredValue269));
                           ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                           ((com.spire.presentation.packages.sprhoe)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                           return (java.io.OutputStream)(arg4);
                        } else {
                           java.io.OutputStream recoveredValue270 = ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u2578__u21C6_();
                           com.spire.presentation.packages.sprhse recoveredValue272 = new com.spire.presentation.packages.sprhse((boolean)(((0 & 1) != 0)), (int)(1), (com.spire.presentation.packages.spra)(recoveredValue264));
                           byte[] recoveredValue273 = ((com.spire.presentation.packages.sprhse)(recoveredValue272)).spr_u2018_();
                           ((java.io.OutputStream)(recoveredValue270)).write((byte[])(recoveredValue273));
                           java.io.OutputStream recoveredValue274 = ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u2578__u21C6_();
                           com.spire.presentation.packages.sprbl recoveredValue275 = ((com.spire.presentation.packages.sprhme)(recoveredValue9)).spr_u25A8__u21A1_();
                           com.spire.presentation.packages.sprvva recoveredValue276 = ((com.spire.presentation.packages.sprbl)(recoveredValue275)).spr_u201C_();
                           byte[] recoveredValue277 = ((com.spire.presentation.packages.sprvva)(recoveredValue276)).spr_u2018_();
                           ((java.io.OutputStream)(recoveredValue274)).write((byte[])(recoveredValue277));
                           ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                           ((com.spire.presentation.packages.sprhoe)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                           return (java.io.OutputStream)(arg4);
                        }
                     }
                  } else {
                     java.io.OutputStream recoveredValue278 = ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u2578__u21C6_();
                     com.spire.presentation.packages.sprhse recoveredValue280 = new com.spire.presentation.packages.sprhse((boolean)(((0 & 1) != 0)), (int)(0), (com.spire.presentation.packages.spra)(recoveredValue256));
                     byte[] recoveredValue281 = ((com.spire.presentation.packages.sprhse)(recoveredValue280)).spr_u2018_();
                     ((java.io.OutputStream)(recoveredValue278)).write((byte[])(recoveredValue281));
                     if (arg2 == null) {
                        java.io.OutputStream recoveredValue282 = ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u2578__u21C6_();
                        com.spire.presentation.packages.sprbl recoveredValue283 = ((com.spire.presentation.packages.sprhme)(recoveredValue9)).spr_u25A8__u21A1_();
                        com.spire.presentation.packages.sprvva recoveredValue284 = ((com.spire.presentation.packages.sprbl)(recoveredValue283)).spr_u201C_();
                        byte[] recoveredValue285 = ((com.spire.presentation.packages.sprvva)(recoveredValue284)).spr_u2018_();
                        ((java.io.OutputStream)(recoveredValue282)).write((byte[])(recoveredValue285));
                        ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                        ((com.spire.presentation.packages.sprhoe)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                        return (java.io.OutputStream)(arg4);
                     } else {
                        java.util.List recoveredValue286 = com.spire.presentation.packages.sprerd.spr_u257F__u21A0_((com.spire.presentation.packages.spro)(arg2));
                        com.spire.presentation.packages.sprere recoveredValue287 = com.spire.presentation.packages.sprerd.spr_u25D0__u21A0_((java.util.List)(recoveredValue286));
                        com.spire.presentation.packages.sprere recoveredValue288 = recoveredValue287;
                        int recoveredValue289 = ((com.spire.presentation.packages.sprere)(recoveredValue287)).spr_u2339_();
                        if (recoveredValue289 <= 0) {
                           java.io.OutputStream recoveredValue290 = ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u2578__u21C6_();
                           com.spire.presentation.packages.sprbl recoveredValue291 = ((com.spire.presentation.packages.sprhme)(recoveredValue9)).spr_u25A8__u21A1_();
                           com.spire.presentation.packages.sprvva recoveredValue292 = ((com.spire.presentation.packages.sprbl)(recoveredValue291)).spr_u201C_();
                           byte[] recoveredValue293 = ((com.spire.presentation.packages.sprvva)(recoveredValue292)).spr_u2018_();
                           ((java.io.OutputStream)(recoveredValue290)).write((byte[])(recoveredValue293));
                           ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                           ((com.spire.presentation.packages.sprhoe)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                           return (java.io.OutputStream)(arg4);
                        } else {
                           java.io.OutputStream recoveredValue294 = ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u2578__u21C6_();
                           com.spire.presentation.packages.sprhse recoveredValue296 = new com.spire.presentation.packages.sprhse((boolean)(((0 & 1) != 0)), (int)(1), (com.spire.presentation.packages.spra)(recoveredValue288));
                           byte[] recoveredValue297 = ((com.spire.presentation.packages.sprhse)(recoveredValue296)).spr_u2018_();
                           ((java.io.OutputStream)(recoveredValue294)).write((byte[])(recoveredValue297));
                           java.io.OutputStream recoveredValue298 = ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u2578__u21C6_();
                           com.spire.presentation.packages.sprbl recoveredValue299 = ((com.spire.presentation.packages.sprhme)(recoveredValue9)).spr_u25A8__u21A1_();
                           com.spire.presentation.packages.sprvva recoveredValue300 = ((com.spire.presentation.packages.sprbl)(recoveredValue299)).spr_u201C_();
                           byte[] recoveredValue301 = ((com.spire.presentation.packages.sprvva)(recoveredValue300)).spr_u2018_();
                           ((java.io.OutputStream)(recoveredValue298)).write((byte[])(recoveredValue301));
                           ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                           ((com.spire.presentation.packages.sprhoe)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                           return (java.io.OutputStream)(arg4);
                        }
                     }
                  }
               } else {
                  java.util.List recoveredValue302 = com.spire.presentation.packages.sprerd.spr_u257D__u21A1_((com.spire.presentation.packages.spro)(arg3));
                  boolean recoveredValue303 = ((java.util.List)(recoveredValue254)).addAll((java.util.Collection)(recoveredValue302));
                  com.spire.presentation.packages.sprere recoveredValue304 = com.spire.presentation.packages.sprerd.spr_u25D0__u21A0_((java.util.List)(recoveredValue254));
                  com.spire.presentation.packages.sprere recoveredValue305 = recoveredValue304;
                  int recoveredValue306 = ((com.spire.presentation.packages.sprere)(recoveredValue304)).spr_u2339_();
                  if (recoveredValue306 <= 0) {
                     if (arg2 == null) {
                        java.io.OutputStream recoveredValue307 = ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u2578__u21C6_();
                        com.spire.presentation.packages.sprbl recoveredValue308 = ((com.spire.presentation.packages.sprhme)(recoveredValue9)).spr_u25A8__u21A1_();
                        com.spire.presentation.packages.sprvva recoveredValue309 = ((com.spire.presentation.packages.sprbl)(recoveredValue308)).spr_u201C_();
                        byte[] recoveredValue310 = ((com.spire.presentation.packages.sprvva)(recoveredValue309)).spr_u2018_();
                        ((java.io.OutputStream)(recoveredValue307)).write((byte[])(recoveredValue310));
                        ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                        ((com.spire.presentation.packages.sprhoe)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                        return (java.io.OutputStream)(arg4);
                     } else {
                        java.util.List recoveredValue311 = com.spire.presentation.packages.sprerd.spr_u257F__u21A0_((com.spire.presentation.packages.spro)(arg2));
                        com.spire.presentation.packages.sprere recoveredValue312 = com.spire.presentation.packages.sprerd.spr_u25D0__u21A0_((java.util.List)(recoveredValue311));
                        com.spire.presentation.packages.sprere recoveredValue313 = recoveredValue312;
                        int recoveredValue314 = ((com.spire.presentation.packages.sprere)(recoveredValue312)).spr_u2339_();
                        if (recoveredValue314 <= 0) {
                           java.io.OutputStream recoveredValue315 = ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u2578__u21C6_();
                           com.spire.presentation.packages.sprbl recoveredValue316 = ((com.spire.presentation.packages.sprhme)(recoveredValue9)).spr_u25A8__u21A1_();
                           com.spire.presentation.packages.sprvva recoveredValue317 = ((com.spire.presentation.packages.sprbl)(recoveredValue316)).spr_u201C_();
                           byte[] recoveredValue318 = ((com.spire.presentation.packages.sprvva)(recoveredValue317)).spr_u2018_();
                           ((java.io.OutputStream)(recoveredValue315)).write((byte[])(recoveredValue318));
                           ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                           ((com.spire.presentation.packages.sprhoe)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                           return (java.io.OutputStream)(arg4);
                        } else {
                           java.io.OutputStream recoveredValue319 = ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u2578__u21C6_();
                           com.spire.presentation.packages.sprhse recoveredValue321 = new com.spire.presentation.packages.sprhse((boolean)(((0 & 1) != 0)), (int)(1), (com.spire.presentation.packages.spra)(recoveredValue313));
                           byte[] recoveredValue322 = ((com.spire.presentation.packages.sprhse)(recoveredValue321)).spr_u2018_();
                           ((java.io.OutputStream)(recoveredValue319)).write((byte[])(recoveredValue322));
                           java.io.OutputStream recoveredValue323 = ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u2578__u21C6_();
                           com.spire.presentation.packages.sprbl recoveredValue324 = ((com.spire.presentation.packages.sprhme)(recoveredValue9)).spr_u25A8__u21A1_();
                           com.spire.presentation.packages.sprvva recoveredValue325 = ((com.spire.presentation.packages.sprbl)(recoveredValue324)).spr_u201C_();
                           byte[] recoveredValue326 = ((com.spire.presentation.packages.sprvva)(recoveredValue325)).spr_u2018_();
                           ((java.io.OutputStream)(recoveredValue323)).write((byte[])(recoveredValue326));
                           ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                           ((com.spire.presentation.packages.sprhoe)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                           return (java.io.OutputStream)(arg4);
                        }
                     }
                  } else {
                     java.io.OutputStream recoveredValue327 = ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u2578__u21C6_();
                     com.spire.presentation.packages.sprhse recoveredValue329 = new com.spire.presentation.packages.sprhse((boolean)(((0 & 1) != 0)), (int)(0), (com.spire.presentation.packages.spra)(recoveredValue305));
                     byte[] recoveredValue330 = ((com.spire.presentation.packages.sprhse)(recoveredValue329)).spr_u2018_();
                     ((java.io.OutputStream)(recoveredValue327)).write((byte[])(recoveredValue330));
                     if (arg2 == null) {
                        java.io.OutputStream recoveredValue331 = ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u2578__u21C6_();
                        com.spire.presentation.packages.sprbl recoveredValue332 = ((com.spire.presentation.packages.sprhme)(recoveredValue9)).spr_u25A8__u21A1_();
                        com.spire.presentation.packages.sprvva recoveredValue333 = ((com.spire.presentation.packages.sprbl)(recoveredValue332)).spr_u201C_();
                        byte[] recoveredValue334 = ((com.spire.presentation.packages.sprvva)(recoveredValue333)).spr_u2018_();
                        ((java.io.OutputStream)(recoveredValue331)).write((byte[])(recoveredValue334));
                        ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                        ((com.spire.presentation.packages.sprhoe)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                        return (java.io.OutputStream)(arg4);
                     } else {
                        java.util.List recoveredValue335 = com.spire.presentation.packages.sprerd.spr_u257F__u21A0_((com.spire.presentation.packages.spro)(arg2));
                        com.spire.presentation.packages.sprere recoveredValue336 = com.spire.presentation.packages.sprerd.spr_u25D0__u21A0_((java.util.List)(recoveredValue335));
                        com.spire.presentation.packages.sprere recoveredValue337 = recoveredValue336;
                        int recoveredValue338 = ((com.spire.presentation.packages.sprere)(recoveredValue336)).spr_u2339_();
                        if (recoveredValue338 <= 0) {
                           java.io.OutputStream recoveredValue339 = ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u2578__u21C6_();
                           com.spire.presentation.packages.sprbl recoveredValue340 = ((com.spire.presentation.packages.sprhme)(recoveredValue9)).spr_u25A8__u21A1_();
                           com.spire.presentation.packages.sprvva recoveredValue341 = ((com.spire.presentation.packages.sprbl)(recoveredValue340)).spr_u201C_();
                           byte[] recoveredValue342 = ((com.spire.presentation.packages.sprvva)(recoveredValue341)).spr_u2018_();
                           ((java.io.OutputStream)(recoveredValue339)).write((byte[])(recoveredValue342));
                           ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                           ((com.spire.presentation.packages.sprhoe)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                           return (java.io.OutputStream)(arg4);
                        } else {
                           java.io.OutputStream recoveredValue343 = ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u2578__u21C6_();
                           com.spire.presentation.packages.sprhse recoveredValue345 = new com.spire.presentation.packages.sprhse((boolean)(((0 & 1) != 0)), (int)(1), (com.spire.presentation.packages.spra)(recoveredValue337));
                           byte[] recoveredValue346 = ((com.spire.presentation.packages.sprhse)(recoveredValue345)).spr_u2018_();
                           ((java.io.OutputStream)(recoveredValue343)).write((byte[])(recoveredValue346));
                           java.io.OutputStream recoveredValue347 = ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u2578__u21C6_();
                           com.spire.presentation.packages.sprbl recoveredValue348 = ((com.spire.presentation.packages.sprhme)(recoveredValue9)).spr_u25A8__u21A1_();
                           com.spire.presentation.packages.sprvva recoveredValue349 = ((com.spire.presentation.packages.sprbl)(recoveredValue348)).spr_u201C_();
                           byte[] recoveredValue350 = ((com.spire.presentation.packages.sprvva)(recoveredValue349)).spr_u2018_();
                           ((java.io.OutputStream)(recoveredValue347)).write((byte[])(recoveredValue350));
                           ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                           ((com.spire.presentation.packages.sprhoe)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                           return (java.io.OutputStream)(arg4);
                        }
                     }
                  }
               }
            } else {
               java.util.List recoveredValue351 = com.spire.presentation.packages.sprerd.spr_u2242__u21A0_((com.spire.presentation.packages.spro)(arg1));
               boolean recoveredValue352 = ((java.util.List)(recoveredValue254)).addAll((java.util.Collection)(recoveredValue351));
               if (arg3 == null) {
                  com.spire.presentation.packages.sprere recoveredValue353 = com.spire.presentation.packages.sprerd.spr_u25D0__u21A0_((java.util.List)(recoveredValue254));
                  com.spire.presentation.packages.sprere recoveredValue354 = recoveredValue353;
                  int recoveredValue355 = ((com.spire.presentation.packages.sprere)(recoveredValue353)).spr_u2339_();
                  if (recoveredValue355 <= 0) {
                     if (arg2 == null) {
                        java.io.OutputStream recoveredValue356 = ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u2578__u21C6_();
                        com.spire.presentation.packages.sprbl recoveredValue357 = ((com.spire.presentation.packages.sprhme)(recoveredValue9)).spr_u25A8__u21A1_();
                        com.spire.presentation.packages.sprvva recoveredValue358 = ((com.spire.presentation.packages.sprbl)(recoveredValue357)).spr_u201C_();
                        byte[] recoveredValue359 = ((com.spire.presentation.packages.sprvva)(recoveredValue358)).spr_u2018_();
                        ((java.io.OutputStream)(recoveredValue356)).write((byte[])(recoveredValue359));
                        ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                        ((com.spire.presentation.packages.sprhoe)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                        return (java.io.OutputStream)(arg4);
                     } else {
                        java.util.List recoveredValue360 = com.spire.presentation.packages.sprerd.spr_u257F__u21A0_((com.spire.presentation.packages.spro)(arg2));
                        com.spire.presentation.packages.sprere recoveredValue361 = com.spire.presentation.packages.sprerd.spr_u25D0__u21A0_((java.util.List)(recoveredValue360));
                        com.spire.presentation.packages.sprere recoveredValue362 = recoveredValue361;
                        int recoveredValue363 = ((com.spire.presentation.packages.sprere)(recoveredValue361)).spr_u2339_();
                        if (recoveredValue363 <= 0) {
                           java.io.OutputStream recoveredValue364 = ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u2578__u21C6_();
                           com.spire.presentation.packages.sprbl recoveredValue365 = ((com.spire.presentation.packages.sprhme)(recoveredValue9)).spr_u25A8__u21A1_();
                           com.spire.presentation.packages.sprvva recoveredValue366 = ((com.spire.presentation.packages.sprbl)(recoveredValue365)).spr_u201C_();
                           byte[] recoveredValue367 = ((com.spire.presentation.packages.sprvva)(recoveredValue366)).spr_u2018_();
                           ((java.io.OutputStream)(recoveredValue364)).write((byte[])(recoveredValue367));
                           ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                           ((com.spire.presentation.packages.sprhoe)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                           return (java.io.OutputStream)(arg4);
                        } else {
                           java.io.OutputStream recoveredValue368 = ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u2578__u21C6_();
                           com.spire.presentation.packages.sprhse recoveredValue370 = new com.spire.presentation.packages.sprhse((boolean)(((0 & 1) != 0)), (int)(1), (com.spire.presentation.packages.spra)(recoveredValue362));
                           byte[] recoveredValue371 = ((com.spire.presentation.packages.sprhse)(recoveredValue370)).spr_u2018_();
                           ((java.io.OutputStream)(recoveredValue368)).write((byte[])(recoveredValue371));
                           java.io.OutputStream recoveredValue372 = ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u2578__u21C6_();
                           com.spire.presentation.packages.sprbl recoveredValue373 = ((com.spire.presentation.packages.sprhme)(recoveredValue9)).spr_u25A8__u21A1_();
                           com.spire.presentation.packages.sprvva recoveredValue374 = ((com.spire.presentation.packages.sprbl)(recoveredValue373)).spr_u201C_();
                           byte[] recoveredValue375 = ((com.spire.presentation.packages.sprvva)(recoveredValue374)).spr_u2018_();
                           ((java.io.OutputStream)(recoveredValue372)).write((byte[])(recoveredValue375));
                           ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                           ((com.spire.presentation.packages.sprhoe)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                           return (java.io.OutputStream)(arg4);
                        }
                     }
                  } else {
                     java.io.OutputStream recoveredValue376 = ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u2578__u21C6_();
                     com.spire.presentation.packages.sprhse recoveredValue378 = new com.spire.presentation.packages.sprhse((boolean)(((0 & 1) != 0)), (int)(0), (com.spire.presentation.packages.spra)(recoveredValue354));
                     byte[] recoveredValue379 = ((com.spire.presentation.packages.sprhse)(recoveredValue378)).spr_u2018_();
                     ((java.io.OutputStream)(recoveredValue376)).write((byte[])(recoveredValue379));
                     if (arg2 == null) {
                        java.io.OutputStream recoveredValue380 = ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u2578__u21C6_();
                        com.spire.presentation.packages.sprbl recoveredValue381 = ((com.spire.presentation.packages.sprhme)(recoveredValue9)).spr_u25A8__u21A1_();
                        com.spire.presentation.packages.sprvva recoveredValue382 = ((com.spire.presentation.packages.sprbl)(recoveredValue381)).spr_u201C_();
                        byte[] recoveredValue383 = ((com.spire.presentation.packages.sprvva)(recoveredValue382)).spr_u2018_();
                        ((java.io.OutputStream)(recoveredValue380)).write((byte[])(recoveredValue383));
                        ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                        ((com.spire.presentation.packages.sprhoe)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                        return (java.io.OutputStream)(arg4);
                     } else {
                        java.util.List recoveredValue384 = com.spire.presentation.packages.sprerd.spr_u257F__u21A0_((com.spire.presentation.packages.spro)(arg2));
                        com.spire.presentation.packages.sprere recoveredValue385 = com.spire.presentation.packages.sprerd.spr_u25D0__u21A0_((java.util.List)(recoveredValue384));
                        com.spire.presentation.packages.sprere recoveredValue386 = recoveredValue385;
                        int recoveredValue387 = ((com.spire.presentation.packages.sprere)(recoveredValue385)).spr_u2339_();
                        if (recoveredValue387 <= 0) {
                           java.io.OutputStream recoveredValue388 = ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u2578__u21C6_();
                           com.spire.presentation.packages.sprbl recoveredValue389 = ((com.spire.presentation.packages.sprhme)(recoveredValue9)).spr_u25A8__u21A1_();
                           com.spire.presentation.packages.sprvva recoveredValue390 = ((com.spire.presentation.packages.sprbl)(recoveredValue389)).spr_u201C_();
                           byte[] recoveredValue391 = ((com.spire.presentation.packages.sprvva)(recoveredValue390)).spr_u2018_();
                           ((java.io.OutputStream)(recoveredValue388)).write((byte[])(recoveredValue391));
                           ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                           ((com.spire.presentation.packages.sprhoe)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                           return (java.io.OutputStream)(arg4);
                        } else {
                           java.io.OutputStream recoveredValue392 = ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u2578__u21C6_();
                           com.spire.presentation.packages.sprhse recoveredValue394 = new com.spire.presentation.packages.sprhse((boolean)(((0 & 1) != 0)), (int)(1), (com.spire.presentation.packages.spra)(recoveredValue386));
                           byte[] recoveredValue395 = ((com.spire.presentation.packages.sprhse)(recoveredValue394)).spr_u2018_();
                           ((java.io.OutputStream)(recoveredValue392)).write((byte[])(recoveredValue395));
                           java.io.OutputStream recoveredValue396 = ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u2578__u21C6_();
                           com.spire.presentation.packages.sprbl recoveredValue397 = ((com.spire.presentation.packages.sprhme)(recoveredValue9)).spr_u25A8__u21A1_();
                           com.spire.presentation.packages.sprvva recoveredValue398 = ((com.spire.presentation.packages.sprbl)(recoveredValue397)).spr_u201C_();
                           byte[] recoveredValue399 = ((com.spire.presentation.packages.sprvva)(recoveredValue398)).spr_u2018_();
                           ((java.io.OutputStream)(recoveredValue396)).write((byte[])(recoveredValue399));
                           ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                           ((com.spire.presentation.packages.sprhoe)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                           return (java.io.OutputStream)(arg4);
                        }
                     }
                  }
               } else {
                  java.util.List recoveredValue400 = com.spire.presentation.packages.sprerd.spr_u257D__u21A1_((com.spire.presentation.packages.spro)(arg3));
                  boolean recoveredValue401 = ((java.util.List)(recoveredValue254)).addAll((java.util.Collection)(recoveredValue400));
                  com.spire.presentation.packages.sprere recoveredValue402 = com.spire.presentation.packages.sprerd.spr_u25D0__u21A0_((java.util.List)(recoveredValue254));
                  com.spire.presentation.packages.sprere recoveredValue403 = recoveredValue402;
                  int recoveredValue404 = ((com.spire.presentation.packages.sprere)(recoveredValue402)).spr_u2339_();
                  if (recoveredValue404 <= 0) {
                     if (arg2 == null) {
                        java.io.OutputStream recoveredValue405 = ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u2578__u21C6_();
                        com.spire.presentation.packages.sprbl recoveredValue406 = ((com.spire.presentation.packages.sprhme)(recoveredValue9)).spr_u25A8__u21A1_();
                        com.spire.presentation.packages.sprvva recoveredValue407 = ((com.spire.presentation.packages.sprbl)(recoveredValue406)).spr_u201C_();
                        byte[] recoveredValue408 = ((com.spire.presentation.packages.sprvva)(recoveredValue407)).spr_u2018_();
                        ((java.io.OutputStream)(recoveredValue405)).write((byte[])(recoveredValue408));
                        ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                        ((com.spire.presentation.packages.sprhoe)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                        return (java.io.OutputStream)(arg4);
                     } else {
                        java.util.List recoveredValue409 = com.spire.presentation.packages.sprerd.spr_u257F__u21A0_((com.spire.presentation.packages.spro)(arg2));
                        com.spire.presentation.packages.sprere recoveredValue410 = com.spire.presentation.packages.sprerd.spr_u25D0__u21A0_((java.util.List)(recoveredValue409));
                        com.spire.presentation.packages.sprere recoveredValue411 = recoveredValue410;
                        int recoveredValue412 = ((com.spire.presentation.packages.sprere)(recoveredValue410)).spr_u2339_();
                        if (recoveredValue412 <= 0) {
                           java.io.OutputStream recoveredValue413 = ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u2578__u21C6_();
                           com.spire.presentation.packages.sprbl recoveredValue414 = ((com.spire.presentation.packages.sprhme)(recoveredValue9)).spr_u25A8__u21A1_();
                           com.spire.presentation.packages.sprvva recoveredValue415 = ((com.spire.presentation.packages.sprbl)(recoveredValue414)).spr_u201C_();
                           byte[] recoveredValue416 = ((com.spire.presentation.packages.sprvva)(recoveredValue415)).spr_u2018_();
                           ((java.io.OutputStream)(recoveredValue413)).write((byte[])(recoveredValue416));
                           ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                           ((com.spire.presentation.packages.sprhoe)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                           return (java.io.OutputStream)(arg4);
                        } else {
                           java.io.OutputStream recoveredValue417 = ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u2578__u21C6_();
                           com.spire.presentation.packages.sprhse recoveredValue419 = new com.spire.presentation.packages.sprhse((boolean)(((0 & 1) != 0)), (int)(1), (com.spire.presentation.packages.spra)(recoveredValue411));
                           byte[] recoveredValue420 = ((com.spire.presentation.packages.sprhse)(recoveredValue419)).spr_u2018_();
                           ((java.io.OutputStream)(recoveredValue417)).write((byte[])(recoveredValue420));
                           java.io.OutputStream recoveredValue421 = ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u2578__u21C6_();
                           com.spire.presentation.packages.sprbl recoveredValue422 = ((com.spire.presentation.packages.sprhme)(recoveredValue9)).spr_u25A8__u21A1_();
                           com.spire.presentation.packages.sprvva recoveredValue423 = ((com.spire.presentation.packages.sprbl)(recoveredValue422)).spr_u201C_();
                           byte[] recoveredValue424 = ((com.spire.presentation.packages.sprvva)(recoveredValue423)).spr_u2018_();
                           ((java.io.OutputStream)(recoveredValue421)).write((byte[])(recoveredValue424));
                           ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                           ((com.spire.presentation.packages.sprhoe)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                           return (java.io.OutputStream)(arg4);
                        }
                     }
                  } else {
                     java.io.OutputStream recoveredValue425 = ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u2578__u21C6_();
                     com.spire.presentation.packages.sprhse recoveredValue427 = new com.spire.presentation.packages.sprhse((boolean)(((0 & 1) != 0)), (int)(0), (com.spire.presentation.packages.spra)(recoveredValue403));
                     byte[] recoveredValue428 = ((com.spire.presentation.packages.sprhse)(recoveredValue427)).spr_u2018_();
                     ((java.io.OutputStream)(recoveredValue425)).write((byte[])(recoveredValue428));
                     if (arg2 == null) {
                        java.io.OutputStream recoveredValue429 = ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u2578__u21C6_();
                        com.spire.presentation.packages.sprbl recoveredValue430 = ((com.spire.presentation.packages.sprhme)(recoveredValue9)).spr_u25A8__u21A1_();
                        com.spire.presentation.packages.sprvva recoveredValue431 = ((com.spire.presentation.packages.sprbl)(recoveredValue430)).spr_u201C_();
                        byte[] recoveredValue432 = ((com.spire.presentation.packages.sprvva)(recoveredValue431)).spr_u2018_();
                        ((java.io.OutputStream)(recoveredValue429)).write((byte[])(recoveredValue432));
                        ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                        ((com.spire.presentation.packages.sprhoe)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                        return (java.io.OutputStream)(arg4);
                     } else {
                        java.util.List recoveredValue433 = com.spire.presentation.packages.sprerd.spr_u257F__u21A0_((com.spire.presentation.packages.spro)(arg2));
                        com.spire.presentation.packages.sprere recoveredValue434 = com.spire.presentation.packages.sprerd.spr_u25D0__u21A0_((java.util.List)(recoveredValue433));
                        com.spire.presentation.packages.sprere recoveredValue435 = recoveredValue434;
                        int recoveredValue436 = ((com.spire.presentation.packages.sprere)(recoveredValue434)).spr_u2339_();
                        if (recoveredValue436 <= 0) {
                           java.io.OutputStream recoveredValue437 = ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u2578__u21C6_();
                           com.spire.presentation.packages.sprbl recoveredValue438 = ((com.spire.presentation.packages.sprhme)(recoveredValue9)).spr_u25A8__u21A1_();
                           com.spire.presentation.packages.sprvva recoveredValue439 = ((com.spire.presentation.packages.sprbl)(recoveredValue438)).spr_u201C_();
                           byte[] recoveredValue440 = ((com.spire.presentation.packages.sprvva)(recoveredValue439)).spr_u2018_();
                           ((java.io.OutputStream)(recoveredValue437)).write((byte[])(recoveredValue440));
                           ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                           ((com.spire.presentation.packages.sprhoe)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                           return (java.io.OutputStream)(arg4);
                        } else {
                           java.io.OutputStream recoveredValue441 = ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u2578__u21C6_();
                           com.spire.presentation.packages.sprhse recoveredValue443 = new com.spire.presentation.packages.sprhse((boolean)(((0 & 1) != 0)), (int)(1), (com.spire.presentation.packages.spra)(recoveredValue435));
                           byte[] recoveredValue444 = ((com.spire.presentation.packages.sprhse)(recoveredValue443)).spr_u2018_();
                           ((java.io.OutputStream)(recoveredValue441)).write((byte[])(recoveredValue444));
                           java.io.OutputStream recoveredValue445 = ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u2578__u21C6_();
                           com.spire.presentation.packages.sprbl recoveredValue446 = ((com.spire.presentation.packages.sprhme)(recoveredValue9)).spr_u25A8__u21A1_();
                           com.spire.presentation.packages.sprvva recoveredValue447 = ((com.spire.presentation.packages.sprbl)(recoveredValue446)).spr_u201C_();
                           byte[] recoveredValue448 = ((com.spire.presentation.packages.sprvva)(recoveredValue447)).spr_u2018_();
                           ((java.io.OutputStream)(recoveredValue445)).write((byte[])(recoveredValue448));
                           ((com.spire.presentation.packages.sprhoe)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                           ((com.spire.presentation.packages.sprhoe)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                           return (java.io.OutputStream)(arg4);
                        }
                     }
                  }
               }
            }
         }
      }
   }


   public spro spr_u2022__u21A0_/* $VF was: spr•↠ */(sprtzd sprtzd) throws sprlqd {
      this.spr_u2520__u21A0_/* $VF was: spr┠↠ */();
      return spr_u2026_.spr_u215E__u21A1_/* $VF was: spr⅞↡ */(sprtzd, this.spr_u2019_);
   }

   public sprnpd(spraa spraa, InputStream inputstream) throws sprlqd {
      this(spraa, null, inputstream);
   }

   public static OutputStream spr_u257C__u21A1_/* $VF was: spr╼↡ */(InputStream inputstream, sprwvd sprwvd, OutputStream outputstream) throws sprlqd, IOException {
      sprkwe sprkwe = new sprkwe(inputstream);
      sprhme sprhme = com.spire.presentation.packages.sprhme.spr_u2531__u201C_/* $VF was: spr┱“ */(new sprgre((sprao)sprkwe.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */()).spr_u2591__u222B_/* $VF was: spr░∫ */(16));
      sprhoe sprhoexx;
      (sprhoexx = new sprhoe(outputstream)).spr_u2585__u21C6_/* $VF was: spr▅⇆ */(sprgl.spr_u201D_);
      sprhoe sprhoex;
      (sprhoex = new sprhoe(sprhoexx.spr_u2578__u21C6_/* $VF was: spr╸⇆ */(), 0, true)).spr_u2585__u21C6_/* $VF was: spr▅⇆ */(sprhme.spr_u201D_/* $VF was: spr” */());
      sprhme.spr_u25A8__u21C7_/* $VF was: spr▨⇇ */().spr_u201C_/* $VF was: spr“ */();
      sprlre sprlrex = new sprlre();
      Iterator iterator = sprwvd.spr_u2591__u21A0_/* $VF was: spr░↠ */().iterator();
      Iterator iterator2 = iterator;

      while (iterator2.hasNext()) {
         sprpod sprpodx = (sprpod)iterator.next();
         iterator2 = iterator;
         sprlrex.spr_u2557__u222B_/* $VF was: spr╗∫ */(spraud.spr_u201D_.spr_u2525__u21A1_/* $VF was: spr┥↡ */(sprpodx.spr_u250C__u21A0_/* $VF was: spr┌↠ */()));
      }

      sprhoex.spr_u2578__u21C6_/* $VF was: spr╸⇆ */().write(new sprcwe(sprlrex).spr_u2018_/* $VF was: spr‘ */());
      sprgre sprgre = sprhme.spr_u2579__u21C6_/* $VF was: spr╹⇆ */();
      sprhoe sprhoexx__local174_14 = new sprhoe(sprhoex.spr_u2578__u21C6_/* $VF was: spr╸⇆ */());
      sprhoexx__local174_14.spr_u2585__u21C6_/* $VF was: spr▅⇆ */(sprgre.spr_u322C__u20DD__uFEFF__u2014_/* $VF was: spr㈬⃝﻿— */());
      spr_u2103__u21A1_/* $VF was: spr℃↡ */(sprgre, sprhoexx__local174_14.spr_u2578__u21C6_/* $VF was: spr╸⇆ */());
      sprhoexx__local174_14.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
      spr_u251B__u21A0_/* $VF was: spr┛↠ */(sprhoex, sprhme.spr_u233B__u2021_/* $VF was: spr⌻‡ */(), 0);
      spr_u251B__u21A0_/* $VF was: spr┛↠ */(sprhoex, sprhme.spr_u2521__u21C7_/* $VF was: spr┡⇇ */(), 1);
      sprlre sprlrex__local180_14 = new sprlre();
      Iterator iterator1;
      iterator2 = iterator1 = sprwvd.spr_u2591__u21A0_/* $VF was: spr░↠ */().iterator();

      while (iterator2.hasNext()) {
         sprpod sprpod = (sprpod)iterator1.next();
         iterator2 = iterator1;
         sprlrex__local180_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(sprpod.spr_u2509__u201D_/* $VF was: spr┉” */());
      }

      sprhoex.spr_u2578__u21C6_/* $VF was: spr╸⇆ */().write(new sprcwe(sprlrex__local180_14).spr_u2018_/* $VF was: spr‘ */());
      sprhoex.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
      sprhoexx__local174_14.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
      return outputstream;
   }

   public sprwvd spr_u25A8__u21A1_/* $VF was: spr▨↡ */() throws sprlqd {
      if (this.spr_u201C_ == null) {
         this.spr_u2520__u21A0_/* $VF was: spr┠↠ */();
         ArrayList arraylist = new ArrayList();
         HashMap hashmap = new HashMap();

         Iterator iterator;
         for (Iterator iterator1 = iterator = this.spr_u00B6_.keySet().iterator(); iterator1.hasNext(); iterator1 = iterator) {
            Object object = iterator.next();
            hashmap.put(object, ((sprpa)this.spr_u00B6_.get(object)).spr_u2525_/* $VF was: spr┥ */());
         }

         try {
            sprbl sprbl = this.spr_u203C_.spr_u25A8__u21A1_/* $VF was: spr▨↡ */();

            spra spra;
            while ((spra = sprbl.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */()) != null) {
               sprfve sprfve = com.spire.presentation.packages.sprfve.spr_u2531__u201C_/* $VF was: spr┱“ */(spra.spr_u201C_/* $VF was: spr“ */());
               byte[] abyte = (byte[])hashmap.get(sprfve.spr_u2555__u2013_/* $VF was: spr╕– */().spr_u250F_/* $VF was: spr┏ */());
               arraylist.add(new sprpod(sprfve, this.spr_u2031_, null, abyte));
            }
         } catch (IOException ioexception) {
            throw new sprlqd(
               new StringBuilder().insert(0, sprzwq.spr_u2156__u201C_/* $VF was: spr⅖“ */("6l\u007ff'`:s+j0me#")).append(ioexception.getMessage()).toString(), ioexception
            );
         }

         this.spr_u201C_ = new sprwvd(arraylist);
      }

      return this.spr_u201C_;
   }

   public String spr_u2527__u21A0_/* $VF was: spr┧↠ */() {
      return this.spr_u2031_.spr_u2539__u2018_/* $VF was: spr┹‘ */();
   }

   public spro spr_u2476__u2021_/* $VF was: spr⑶‡ */() throws sprlqd {
      this.spr_u2520__u21A0_/* $VF was: spr┠↠ */();
      return spr_u2026_.spr_u2592__u21A1_/* $VF was: spr▒↡ */(this.spr_u2020_);
   }

   public spro spr_u2121__u201D_/* $VF was: spr℡” */() throws sprlqd {
      this.spr_u2520__u21A0_/* $VF was: spr┠↠ */();
      return spr_u2026_.spr_u2536__u21A0_/* $VF was: spr┶↠ */(this.spr_u2019_);
   }

   private void spr_u2520__u21A0_() throws sprlqd {
      if (!this.spr_u201D_) {
         this.spr_u201D_ = true;

         try {
            this.spr_u2020_ = spr_u2590__u21A1_(this.spr_u203C_.spr_u233B__u2021_());
            this.spr_u2019_ = spr_u2590__u21A1_(this.spr_u203C_.spr_u2521__u21C7_());
         } catch (IOException var2) {
            throw new sprlqd(sprmpd.spr_u2156__u201C_("_V@FCAB\u0004_E]WFJH\u0004LA]P\u0000G]H\u000fWJP\\"), var2);
         }
      }
   }

   private static /* synthetic */ sprere spr_u2590__u21A1_(sprbl arg0) {
        if (arg0 == null) {
            return null;
        }
        return sprere.spr_u2531__u201C_((Object)arg0.spr_u201C_());
    }

   private static /* synthetic */ void spr_u2103__u21A1_(sprgre arg0, OutputStream arg1) throws IOException {
        sprwf sprwf2 = (sprwf)arg0.spr_u2591__u222B_(4);
        if (sprwf2 != null) {
            sprnpd.spr_u2522__u21A1_(sprwf2, arg1);
        }
    }

   private static /* synthetic */ void spr_u251B__u21A0_(sprate arg0, sprbl arg1, int arg2) throws IOException {
        sprere sprere2 = sprnpd.spr_u2590__u21A1_(arg1);
        if (sprere2 != null) {
            if (arg1 instanceof sprone) {
                arg0.spr_u2578__u21C6_().write(new sprdpe(false, arg2, (spra)sprere2).spr_u2018_());
                return;
            }
            arg0.spr_u2578__u21C6_().write(new sprhse(false, arg2, (spra)sprere2).spr_u2018_());
        }
    }

   private static void spr_u2522__u21A1_(com.spire.presentation.packages.sprwf arg0, java.io.OutputStream arg1) throws java.io.IOException {
      java.io.OutputStream recoveredValue0 = com.spire.presentation.packages.sprerd.spr_u251F__u21A0_((java.io.OutputStream)(arg1), (int)(0), (boolean)(true), (int)(0));
      java.io.OutputStream recoveredValue1 = recoveredValue0;
      java.io.InputStream recoveredValue2 = ((com.spire.presentation.packages.sprwf)(arg0)).spr_u2578__uFEFF__u2014_();
      com.spire.presentation.packages.sprbsa.spr_u2502__u201D_((java.io.InputStream)(recoveredValue2), (java.io.OutputStream)(recoveredValue1));
      ((java.io.OutputStream)(recoveredValue1)).close();
      return;
   }
}
