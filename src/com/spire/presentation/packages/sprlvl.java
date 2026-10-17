package com.spire.presentation.packages;


import com.spire.presentation.packages.sprcbn;
import com.spire.presentation.packages.sprccn;
import com.spire.presentation.packages.sprco;
import com.spire.presentation.packages.sprcog;
import com.spire.presentation.packages.sprddm;
import com.spire.presentation.packages.sprden;
import com.spire.presentation.packages.sprdrl;
import com.spire.presentation.packages.spreul;
import com.spire.presentation.packages.sprgz;
import com.spire.presentation.packages.sprhjg;
import com.spire.presentation.packages.sprhql;
import com.spire.presentation.packages.spridn;
import com.spire.presentation.packages.sprien;
import com.spire.presentation.packages.sprium;
import com.spire.presentation.packages.sprjj;
import com.spire.presentation.packages.sprjvm;
import com.spire.presentation.packages.sprkdn;
import com.spire.presentation.packages.sprkqe;
import com.spire.presentation.packages.sprlem;
import com.spire.presentation.packages.sprlj;
import com.spire.presentation.packages.sprlyl;
import com.spire.presentation.packages.sprme;
import com.spire.presentation.packages.sprmul;
import com.spire.presentation.packages.sprocn;
import com.spire.presentation.packages.sprqp;
import com.spire.presentation.packages.sprrpl;
import com.spire.presentation.packages.sprrvm;
import com.spire.presentation.packages.sprug;
import com.spire.presentation.packages.sprusm;
import com.spire.presentation.packages.sprve;
import com.spire.presentation.packages.sprvye;
import com.spire.presentation.packages.sprxgf;
import com.spire.presentation.packages.sprycn;
import com.spire.presentation.packages.sprynl;
import com.spire.presentation.packages.spryth;
import com.spire.presentation.packages.sprzwq;
import com.spire.presentation.packages.sprzy;
import java.util.List;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class sprlvl extends sprvye {
   private static final sprynl spr_u00AE_ = sprynl.spr_u2031_;
   private Map spr_u00A9_;
   private Set<sprddm> spr_u2019_;
   private static final sprcog spr_u00B6_ = new sprcog();
   private sprlem spr_u201C_;
   private sprhql spr_u2018_;
   private spridn spr_u2020_;
   private sprmul spr_u2026_;
   private boolean spr_u203C_;
   private sprusm spr_u201D_;
   private spridn spr_u2031_;

   public sprlvl(sprlj sprlj, sprhql sprhql, InputStream inputstream) throws sprlyl {
      super(inputstream);

      try {
         this.spr_u2018_ = sprhql;
         this.spr_u201D_ = sprusm.spr_u2531__u201C_/* $VF was: spr┱“ */(super.spr_u2031_.spr_u2591__u222B_/* $VF was: spr░∫ */(16));
         this.spr_u00A9_ = new HashMap();
         sprzy sprzy = this.spr_u201D_.spr_u25A8__u21C7_/* $VF was: spr▨⇇ */();
         HashSet hashset = new HashSet();

         sprco sprcox;
         while ((sprcox = sprzy.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */()) != null) {
            sprddm sprddm = com.spire.presentation.packages.sprddm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprcox);
            hashset.add(sprddm);

            try {
               sprjj sprjj;
               if ((sprjj = sprlj.spr_u2013__u00AC_/* $VF was: spr–¬ */(sprddm)) != null) {
                  this.spr_u00A9_.put(sprddm.spr_u250F_/* $VF was: spr┏ */(), sprjj);
               }
            } catch (sprhjg sprhjg) {
            }
         }

         sprjvm sprjvm;
         sprhql sprhqlx;
         label43: {
            this.spr_u2019_ = Collections.unmodifiableSet(hashset);
            sprco sprcox__local56_19;
            if ((sprcox__local56_19 = (sprjvm = this.spr_u201D_.spr_u2579__u21C6_/* $VF was: spr╹⇆ */()).spr_u2591__u222B_/* $VF was: spr░∫ */(4)) instanceof sprme) {
               sprme sprme = (sprme)sprcox__local56_19;
               sprhql sprhqlxx = new sprhql(sprjvm.spr_u322C__u20DD__uFEFF__u2014_/* $VF was: spr㈬⃝﻿— */(), sprme.spr_u2578__uFEFF__u2014_/* $VF was: spr╸﻿— */());
               if (this.spr_u2018_ == null) {
                  this.spr_u2018_ = sprhqlxx;
               } else {
                  sprhqlxx.spr_u252E__u21A1_/* $VF was: spr┮↡ */();
               }
            } else if (sprcox__local56_19 != null) {
               sprdrl sprdrl = new sprdrl(sprjvm.spr_u322C__u20DD__uFEFF__u2014_/* $VF was: spr㈬⃝﻿— */(), sprcox__local56_19);
               if (this.spr_u2018_ == null) {
                  sprhqlx = sprhql;
                  this.spr_u2018_ = sprdrl;
                  break label43;
               }

               sprdrl.spr_u252E__u21A1_/* $VF was: spr┮↡ */();
            }

            sprhqlx = sprhql;
         }

         if (sprhqlx == null) {
            this.spr_u201C_ = sprjvm.spr_u322C__u20DD__uFEFF__u2014_/* $VF was: spr㈬⃝﻿— */();
         } else {
            this.spr_u201C_ = this.spr_u2018_.spr_u322C__u20DD__uFEFF__u2014_/* $VF was: spr㈬⃝﻿— */();
         }
      } catch (IOException ioexception) {
         throw new sprlyl(
            new StringBuilder().insert(0, sprzwq.spr_u2156__u201C_/* $VF was: spr⅖“ */("6l\u007ff'`:s+j0me#")).append(ioexception.getMessage()).toString(), ioexception
         );
      }
   }

   public int spr_u201D_/* $VF was: spr” */() {
      return this.spr_u201D_.spr_u201D_/* $VF was: spr” */().spr_u2122__u232E_/* $VF was: spr™⌮ */();
   }

   public sprlvl(sprlj sprlj, byte[] abyte) throws sprlyl {
      this(sprlj, new ByteArrayInputStream(abyte));
   }

   public sprug spr_u2121__u201D_/* $VF was: spr℡” */() throws sprlyl {
      this.spr_u2520__u21A0_/* $VF was: spr┠↠ */();
      return spr_u00AE_.spr_u2158__u244A_/* $VF was: spr⅘⑊ */(this.spr_u2031_);
   }

   public String spr_u2527__u21A0_/* $VF was: spr┧↠ */() {
      return this.spr_u201C_.spr_u2539__u2018_/* $VF was: spr┹‘ */();
   }

   public sprhql spr_u2508__u21A0_/* $VF was: spr┈↠ */() {
      if (this.spr_u2018_ == null) {
         return null;
      }

      InputStream inputstream = spreul.spr_u2539__u21A0_/* $VF was: spr┹↠ */(this.spr_u00A9_.values(), this.spr_u2018_.spr_u232D__u21A0_/* $VF was: spr⌭↠ */());
      return new sprhql(this.spr_u2018_.spr_u322C__u20DD__uFEFF__u2014_/* $VF was: spr㈬⃝﻿— */(), inputstream);
   }

   public sprug spr_u2476__u2021_/* $VF was: spr⑶‡ */() throws sprlyl {
      this.spr_u2520__u21A0_/* $VF was: spr┠↠ */();
      return spr_u00AE_.spr_u2103__u246B_/* $VF was: spr℃⑫ */(this.spr_u2020_);
   }

   public Set<sprddm> spr_u251B__u246B_/* $VF was: spr┛⑫ */() {
      return this.spr_u2019_;
   }

   public static OutputStream spr_u2030__u246B_/* $VF was: spr‰⑫ */(InputStream inputstream, sprmul sprmul, OutputStream outputstream) throws sprlyl, IOException {
      sprden sprden = new sprden(inputstream);
      sprusm sprusm = com.spire.presentation.packages.sprusm.spr_u2531__u201C_/* $VF was: spr┱“ */(new sprjvm((sprqp)sprden.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */()).spr_u2591__u222B_/* $VF was: spr░∫ */(16));
      sprien sprienxx;
      (sprienxx = new sprien(outputstream)).spr_u258D__u2502_/* $VF was: spr▍│ */(sprgz.spr_u203B_);
      sprien sprienx;
      (sprienx = new sprien(sprienxx.spr_u2578__u21C6_/* $VF was: spr╸⇆ */(), 0, true)).spr_u258D__u2502_/* $VF was: spr▍│ */(sprusm.spr_u201D_/* $VF was: spr” */());
      sprusm.spr_u25A8__u21C7_/* $VF was: spr▨⇇ */().spr_u201C_/* $VF was: spr“ */();
      sprrvm sprrvmx = new sprrvm();
      Iterator iterator = sprmul.spr_u2591__u21A0_/* $VF was: spr░↠ */().iterator();
      Iterator iterator2 = iterator;

      while (iterator2.hasNext()) {
         sprrpl sprrplx = (sprrpl)iterator.next();
         iterator2 = iterator;
         sprrvmx.spr_u2153__u2502_/* $VF was: spr⅓│ */(sprynl.spr_u2031_.spr_u2545__u244A_/* $VF was: spr╅⑊ */(sprrplx.spr_u250C__u21A0_/* $VF was: spr┌↠ */(), spr_u00B6_));
      }

      sprienx.spr_u2578__u21C6_/* $VF was: spr╸⇆ */().write(new sprocn(sprrvmx).spr_u2018_/* $VF was: spr‘ */());
      sprjvm sprjvm = sprusm.spr_u2579__u21C6_/* $VF was: spr╹⇆ */();
      sprien sprienxx__local146_14 = new sprien(sprienx.spr_u2578__u21C6_/* $VF was: spr╸⇆ */());
      sprienxx__local146_14.spr_u258D__u2502_/* $VF was: spr▍│ */(sprjvm.spr_u322C__u20DD__uFEFF__u2014_/* $VF was: spr㈬⃝﻿— */());
      spr_u233C__u246B_/* $VF was: spr⌼⑫ */(sprjvm, sprienxx__local146_14.spr_u2578__u21C6_/* $VF was: spr╸⇆ */());
      sprienxx__local146_14.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
      spr_u201D__u246B_/* $VF was: spr”⑫ */(sprienx, sprusm.spr_u233B__u2021_/* $VF was: spr⌻‡ */(), 0);
      spr_u201D__u246B_/* $VF was: spr”⑫ */(sprienx, sprusm.spr_u2521__u21C7_/* $VF was: spr┡⇇ */(), 1);
      sprrvm sprrvmx__local152_14 = new sprrvm();
      Iterator iterator1;
      iterator2 = iterator1 = sprmul.spr_u2591__u21A0_/* $VF was: spr░↠ */().iterator();

      while (iterator2.hasNext()) {
         sprrpl sprrpl = (sprrpl)iterator1.next();
         iterator2 = iterator1;
         sprrvmx__local152_14.spr_u2153__u2502_/* $VF was: spr⅓│ */(sprrpl.spr_u2509__u201D_/* $VF was: spr┉” */());
      }

      sprienx.spr_u2578__u21C6_/* $VF was: spr╸⇆ */().write(new sprocn(sprrvmx__local152_14).spr_u2018_/* $VF was: spr‘ */());
      sprienx.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
      sprienxx__local146_14.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
      return outputstream;
   }

      public static java.io.OutputStream spr_u3180__u244A_(java.io.InputStream arg0, com.spire.presentation.packages.sprug arg1, com.spire.presentation.packages.sprug arg2, com.spire.presentation.packages.sprug arg3, java.io.OutputStream arg4) throws com.spire.presentation.packages.sprlyl, java.io.IOException {
      com.spire.presentation.packages.sprden recoveredValue1 = new com.spire.presentation.packages.sprden((java.io.InputStream)(arg0));
      com.spire.presentation.packages.sprden recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprjvm recoveredValue6 = new com.spire.presentation.packages.sprjvm((com.spire.presentation.packages.sprqp)(((com.spire.presentation.packages.sprqp)((java.lang.Object)((((com.spire.presentation.packages.sprden)(recoveredValue2)).spr_u2500__uFEFF__u2014_()))))));
      com.spire.presentation.packages.sprco recoveredValue7 = ((com.spire.presentation.packages.sprjvm)(recoveredValue6)).spr_u2591__u222B_((int)(16));
      com.spire.presentation.packages.sprusm recoveredValue8 = com.spire.presentation.packages.sprusm.spr_u2531__u201C_((java.lang.Object)(recoveredValue7));
      com.spire.presentation.packages.sprusm recoveredValue9 = recoveredValue8;
      com.spire.presentation.packages.sprien recoveredValue11 = new com.spire.presentation.packages.sprien((java.io.OutputStream)(arg4));
      com.spire.presentation.packages.sprien recoveredValue12 = recoveredValue11;
      com.spire.presentation.packages.sprlem recoveredValue13 = com.spire.presentation.packages.sprgz.spr_u203B_;
      ((com.spire.presentation.packages.sprien)(recoveredValue11)).spr_u258D__u2502_((com.spire.presentation.packages.sprxgf)(recoveredValue13));
      com.spire.presentation.packages.sprien recoveredValue16 = new com.spire.presentation.packages.sprien((java.io.OutputStream)((((com.spire.presentation.packages.sprien)(recoveredValue12)).spr_u2578__u21C6_())), (int)(0), (boolean)(((1 & 1) != 0)));
      com.spire.presentation.packages.sprien recoveredValue17 = recoveredValue16;
      com.spire.presentation.packages.sprktm recoveredValue18 = ((com.spire.presentation.packages.sprusm)(recoveredValue9)).spr_u201D_();
      ((com.spire.presentation.packages.sprien)(recoveredValue16)).spr_u258D__u2502_((com.spire.presentation.packages.sprxgf)(recoveredValue18));
      java.io.OutputStream recoveredValue19 = ((com.spire.presentation.packages.sprien)(recoveredValue16)).spr_u2578__u21C6_();
      com.spire.presentation.packages.sprzy recoveredValue20 = ((com.spire.presentation.packages.sprusm)(recoveredValue9)).spr_u25A8__u21C7_();
      com.spire.presentation.packages.sprxgf recoveredValue21 = ((com.spire.presentation.packages.sprzy)(recoveredValue20)).spr_u201C_();
      byte[] recoveredValue22 = ((com.spire.presentation.packages.sprxgf)(recoveredValue21)).spr_u2018_();
      ((java.io.OutputStream)(recoveredValue19)).write((byte[])(recoveredValue22));
      com.spire.presentation.packages.sprjvm recoveredValue23 = ((com.spire.presentation.packages.sprusm)(recoveredValue9)).spr_u2579__u21C6_();
      com.spire.presentation.packages.sprjvm recoveredValue24 = recoveredValue23;
      com.spire.presentation.packages.sprien recoveredValue27 = new com.spire.presentation.packages.sprien((java.io.OutputStream)((((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u2578__u21C6_())));
      com.spire.presentation.packages.sprien recoveredValue28 = recoveredValue27;
      com.spire.presentation.packages.sprlem recoveredValue29 = ((com.spire.presentation.packages.sprjvm)(recoveredValue24)).spr_u322C__u20DD__uFEFF__u2014_();
      ((com.spire.presentation.packages.sprien)(recoveredValue28)).spr_u258D__u2502_((com.spire.presentation.packages.sprxgf)(recoveredValue29));
      java.io.OutputStream recoveredValue30 = ((com.spire.presentation.packages.sprien)(recoveredValue28)).spr_u2578__u21C6_();
      com.spire.presentation.packages.sprlvl.spr_u233C__u246B_((com.spire.presentation.packages.sprjvm)(recoveredValue24), (java.io.OutputStream)(recoveredValue30));
      ((com.spire.presentation.packages.sprien)(recoveredValue28)).spr_u222C__uFEFF__u2014_();
      com.spire.presentation.packages.sprzy recoveredValue31 = ((com.spire.presentation.packages.sprusm)(recoveredValue9)).spr_u233B__u2021_();
      com.spire.presentation.packages.spridn recoveredValue32 = com.spire.presentation.packages.sprlvl.spr_u3020__u244A_((com.spire.presentation.packages.sprzy)(recoveredValue31));
      com.spire.presentation.packages.sprzy recoveredValue33 = ((com.spire.presentation.packages.sprusm)(recoveredValue9)).spr_u2521__u21C7_();
      com.spire.presentation.packages.spridn recoveredValue34 = com.spire.presentation.packages.sprlvl.spr_u3020__u244A_((com.spire.presentation.packages.sprzy)(recoveredValue33));
      if (arg1 != null) {
         java.util.ArrayList recoveredValue36 = new java.util.ArrayList();
         java.util.ArrayList recoveredValue37 = recoveredValue36;
         if (arg1 == null) {
            if (arg3 == null) {
               com.spire.presentation.packages.spridn recoveredValue38 = com.spire.presentation.packages.spreul.spr_u25D0__u21A0_((java.util.List)(recoveredValue37));
               com.spire.presentation.packages.spridn recoveredValue39 = recoveredValue38;
               int recoveredValue40 = ((com.spire.presentation.packages.spridn)(recoveredValue38)).spr_u2339_();
               if (recoveredValue40 <= 0) {
                  if (arg2 == null) {
                     java.io.OutputStream recoveredValue41 = ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u2578__u21C6_();
                     com.spire.presentation.packages.sprzy recoveredValue42 = ((com.spire.presentation.packages.sprusm)(recoveredValue9)).spr_u25A8__u21A1_();
                     com.spire.presentation.packages.sprxgf recoveredValue43 = ((com.spire.presentation.packages.sprzy)(recoveredValue42)).spr_u201C_();
                     byte[] recoveredValue44 = ((com.spire.presentation.packages.sprxgf)(recoveredValue43)).spr_u2018_();
                     ((java.io.OutputStream)(recoveredValue41)).write((byte[])(recoveredValue44));
                     ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                     ((com.spire.presentation.packages.sprien)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                     return (java.io.OutputStream)(arg4);
                  } else {
                     java.util.List recoveredValue45 = com.spire.presentation.packages.spreul.spr_u2538__u246B_((com.spire.presentation.packages.sprug)(arg2));
                     com.spire.presentation.packages.spridn recoveredValue46 = com.spire.presentation.packages.spreul.spr_u25D0__u21A0_((java.util.List)(recoveredValue45));
                     com.spire.presentation.packages.spridn recoveredValue47 = recoveredValue46;
                     int recoveredValue48 = ((com.spire.presentation.packages.spridn)(recoveredValue46)).spr_u2339_();
                     if (recoveredValue48 <= 0) {
                        java.io.OutputStream recoveredValue49 = ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u2578__u21C6_();
                        com.spire.presentation.packages.sprzy recoveredValue50 = ((com.spire.presentation.packages.sprusm)(recoveredValue9)).spr_u25A8__u21A1_();
                        com.spire.presentation.packages.sprxgf recoveredValue51 = ((com.spire.presentation.packages.sprzy)(recoveredValue50)).spr_u201C_();
                        byte[] recoveredValue52 = ((com.spire.presentation.packages.sprxgf)(recoveredValue51)).spr_u2018_();
                        ((java.io.OutputStream)(recoveredValue49)).write((byte[])(recoveredValue52));
                        ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                        ((com.spire.presentation.packages.sprien)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                        return (java.io.OutputStream)(arg4);
                     } else {
                        java.io.OutputStream recoveredValue53 = ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u2578__u21C6_();
                        com.spire.presentation.packages.sprycn recoveredValue55 = new com.spire.presentation.packages.sprycn((boolean)(((0 & 1) != 0)), (int)(1), (com.spire.presentation.packages.sprco)(recoveredValue47));
                        byte[] recoveredValue56 = ((com.spire.presentation.packages.sprycn)(recoveredValue55)).spr_u2018_();
                        ((java.io.OutputStream)(recoveredValue53)).write((byte[])(recoveredValue56));
                        java.io.OutputStream recoveredValue57 = ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u2578__u21C6_();
                        com.spire.presentation.packages.sprzy recoveredValue58 = ((com.spire.presentation.packages.sprusm)(recoveredValue9)).spr_u25A8__u21A1_();
                        com.spire.presentation.packages.sprxgf recoveredValue59 = ((com.spire.presentation.packages.sprzy)(recoveredValue58)).spr_u201C_();
                        byte[] recoveredValue60 = ((com.spire.presentation.packages.sprxgf)(recoveredValue59)).spr_u2018_();
                        ((java.io.OutputStream)(recoveredValue57)).write((byte[])(recoveredValue60));
                        ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                        ((com.spire.presentation.packages.sprien)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                        return (java.io.OutputStream)(arg4);
                     }
                  }
               } else {
                  java.io.OutputStream recoveredValue61 = ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u2578__u21C6_();
                  com.spire.presentation.packages.sprycn recoveredValue63 = new com.spire.presentation.packages.sprycn((boolean)(((0 & 1) != 0)), (int)(0), (com.spire.presentation.packages.sprco)(recoveredValue39));
                  byte[] recoveredValue64 = ((com.spire.presentation.packages.sprycn)(recoveredValue63)).spr_u2018_();
                  ((java.io.OutputStream)(recoveredValue61)).write((byte[])(recoveredValue64));
                  if (arg2 == null) {
                     java.io.OutputStream recoveredValue65 = ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u2578__u21C6_();
                     com.spire.presentation.packages.sprzy recoveredValue66 = ((com.spire.presentation.packages.sprusm)(recoveredValue9)).spr_u25A8__u21A1_();
                     com.spire.presentation.packages.sprxgf recoveredValue67 = ((com.spire.presentation.packages.sprzy)(recoveredValue66)).spr_u201C_();
                     byte[] recoveredValue68 = ((com.spire.presentation.packages.sprxgf)(recoveredValue67)).spr_u2018_();
                     ((java.io.OutputStream)(recoveredValue65)).write((byte[])(recoveredValue68));
                     ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                     ((com.spire.presentation.packages.sprien)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                     return (java.io.OutputStream)(arg4);
                  } else {
                     java.util.List recoveredValue69 = com.spire.presentation.packages.spreul.spr_u2538__u246B_((com.spire.presentation.packages.sprug)(arg2));
                     com.spire.presentation.packages.spridn recoveredValue70 = com.spire.presentation.packages.spreul.spr_u25D0__u21A0_((java.util.List)(recoveredValue69));
                     com.spire.presentation.packages.spridn recoveredValue71 = recoveredValue70;
                     int recoveredValue72 = ((com.spire.presentation.packages.spridn)(recoveredValue70)).spr_u2339_();
                     if (recoveredValue72 <= 0) {
                        java.io.OutputStream recoveredValue73 = ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u2578__u21C6_();
                        com.spire.presentation.packages.sprzy recoveredValue74 = ((com.spire.presentation.packages.sprusm)(recoveredValue9)).spr_u25A8__u21A1_();
                        com.spire.presentation.packages.sprxgf recoveredValue75 = ((com.spire.presentation.packages.sprzy)(recoveredValue74)).spr_u201C_();
                        byte[] recoveredValue76 = ((com.spire.presentation.packages.sprxgf)(recoveredValue75)).spr_u2018_();
                        ((java.io.OutputStream)(recoveredValue73)).write((byte[])(recoveredValue76));
                        ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                        ((com.spire.presentation.packages.sprien)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                        return (java.io.OutputStream)(arg4);
                     } else {
                        java.io.OutputStream recoveredValue77 = ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u2578__u21C6_();
                        com.spire.presentation.packages.sprycn recoveredValue79 = new com.spire.presentation.packages.sprycn((boolean)(((0 & 1) != 0)), (int)(1), (com.spire.presentation.packages.sprco)(recoveredValue71));
                        byte[] recoveredValue80 = ((com.spire.presentation.packages.sprycn)(recoveredValue79)).spr_u2018_();
                        ((java.io.OutputStream)(recoveredValue77)).write((byte[])(recoveredValue80));
                        java.io.OutputStream recoveredValue81 = ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u2578__u21C6_();
                        com.spire.presentation.packages.sprzy recoveredValue82 = ((com.spire.presentation.packages.sprusm)(recoveredValue9)).spr_u25A8__u21A1_();
                        com.spire.presentation.packages.sprxgf recoveredValue83 = ((com.spire.presentation.packages.sprzy)(recoveredValue82)).spr_u201C_();
                        byte[] recoveredValue84 = ((com.spire.presentation.packages.sprxgf)(recoveredValue83)).spr_u2018_();
                        ((java.io.OutputStream)(recoveredValue81)).write((byte[])(recoveredValue84));
                        ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                        ((com.spire.presentation.packages.sprien)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                        return (java.io.OutputStream)(arg4);
                     }
                  }
               }
            } else {
               java.util.List recoveredValue85 = com.spire.presentation.packages.spreul.spr_u215D__u244A_((com.spire.presentation.packages.sprug)(arg3));
               boolean recoveredValue86 = ((java.util.List)(recoveredValue37)).addAll((java.util.Collection)(recoveredValue85));
               com.spire.presentation.packages.spridn recoveredValue87 = com.spire.presentation.packages.spreul.spr_u25D0__u21A0_((java.util.List)(recoveredValue37));
               com.spire.presentation.packages.spridn recoveredValue88 = recoveredValue87;
               int recoveredValue89 = ((com.spire.presentation.packages.spridn)(recoveredValue87)).spr_u2339_();
               if (recoveredValue89 <= 0) {
                  if (arg2 == null) {
                     java.io.OutputStream recoveredValue90 = ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u2578__u21C6_();
                     com.spire.presentation.packages.sprzy recoveredValue91 = ((com.spire.presentation.packages.sprusm)(recoveredValue9)).spr_u25A8__u21A1_();
                     com.spire.presentation.packages.sprxgf recoveredValue92 = ((com.spire.presentation.packages.sprzy)(recoveredValue91)).spr_u201C_();
                     byte[] recoveredValue93 = ((com.spire.presentation.packages.sprxgf)(recoveredValue92)).spr_u2018_();
                     ((java.io.OutputStream)(recoveredValue90)).write((byte[])(recoveredValue93));
                     ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                     ((com.spire.presentation.packages.sprien)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                     return (java.io.OutputStream)(arg4);
                  } else {
                     java.util.List recoveredValue94 = com.spire.presentation.packages.spreul.spr_u2538__u246B_((com.spire.presentation.packages.sprug)(arg2));
                     com.spire.presentation.packages.spridn recoveredValue95 = com.spire.presentation.packages.spreul.spr_u25D0__u21A0_((java.util.List)(recoveredValue94));
                     com.spire.presentation.packages.spridn recoveredValue96 = recoveredValue95;
                     int recoveredValue97 = ((com.spire.presentation.packages.spridn)(recoveredValue95)).spr_u2339_();
                     if (recoveredValue97 <= 0) {
                        java.io.OutputStream recoveredValue98 = ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u2578__u21C6_();
                        com.spire.presentation.packages.sprzy recoveredValue99 = ((com.spire.presentation.packages.sprusm)(recoveredValue9)).spr_u25A8__u21A1_();
                        com.spire.presentation.packages.sprxgf recoveredValue100 = ((com.spire.presentation.packages.sprzy)(recoveredValue99)).spr_u201C_();
                        byte[] recoveredValue101 = ((com.spire.presentation.packages.sprxgf)(recoveredValue100)).spr_u2018_();
                        ((java.io.OutputStream)(recoveredValue98)).write((byte[])(recoveredValue101));
                        ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                        ((com.spire.presentation.packages.sprien)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                        return (java.io.OutputStream)(arg4);
                     } else {
                        java.io.OutputStream recoveredValue102 = ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u2578__u21C6_();
                        com.spire.presentation.packages.sprycn recoveredValue104 = new com.spire.presentation.packages.sprycn((boolean)(((0 & 1) != 0)), (int)(1), (com.spire.presentation.packages.sprco)(recoveredValue96));
                        byte[] recoveredValue105 = ((com.spire.presentation.packages.sprycn)(recoveredValue104)).spr_u2018_();
                        ((java.io.OutputStream)(recoveredValue102)).write((byte[])(recoveredValue105));
                        java.io.OutputStream recoveredValue106 = ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u2578__u21C6_();
                        com.spire.presentation.packages.sprzy recoveredValue107 = ((com.spire.presentation.packages.sprusm)(recoveredValue9)).spr_u25A8__u21A1_();
                        com.spire.presentation.packages.sprxgf recoveredValue108 = ((com.spire.presentation.packages.sprzy)(recoveredValue107)).spr_u201C_();
                        byte[] recoveredValue109 = ((com.spire.presentation.packages.sprxgf)(recoveredValue108)).spr_u2018_();
                        ((java.io.OutputStream)(recoveredValue106)).write((byte[])(recoveredValue109));
                        ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                        ((com.spire.presentation.packages.sprien)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                        return (java.io.OutputStream)(arg4);
                     }
                  }
               } else {
                  java.io.OutputStream recoveredValue110 = ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u2578__u21C6_();
                  com.spire.presentation.packages.sprycn recoveredValue112 = new com.spire.presentation.packages.sprycn((boolean)(((0 & 1) != 0)), (int)(0), (com.spire.presentation.packages.sprco)(recoveredValue88));
                  byte[] recoveredValue113 = ((com.spire.presentation.packages.sprycn)(recoveredValue112)).spr_u2018_();
                  ((java.io.OutputStream)(recoveredValue110)).write((byte[])(recoveredValue113));
                  if (arg2 == null) {
                     java.io.OutputStream recoveredValue114 = ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u2578__u21C6_();
                     com.spire.presentation.packages.sprzy recoveredValue115 = ((com.spire.presentation.packages.sprusm)(recoveredValue9)).spr_u25A8__u21A1_();
                     com.spire.presentation.packages.sprxgf recoveredValue116 = ((com.spire.presentation.packages.sprzy)(recoveredValue115)).spr_u201C_();
                     byte[] recoveredValue117 = ((com.spire.presentation.packages.sprxgf)(recoveredValue116)).spr_u2018_();
                     ((java.io.OutputStream)(recoveredValue114)).write((byte[])(recoveredValue117));
                     ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                     ((com.spire.presentation.packages.sprien)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                     return (java.io.OutputStream)(arg4);
                  } else {
                     java.util.List recoveredValue118 = com.spire.presentation.packages.spreul.spr_u2538__u246B_((com.spire.presentation.packages.sprug)(arg2));
                     com.spire.presentation.packages.spridn recoveredValue119 = com.spire.presentation.packages.spreul.spr_u25D0__u21A0_((java.util.List)(recoveredValue118));
                     com.spire.presentation.packages.spridn recoveredValue120 = recoveredValue119;
                     int recoveredValue121 = ((com.spire.presentation.packages.spridn)(recoveredValue119)).spr_u2339_();
                     if (recoveredValue121 <= 0) {
                        java.io.OutputStream recoveredValue122 = ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u2578__u21C6_();
                        com.spire.presentation.packages.sprzy recoveredValue123 = ((com.spire.presentation.packages.sprusm)(recoveredValue9)).spr_u25A8__u21A1_();
                        com.spire.presentation.packages.sprxgf recoveredValue124 = ((com.spire.presentation.packages.sprzy)(recoveredValue123)).spr_u201C_();
                        byte[] recoveredValue125 = ((com.spire.presentation.packages.sprxgf)(recoveredValue124)).spr_u2018_();
                        ((java.io.OutputStream)(recoveredValue122)).write((byte[])(recoveredValue125));
                        ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                        ((com.spire.presentation.packages.sprien)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                        return (java.io.OutputStream)(arg4);
                     } else {
                        java.io.OutputStream recoveredValue126 = ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u2578__u21C6_();
                        com.spire.presentation.packages.sprycn recoveredValue128 = new com.spire.presentation.packages.sprycn((boolean)(((0 & 1) != 0)), (int)(1), (com.spire.presentation.packages.sprco)(recoveredValue120));
                        byte[] recoveredValue129 = ((com.spire.presentation.packages.sprycn)(recoveredValue128)).spr_u2018_();
                        ((java.io.OutputStream)(recoveredValue126)).write((byte[])(recoveredValue129));
                        java.io.OutputStream recoveredValue130 = ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u2578__u21C6_();
                        com.spire.presentation.packages.sprzy recoveredValue131 = ((com.spire.presentation.packages.sprusm)(recoveredValue9)).spr_u25A8__u21A1_();
                        com.spire.presentation.packages.sprxgf recoveredValue132 = ((com.spire.presentation.packages.sprzy)(recoveredValue131)).spr_u201C_();
                        byte[] recoveredValue133 = ((com.spire.presentation.packages.sprxgf)(recoveredValue132)).spr_u2018_();
                        ((java.io.OutputStream)(recoveredValue130)).write((byte[])(recoveredValue133));
                        ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                        ((com.spire.presentation.packages.sprien)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                        return (java.io.OutputStream)(arg4);
                     }
                  }
               }
            }
         } else {
            java.util.List recoveredValue134 = com.spire.presentation.packages.spreul.spr_u25CD__u246B_((com.spire.presentation.packages.sprug)(arg1));
            boolean recoveredValue135 = ((java.util.List)(recoveredValue37)).addAll((java.util.Collection)(recoveredValue134));
            if (arg3 == null) {
               com.spire.presentation.packages.spridn recoveredValue136 = com.spire.presentation.packages.spreul.spr_u25D0__u21A0_((java.util.List)(recoveredValue37));
               com.spire.presentation.packages.spridn recoveredValue137 = recoveredValue136;
               int recoveredValue138 = ((com.spire.presentation.packages.spridn)(recoveredValue136)).spr_u2339_();
               if (recoveredValue138 <= 0) {
                  if (arg2 == null) {
                     java.io.OutputStream recoveredValue139 = ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u2578__u21C6_();
                     com.spire.presentation.packages.sprzy recoveredValue140 = ((com.spire.presentation.packages.sprusm)(recoveredValue9)).spr_u25A8__u21A1_();
                     com.spire.presentation.packages.sprxgf recoveredValue141 = ((com.spire.presentation.packages.sprzy)(recoveredValue140)).spr_u201C_();
                     byte[] recoveredValue142 = ((com.spire.presentation.packages.sprxgf)(recoveredValue141)).spr_u2018_();
                     ((java.io.OutputStream)(recoveredValue139)).write((byte[])(recoveredValue142));
                     ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                     ((com.spire.presentation.packages.sprien)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                     return (java.io.OutputStream)(arg4);
                  } else {
                     java.util.List recoveredValue143 = com.spire.presentation.packages.spreul.spr_u2538__u246B_((com.spire.presentation.packages.sprug)(arg2));
                     com.spire.presentation.packages.spridn recoveredValue144 = com.spire.presentation.packages.spreul.spr_u25D0__u21A0_((java.util.List)(recoveredValue143));
                     com.spire.presentation.packages.spridn recoveredValue145 = recoveredValue144;
                     int recoveredValue146 = ((com.spire.presentation.packages.spridn)(recoveredValue144)).spr_u2339_();
                     if (recoveredValue146 <= 0) {
                        java.io.OutputStream recoveredValue147 = ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u2578__u21C6_();
                        com.spire.presentation.packages.sprzy recoveredValue148 = ((com.spire.presentation.packages.sprusm)(recoveredValue9)).spr_u25A8__u21A1_();
                        com.spire.presentation.packages.sprxgf recoveredValue149 = ((com.spire.presentation.packages.sprzy)(recoveredValue148)).spr_u201C_();
                        byte[] recoveredValue150 = ((com.spire.presentation.packages.sprxgf)(recoveredValue149)).spr_u2018_();
                        ((java.io.OutputStream)(recoveredValue147)).write((byte[])(recoveredValue150));
                        ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                        ((com.spire.presentation.packages.sprien)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                        return (java.io.OutputStream)(arg4);
                     } else {
                        java.io.OutputStream recoveredValue151 = ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u2578__u21C6_();
                        com.spire.presentation.packages.sprycn recoveredValue153 = new com.spire.presentation.packages.sprycn((boolean)(((0 & 1) != 0)), (int)(1), (com.spire.presentation.packages.sprco)(recoveredValue145));
                        byte[] recoveredValue154 = ((com.spire.presentation.packages.sprycn)(recoveredValue153)).spr_u2018_();
                        ((java.io.OutputStream)(recoveredValue151)).write((byte[])(recoveredValue154));
                        java.io.OutputStream recoveredValue155 = ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u2578__u21C6_();
                        com.spire.presentation.packages.sprzy recoveredValue156 = ((com.spire.presentation.packages.sprusm)(recoveredValue9)).spr_u25A8__u21A1_();
                        com.spire.presentation.packages.sprxgf recoveredValue157 = ((com.spire.presentation.packages.sprzy)(recoveredValue156)).spr_u201C_();
                        byte[] recoveredValue158 = ((com.spire.presentation.packages.sprxgf)(recoveredValue157)).spr_u2018_();
                        ((java.io.OutputStream)(recoveredValue155)).write((byte[])(recoveredValue158));
                        ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                        ((com.spire.presentation.packages.sprien)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                        return (java.io.OutputStream)(arg4);
                     }
                  }
               } else {
                  java.io.OutputStream recoveredValue159 = ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u2578__u21C6_();
                  com.spire.presentation.packages.sprycn recoveredValue161 = new com.spire.presentation.packages.sprycn((boolean)(((0 & 1) != 0)), (int)(0), (com.spire.presentation.packages.sprco)(recoveredValue137));
                  byte[] recoveredValue162 = ((com.spire.presentation.packages.sprycn)(recoveredValue161)).spr_u2018_();
                  ((java.io.OutputStream)(recoveredValue159)).write((byte[])(recoveredValue162));
                  if (arg2 == null) {
                     java.io.OutputStream recoveredValue163 = ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u2578__u21C6_();
                     com.spire.presentation.packages.sprzy recoveredValue164 = ((com.spire.presentation.packages.sprusm)(recoveredValue9)).spr_u25A8__u21A1_();
                     com.spire.presentation.packages.sprxgf recoveredValue165 = ((com.spire.presentation.packages.sprzy)(recoveredValue164)).spr_u201C_();
                     byte[] recoveredValue166 = ((com.spire.presentation.packages.sprxgf)(recoveredValue165)).spr_u2018_();
                     ((java.io.OutputStream)(recoveredValue163)).write((byte[])(recoveredValue166));
                     ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                     ((com.spire.presentation.packages.sprien)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                     return (java.io.OutputStream)(arg4);
                  } else {
                     java.util.List recoveredValue167 = com.spire.presentation.packages.spreul.spr_u2538__u246B_((com.spire.presentation.packages.sprug)(arg2));
                     com.spire.presentation.packages.spridn recoveredValue168 = com.spire.presentation.packages.spreul.spr_u25D0__u21A0_((java.util.List)(recoveredValue167));
                     com.spire.presentation.packages.spridn recoveredValue169 = recoveredValue168;
                     int recoveredValue170 = ((com.spire.presentation.packages.spridn)(recoveredValue168)).spr_u2339_();
                     if (recoveredValue170 <= 0) {
                        java.io.OutputStream recoveredValue171 = ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u2578__u21C6_();
                        com.spire.presentation.packages.sprzy recoveredValue172 = ((com.spire.presentation.packages.sprusm)(recoveredValue9)).spr_u25A8__u21A1_();
                        com.spire.presentation.packages.sprxgf recoveredValue173 = ((com.spire.presentation.packages.sprzy)(recoveredValue172)).spr_u201C_();
                        byte[] recoveredValue174 = ((com.spire.presentation.packages.sprxgf)(recoveredValue173)).spr_u2018_();
                        ((java.io.OutputStream)(recoveredValue171)).write((byte[])(recoveredValue174));
                        ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                        ((com.spire.presentation.packages.sprien)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                        return (java.io.OutputStream)(arg4);
                     } else {
                        java.io.OutputStream recoveredValue175 = ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u2578__u21C6_();
                        com.spire.presentation.packages.sprycn recoveredValue177 = new com.spire.presentation.packages.sprycn((boolean)(((0 & 1) != 0)), (int)(1), (com.spire.presentation.packages.sprco)(recoveredValue169));
                        byte[] recoveredValue178 = ((com.spire.presentation.packages.sprycn)(recoveredValue177)).spr_u2018_();
                        ((java.io.OutputStream)(recoveredValue175)).write((byte[])(recoveredValue178));
                        java.io.OutputStream recoveredValue179 = ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u2578__u21C6_();
                        com.spire.presentation.packages.sprzy recoveredValue180 = ((com.spire.presentation.packages.sprusm)(recoveredValue9)).spr_u25A8__u21A1_();
                        com.spire.presentation.packages.sprxgf recoveredValue181 = ((com.spire.presentation.packages.sprzy)(recoveredValue180)).spr_u201C_();
                        byte[] recoveredValue182 = ((com.spire.presentation.packages.sprxgf)(recoveredValue181)).spr_u2018_();
                        ((java.io.OutputStream)(recoveredValue179)).write((byte[])(recoveredValue182));
                        ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                        ((com.spire.presentation.packages.sprien)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                        return (java.io.OutputStream)(arg4);
                     }
                  }
               }
            } else {
               java.util.List recoveredValue183 = com.spire.presentation.packages.spreul.spr_u215D__u244A_((com.spire.presentation.packages.sprug)(arg3));
               boolean recoveredValue184 = ((java.util.List)(recoveredValue37)).addAll((java.util.Collection)(recoveredValue183));
               com.spire.presentation.packages.spridn recoveredValue185 = com.spire.presentation.packages.spreul.spr_u25D0__u21A0_((java.util.List)(recoveredValue37));
               com.spire.presentation.packages.spridn recoveredValue186 = recoveredValue185;
               int recoveredValue187 = ((com.spire.presentation.packages.spridn)(recoveredValue185)).spr_u2339_();
               if (recoveredValue187 <= 0) {
                  if (arg2 == null) {
                     java.io.OutputStream recoveredValue188 = ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u2578__u21C6_();
                     com.spire.presentation.packages.sprzy recoveredValue189 = ((com.spire.presentation.packages.sprusm)(recoveredValue9)).spr_u25A8__u21A1_();
                     com.spire.presentation.packages.sprxgf recoveredValue190 = ((com.spire.presentation.packages.sprzy)(recoveredValue189)).spr_u201C_();
                     byte[] recoveredValue191 = ((com.spire.presentation.packages.sprxgf)(recoveredValue190)).spr_u2018_();
                     ((java.io.OutputStream)(recoveredValue188)).write((byte[])(recoveredValue191));
                     ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                     ((com.spire.presentation.packages.sprien)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                     return (java.io.OutputStream)(arg4);
                  } else {
                     java.util.List recoveredValue192 = com.spire.presentation.packages.spreul.spr_u2538__u246B_((com.spire.presentation.packages.sprug)(arg2));
                     com.spire.presentation.packages.spridn recoveredValue193 = com.spire.presentation.packages.spreul.spr_u25D0__u21A0_((java.util.List)(recoveredValue192));
                     com.spire.presentation.packages.spridn recoveredValue194 = recoveredValue193;
                     int recoveredValue195 = ((com.spire.presentation.packages.spridn)(recoveredValue193)).spr_u2339_();
                     if (recoveredValue195 <= 0) {
                        java.io.OutputStream recoveredValue196 = ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u2578__u21C6_();
                        com.spire.presentation.packages.sprzy recoveredValue197 = ((com.spire.presentation.packages.sprusm)(recoveredValue9)).spr_u25A8__u21A1_();
                        com.spire.presentation.packages.sprxgf recoveredValue198 = ((com.spire.presentation.packages.sprzy)(recoveredValue197)).spr_u201C_();
                        byte[] recoveredValue199 = ((com.spire.presentation.packages.sprxgf)(recoveredValue198)).spr_u2018_();
                        ((java.io.OutputStream)(recoveredValue196)).write((byte[])(recoveredValue199));
                        ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                        ((com.spire.presentation.packages.sprien)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                        return (java.io.OutputStream)(arg4);
                     } else {
                        java.io.OutputStream recoveredValue200 = ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u2578__u21C6_();
                        com.spire.presentation.packages.sprycn recoveredValue202 = new com.spire.presentation.packages.sprycn((boolean)(((0 & 1) != 0)), (int)(1), (com.spire.presentation.packages.sprco)(recoveredValue194));
                        byte[] recoveredValue203 = ((com.spire.presentation.packages.sprycn)(recoveredValue202)).spr_u2018_();
                        ((java.io.OutputStream)(recoveredValue200)).write((byte[])(recoveredValue203));
                        java.io.OutputStream recoveredValue204 = ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u2578__u21C6_();
                        com.spire.presentation.packages.sprzy recoveredValue205 = ((com.spire.presentation.packages.sprusm)(recoveredValue9)).spr_u25A8__u21A1_();
                        com.spire.presentation.packages.sprxgf recoveredValue206 = ((com.spire.presentation.packages.sprzy)(recoveredValue205)).spr_u201C_();
                        byte[] recoveredValue207 = ((com.spire.presentation.packages.sprxgf)(recoveredValue206)).spr_u2018_();
                        ((java.io.OutputStream)(recoveredValue204)).write((byte[])(recoveredValue207));
                        ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                        ((com.spire.presentation.packages.sprien)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                        return (java.io.OutputStream)(arg4);
                     }
                  }
               } else {
                  java.io.OutputStream recoveredValue208 = ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u2578__u21C6_();
                  com.spire.presentation.packages.sprycn recoveredValue210 = new com.spire.presentation.packages.sprycn((boolean)(((0 & 1) != 0)), (int)(0), (com.spire.presentation.packages.sprco)(recoveredValue186));
                  byte[] recoveredValue211 = ((com.spire.presentation.packages.sprycn)(recoveredValue210)).spr_u2018_();
                  ((java.io.OutputStream)(recoveredValue208)).write((byte[])(recoveredValue211));
                  if (arg2 == null) {
                     java.io.OutputStream recoveredValue212 = ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u2578__u21C6_();
                     com.spire.presentation.packages.sprzy recoveredValue213 = ((com.spire.presentation.packages.sprusm)(recoveredValue9)).spr_u25A8__u21A1_();
                     com.spire.presentation.packages.sprxgf recoveredValue214 = ((com.spire.presentation.packages.sprzy)(recoveredValue213)).spr_u201C_();
                     byte[] recoveredValue215 = ((com.spire.presentation.packages.sprxgf)(recoveredValue214)).spr_u2018_();
                     ((java.io.OutputStream)(recoveredValue212)).write((byte[])(recoveredValue215));
                     ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                     ((com.spire.presentation.packages.sprien)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                     return (java.io.OutputStream)(arg4);
                  } else {
                     java.util.List recoveredValue216 = com.spire.presentation.packages.spreul.spr_u2538__u246B_((com.spire.presentation.packages.sprug)(arg2));
                     com.spire.presentation.packages.spridn recoveredValue217 = com.spire.presentation.packages.spreul.spr_u25D0__u21A0_((java.util.List)(recoveredValue216));
                     com.spire.presentation.packages.spridn recoveredValue218 = recoveredValue217;
                     int recoveredValue219 = ((com.spire.presentation.packages.spridn)(recoveredValue217)).spr_u2339_();
                     if (recoveredValue219 <= 0) {
                        java.io.OutputStream recoveredValue220 = ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u2578__u21C6_();
                        com.spire.presentation.packages.sprzy recoveredValue221 = ((com.spire.presentation.packages.sprusm)(recoveredValue9)).spr_u25A8__u21A1_();
                        com.spire.presentation.packages.sprxgf recoveredValue222 = ((com.spire.presentation.packages.sprzy)(recoveredValue221)).spr_u201C_();
                        byte[] recoveredValue223 = ((com.spire.presentation.packages.sprxgf)(recoveredValue222)).spr_u2018_();
                        ((java.io.OutputStream)(recoveredValue220)).write((byte[])(recoveredValue223));
                        ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                        ((com.spire.presentation.packages.sprien)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                        return (java.io.OutputStream)(arg4);
                     } else {
                        java.io.OutputStream recoveredValue224 = ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u2578__u21C6_();
                        com.spire.presentation.packages.sprycn recoveredValue226 = new com.spire.presentation.packages.sprycn((boolean)(((0 & 1) != 0)), (int)(1), (com.spire.presentation.packages.sprco)(recoveredValue218));
                        byte[] recoveredValue227 = ((com.spire.presentation.packages.sprycn)(recoveredValue226)).spr_u2018_();
                        ((java.io.OutputStream)(recoveredValue224)).write((byte[])(recoveredValue227));
                        java.io.OutputStream recoveredValue228 = ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u2578__u21C6_();
                        com.spire.presentation.packages.sprzy recoveredValue229 = ((com.spire.presentation.packages.sprusm)(recoveredValue9)).spr_u25A8__u21A1_();
                        com.spire.presentation.packages.sprxgf recoveredValue230 = ((com.spire.presentation.packages.sprzy)(recoveredValue229)).spr_u201C_();
                        byte[] recoveredValue231 = ((com.spire.presentation.packages.sprxgf)(recoveredValue230)).spr_u2018_();
                        ((java.io.OutputStream)(recoveredValue228)).write((byte[])(recoveredValue231));
                        ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                        ((com.spire.presentation.packages.sprien)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                        return (java.io.OutputStream)(arg4);
                     }
                  }
               }
            }
         }
      } else {
         if (arg3 == null) {
            if (arg2 == null) {
               java.io.OutputStream recoveredValue232 = ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u2578__u21C6_();
               com.spire.presentation.packages.sprzy recoveredValue233 = ((com.spire.presentation.packages.sprusm)(recoveredValue9)).spr_u25A8__u21A1_();
               com.spire.presentation.packages.sprxgf recoveredValue234 = ((com.spire.presentation.packages.sprzy)(recoveredValue233)).spr_u201C_();
               byte[] recoveredValue235 = ((com.spire.presentation.packages.sprxgf)(recoveredValue234)).spr_u2018_();
               ((java.io.OutputStream)(recoveredValue232)).write((byte[])(recoveredValue235));
               ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
               ((com.spire.presentation.packages.sprien)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
               return (java.io.OutputStream)(arg4);
            } else {
               java.util.List recoveredValue236 = com.spire.presentation.packages.spreul.spr_u2538__u246B_((com.spire.presentation.packages.sprug)(arg2));
               com.spire.presentation.packages.spridn recoveredValue237 = com.spire.presentation.packages.spreul.spr_u25D0__u21A0_((java.util.List)(recoveredValue236));
               com.spire.presentation.packages.spridn recoveredValue238 = recoveredValue237;
               int recoveredValue239 = ((com.spire.presentation.packages.spridn)(recoveredValue237)).spr_u2339_();
               if (recoveredValue239 <= 0) {
                  java.io.OutputStream recoveredValue240 = ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u2578__u21C6_();
                  com.spire.presentation.packages.sprzy recoveredValue241 = ((com.spire.presentation.packages.sprusm)(recoveredValue9)).spr_u25A8__u21A1_();
                  com.spire.presentation.packages.sprxgf recoveredValue242 = ((com.spire.presentation.packages.sprzy)(recoveredValue241)).spr_u201C_();
                  byte[] recoveredValue243 = ((com.spire.presentation.packages.sprxgf)(recoveredValue242)).spr_u2018_();
                  ((java.io.OutputStream)(recoveredValue240)).write((byte[])(recoveredValue243));
                  ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                  ((com.spire.presentation.packages.sprien)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                  return (java.io.OutputStream)(arg4);
               } else {
                  java.io.OutputStream recoveredValue244 = ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u2578__u21C6_();
                  com.spire.presentation.packages.sprycn recoveredValue246 = new com.spire.presentation.packages.sprycn((boolean)(((0 & 1) != 0)), (int)(1), (com.spire.presentation.packages.sprco)(recoveredValue238));
                  byte[] recoveredValue247 = ((com.spire.presentation.packages.sprycn)(recoveredValue246)).spr_u2018_();
                  ((java.io.OutputStream)(recoveredValue244)).write((byte[])(recoveredValue247));
                  java.io.OutputStream recoveredValue248 = ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u2578__u21C6_();
                  com.spire.presentation.packages.sprzy recoveredValue249 = ((com.spire.presentation.packages.sprusm)(recoveredValue9)).spr_u25A8__u21A1_();
                  com.spire.presentation.packages.sprxgf recoveredValue250 = ((com.spire.presentation.packages.sprzy)(recoveredValue249)).spr_u201C_();
                  byte[] recoveredValue251 = ((com.spire.presentation.packages.sprxgf)(recoveredValue250)).spr_u2018_();
                  ((java.io.OutputStream)(recoveredValue248)).write((byte[])(recoveredValue251));
                  ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                  ((com.spire.presentation.packages.sprien)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                  return (java.io.OutputStream)(arg4);
               }
            }
         } else {
            java.util.ArrayList recoveredValue253 = new java.util.ArrayList();
            java.util.ArrayList recoveredValue254 = recoveredValue253;
            if (arg1 == null) {
               if (arg3 == null) {
                  com.spire.presentation.packages.spridn recoveredValue255 = com.spire.presentation.packages.spreul.spr_u25D0__u21A0_((java.util.List)(recoveredValue254));
                  com.spire.presentation.packages.spridn recoveredValue256 = recoveredValue255;
                  int recoveredValue257 = ((com.spire.presentation.packages.spridn)(recoveredValue255)).spr_u2339_();
                  if (recoveredValue257 <= 0) {
                     if (arg2 == null) {
                        java.io.OutputStream recoveredValue258 = ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u2578__u21C6_();
                        com.spire.presentation.packages.sprzy recoveredValue259 = ((com.spire.presentation.packages.sprusm)(recoveredValue9)).spr_u25A8__u21A1_();
                        com.spire.presentation.packages.sprxgf recoveredValue260 = ((com.spire.presentation.packages.sprzy)(recoveredValue259)).spr_u201C_();
                        byte[] recoveredValue261 = ((com.spire.presentation.packages.sprxgf)(recoveredValue260)).spr_u2018_();
                        ((java.io.OutputStream)(recoveredValue258)).write((byte[])(recoveredValue261));
                        ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                        ((com.spire.presentation.packages.sprien)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                        return (java.io.OutputStream)(arg4);
                     } else {
                        java.util.List recoveredValue262 = com.spire.presentation.packages.spreul.spr_u2538__u246B_((com.spire.presentation.packages.sprug)(arg2));
                        com.spire.presentation.packages.spridn recoveredValue263 = com.spire.presentation.packages.spreul.spr_u25D0__u21A0_((java.util.List)(recoveredValue262));
                        com.spire.presentation.packages.spridn recoveredValue264 = recoveredValue263;
                        int recoveredValue265 = ((com.spire.presentation.packages.spridn)(recoveredValue263)).spr_u2339_();
                        if (recoveredValue265 <= 0) {
                           java.io.OutputStream recoveredValue266 = ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u2578__u21C6_();
                           com.spire.presentation.packages.sprzy recoveredValue267 = ((com.spire.presentation.packages.sprusm)(recoveredValue9)).spr_u25A8__u21A1_();
                           com.spire.presentation.packages.sprxgf recoveredValue268 = ((com.spire.presentation.packages.sprzy)(recoveredValue267)).spr_u201C_();
                           byte[] recoveredValue269 = ((com.spire.presentation.packages.sprxgf)(recoveredValue268)).spr_u2018_();
                           ((java.io.OutputStream)(recoveredValue266)).write((byte[])(recoveredValue269));
                           ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                           ((com.spire.presentation.packages.sprien)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                           return (java.io.OutputStream)(arg4);
                        } else {
                           java.io.OutputStream recoveredValue270 = ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u2578__u21C6_();
                           com.spire.presentation.packages.sprycn recoveredValue272 = new com.spire.presentation.packages.sprycn((boolean)(((0 & 1) != 0)), (int)(1), (com.spire.presentation.packages.sprco)(recoveredValue264));
                           byte[] recoveredValue273 = ((com.spire.presentation.packages.sprycn)(recoveredValue272)).spr_u2018_();
                           ((java.io.OutputStream)(recoveredValue270)).write((byte[])(recoveredValue273));
                           java.io.OutputStream recoveredValue274 = ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u2578__u21C6_();
                           com.spire.presentation.packages.sprzy recoveredValue275 = ((com.spire.presentation.packages.sprusm)(recoveredValue9)).spr_u25A8__u21A1_();
                           com.spire.presentation.packages.sprxgf recoveredValue276 = ((com.spire.presentation.packages.sprzy)(recoveredValue275)).spr_u201C_();
                           byte[] recoveredValue277 = ((com.spire.presentation.packages.sprxgf)(recoveredValue276)).spr_u2018_();
                           ((java.io.OutputStream)(recoveredValue274)).write((byte[])(recoveredValue277));
                           ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                           ((com.spire.presentation.packages.sprien)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                           return (java.io.OutputStream)(arg4);
                        }
                     }
                  } else {
                     java.io.OutputStream recoveredValue278 = ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u2578__u21C6_();
                     com.spire.presentation.packages.sprycn recoveredValue280 = new com.spire.presentation.packages.sprycn((boolean)(((0 & 1) != 0)), (int)(0), (com.spire.presentation.packages.sprco)(recoveredValue256));
                     byte[] recoveredValue281 = ((com.spire.presentation.packages.sprycn)(recoveredValue280)).spr_u2018_();
                     ((java.io.OutputStream)(recoveredValue278)).write((byte[])(recoveredValue281));
                     if (arg2 == null) {
                        java.io.OutputStream recoveredValue282 = ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u2578__u21C6_();
                        com.spire.presentation.packages.sprzy recoveredValue283 = ((com.spire.presentation.packages.sprusm)(recoveredValue9)).spr_u25A8__u21A1_();
                        com.spire.presentation.packages.sprxgf recoveredValue284 = ((com.spire.presentation.packages.sprzy)(recoveredValue283)).spr_u201C_();
                        byte[] recoveredValue285 = ((com.spire.presentation.packages.sprxgf)(recoveredValue284)).spr_u2018_();
                        ((java.io.OutputStream)(recoveredValue282)).write((byte[])(recoveredValue285));
                        ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                        ((com.spire.presentation.packages.sprien)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                        return (java.io.OutputStream)(arg4);
                     } else {
                        java.util.List recoveredValue286 = com.spire.presentation.packages.spreul.spr_u2538__u246B_((com.spire.presentation.packages.sprug)(arg2));
                        com.spire.presentation.packages.spridn recoveredValue287 = com.spire.presentation.packages.spreul.spr_u25D0__u21A0_((java.util.List)(recoveredValue286));
                        com.spire.presentation.packages.spridn recoveredValue288 = recoveredValue287;
                        int recoveredValue289 = ((com.spire.presentation.packages.spridn)(recoveredValue287)).spr_u2339_();
                        if (recoveredValue289 <= 0) {
                           java.io.OutputStream recoveredValue290 = ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u2578__u21C6_();
                           com.spire.presentation.packages.sprzy recoveredValue291 = ((com.spire.presentation.packages.sprusm)(recoveredValue9)).spr_u25A8__u21A1_();
                           com.spire.presentation.packages.sprxgf recoveredValue292 = ((com.spire.presentation.packages.sprzy)(recoveredValue291)).spr_u201C_();
                           byte[] recoveredValue293 = ((com.spire.presentation.packages.sprxgf)(recoveredValue292)).spr_u2018_();
                           ((java.io.OutputStream)(recoveredValue290)).write((byte[])(recoveredValue293));
                           ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                           ((com.spire.presentation.packages.sprien)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                           return (java.io.OutputStream)(arg4);
                        } else {
                           java.io.OutputStream recoveredValue294 = ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u2578__u21C6_();
                           com.spire.presentation.packages.sprycn recoveredValue296 = new com.spire.presentation.packages.sprycn((boolean)(((0 & 1) != 0)), (int)(1), (com.spire.presentation.packages.sprco)(recoveredValue288));
                           byte[] recoveredValue297 = ((com.spire.presentation.packages.sprycn)(recoveredValue296)).spr_u2018_();
                           ((java.io.OutputStream)(recoveredValue294)).write((byte[])(recoveredValue297));
                           java.io.OutputStream recoveredValue298 = ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u2578__u21C6_();
                           com.spire.presentation.packages.sprzy recoveredValue299 = ((com.spire.presentation.packages.sprusm)(recoveredValue9)).spr_u25A8__u21A1_();
                           com.spire.presentation.packages.sprxgf recoveredValue300 = ((com.spire.presentation.packages.sprzy)(recoveredValue299)).spr_u201C_();
                           byte[] recoveredValue301 = ((com.spire.presentation.packages.sprxgf)(recoveredValue300)).spr_u2018_();
                           ((java.io.OutputStream)(recoveredValue298)).write((byte[])(recoveredValue301));
                           ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                           ((com.spire.presentation.packages.sprien)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                           return (java.io.OutputStream)(arg4);
                        }
                     }
                  }
               } else {
                  java.util.List recoveredValue302 = com.spire.presentation.packages.spreul.spr_u215D__u244A_((com.spire.presentation.packages.sprug)(arg3));
                  boolean recoveredValue303 = ((java.util.List)(recoveredValue254)).addAll((java.util.Collection)(recoveredValue302));
                  com.spire.presentation.packages.spridn recoveredValue304 = com.spire.presentation.packages.spreul.spr_u25D0__u21A0_((java.util.List)(recoveredValue254));
                  com.spire.presentation.packages.spridn recoveredValue305 = recoveredValue304;
                  int recoveredValue306 = ((com.spire.presentation.packages.spridn)(recoveredValue304)).spr_u2339_();
                  if (recoveredValue306 <= 0) {
                     if (arg2 == null) {
                        java.io.OutputStream recoveredValue307 = ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u2578__u21C6_();
                        com.spire.presentation.packages.sprzy recoveredValue308 = ((com.spire.presentation.packages.sprusm)(recoveredValue9)).spr_u25A8__u21A1_();
                        com.spire.presentation.packages.sprxgf recoveredValue309 = ((com.spire.presentation.packages.sprzy)(recoveredValue308)).spr_u201C_();
                        byte[] recoveredValue310 = ((com.spire.presentation.packages.sprxgf)(recoveredValue309)).spr_u2018_();
                        ((java.io.OutputStream)(recoveredValue307)).write((byte[])(recoveredValue310));
                        ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                        ((com.spire.presentation.packages.sprien)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                        return (java.io.OutputStream)(arg4);
                     } else {
                        java.util.List recoveredValue311 = com.spire.presentation.packages.spreul.spr_u2538__u246B_((com.spire.presentation.packages.sprug)(arg2));
                        com.spire.presentation.packages.spridn recoveredValue312 = com.spire.presentation.packages.spreul.spr_u25D0__u21A0_((java.util.List)(recoveredValue311));
                        com.spire.presentation.packages.spridn recoveredValue313 = recoveredValue312;
                        int recoveredValue314 = ((com.spire.presentation.packages.spridn)(recoveredValue312)).spr_u2339_();
                        if (recoveredValue314 <= 0) {
                           java.io.OutputStream recoveredValue315 = ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u2578__u21C6_();
                           com.spire.presentation.packages.sprzy recoveredValue316 = ((com.spire.presentation.packages.sprusm)(recoveredValue9)).spr_u25A8__u21A1_();
                           com.spire.presentation.packages.sprxgf recoveredValue317 = ((com.spire.presentation.packages.sprzy)(recoveredValue316)).spr_u201C_();
                           byte[] recoveredValue318 = ((com.spire.presentation.packages.sprxgf)(recoveredValue317)).spr_u2018_();
                           ((java.io.OutputStream)(recoveredValue315)).write((byte[])(recoveredValue318));
                           ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                           ((com.spire.presentation.packages.sprien)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                           return (java.io.OutputStream)(arg4);
                        } else {
                           java.io.OutputStream recoveredValue319 = ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u2578__u21C6_();
                           com.spire.presentation.packages.sprycn recoveredValue321 = new com.spire.presentation.packages.sprycn((boolean)(((0 & 1) != 0)), (int)(1), (com.spire.presentation.packages.sprco)(recoveredValue313));
                           byte[] recoveredValue322 = ((com.spire.presentation.packages.sprycn)(recoveredValue321)).spr_u2018_();
                           ((java.io.OutputStream)(recoveredValue319)).write((byte[])(recoveredValue322));
                           java.io.OutputStream recoveredValue323 = ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u2578__u21C6_();
                           com.spire.presentation.packages.sprzy recoveredValue324 = ((com.spire.presentation.packages.sprusm)(recoveredValue9)).spr_u25A8__u21A1_();
                           com.spire.presentation.packages.sprxgf recoveredValue325 = ((com.spire.presentation.packages.sprzy)(recoveredValue324)).spr_u201C_();
                           byte[] recoveredValue326 = ((com.spire.presentation.packages.sprxgf)(recoveredValue325)).spr_u2018_();
                           ((java.io.OutputStream)(recoveredValue323)).write((byte[])(recoveredValue326));
                           ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                           ((com.spire.presentation.packages.sprien)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                           return (java.io.OutputStream)(arg4);
                        }
                     }
                  } else {
                     java.io.OutputStream recoveredValue327 = ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u2578__u21C6_();
                     com.spire.presentation.packages.sprycn recoveredValue329 = new com.spire.presentation.packages.sprycn((boolean)(((0 & 1) != 0)), (int)(0), (com.spire.presentation.packages.sprco)(recoveredValue305));
                     byte[] recoveredValue330 = ((com.spire.presentation.packages.sprycn)(recoveredValue329)).spr_u2018_();
                     ((java.io.OutputStream)(recoveredValue327)).write((byte[])(recoveredValue330));
                     if (arg2 == null) {
                        java.io.OutputStream recoveredValue331 = ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u2578__u21C6_();
                        com.spire.presentation.packages.sprzy recoveredValue332 = ((com.spire.presentation.packages.sprusm)(recoveredValue9)).spr_u25A8__u21A1_();
                        com.spire.presentation.packages.sprxgf recoveredValue333 = ((com.spire.presentation.packages.sprzy)(recoveredValue332)).spr_u201C_();
                        byte[] recoveredValue334 = ((com.spire.presentation.packages.sprxgf)(recoveredValue333)).spr_u2018_();
                        ((java.io.OutputStream)(recoveredValue331)).write((byte[])(recoveredValue334));
                        ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                        ((com.spire.presentation.packages.sprien)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                        return (java.io.OutputStream)(arg4);
                     } else {
                        java.util.List recoveredValue335 = com.spire.presentation.packages.spreul.spr_u2538__u246B_((com.spire.presentation.packages.sprug)(arg2));
                        com.spire.presentation.packages.spridn recoveredValue336 = com.spire.presentation.packages.spreul.spr_u25D0__u21A0_((java.util.List)(recoveredValue335));
                        com.spire.presentation.packages.spridn recoveredValue337 = recoveredValue336;
                        int recoveredValue338 = ((com.spire.presentation.packages.spridn)(recoveredValue336)).spr_u2339_();
                        if (recoveredValue338 <= 0) {
                           java.io.OutputStream recoveredValue339 = ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u2578__u21C6_();
                           com.spire.presentation.packages.sprzy recoveredValue340 = ((com.spire.presentation.packages.sprusm)(recoveredValue9)).spr_u25A8__u21A1_();
                           com.spire.presentation.packages.sprxgf recoveredValue341 = ((com.spire.presentation.packages.sprzy)(recoveredValue340)).spr_u201C_();
                           byte[] recoveredValue342 = ((com.spire.presentation.packages.sprxgf)(recoveredValue341)).spr_u2018_();
                           ((java.io.OutputStream)(recoveredValue339)).write((byte[])(recoveredValue342));
                           ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                           ((com.spire.presentation.packages.sprien)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                           return (java.io.OutputStream)(arg4);
                        } else {
                           java.io.OutputStream recoveredValue343 = ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u2578__u21C6_();
                           com.spire.presentation.packages.sprycn recoveredValue345 = new com.spire.presentation.packages.sprycn((boolean)(((0 & 1) != 0)), (int)(1), (com.spire.presentation.packages.sprco)(recoveredValue337));
                           byte[] recoveredValue346 = ((com.spire.presentation.packages.sprycn)(recoveredValue345)).spr_u2018_();
                           ((java.io.OutputStream)(recoveredValue343)).write((byte[])(recoveredValue346));
                           java.io.OutputStream recoveredValue347 = ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u2578__u21C6_();
                           com.spire.presentation.packages.sprzy recoveredValue348 = ((com.spire.presentation.packages.sprusm)(recoveredValue9)).spr_u25A8__u21A1_();
                           com.spire.presentation.packages.sprxgf recoveredValue349 = ((com.spire.presentation.packages.sprzy)(recoveredValue348)).spr_u201C_();
                           byte[] recoveredValue350 = ((com.spire.presentation.packages.sprxgf)(recoveredValue349)).spr_u2018_();
                           ((java.io.OutputStream)(recoveredValue347)).write((byte[])(recoveredValue350));
                           ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                           ((com.spire.presentation.packages.sprien)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                           return (java.io.OutputStream)(arg4);
                        }
                     }
                  }
               }
            } else {
               java.util.List recoveredValue351 = com.spire.presentation.packages.spreul.spr_u25CD__u246B_((com.spire.presentation.packages.sprug)(arg1));
               boolean recoveredValue352 = ((java.util.List)(recoveredValue254)).addAll((java.util.Collection)(recoveredValue351));
               if (arg3 == null) {
                  com.spire.presentation.packages.spridn recoveredValue353 = com.spire.presentation.packages.spreul.spr_u25D0__u21A0_((java.util.List)(recoveredValue254));
                  com.spire.presentation.packages.spridn recoveredValue354 = recoveredValue353;
                  int recoveredValue355 = ((com.spire.presentation.packages.spridn)(recoveredValue353)).spr_u2339_();
                  if (recoveredValue355 <= 0) {
                     if (arg2 == null) {
                        java.io.OutputStream recoveredValue356 = ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u2578__u21C6_();
                        com.spire.presentation.packages.sprzy recoveredValue357 = ((com.spire.presentation.packages.sprusm)(recoveredValue9)).spr_u25A8__u21A1_();
                        com.spire.presentation.packages.sprxgf recoveredValue358 = ((com.spire.presentation.packages.sprzy)(recoveredValue357)).spr_u201C_();
                        byte[] recoveredValue359 = ((com.spire.presentation.packages.sprxgf)(recoveredValue358)).spr_u2018_();
                        ((java.io.OutputStream)(recoveredValue356)).write((byte[])(recoveredValue359));
                        ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                        ((com.spire.presentation.packages.sprien)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                        return (java.io.OutputStream)(arg4);
                     } else {
                        java.util.List recoveredValue360 = com.spire.presentation.packages.spreul.spr_u2538__u246B_((com.spire.presentation.packages.sprug)(arg2));
                        com.spire.presentation.packages.spridn recoveredValue361 = com.spire.presentation.packages.spreul.spr_u25D0__u21A0_((java.util.List)(recoveredValue360));
                        com.spire.presentation.packages.spridn recoveredValue362 = recoveredValue361;
                        int recoveredValue363 = ((com.spire.presentation.packages.spridn)(recoveredValue361)).spr_u2339_();
                        if (recoveredValue363 <= 0) {
                           java.io.OutputStream recoveredValue364 = ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u2578__u21C6_();
                           com.spire.presentation.packages.sprzy recoveredValue365 = ((com.spire.presentation.packages.sprusm)(recoveredValue9)).spr_u25A8__u21A1_();
                           com.spire.presentation.packages.sprxgf recoveredValue366 = ((com.spire.presentation.packages.sprzy)(recoveredValue365)).spr_u201C_();
                           byte[] recoveredValue367 = ((com.spire.presentation.packages.sprxgf)(recoveredValue366)).spr_u2018_();
                           ((java.io.OutputStream)(recoveredValue364)).write((byte[])(recoveredValue367));
                           ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                           ((com.spire.presentation.packages.sprien)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                           return (java.io.OutputStream)(arg4);
                        } else {
                           java.io.OutputStream recoveredValue368 = ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u2578__u21C6_();
                           com.spire.presentation.packages.sprycn recoveredValue370 = new com.spire.presentation.packages.sprycn((boolean)(((0 & 1) != 0)), (int)(1), (com.spire.presentation.packages.sprco)(recoveredValue362));
                           byte[] recoveredValue371 = ((com.spire.presentation.packages.sprycn)(recoveredValue370)).spr_u2018_();
                           ((java.io.OutputStream)(recoveredValue368)).write((byte[])(recoveredValue371));
                           java.io.OutputStream recoveredValue372 = ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u2578__u21C6_();
                           com.spire.presentation.packages.sprzy recoveredValue373 = ((com.spire.presentation.packages.sprusm)(recoveredValue9)).spr_u25A8__u21A1_();
                           com.spire.presentation.packages.sprxgf recoveredValue374 = ((com.spire.presentation.packages.sprzy)(recoveredValue373)).spr_u201C_();
                           byte[] recoveredValue375 = ((com.spire.presentation.packages.sprxgf)(recoveredValue374)).spr_u2018_();
                           ((java.io.OutputStream)(recoveredValue372)).write((byte[])(recoveredValue375));
                           ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                           ((com.spire.presentation.packages.sprien)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                           return (java.io.OutputStream)(arg4);
                        }
                     }
                  } else {
                     java.io.OutputStream recoveredValue376 = ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u2578__u21C6_();
                     com.spire.presentation.packages.sprycn recoveredValue378 = new com.spire.presentation.packages.sprycn((boolean)(((0 & 1) != 0)), (int)(0), (com.spire.presentation.packages.sprco)(recoveredValue354));
                     byte[] recoveredValue379 = ((com.spire.presentation.packages.sprycn)(recoveredValue378)).spr_u2018_();
                     ((java.io.OutputStream)(recoveredValue376)).write((byte[])(recoveredValue379));
                     if (arg2 == null) {
                        java.io.OutputStream recoveredValue380 = ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u2578__u21C6_();
                        com.spire.presentation.packages.sprzy recoveredValue381 = ((com.spire.presentation.packages.sprusm)(recoveredValue9)).spr_u25A8__u21A1_();
                        com.spire.presentation.packages.sprxgf recoveredValue382 = ((com.spire.presentation.packages.sprzy)(recoveredValue381)).spr_u201C_();
                        byte[] recoveredValue383 = ((com.spire.presentation.packages.sprxgf)(recoveredValue382)).spr_u2018_();
                        ((java.io.OutputStream)(recoveredValue380)).write((byte[])(recoveredValue383));
                        ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                        ((com.spire.presentation.packages.sprien)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                        return (java.io.OutputStream)(arg4);
                     } else {
                        java.util.List recoveredValue384 = com.spire.presentation.packages.spreul.spr_u2538__u246B_((com.spire.presentation.packages.sprug)(arg2));
                        com.spire.presentation.packages.spridn recoveredValue385 = com.spire.presentation.packages.spreul.spr_u25D0__u21A0_((java.util.List)(recoveredValue384));
                        com.spire.presentation.packages.spridn recoveredValue386 = recoveredValue385;
                        int recoveredValue387 = ((com.spire.presentation.packages.spridn)(recoveredValue385)).spr_u2339_();
                        if (recoveredValue387 <= 0) {
                           java.io.OutputStream recoveredValue388 = ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u2578__u21C6_();
                           com.spire.presentation.packages.sprzy recoveredValue389 = ((com.spire.presentation.packages.sprusm)(recoveredValue9)).spr_u25A8__u21A1_();
                           com.spire.presentation.packages.sprxgf recoveredValue390 = ((com.spire.presentation.packages.sprzy)(recoveredValue389)).spr_u201C_();
                           byte[] recoveredValue391 = ((com.spire.presentation.packages.sprxgf)(recoveredValue390)).spr_u2018_();
                           ((java.io.OutputStream)(recoveredValue388)).write((byte[])(recoveredValue391));
                           ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                           ((com.spire.presentation.packages.sprien)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                           return (java.io.OutputStream)(arg4);
                        } else {
                           java.io.OutputStream recoveredValue392 = ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u2578__u21C6_();
                           com.spire.presentation.packages.sprycn recoveredValue394 = new com.spire.presentation.packages.sprycn((boolean)(((0 & 1) != 0)), (int)(1), (com.spire.presentation.packages.sprco)(recoveredValue386));
                           byte[] recoveredValue395 = ((com.spire.presentation.packages.sprycn)(recoveredValue394)).spr_u2018_();
                           ((java.io.OutputStream)(recoveredValue392)).write((byte[])(recoveredValue395));
                           java.io.OutputStream recoveredValue396 = ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u2578__u21C6_();
                           com.spire.presentation.packages.sprzy recoveredValue397 = ((com.spire.presentation.packages.sprusm)(recoveredValue9)).spr_u25A8__u21A1_();
                           com.spire.presentation.packages.sprxgf recoveredValue398 = ((com.spire.presentation.packages.sprzy)(recoveredValue397)).spr_u201C_();
                           byte[] recoveredValue399 = ((com.spire.presentation.packages.sprxgf)(recoveredValue398)).spr_u2018_();
                           ((java.io.OutputStream)(recoveredValue396)).write((byte[])(recoveredValue399));
                           ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                           ((com.spire.presentation.packages.sprien)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                           return (java.io.OutputStream)(arg4);
                        }
                     }
                  }
               } else {
                  java.util.List recoveredValue400 = com.spire.presentation.packages.spreul.spr_u215D__u244A_((com.spire.presentation.packages.sprug)(arg3));
                  boolean recoveredValue401 = ((java.util.List)(recoveredValue254)).addAll((java.util.Collection)(recoveredValue400));
                  com.spire.presentation.packages.spridn recoveredValue402 = com.spire.presentation.packages.spreul.spr_u25D0__u21A0_((java.util.List)(recoveredValue254));
                  com.spire.presentation.packages.spridn recoveredValue403 = recoveredValue402;
                  int recoveredValue404 = ((com.spire.presentation.packages.spridn)(recoveredValue402)).spr_u2339_();
                  if (recoveredValue404 <= 0) {
                     if (arg2 == null) {
                        java.io.OutputStream recoveredValue405 = ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u2578__u21C6_();
                        com.spire.presentation.packages.sprzy recoveredValue406 = ((com.spire.presentation.packages.sprusm)(recoveredValue9)).spr_u25A8__u21A1_();
                        com.spire.presentation.packages.sprxgf recoveredValue407 = ((com.spire.presentation.packages.sprzy)(recoveredValue406)).spr_u201C_();
                        byte[] recoveredValue408 = ((com.spire.presentation.packages.sprxgf)(recoveredValue407)).spr_u2018_();
                        ((java.io.OutputStream)(recoveredValue405)).write((byte[])(recoveredValue408));
                        ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                        ((com.spire.presentation.packages.sprien)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                        return (java.io.OutputStream)(arg4);
                     } else {
                        java.util.List recoveredValue409 = com.spire.presentation.packages.spreul.spr_u2538__u246B_((com.spire.presentation.packages.sprug)(arg2));
                        com.spire.presentation.packages.spridn recoveredValue410 = com.spire.presentation.packages.spreul.spr_u25D0__u21A0_((java.util.List)(recoveredValue409));
                        com.spire.presentation.packages.spridn recoveredValue411 = recoveredValue410;
                        int recoveredValue412 = ((com.spire.presentation.packages.spridn)(recoveredValue410)).spr_u2339_();
                        if (recoveredValue412 <= 0) {
                           java.io.OutputStream recoveredValue413 = ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u2578__u21C6_();
                           com.spire.presentation.packages.sprzy recoveredValue414 = ((com.spire.presentation.packages.sprusm)(recoveredValue9)).spr_u25A8__u21A1_();
                           com.spire.presentation.packages.sprxgf recoveredValue415 = ((com.spire.presentation.packages.sprzy)(recoveredValue414)).spr_u201C_();
                           byte[] recoveredValue416 = ((com.spire.presentation.packages.sprxgf)(recoveredValue415)).spr_u2018_();
                           ((java.io.OutputStream)(recoveredValue413)).write((byte[])(recoveredValue416));
                           ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                           ((com.spire.presentation.packages.sprien)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                           return (java.io.OutputStream)(arg4);
                        } else {
                           java.io.OutputStream recoveredValue417 = ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u2578__u21C6_();
                           com.spire.presentation.packages.sprycn recoveredValue419 = new com.spire.presentation.packages.sprycn((boolean)(((0 & 1) != 0)), (int)(1), (com.spire.presentation.packages.sprco)(recoveredValue411));
                           byte[] recoveredValue420 = ((com.spire.presentation.packages.sprycn)(recoveredValue419)).spr_u2018_();
                           ((java.io.OutputStream)(recoveredValue417)).write((byte[])(recoveredValue420));
                           java.io.OutputStream recoveredValue421 = ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u2578__u21C6_();
                           com.spire.presentation.packages.sprzy recoveredValue422 = ((com.spire.presentation.packages.sprusm)(recoveredValue9)).spr_u25A8__u21A1_();
                           com.spire.presentation.packages.sprxgf recoveredValue423 = ((com.spire.presentation.packages.sprzy)(recoveredValue422)).spr_u201C_();
                           byte[] recoveredValue424 = ((com.spire.presentation.packages.sprxgf)(recoveredValue423)).spr_u2018_();
                           ((java.io.OutputStream)(recoveredValue421)).write((byte[])(recoveredValue424));
                           ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                           ((com.spire.presentation.packages.sprien)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                           return (java.io.OutputStream)(arg4);
                        }
                     }
                  } else {
                     java.io.OutputStream recoveredValue425 = ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u2578__u21C6_();
                     com.spire.presentation.packages.sprycn recoveredValue427 = new com.spire.presentation.packages.sprycn((boolean)(((0 & 1) != 0)), (int)(0), (com.spire.presentation.packages.sprco)(recoveredValue403));
                     byte[] recoveredValue428 = ((com.spire.presentation.packages.sprycn)(recoveredValue427)).spr_u2018_();
                     ((java.io.OutputStream)(recoveredValue425)).write((byte[])(recoveredValue428));
                     if (arg2 == null) {
                        java.io.OutputStream recoveredValue429 = ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u2578__u21C6_();
                        com.spire.presentation.packages.sprzy recoveredValue430 = ((com.spire.presentation.packages.sprusm)(recoveredValue9)).spr_u25A8__u21A1_();
                        com.spire.presentation.packages.sprxgf recoveredValue431 = ((com.spire.presentation.packages.sprzy)(recoveredValue430)).spr_u201C_();
                        byte[] recoveredValue432 = ((com.spire.presentation.packages.sprxgf)(recoveredValue431)).spr_u2018_();
                        ((java.io.OutputStream)(recoveredValue429)).write((byte[])(recoveredValue432));
                        ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                        ((com.spire.presentation.packages.sprien)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                        return (java.io.OutputStream)(arg4);
                     } else {
                        java.util.List recoveredValue433 = com.spire.presentation.packages.spreul.spr_u2538__u246B_((com.spire.presentation.packages.sprug)(arg2));
                        com.spire.presentation.packages.spridn recoveredValue434 = com.spire.presentation.packages.spreul.spr_u25D0__u21A0_((java.util.List)(recoveredValue433));
                        com.spire.presentation.packages.spridn recoveredValue435 = recoveredValue434;
                        int recoveredValue436 = ((com.spire.presentation.packages.spridn)(recoveredValue434)).spr_u2339_();
                        if (recoveredValue436 <= 0) {
                           java.io.OutputStream recoveredValue437 = ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u2578__u21C6_();
                           com.spire.presentation.packages.sprzy recoveredValue438 = ((com.spire.presentation.packages.sprusm)(recoveredValue9)).spr_u25A8__u21A1_();
                           com.spire.presentation.packages.sprxgf recoveredValue439 = ((com.spire.presentation.packages.sprzy)(recoveredValue438)).spr_u201C_();
                           byte[] recoveredValue440 = ((com.spire.presentation.packages.sprxgf)(recoveredValue439)).spr_u2018_();
                           ((java.io.OutputStream)(recoveredValue437)).write((byte[])(recoveredValue440));
                           ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                           ((com.spire.presentation.packages.sprien)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                           return (java.io.OutputStream)(arg4);
                        } else {
                           java.io.OutputStream recoveredValue441 = ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u2578__u21C6_();
                           com.spire.presentation.packages.sprycn recoveredValue443 = new com.spire.presentation.packages.sprycn((boolean)(((0 & 1) != 0)), (int)(1), (com.spire.presentation.packages.sprco)(recoveredValue435));
                           byte[] recoveredValue444 = ((com.spire.presentation.packages.sprycn)(recoveredValue443)).spr_u2018_();
                           ((java.io.OutputStream)(recoveredValue441)).write((byte[])(recoveredValue444));
                           java.io.OutputStream recoveredValue445 = ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u2578__u21C6_();
                           com.spire.presentation.packages.sprzy recoveredValue446 = ((com.spire.presentation.packages.sprusm)(recoveredValue9)).spr_u25A8__u21A1_();
                           com.spire.presentation.packages.sprxgf recoveredValue447 = ((com.spire.presentation.packages.sprzy)(recoveredValue446)).spr_u201C_();
                           byte[] recoveredValue448 = ((com.spire.presentation.packages.sprxgf)(recoveredValue447)).spr_u2018_();
                           ((java.io.OutputStream)(recoveredValue445)).write((byte[])(recoveredValue448));
                           ((com.spire.presentation.packages.sprien)(recoveredValue17)).spr_u222C__uFEFF__u2014_();
                           ((com.spire.presentation.packages.sprien)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
                           return (java.io.OutputStream)(arg4);
                        }
                     }
                  }
               }
            }
         }
      }
   }


   public sprmul spr_u25A8__u21A1_/* $VF was: spr▨↡ */() throws sprlyl {
      if (this.spr_u2026_ == null) {
         this.spr_u2520__u21A0_/* $VF was: spr┠↠ */();
         ArrayList arraylist = new ArrayList();
         HashMap hashmap = new HashMap();

         Iterator iterator;
         for (Iterator iterator1 = iterator = this.spr_u00A9_.keySet().iterator(); iterator1.hasNext(); iterator1 = iterator) {
            Object object = iterator.next();
            hashmap.put(object, ((sprjj)this.spr_u00A9_.get(object)).spr_u2525_/* $VF was: spr┥ */());
         }

         try {
            sprzy sprzy = this.spr_u201D_.spr_u25A8__u21A1_/* $VF was: spr▨↡ */();

            sprco sprco;
            while ((sprco = sprzy.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */()) != null) {
               sprium sprium = com.spire.presentation.packages.sprium.spr_u2531__u201C_/* $VF was: spr┱“ */(sprco.spr_u201C_/* $VF was: spr“ */());
               byte[] abyte = (byte[])hashmap.get(sprium.spr_u2555__u2013_/* $VF was: spr╕– */().spr_u250F_/* $VF was: spr┏ */());
               arraylist.add(new sprrpl(sprium, this.spr_u201C_, null, abyte));
            }
         } catch (IOException ioexception) {
            throw new sprlyl(
               new StringBuilder().insert(0, spryth.spr_u2156__u201C_/* $VF was: spr⅖“ */("xs1yi\u007ftleu~r+<")).append(ioexception.getMessage()).toString(), ioexception
            );
         }

         this.spr_u2026_ = new sprmul(arraylist);
      }

      return this.spr_u2026_;
   }

   public sprlvl(sprlj sprlj, sprhql sprhql, byte[] abyte) throws sprlyl {
      this(sprlj, sprhql, new ByteArrayInputStream(abyte));
   }

   public sprug spr_u00AC__u246B_/* $VF was: spr¬⑫ */(sprlem sprlem) throws sprlyl {
      this.spr_u2520__u21A0_/* $VF was: spr┠↠ */();
      return spr_u00AE_.spr_u258B__u244A_/* $VF was: spr▋⑊ */(sprlem, this.spr_u2031_);
   }

   public sprlvl(sprlj sprlj, InputStream inputstream) throws sprlyl {
      this(sprlj, null, inputstream);
   }

   public sprug spr_u233B__u2021_/* $VF was: spr⌻‡ */() throws sprlyl {
      this.spr_u2520__u21A0_/* $VF was: spr┠↠ */();
      return spr_u00AE_.spr_u25A9__u246B_/* $VF was: spr▩⑫ */(this.spr_u2020_);
   }

   private void spr_u2520__u21A0_() throws sprlyl {
      if (!this.spr_u203C_) {
         this.spr_u203C_ = true;

         try {
            this.spr_u2020_ = spr_u3020__u244A_(this.spr_u201D_.spr_u233B__u2021_());
            this.spr_u2031_ = spr_u3020__u244A_(this.spr_u201D_.spr_u2521__u21C7_());
         } catch (IOException var2) {
            throw new sprlyl(spryth.spr_u2156__u201C_("lcssptq1lpnbu\u007f{1\u007ftne3rn}<byeo"), var2);
         }
      }
   }

   private static /* synthetic */ spridn spr_u3020__u244A_(sprzy arg0) {
        if (arg0 == null) {
            return null;
        }
        return spridn.spr_u2531__u201C_((Object)arg0.spr_u201C_());
    }

   private static /* synthetic */ void spr_u233C__u246B_(sprjvm arg0, OutputStream arg1) throws IOException {
        sprme sprme2 = (sprme)arg0.spr_u2591__u222B_(4);
        if (sprme2 != null) {
            sprlvl.spr_u2157__u246B_(sprme2, arg1);
        }
    }

   private static /* synthetic */ void spr_u201D__u246B_(sprcbn arg0, sprzy arg1, int arg2) throws IOException {
        spridn spridn2 = sprlvl.spr_u3020__u244A_(arg1);
        if (spridn2 != null) {
            if (arg1 instanceof sprccn) {
                arg0.spr_u2578__u21C6_().write(new sprkdn(false, arg2, (sprco)spridn2).spr_u2018_());
                return;
            }
            arg0.spr_u2578__u21C6_().write(new sprycn(false, arg2, (sprco)spridn2).spr_u2018_());
        }
    }

   private static void spr_u2157__u246B_(com.spire.presentation.packages.sprme arg0, java.io.OutputStream arg1) throws java.io.IOException {
      java.io.OutputStream recoveredValue0 = com.spire.presentation.packages.spreul.spr_u251F__u21A0_((java.io.OutputStream)(arg1), (int)(0), (boolean)(true), (int)(0));
      java.io.OutputStream recoveredValue1 = recoveredValue0;
      java.io.InputStream recoveredValue2 = ((com.spire.presentation.packages.sprme)(arg0)).spr_u2578__uFEFF__u2014_();
      com.spire.presentation.packages.sprkqe.spr_u2502__u201D_((java.io.InputStream)(recoveredValue2), (java.io.OutputStream)(recoveredValue1));
      ((java.io.OutputStream)(recoveredValue1)).close();
      return;
   }
}
