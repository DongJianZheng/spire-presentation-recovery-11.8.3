package com.spire.presentation.packages;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.SecureRandom;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;

public class sprerc extends sprlwc {
   public void spr_u2546__uFE3B_/* $VF was: spr╆︻ */(sprquc sprquc, byte[] abyte) throws IOException {
      if (!sprquc.spr_u2021_) {
         throw new spryad((short)10);
      }

      ByteArrayInputStream bytearrayinputstream = new ByteArrayInputStream(abyte);
      sprquc.spr_u2018_ = sprvyc.spr_u2592__uFE34_/* $VF was: spr▒︴ */(bytearrayinputstream);
      sprkxc.spr_uFE3B__uFE34_/* $VF was: spr︻︴ */(bytearrayinputstream);
   }

   public void spr_u2508__uFE34_/* $VF was: spr┈︴ */(sprquc sprquc, sprpxc sprpxc) throws IOException {
      sprdtc sprdtc = sprquc.spr_u2122_;
      sprpxc sprpxcx = sprquc.spr_u2122_.spr_u252D_/* $VF was: spr┭ */();
      if (null == sprpxcx) {
         sprdtc.spr_u2520__u2023_/* $VF was: spr┠‣ */(sprpxc);
         sprquc.spr_u2019_.spr_u232B__uFEFF__u2014_/* $VF was: spr⌫﻿— */(sprpxc);
      } else {
         if (!sprpxcx.spr_u2595__uFE34_/* $VF was: spr▕︴ */(sprpxc)) {
            throw new spryad((short)47);
         }
      }
   }

   public void spr_u3181__uFE34_(sprquc sprquc, byte[] abyte) throws IOException {
      Vector vector = sprkxc.spr_u2526__u2023_/* $VF was: spr┦‣ */(new ByteArrayInputStream(abyte));
      sprquc.spr_u2019_.spr_u2557__uFEFF__u2014_/* $VF was: spr╗﻿— */(vector);
   }

   public void spr_u251A__uFE3B_/* $VF was: spr┚︻ */(sprquc sprquc, byte[] abyte) throws IOException {
      ByteArrayInputStream bytearrayinputstream = new ByteArrayInputStream(abyte);
      sprbuc sprbuc = com.spire.presentation.packages.sprbuc.spr_u2592__uFE34_/* $VF was: spr▒︴ */(bytearrayinputstream);
      sprkxc.spr_uFE3B__uFE34_/* $VF was: spr︻︴ */(bytearrayinputstream);
      sprquc.spr_u2019_.spr_u2154_/* $VF was: spr⅔ */(sprbuc);
   }

   public sprbbd spr_u233E__uFE34_/* $VF was: spr⌾︴ */(sprquc sprquc, byte[] abyte) throws IOException {
      ByteArrayInputStream bytearrayinputstream = new ByteArrayInputStream(abyte);
      sprbbd sprbbd = com.spire.presentation.packages.sprbbd.spr_u2592__uFE34_/* $VF was: spr▒︴ */(bytearrayinputstream);
      sprkxc.spr_uFE3B__uFE34_/* $VF was: spr︻︴ */(bytearrayinputstream);
      sprquc.spr_u00A9_.spr_u2591_/* $VF was: spr░ */(sprbbd);
      sprquc.spr_u2026_ = sprquc.spr_u2019_.spr_u201D__uFEFF__u2014_/* $VF was: spr”﻿— */();
      sprquc.spr_u2026_.spr_u25A9_/* $VF was: spr▩ */(sprbbd);
      return sprbbd;
   }

   public void spr_u251C__uFE34_/* $VF was: spr├︴ */(sprquc sprquc, byte[] abyte) throws IOException {
      sprgbd sprgbd = sprquc.spr_u2122_.spr_u21C7__uFEFF__u2014_/* $VF was: spr⇇﻿— */();
      ByteArrayInputStream bytearrayinputstream;
      sprpxc sprpxc = sprzsc.spr_u2030__uFE34_/* $VF was: spr‰︴ */(bytearrayinputstream = new ByteArrayInputStream(abyte));
      this.spr_u2508__uFE34_/* $VF was: spr┈︴ */(sprquc, sprpxc);
      sprgbd.spr_u00AE_ = sprzsc.spr_u2511__u2023_/* $VF was: spr┑‣ */(32, bytearrayinputstream);
      sprquc.spr_u2031_ = sprzsc.spr_u25A5__u2022_/* $VF was: spr▥• */(bytearrayinputstream);
      if (sprquc.spr_u2031_.length > 32) {
         throw new spryad((short)47);
      }

      sprquc.spr_u2019_.spr_u25D0__uFEFF__u2014_/* $VF was: spr◐﻿— */(sprquc.spr_u2031_);
      sprquc.spr_u00AC_ = sprzsc.spr_u2339__uFE34_/* $VF was: spr⌹︴ */(bytearrayinputstream);
      if (sprzra.spr_u2514__u2021_/* $VF was: spr└‡ */(sprquc.spr_u203B_, sprquc.spr_u00AC_)
         && sprquc.spr_u00AC_ != 0
         && sprquc.spr_u00AC_ != 255
         && sprzsc.spr_u25A2__u2023_/* $VF was: spr▢‣ */(sprquc.spr_u00AC_, sprpxc)) {
         spr_u2526__uFE34_/* $VF was: spr┦︴ */(sprquc.spr_u00AC_, (short)47);
         sprquc.spr_u2019_.spr_u2536__uFEFF__u2014_/* $VF was: spr┶﻿— */(sprquc.spr_u00AC_);
         sprquc.spr_u201C_ = sprzsc.spr_u2327__u2023_/* $VF was: spr⌧‣ */(bytearrayinputstream);
         if (!sprzra.spr_u251D__u201D_/* $VF was: spr┝” */(sprquc.spr_u00AE_, sprquc.spr_u201C_)) {
            throw new spryad((short)47);
         }

         sprquc.spr_u2019_.spr_u2022__uFEFF__u2014_/* $VF was: spr•﻿— */(sprquc.spr_u201C_);
         Hashtable hashtable;
         if ((hashtable = sprkxc.spr_u2031__uFE34_/* $VF was: spr‱︴ */(bytearrayinputstream)) != null) {
            Enumeration enumeration = hashtable.keys();

            while (enumeration.hasMoreElements()) {
               Integer integer;
               if (!(integer = (Integer)enumeration.nextElement()).equals(sprkxc.spr_u00A9_) && null == sprzsc.spr_u2120__u2022_/* $VF was: spr℠• */(sprquc.spr_u00B6_, integer)) {
                  throw new spryad((short)110);
               }
            }

            byte[] abyte1;
            if ((abyte1 = (byte[])hashtable.get(sprkxc.spr_u00A9_)) != null) {
               sprquc.spr_uFEFF__u2014_ = true;
               if (!sprzra.spr_u233C__u2021_/* $VF was: spr⌼‡ */(abyte1, sprkxc.spr_u2554__u2023_/* $VF was: spr╔‣ */(sprzsc.spr_u2026_))) {
                  throw new spryad((short)40);
               }
            }

            boolean flag;
            if ((flag = sprbcd.spr_u3181__u2023_/* $VF was: sprㆁ‣ */(hashtable)) && !sprzsc.spr_u2540__u2023_/* $VF was: spr╀‣ */(sprquc.spr_u00AC_)) {
               throw new spryad((short)47);
            }

            sprgbd.spr_u2026_ = flag;
            sprquc.spr_u201D_ = spr_u2544__uFE3B_/* $VF was: spr╄︻ */(sprquc.spr_u00B6_, hashtable, (short)47);
            sprgbd.spr_u2020_ = sprbcd.spr_u2021__uFE34_/* $VF was: spr‡︴ */(hashtable);
            sprquc.spr_u2021_ = sprzsc.spr_u2026__uFE34_/* $VF was: spr…︴ */(hashtable, sprbcd.spr_u2020_, (short)47);
            sprquc.spr_uFE3B_ = sprzsc.spr_u2026__uFE34_/* $VF was: spr…︴ */(hashtable, sprkxc.spr_u2339_, (short)47);
         }

         sprquc.spr_u2019_.spr_u25A2_/* $VF was: spr▢ */(sprquc.spr_uFEFF__u2014_);
         if (sprquc.spr_u00B6_ != null) {
            sprquc.spr_u2019_.spr_u203B__uFEFF__u2014_/* $VF was: spr※﻿— */(hashtable);
         }
      } else {
         throw new spryad((short)47);
      }
   }

   public void spr_u258A__uFE34_/* $VF was: spr▊︴ */(sprquc sprquc, byte[] abyte) throws IOException {
      if (sprquc.spr_u2026_ == null) {
         throw new spryad((short)40);
      }

      ByteArrayInputStream bytearrayinputstream;
      ByteArrayInputStream bytearrayinputstream1 = bytearrayinputstream = new ByteArrayInputStream(abyte);
      sprquc.spr_u2020_ = sprfrc.spr_u232B__uFE34_/* $VF was: spr⌫︴ */(sprquc.spr_u2122_, bytearrayinputstream);
      sprkxc.spr_uFE3B__uFE34_/* $VF was: spr︻︴ */(bytearrayinputstream1);
      sprquc.spr_u00A9_.spr_u246B__uFEFF__u2014_/* $VF was: spr⑫﻿— */(sprquc.spr_u2020_);
   }

   public byte[] spr_u25D1__uFE34_/* $VF was: spr◑︴ */(sprquc sprquc, sprpbd sprpbd) throws IOException {
      ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
      sprpbd.spr_u251C__u2023_/* $VF was: spr├‣ */(bytearrayoutputstream);
      return bytearrayoutputstream.toByteArray();
   }

   public sprerc(SecureRandom securerandom) {
      super(securerandom);
   }

   public byte[] spr_u2121__uFE34_/* $VF was: spr℡︴ */(sprquc sprquc, byte[] abyte) throws IOException {
      ByteArrayInputStream bytearrayinputstream = new ByteArrayInputStream(abyte);
      sprpxc sprpxc = sprzsc.spr_u2030__uFE34_/* $VF was: spr‰︴ */(bytearrayinputstream);
      byte[] abyte1 = sprzsc.spr_u25A5__u2022_/* $VF was: spr▥• */(bytearrayinputstream);
      sprkxc.spr_uFE3B__uFE34_/* $VF was: spr︻︴ */(bytearrayinputstream);
      if (!sprpxc.spr_u2514__uFE3B_/* $VF was: spr└︻ */(sprquc.spr_u2122_.spr_u2593_/* $VF was: spr▓ */())) {
         throw new spryad((short)47);
      } else if (!sprpxc.spr_u201D_.spr_u2514__uFE3B_/* $VF was: spr└︻ */(sprpxc) && abyte1.length > 32) {
         throw new spryad((short)47);
      } else {
         return abyte1;
      }
   }

   public static byte[] spr_u2506__uFE34_/* $VF was: spr┆︴ */(byte[] abyte, byte[] abyte1) throws IOException {
      byte b0 = 34;
      short short1 = sprzsc.spr_u224C__u2023_/* $VF was: spr≌‣ */(abyte, b0);
      int i;
      int j = (i = b0 + 1 + short1) + 1;
      byte[] abyte3 = new byte[abyte.length + abyte1.length];
      boolean flag = true;
      byte[] abyte2 = abyte3;
      System.arraycopy(abyte, 0, abyte2, 0, i);
      sprzsc.spr_u2018__uFE34_/* $VF was: spr‘︴ */(abyte1.length);
      sprzsc.spr_u2509__u2023_/* $VF was: spr┉‣ */(abyte1.length, abyte2, i);
      System.arraycopy(abyte1, 0, abyte2, j, abyte1.length);
      System.arraycopy(abyte, j, abyte2, j + abyte1.length, abyte.length - j);
      return abyte2;
   }

   public byte[] spr_u322C__u20DD__uFE34_/* $VF was: spr㈬⃝︴ */(sprquc sprquc, sprek sprek) throws IOException {
      ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
      sprpxc sprpxc;
      if (!(sprpxc = sprek.spr_u2593_/* $VF was: spr▓ */()).spr_u322D__u20DF__uFE34_/* $VF was: spr㈭⃟︴ */()) {
         throw new spryad((short)80);
      }

      sprquc.spr_u2122_.spr_u2536__u2023_/* $VF was: spr┶‣ */(sprpxc);
      sprzsc.spr_u322C__u20DD__u2022_/* $VF was: spr㈬⃝• */(sprpxc, bytearrayoutputstream);
      bytearrayoutputstream.write(sprquc.spr_u2122_.spr_u21C7__uFEFF__u2014_/* $VF was: spr⇇﻿— */().spr_u257A__uFE34_/* $VF was: spr╺︴ */());
      byte[] abyte = sprzsc.spr_u2026_;
      if (sprquc.spr_u00A7_ != null && ((abyte = sprquc.spr_u00A7_.spr_u2585__uFEFF__u2014_/* $VF was: spr▅﻿— */()) == null || abyte.length > 32)) {
         abyte = sprzsc.spr_u2026_;
      }

      sprzsc.spr_u2243__uFE34_/* $VF was: spr≃︴ */(abyte, bytearrayoutputstream);
      sprzsc.spr_u2243__uFE34_/* $VF was: spr≃︴ */(sprzsc.spr_u2026_, bytearrayoutputstream);
      sprquc.spr_u203B_ = sprek.spr_u257F_/* $VF was: spr╿ */();
      sprquc.spr_u00B6_ = sprek.spr_u2538_/* $VF was: spr┸ */();
      byte[] abyte1 = sprzsc.spr_u2120__u2022_/* $VF was: spr℠• */(sprquc.spr_u00B6_, sprkxc.spr_u00A9_);
      boolean flag = null == abyte1;
      boolean flag1 = !sprzra.spr_u2514__u2021_/* $VF was: spr└‡ */(sprquc.spr_u203B_, 255);
      if (flag && flag1) {
         sprquc.spr_u203B_ = sprzra.spr_u2019__u2021_/* $VF was: spr’‡ */(sprquc.spr_u203B_, 255);
      }

      sprzsc.spr_uFE34__u2023_/* $VF was: spr︴‣ */(sprquc.spr_u203B_, bytearrayoutputstream);
      short[] ashort = new short[1];
      boolean flag2 = true;
      ashort[0] = 0;
      sprquc.spr_u00AE_ = ashort;
      sprzsc.spr_u222B__uFE34_/* $VF was: spr∫︴ */(sprquc.spr_u00AE_, bytearrayoutputstream);
      if (sprquc.spr_u00B6_ != null) {
         sprkxc.spr_u258D__u2023_/* $VF was: spr▍‣ */(bytearrayoutputstream, sprquc.spr_u00B6_);
      }

      return bytearrayoutputstream.toByteArray();
   }

   public sprmxc spr_u251E__uFE34_/* $VF was: spr┞︴ */(sprek sprek, sprgc sprgc) throws IOException {
      if (sprek == null) {
         throw new IllegalArgumentException(sprqje.spr_u2156__u201C_/* $VF was: spr⅖“ */(":rqxx\u007fi6=r|\u007fs~i1\u007ft=\u007fh}q"));
      }

      if (sprgc == null) {
         throw new IllegalArgumentException(
            sprppr.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "@\u0003\u0015\u0016\t\u0004\u0017\u0018\u0015\u0003@W\u0004\u0016\t\u0019\b\u0003G\u0015\u0002W\t\u0002\u000b\u001b"
            )
         );
      }

      sprgbd sprgbdx;
      sprgbd sprgbdx__local227_14 = sprgbdx = new sprgbd();
      sprgbdx__local227_14.spr_u203C_ = 1;
      sprquc sprqucx;
      sprquc sprqucx__local230_14 = sprqucx = new sprquc();
      sprek sprekx = sprqucx__local230_14.spr_u2019_ = sprek;
      sprqucx__local230_14.spr_u2122_ = new sprdtc(this.spr_u2031_, sprgbdx__local227_14);
      sprgbdx__local227_14.spr_u00A9_ = sprkxc.spr_u2022__uFE34_/* $VF was: spr•︴ */(sprekx.spr_u2586_/* $VF was: spr▆ */(), sprqucx__local230_14.spr_u2122_.spr_u2580_/* $VF was: spr▀ */());
      sprek.spr_u2551__uFEFF__u2014_/* $VF was: spr║﻿— */(sprqucx__local230_14.spr_u2122_);
      spresc spresc = new spresc(sprgc, sprqucx__local230_14.spr_u2122_, sprek, (short)22);
      sprzc sprzc;
      spruuc spruuc;
      if ((sprzc = sprqucx__local230_14.spr_u2019_.spr_u2523__uFEFF__u2014_/* $VF was: spr┣﻿— */()) != null && (spruuc = sprzc.spr_u2592__uFEFF__u2014_/* $VF was: spr▒﻿— */()) != null) {
         sprqucx__local230_14.spr_u00A7_ = sprzc;
         sprqucx__local230_14.spr_u2022_ = spruuc;
      }

      try {
         return this.spr_u215F__uFE34_/* $VF was: spr⅟︴ */(sprqucx__local230_14, spresc);
      } catch (spryad spryad) {
         spresc.spr_u3028__uFE34_(spryad.spr_u253D__u2023_/* $VF was: spr┽‣ */());
         throw spryad;
      } catch (IOException ioexception) {
         spresc.spr_u3028__uFE34_((short)80);
         throw ioexception;
      } catch (RuntimeException runtimeexception) {
         spresc.spr_u3028__uFE34_((short)80);
         throw new spryad((short)80);
      }
   }

   public com.spire.presentation.packages.sprmxc spr_u215F__uFE34_(com.spire.presentation.packages.sprquc arg0, com.spire.presentation.packages.spresc arg1) throws java.io.IOException {
      com.spire.presentation.packages.sprdtc recoveredValue0 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2122_;
      com.spire.presentation.packages.sprgbd recoveredValue1 = ((com.spire.presentation.packages.sprdtc)(recoveredValue0)).spr_u21C7__uFEFF__u2014_();
      com.spire.presentation.packages.sprgbd recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.spryrc recoveredValue5 = new com.spire.presentation.packages.spryrc((com.spire.presentation.packages.sprsc)((((com.spire.presentation.packages.sprquc)(arg0)).spr_u2122_)), (com.spire.presentation.packages.spresc)(arg1));
      com.spire.presentation.packages.spryrc recoveredValue6 = recoveredValue5;
      com.spire.presentation.packages.sprek recoveredValue7 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2019_;
      byte[] recoveredValue8 = ((com.spire.presentation.packages.sprerc)(this)).spr_u322C__u20DD__uFE34_((com.spire.presentation.packages.sprquc)(arg0), (com.spire.presentation.packages.sprek)(recoveredValue7));
      byte[] recoveredValue9 = recoveredValue8;
      ((com.spire.presentation.packages.spryrc)(recoveredValue6)).spr_u2013__uFE3B_((short)((short)(1)), (byte[])(recoveredValue9));
      com.spire.presentation.packages.sprcvc recoveredValue10 = ((com.spire.presentation.packages.spryrc)(recoveredValue6)).spr_u3020__uFE34_();
      com.spire.presentation.packages.sprcvc recoveredValue11 = recoveredValue10;
      com.spire.presentation.packages.sprcvc recoveredValue12 = (com.spire.presentation.packages.sprcvc)(recoveredValue11);
      com.spire.presentation.packages.sprcvc recoveredValue13 = (com.spire.presentation.packages.sprcvc)(recoveredValue10);
      looprecoveredValue14: while (true) {
         short recoveredValue15 = ((com.spire.presentation.packages.sprcvc)(recoveredValue13)).spr_u2583_();
         if (recoveredValue15 != 3) {
            short recoveredValue16 = ((com.spire.presentation.packages.sprcvc)(recoveredValue12)).spr_u2583_();
            if (recoveredValue16 != 2) {
               com.spire.presentation.packages.spryad recoveredValue18 = new com.spire.presentation.packages.spryad((short)((short)(10)));
               throw recoveredValue18;
            } else {
               com.spire.presentation.packages.sprpxc recoveredValue19 = ((com.spire.presentation.packages.spresc)(arg1)).spr_u2516__uFE34_();
               ((com.spire.presentation.packages.sprerc)(this)).spr_u2508__uFE34_((com.spire.presentation.packages.sprquc)(arg0), (com.spire.presentation.packages.sprpxc)(recoveredValue19));
               byte[] recoveredValue20 = ((com.spire.presentation.packages.sprcvc)(recoveredValue12)).spr_u224B__uFE3B_();
               ((com.spire.presentation.packages.sprerc)(this)).spr_u251C__uFE34_((com.spire.presentation.packages.sprquc)(arg0), (byte[])(recoveredValue20));
               short recoveredValue21 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u201D_;
               joinrecoveredValue22: {
         if (recoveredValue21 < 0) {
                  
                  break joinrecoveredValue22;
               } else {
                  short recoveredValue24 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u201D_;
                  int recoveredValue25 = (8 + recoveredValue24);
                  int recoveredValue26 = (1 << recoveredValue25);
                  int recoveredValue27 = recoveredValue26;
                  ((com.spire.presentation.packages.spresc)(arg1)).spr_u2018__uFE3B_((int)(recoveredValue27));
                  
                  break joinrecoveredValue22;
               }
               }
               int recoveredValue29 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u00AC_;
               ((com.spire.presentation.packages.sprgbd)(recoveredValue2)).spr_u2031_ = recoveredValue29;
               short recoveredValue30 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u201C_;
               ((com.spire.presentation.packages.sprgbd)(recoveredValue2)).spr_u201C_ = recoveredValue30;
               com.spire.presentation.packages.sprdtc recoveredValue31 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2122_;
               int recoveredValue32 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u00AC_;
               int recoveredValue33 = com.spire.presentation.packages.sprkxc.spr_u203B__uFE34_((com.spire.presentation.packages.sprsc)(recoveredValue31), (int)(recoveredValue32));
               ((com.spire.presentation.packages.sprgbd)(recoveredValue2)).spr_u2018_ = recoveredValue33;
               ((com.spire.presentation.packages.sprgbd)(recoveredValue2)).spr_u201D_ = 12;
               ((com.spire.presentation.packages.spryrc)(recoveredValue6)).spr_u25A0__uFE34_();
               byte[] recoveredValue34 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2031_;
               int recoveredValue35 = recoveredValue34.length;
               int recoveredValue46;
               joinrecoveredValue36: {
         if (recoveredValue35 <= 0) {
                  recoveredValue46 = (int)(0);
                  break joinrecoveredValue36;
               } else {
                  com.spire.presentation.packages.sprzc recoveredValue38 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u00A7_;
                  if (recoveredValue38 == null) {
                     recoveredValue46 = (int)(0);
                     break joinrecoveredValue36;
                  } else {
                     byte[] recoveredValue40 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2031_;
                     com.spire.presentation.packages.sprzc recoveredValue41 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u00A7_;
                     byte[] recoveredValue42 = ((com.spire.presentation.packages.sprzc)(recoveredValue41)).spr_u2585__uFEFF__u2014_();
                     boolean recoveredValue43 = com.spire.presentation.packages.sprzra.spr_u2520__u201D_((byte[])(recoveredValue40), (byte[])(recoveredValue42));
                     if ((recoveredValue43 ? 1 : 0) == 0) {
                        recoveredValue46 = (int)(0);
                        break joinrecoveredValue36;
                     } else {
                        recoveredValue46 = (int)(1);
                        break joinrecoveredValue36;
                     }
                  }
               }
               }
               int recoveredValue47 = recoveredValue46;
               if (!(recoveredValue47 == 0)) {
                  int recoveredValue48 = ((com.spire.presentation.packages.sprgbd)(recoveredValue2)).spr_u2579__uFE34_();
                  com.spire.presentation.packages.spruuc recoveredValue49 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2022_;
                  int recoveredValue50 = ((com.spire.presentation.packages.spruuc)(recoveredValue49)).spr_u2579__uFE34_();
                  if (recoveredValue48 != recoveredValue50) {
                     com.spire.presentation.packages.spryad recoveredValue52 = new com.spire.presentation.packages.spryad((short)((short)(47)));
                     throw recoveredValue52;
                  } else {
                     short recoveredValue53 = ((com.spire.presentation.packages.sprgbd)(recoveredValue2)).spr_u25A6__uFE34_();
                     com.spire.presentation.packages.spruuc recoveredValue54 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2022_;
                     short recoveredValue55 = ((com.spire.presentation.packages.spruuc)(recoveredValue54)).spr_u25A6__uFE34_();
                     if (!(recoveredValue53 == recoveredValue55)) {
                        com.spire.presentation.packages.spryad recoveredValue57 = new com.spire.presentation.packages.spryad((short)((short)(47)));
                        throw recoveredValue57;
                     }
                     com.spire.presentation.packages.spruuc recoveredValue58 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2022_;
                     byte[] recoveredValue59 = ((com.spire.presentation.packages.spruuc)(recoveredValue58)).spr_u215E__uFE34_();
                     byte[] recoveredValue60 = com.spire.presentation.packages.sprzra.spr_u2592__u201D_((byte[])(recoveredValue59));
                     ((com.spire.presentation.packages.sprgbd)(recoveredValue2)).spr_u2019_ = recoveredValue60;
                     com.spire.presentation.packages.sprek recoveredValue61 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2019_;
                     com.spire.presentation.packages.sprmc recoveredValue62 = ((com.spire.presentation.packages.sprek)(recoveredValue61)).spr_u2531_();
                     ((com.spire.presentation.packages.spresc)(arg1)).spr_u2536__uFE3B_((com.spire.presentation.packages.sprmc)(recoveredValue62));
                     com.spire.presentation.packages.sprdtc recoveredValue63 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2122_;
                     java.lang.String recoveredValue64 = "server finished";
                     com.spire.presentation.packages.sprdtc recoveredValue65 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2122_;
                     com.spire.presentation.packages.sprgg recoveredValue66 = ((com.spire.presentation.packages.spryrc)(recoveredValue6)).spr_u252F__uFE3B_();
                     byte[] recoveredValue67 = com.spire.presentation.packages.sprkxc.spr_u222E__u2023_((com.spire.presentation.packages.sprsc)(recoveredValue65), (com.spire.presentation.packages.sprgg)(recoveredValue66), (byte[])(null));
                     byte[] recoveredValue68 = com.spire.presentation.packages.sprzsc.spr_u2243__u2023_((com.spire.presentation.packages.sprsc)(recoveredValue63), (java.lang.String)(recoveredValue64), (byte[])(recoveredValue67));
                     byte[] recoveredValue69 = recoveredValue68;
                     byte[] recoveredValue70 = ((com.spire.presentation.packages.spryrc)(recoveredValue6)).spr_u2578__uFE34_((short)((short)(20)));
                     ((com.spire.presentation.packages.sprerc)(this)).spr_u25A8__uFE34_((byte[])(recoveredValue70), (byte[])(recoveredValue69));
                     com.spire.presentation.packages.sprdtc recoveredValue71 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2122_;
                     java.lang.String recoveredValue72 = "client finished";
                     com.spire.presentation.packages.sprdtc recoveredValue73 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2122_;
                     com.spire.presentation.packages.sprgg recoveredValue74 = ((com.spire.presentation.packages.spryrc)(recoveredValue6)).spr_u252F__uFE3B_();
                     byte[] recoveredValue75 = com.spire.presentation.packages.sprkxc.spr_u222E__u2023_((com.spire.presentation.packages.sprsc)(recoveredValue73), (com.spire.presentation.packages.sprgg)(recoveredValue74), (byte[])(null));
                     byte[] recoveredValue76 = com.spire.presentation.packages.sprzsc.spr_u2243__u2023_((com.spire.presentation.packages.sprsc)(recoveredValue71), (java.lang.String)(recoveredValue72), (byte[])(recoveredValue75));
                     byte[] recoveredValue77 = recoveredValue76;
                     ((com.spire.presentation.packages.spryrc)(recoveredValue6)).spr_u2013__uFE3B_((short)((short)(20)), (byte[])(recoveredValue77));
                     ((com.spire.presentation.packages.spryrc)(recoveredValue6)).spr_u2547__uFE34_();
                     com.spire.presentation.packages.sprdtc recoveredValue78 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2122_;
                     com.spire.presentation.packages.sprzc recoveredValue79 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u00A7_;
                     ((com.spire.presentation.packages.sprdtc)(recoveredValue78)).spr_u2021__u2023_((com.spire.presentation.packages.sprzc)(recoveredValue79));
                     com.spire.presentation.packages.sprek recoveredValue80 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2019_;
                     ((com.spire.presentation.packages.sprek)(recoveredValue80)).spr_u257B__uFEFF__u2014_();
                     com.spire.presentation.packages.sprmxc recoveredValue82 = new com.spire.presentation.packages.sprmxc((com.spire.presentation.packages.spresc)(arg1));
                     return (com.spire.presentation.packages.sprmxc)(recoveredValue82);
                  }
               }
               ((com.spire.presentation.packages.sprerc)(this)).spr_u251B__uFE34_((com.spire.presentation.packages.sprquc)(arg0));
               byte[] recoveredValue83 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2031_;
               int recoveredValue84 = recoveredValue83.length;
               joinrecoveredValue85: {
         if (recoveredValue84 <= 0) {
                  
                  break joinrecoveredValue85;
               } else {
                  com.spire.presentation.packages.sprirc recoveredValue89 = new com.spire.presentation.packages.sprirc((byte[])((((com.spire.presentation.packages.sprquc)(arg0)).spr_u2031_)), (com.spire.presentation.packages.spruuc)(null));
                  ((com.spire.presentation.packages.sprquc)(arg0)).spr_u00A7_ = recoveredValue89;
                  
                  break joinrecoveredValue85;
               }
               }
               com.spire.presentation.packages.sprcvc recoveredValue91 = ((com.spire.presentation.packages.spryrc)(recoveredValue6)).spr_u3020__uFE34_();
               com.spire.presentation.packages.sprcvc recoveredValue92 = recoveredValue91;
               short recoveredValue93 = ((com.spire.presentation.packages.sprcvc)(recoveredValue91)).spr_u2583_();
               com.spire.presentation.packages.sprcvc recoveredValue101;
               joinrecoveredValue94: {
         if (recoveredValue93 != 23) {
                  com.spire.presentation.packages.sprek recoveredValue95 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2019_;
                  ((com.spire.presentation.packages.sprek)(recoveredValue95)).spr_u2557__uFEFF__u2014_((java.util.Vector)(null));
                  recoveredValue101 = (com.spire.presentation.packages.sprcvc)(recoveredValue92);
                  break joinrecoveredValue94;
               } else {
                  byte[] recoveredValue97 = ((com.spire.presentation.packages.sprcvc)(recoveredValue92)).spr_u224B__uFE3B_();
                  ((com.spire.presentation.packages.sprerc)(this)).spr_u3181__uFE34_((com.spire.presentation.packages.sprquc)(arg0), (byte[])(recoveredValue97));
                  com.spire.presentation.packages.sprcvc recoveredValue98 = ((com.spire.presentation.packages.spryrc)(recoveredValue6)).spr_u3020__uFE34_();
                  com.spire.presentation.packages.sprcvc recoveredValue99 = recoveredValue98;
                  recoveredValue101 = (com.spire.presentation.packages.sprcvc)(recoveredValue99);
                  break joinrecoveredValue94;
               }
               }
               com.spire.presentation.packages.sprek recoveredValue102 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2019_;
               com.spire.presentation.packages.sproc recoveredValue103 = ((com.spire.presentation.packages.sprek)(recoveredValue102)).spr_u2590__uFEFF__u2014_();
               ((com.spire.presentation.packages.sprquc)(arg0)).spr_u00A9_ = recoveredValue103;
               com.spire.presentation.packages.sproc recoveredValue104 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u00A9_;
               com.spire.presentation.packages.sprdtc recoveredValue105 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2122_;
               ((com.spire.presentation.packages.sproc)(recoveredValue104)).spr_u252F_((com.spire.presentation.packages.sprsc)(recoveredValue105));
               java.lang.Object recoveredValue106 = null;
               short recoveredValue107 = ((com.spire.presentation.packages.sprcvc)(recoveredValue101)).spr_u2583_();
               com.spire.presentation.packages.sprcvc recoveredValue117;
               com.spire.presentation.packages.sprbbd recoveredValue118;
               com.spire.presentation.packages.sprbbd recoveredValue119;
               joinrecoveredValue108: {
         if (recoveredValue107 != 11) {
                  com.spire.presentation.packages.sproc recoveredValue109 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u00A9_;
                  ((com.spire.presentation.packages.sproc)(recoveredValue109)).spr_u2521__uFEFF__u2014_();
                  recoveredValue117 = (com.spire.presentation.packages.sprcvc)(recoveredValue101);
         recoveredValue118 = (com.spire.presentation.packages.sprbbd)((com.spire.presentation.packages.sprbbd)(recoveredValue106));
         recoveredValue119 = (com.spire.presentation.packages.sprbbd)((com.spire.presentation.packages.sprbbd)(recoveredValue106));
                  break joinrecoveredValue108;
               } else {
                  byte[] recoveredValue111 = ((com.spire.presentation.packages.sprcvc)(recoveredValue101)).spr_u224B__uFE3B_();
                  com.spire.presentation.packages.sprbbd recoveredValue112 = ((com.spire.presentation.packages.sprerc)(this)).spr_u233E__uFE34_((com.spire.presentation.packages.sprquc)(arg0), (byte[])(recoveredValue111));
                  com.spire.presentation.packages.sprbbd recoveredValue113 = recoveredValue112;
                  com.spire.presentation.packages.sprcvc recoveredValue114 = ((com.spire.presentation.packages.spryrc)(recoveredValue6)).spr_u3020__uFE34_();
                  com.spire.presentation.packages.sprcvc recoveredValue115 = recoveredValue114;
                  recoveredValue117 = (com.spire.presentation.packages.sprcvc)(recoveredValue115);
         recoveredValue118 = (com.spire.presentation.packages.sprbbd)(recoveredValue113);
         recoveredValue119 = (com.spire.presentation.packages.sprbbd)(recoveredValue113);
                  break joinrecoveredValue108;
               }
               }
               joinrecoveredValue120: {
         if (recoveredValue119 == null) {
                  ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2021_ = ((0 & 1) != 0);
                  
                  break joinrecoveredValue120;
               } else {
                  boolean recoveredValue122 = ((com.spire.presentation.packages.sprbbd)(recoveredValue118)).spr_u250A__u2013_();
                  if ((recoveredValue122 ? 1 : 0) == 0) {
                     
                     break joinrecoveredValue120;
                  } else {
                     ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2021_ = ((0 & 1) != 0);
                     
                     break joinrecoveredValue120;
                  }
               }
               }
               short recoveredValue125 = ((com.spire.presentation.packages.sprcvc)(recoveredValue117)).spr_u2583_();
               com.spire.presentation.packages.sprcvc recoveredValue132;
               joinrecoveredValue126: {
         if (recoveredValue125 != 22) {
                  recoveredValue132 = (com.spire.presentation.packages.sprcvc)(recoveredValue117);
                  break joinrecoveredValue126;
               } else {
                  byte[] recoveredValue128 = ((com.spire.presentation.packages.sprcvc)(recoveredValue117)).spr_u224B__uFE3B_();
                  ((com.spire.presentation.packages.sprerc)(this)).spr_u2546__uFE3B_((com.spire.presentation.packages.sprquc)(arg0), (byte[])(recoveredValue128));
                  com.spire.presentation.packages.sprcvc recoveredValue129 = ((com.spire.presentation.packages.spryrc)(recoveredValue6)).spr_u3020__uFE34_();
                  com.spire.presentation.packages.sprcvc recoveredValue130 = recoveredValue129;
                  recoveredValue132 = (com.spire.presentation.packages.sprcvc)(recoveredValue130);
                  break joinrecoveredValue126;
               }
               }
               short recoveredValue133 = ((com.spire.presentation.packages.sprcvc)(recoveredValue132)).spr_u2583_();
               com.spire.presentation.packages.sprcvc recoveredValue141;
               com.spire.presentation.packages.sprcvc recoveredValue142;
               joinrecoveredValue134: {
         if (recoveredValue133 != 12) {
                  com.spire.presentation.packages.sproc recoveredValue135 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u00A9_;
                  ((com.spire.presentation.packages.sproc)(recoveredValue135)).spr_u2585_();
                  recoveredValue141 = (com.spire.presentation.packages.sprcvc)(recoveredValue132);
         recoveredValue142 = (com.spire.presentation.packages.sprcvc)(recoveredValue132);
                  break joinrecoveredValue134;
               } else {
                  byte[] recoveredValue137 = ((com.spire.presentation.packages.sprcvc)(recoveredValue132)).spr_u224B__uFE3B_();
                  ((com.spire.presentation.packages.sprerc)(this)).spr_u2545__uFE34_((com.spire.presentation.packages.sprquc)(arg0), (byte[])(recoveredValue137));
                  com.spire.presentation.packages.sprcvc recoveredValue138 = ((com.spire.presentation.packages.spryrc)(recoveredValue6)).spr_u3020__uFE34_();
                  com.spire.presentation.packages.sprcvc recoveredValue139 = recoveredValue138;
                  recoveredValue141 = (com.spire.presentation.packages.sprcvc)(recoveredValue139);
         recoveredValue142 = (com.spire.presentation.packages.sprcvc)(recoveredValue138);
                  break joinrecoveredValue134;
               }
               }
               short recoveredValue143 = ((com.spire.presentation.packages.sprcvc)(recoveredValue142)).spr_u2583_();
               com.spire.presentation.packages.sprcvc recoveredValue153;
               joinrecoveredValue144: {
         if (recoveredValue143 != 13) {
                  recoveredValue153 = (com.spire.presentation.packages.sprcvc)(recoveredValue141);
                  break joinrecoveredValue144;
               } else {
                  byte[] recoveredValue146 = ((com.spire.presentation.packages.sprcvc)(recoveredValue141)).spr_u224B__uFE3B_();
                  ((com.spire.presentation.packages.sprerc)(this)).spr_u258A__uFE34_((com.spire.presentation.packages.sprquc)(arg0), (byte[])(recoveredValue146));
                  com.spire.presentation.packages.sprgg recoveredValue147 = ((com.spire.presentation.packages.spryrc)(recoveredValue6)).spr_u252F__uFE3B_();
                  com.spire.presentation.packages.sprfrc recoveredValue148 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2020_;
                  java.util.Vector recoveredValue149 = ((com.spire.presentation.packages.sprfrc)(recoveredValue148)).spr_u2513__uFE34_();
                  com.spire.presentation.packages.sprzsc.spr_u2013__uFE34_((com.spire.presentation.packages.sprgg)(recoveredValue147), (java.util.Vector)(recoveredValue149));
                  com.spire.presentation.packages.sprcvc recoveredValue150 = ((com.spire.presentation.packages.spryrc)(recoveredValue6)).spr_u3020__uFE34_();
                  com.spire.presentation.packages.sprcvc recoveredValue151 = recoveredValue150;
                  recoveredValue153 = (com.spire.presentation.packages.sprcvc)(recoveredValue151);
                  break joinrecoveredValue144;
               }
               }
               short recoveredValue154 = ((com.spire.presentation.packages.sprcvc)(recoveredValue153)).spr_u2583_();
               if (recoveredValue154 != 14) {
                  com.spire.presentation.packages.spryad recoveredValue156 = new com.spire.presentation.packages.spryad((short)((short)(10)));
                  throw recoveredValue156;
               } else {
                  byte[] recoveredValue157 = ((com.spire.presentation.packages.sprcvc)(recoveredValue153)).spr_u224B__uFE3B_();
                  int recoveredValue158 = recoveredValue157.length;
                  if (!(recoveredValue158 == 0)) {
                     com.spire.presentation.packages.spryad recoveredValue160 = new com.spire.presentation.packages.spryad((short)((short)(50)));
                     throw recoveredValue160;
                  }
                  com.spire.presentation.packages.sprgg recoveredValue161 = ((com.spire.presentation.packages.spryrc)(recoveredValue6)).spr_u252F__uFE3B_();
                  ((com.spire.presentation.packages.sprgg)(recoveredValue161)).spr_u25A4_();
                  com.spire.presentation.packages.sprek recoveredValue162 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2019_;
                  java.util.Vector recoveredValue163 = ((com.spire.presentation.packages.sprek)(recoveredValue162)).spr_u250E__uFEFF__u2014_();
                  java.util.Vector recoveredValue164 = recoveredValue163;
                  joinrecoveredValue165: {
            if (recoveredValue163 == null) {
                     
                     break joinrecoveredValue165;
                  } else {
                     byte[] recoveredValue167 = com.spire.presentation.packages.sprerc.spr_u2046__uFE3B_((java.util.Vector)(recoveredValue164));
                     byte[] recoveredValue168 = recoveredValue167;
                     ((com.spire.presentation.packages.spryrc)(recoveredValue6)).spr_u2013__uFE3B_((short)((short)(23)), (byte[])(recoveredValue168));
                     
                     break joinrecoveredValue165;
                  }
                  }
                  com.spire.presentation.packages.sprfrc recoveredValue170 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2020_;
                  joinrecoveredValue171: {
            if (recoveredValue170 == null) {
                     
                     break joinrecoveredValue171;
                  } else {
                     com.spire.presentation.packages.sproj recoveredValue173 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2026_;
                     com.spire.presentation.packages.sprfrc recoveredValue174 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2020_;
                     com.spire.presentation.packages.sprsj recoveredValue175 = ((com.spire.presentation.packages.sproj)(recoveredValue173)).spr_u252D__uFEFF__u2014_((com.spire.presentation.packages.sprfrc)(recoveredValue174));
                     ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2046_ = recoveredValue175;
                     java.lang.Object recoveredValue176 = null;
                     com.spire.presentation.packages.sprsj recoveredValue177 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2046_;
                     com.spire.presentation.packages.sprbbd recoveredValue184;
                     joinrecoveredValue178: {
               if (recoveredValue177 == null) {
                        recoveredValue184 = (com.spire.presentation.packages.sprbbd)((com.spire.presentation.packages.sprbbd)(recoveredValue176));
                        break joinrecoveredValue178;
                     } else {
                        com.spire.presentation.packages.sprsj recoveredValue180 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2046_;
                        com.spire.presentation.packages.sprbbd recoveredValue181 = ((com.spire.presentation.packages.sprsj)(recoveredValue180)).spr_u2023__uFEFF__u2014_();
                        com.spire.presentation.packages.sprbbd recoveredValue182 = recoveredValue181;
                        recoveredValue184 = (com.spire.presentation.packages.sprbbd)(recoveredValue182);
                        break joinrecoveredValue178;
                     }
                     }
                     com.spire.presentation.packages.sprbbd recoveredValue190;
                     joinrecoveredValue185: {
               if (recoveredValue184 != null) {
                        recoveredValue190 = (com.spire.presentation.packages.sprbbd)(recoveredValue184);
                        break joinrecoveredValue185;
                     } else {
                        com.spire.presentation.packages.sprbbd recoveredValue187 = com.spire.presentation.packages.sprbbd.spr_u2031_;
                        com.spire.presentation.packages.sprbbd recoveredValue188 = recoveredValue187;
                        recoveredValue190 = (com.spire.presentation.packages.sprbbd)(recoveredValue188);
                        break joinrecoveredValue185;
                     }
                     }
                     byte[] recoveredValue191 = com.spire.presentation.packages.sprerc.spr_u244A__uFE34_((com.spire.presentation.packages.sprbbd)(recoveredValue190));
                     byte[] recoveredValue192 = recoveredValue191;
                     ((com.spire.presentation.packages.spryrc)(recoveredValue6)).spr_u2013__uFE3B_((short)((short)(11)), (byte[])(recoveredValue192));
                     
                     break joinrecoveredValue171;
                  }
                  }
                  com.spire.presentation.packages.sprsj recoveredValue194 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2046_;
                  joinrecoveredValue195: {
            if (recoveredValue194 == null) {
                     com.spire.presentation.packages.sproc recoveredValue196 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u00A9_;
                     ((com.spire.presentation.packages.sproc)(recoveredValue196)).spr_u252C_();
                     
                     break joinrecoveredValue195;
                  } else {
                     com.spire.presentation.packages.sproc recoveredValue198 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u00A9_;
                     com.spire.presentation.packages.sprsj recoveredValue199 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2046_;
                     ((com.spire.presentation.packages.sproc)(recoveredValue198)).spr_u251C__uFEFF__u2014_((com.spire.presentation.packages.sprsj)(recoveredValue199));
                     
                     break joinrecoveredValue195;
                  }
                  }
                  byte[] recoveredValue201 = ((com.spire.presentation.packages.sprerc)(this)).spr_u00AC__uFE3B_((com.spire.presentation.packages.sprquc)(arg0));
                  byte[] recoveredValue202 = recoveredValue201;
                  ((com.spire.presentation.packages.spryrc)(recoveredValue6)).spr_u2013__uFE3B_((short)((short)(16)), (byte[])(recoveredValue202));
                  com.spire.presentation.packages.sprdtc recoveredValue203 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2122_;
                  com.spire.presentation.packages.sproc recoveredValue204 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u00A9_;
                  com.spire.presentation.packages.sprkxc.spr_u25D0__u2023_((com.spire.presentation.packages.sprsc)(recoveredValue203), (com.spire.presentation.packages.sproc)(recoveredValue204));
                  com.spire.presentation.packages.sprek recoveredValue205 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2019_;
                  com.spire.presentation.packages.sprmc recoveredValue206 = ((com.spire.presentation.packages.sprek)(recoveredValue205)).spr_u2531_();
                  ((com.spire.presentation.packages.spresc)(arg1)).spr_u2536__uFE3B_((com.spire.presentation.packages.sprmc)(recoveredValue206));
                  com.spire.presentation.packages.sprgg recoveredValue207 = ((com.spire.presentation.packages.spryrc)(recoveredValue6)).spr_u2542__uFE34_();
                  com.spire.presentation.packages.sprgg recoveredValue208 = recoveredValue207;
                  com.spire.presentation.packages.sprsj recoveredValue209 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2046_;
                  if (recoveredValue209 == null) {
                     com.spire.presentation.packages.sprdtc recoveredValue210 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2122_;
                     java.lang.String recoveredValue211 = "client finished";
                     com.spire.presentation.packages.sprdtc recoveredValue212 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2122_;
                     com.spire.presentation.packages.sprgg recoveredValue213 = ((com.spire.presentation.packages.spryrc)(recoveredValue6)).spr_u252F__uFE3B_();
                     byte[] recoveredValue214 = com.spire.presentation.packages.sprkxc.spr_u222E__u2023_((com.spire.presentation.packages.sprsc)(recoveredValue212), (com.spire.presentation.packages.sprgg)(recoveredValue213), (byte[])(null));
                     byte[] recoveredValue215 = com.spire.presentation.packages.sprzsc.spr_u2243__u2023_((com.spire.presentation.packages.sprsc)(recoveredValue210), (java.lang.String)(recoveredValue211), (byte[])(recoveredValue214));
                     byte[] recoveredValue216 = recoveredValue215;
                     ((com.spire.presentation.packages.spryrc)(recoveredValue6)).spr_u2013__uFE3B_((short)((short)(20)), (byte[])(recoveredValue216));
                     boolean recoveredValue217 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_uFE3B_;
                     if ((recoveredValue217 ? 1 : 0) == 0) {
                        com.spire.presentation.packages.sprdtc recoveredValue218 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2122_;
                        java.lang.String recoveredValue219 = "server finished";
                        com.spire.presentation.packages.sprdtc recoveredValue220 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2122_;
                        com.spire.presentation.packages.sprgg recoveredValue221 = ((com.spire.presentation.packages.spryrc)(recoveredValue6)).spr_u252F__uFE3B_();
                        byte[] recoveredValue222 = com.spire.presentation.packages.sprkxc.spr_u222E__u2023_((com.spire.presentation.packages.sprsc)(recoveredValue220), (com.spire.presentation.packages.sprgg)(recoveredValue221), (byte[])(null));
                        byte[] recoveredValue223 = com.spire.presentation.packages.sprzsc.spr_u2243__u2023_((com.spire.presentation.packages.sprsc)(recoveredValue218), (java.lang.String)(recoveredValue219), (byte[])(recoveredValue222));
                        byte[] recoveredValue224 = recoveredValue223;
                        byte[] recoveredValue225 = ((com.spire.presentation.packages.spryrc)(recoveredValue6)).spr_u2578__uFE34_((short)((short)(20)));
                        ((com.spire.presentation.packages.sprerc)(this)).spr_u25A8__uFE34_((byte[])(recoveredValue225), (byte[])(recoveredValue224));
                        ((com.spire.presentation.packages.spryrc)(recoveredValue6)).spr_u2547__uFE34_();
                        com.spire.presentation.packages.sprzc recoveredValue226 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u00A7_;
                        joinrecoveredValue227: {
                  if (recoveredValue226 == null) {
                           
                           break joinrecoveredValue227;
                        } else {
                           com.spire.presentation.packages.sprsbd recoveredValue230 = new com.spire.presentation.packages.sprsbd();
                           int recoveredValue231 = ((com.spire.presentation.packages.sprgbd)(recoveredValue2)).spr_u2031_;
                           com.spire.presentation.packages.sprsbd recoveredValue232 = ((com.spire.presentation.packages.sprsbd)(recoveredValue230)).spr_u250C__uFE34_((int)(recoveredValue231));
                           short recoveredValue233 = ((com.spire.presentation.packages.sprgbd)(recoveredValue2)).spr_u201C_;
                           com.spire.presentation.packages.sprsbd recoveredValue234 = ((com.spire.presentation.packages.sprsbd)(recoveredValue232)).spr_u21C6__uFE3B_((short)(recoveredValue233));
                           byte[] recoveredValue235 = ((com.spire.presentation.packages.sprgbd)(recoveredValue2)).spr_u2019_;
                           com.spire.presentation.packages.sprsbd recoveredValue236 = ((com.spire.presentation.packages.sprsbd)(recoveredValue234)).spr_u2026__uFE3B_((byte[])(recoveredValue235));
                           com.spire.presentation.packages.sprsbd recoveredValue237 = ((com.spire.presentation.packages.sprsbd)(recoveredValue236)).spr_u2528__uFE34_((com.spire.presentation.packages.sprbbd)(recoveredValue118));
                           com.spire.presentation.packages.spruuc recoveredValue238 = ((com.spire.presentation.packages.sprsbd)(recoveredValue237)).spr_u2535__u2013_();
                           ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2022_ = recoveredValue238;
                           com.spire.presentation.packages.sprzc recoveredValue239 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u00A7_;
                           byte[] recoveredValue240 = ((com.spire.presentation.packages.sprzc)(recoveredValue239)).spr_u2585__uFEFF__u2014_();
                           com.spire.presentation.packages.spruuc recoveredValue241 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2022_;
                           com.spire.presentation.packages.sprzc recoveredValue242 = com.spire.presentation.packages.sprzsc.spr_u2556__u2023_((byte[])(recoveredValue240), (com.spire.presentation.packages.spruuc)(recoveredValue241));
                           ((com.spire.presentation.packages.sprquc)(arg0)).spr_u00A7_ = recoveredValue242;
                           com.spire.presentation.packages.sprdtc recoveredValue243 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2122_;
                           com.spire.presentation.packages.sprzc recoveredValue244 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u00A7_;
                           ((com.spire.presentation.packages.sprdtc)(recoveredValue243)).spr_u2021__u2023_((com.spire.presentation.packages.sprzc)(recoveredValue244));
                           
                           break joinrecoveredValue227;
                        }
                        }
                        com.spire.presentation.packages.sprek recoveredValue246 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2019_;
                        ((com.spire.presentation.packages.sprek)(recoveredValue246)).spr_u257B__uFEFF__u2014_();
                        com.spire.presentation.packages.sprmxc recoveredValue248 = new com.spire.presentation.packages.sprmxc((com.spire.presentation.packages.spresc)(arg1));
                        return (com.spire.presentation.packages.sprmxc)(recoveredValue248);
                     } else {
                        com.spire.presentation.packages.sprcvc recoveredValue249 = ((com.spire.presentation.packages.spryrc)(recoveredValue6)).spr_u3020__uFE34_();
                        com.spire.presentation.packages.sprcvc recoveredValue250 = recoveredValue249;
                        short recoveredValue251 = ((com.spire.presentation.packages.sprcvc)(recoveredValue249)).spr_u2583_();
                        if (recoveredValue251 != 4) {
                           com.spire.presentation.packages.spryad recoveredValue253 = new com.spire.presentation.packages.spryad((short)((short)(10)));
                           throw recoveredValue253;
                        } else {
                           byte[] recoveredValue254 = ((com.spire.presentation.packages.sprcvc)(recoveredValue250)).spr_u224B__uFE3B_();
                           ((com.spire.presentation.packages.sprerc)(this)).spr_u251A__uFE3B_((com.spire.presentation.packages.sprquc)(arg0), (byte[])(recoveredValue254));
                           com.spire.presentation.packages.sprdtc recoveredValue255 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2122_;
                           java.lang.String recoveredValue256 = "server finished";
                           com.spire.presentation.packages.sprdtc recoveredValue257 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2122_;
                           com.spire.presentation.packages.sprgg recoveredValue258 = ((com.spire.presentation.packages.spryrc)(recoveredValue6)).spr_u252F__uFE3B_();
                           byte[] recoveredValue259 = com.spire.presentation.packages.sprkxc.spr_u222E__u2023_((com.spire.presentation.packages.sprsc)(recoveredValue257), (com.spire.presentation.packages.sprgg)(recoveredValue258), (byte[])(null));
                           byte[] recoveredValue260 = com.spire.presentation.packages.sprzsc.spr_u2243__u2023_((com.spire.presentation.packages.sprsc)(recoveredValue255), (java.lang.String)(recoveredValue256), (byte[])(recoveredValue259));
                           byte[] recoveredValue261 = recoveredValue260;
                           byte[] recoveredValue262 = ((com.spire.presentation.packages.spryrc)(recoveredValue6)).spr_u2578__uFE34_((short)((short)(20)));
                           ((com.spire.presentation.packages.sprerc)(this)).spr_u25A8__uFE34_((byte[])(recoveredValue262), (byte[])(recoveredValue261));
                           ((com.spire.presentation.packages.spryrc)(recoveredValue6)).spr_u2547__uFE34_();
                           com.spire.presentation.packages.sprzc recoveredValue263 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u00A7_;
                           joinrecoveredValue264: {
                     if (recoveredValue263 == null) {
                              
                              break joinrecoveredValue264;
                           } else {
                              com.spire.presentation.packages.sprsbd recoveredValue267 = new com.spire.presentation.packages.sprsbd();
                              int recoveredValue268 = ((com.spire.presentation.packages.sprgbd)(recoveredValue2)).spr_u2031_;
                              com.spire.presentation.packages.sprsbd recoveredValue269 = ((com.spire.presentation.packages.sprsbd)(recoveredValue267)).spr_u250C__uFE34_((int)(recoveredValue268));
                              short recoveredValue270 = ((com.spire.presentation.packages.sprgbd)(recoveredValue2)).spr_u201C_;
                              com.spire.presentation.packages.sprsbd recoveredValue271 = ((com.spire.presentation.packages.sprsbd)(recoveredValue269)).spr_u21C6__uFE3B_((short)(recoveredValue270));
                              byte[] recoveredValue272 = ((com.spire.presentation.packages.sprgbd)(recoveredValue2)).spr_u2019_;
                              com.spire.presentation.packages.sprsbd recoveredValue273 = ((com.spire.presentation.packages.sprsbd)(recoveredValue271)).spr_u2026__uFE3B_((byte[])(recoveredValue272));
                              com.spire.presentation.packages.sprsbd recoveredValue274 = ((com.spire.presentation.packages.sprsbd)(recoveredValue273)).spr_u2528__uFE34_((com.spire.presentation.packages.sprbbd)(recoveredValue118));
                              com.spire.presentation.packages.spruuc recoveredValue275 = ((com.spire.presentation.packages.sprsbd)(recoveredValue274)).spr_u2535__u2013_();
                              ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2022_ = recoveredValue275;
                              com.spire.presentation.packages.sprzc recoveredValue276 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u00A7_;
                              byte[] recoveredValue277 = ((com.spire.presentation.packages.sprzc)(recoveredValue276)).spr_u2585__uFEFF__u2014_();
                              com.spire.presentation.packages.spruuc recoveredValue278 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2022_;
                              com.spire.presentation.packages.sprzc recoveredValue279 = com.spire.presentation.packages.sprzsc.spr_u2556__u2023_((byte[])(recoveredValue277), (com.spire.presentation.packages.spruuc)(recoveredValue278));
                              ((com.spire.presentation.packages.sprquc)(arg0)).spr_u00A7_ = recoveredValue279;
                              com.spire.presentation.packages.sprdtc recoveredValue280 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2122_;
                              com.spire.presentation.packages.sprzc recoveredValue281 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u00A7_;
                              ((com.spire.presentation.packages.sprdtc)(recoveredValue280)).spr_u2021__u2023_((com.spire.presentation.packages.sprzc)(recoveredValue281));
                              
                              break joinrecoveredValue264;
                           }
                           }
                           com.spire.presentation.packages.sprek recoveredValue283 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2019_;
                           ((com.spire.presentation.packages.sprek)(recoveredValue283)).spr_u257B__uFEFF__u2014_();
                           com.spire.presentation.packages.sprmxc recoveredValue285 = new com.spire.presentation.packages.sprmxc((com.spire.presentation.packages.spresc)(arg1));
                           return (com.spire.presentation.packages.sprmxc)(recoveredValue285);
                        }
                     }
                  } else {
                     com.spire.presentation.packages.sprsj recoveredValue286 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2046_;
                     boolean recoveredValue287 = ((java.lang.Object)(recoveredValue286) instanceof com.spire.presentation.packages.sprzk);
                     if ((recoveredValue287 ? 1 : 0) == 0) {
                        com.spire.presentation.packages.sprdtc recoveredValue288 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2122_;
                        java.lang.String recoveredValue289 = "client finished";
                        com.spire.presentation.packages.sprdtc recoveredValue290 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2122_;
                        com.spire.presentation.packages.sprgg recoveredValue291 = ((com.spire.presentation.packages.spryrc)(recoveredValue6)).spr_u252F__uFE3B_();
                        byte[] recoveredValue292 = com.spire.presentation.packages.sprkxc.spr_u222E__u2023_((com.spire.presentation.packages.sprsc)(recoveredValue290), (com.spire.presentation.packages.sprgg)(recoveredValue291), (byte[])(null));
                        byte[] recoveredValue293 = com.spire.presentation.packages.sprzsc.spr_u2243__u2023_((com.spire.presentation.packages.sprsc)(recoveredValue288), (java.lang.String)(recoveredValue289), (byte[])(recoveredValue292));
                        byte[] recoveredValue294 = recoveredValue293;
                        ((com.spire.presentation.packages.spryrc)(recoveredValue6)).spr_u2013__uFE3B_((short)((short)(20)), (byte[])(recoveredValue294));
                        boolean recoveredValue295 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_uFE3B_;
                        if ((recoveredValue295 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.sprdtc recoveredValue296 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2122_;
                           java.lang.String recoveredValue297 = "server finished";
                           com.spire.presentation.packages.sprdtc recoveredValue298 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2122_;
                           com.spire.presentation.packages.sprgg recoveredValue299 = ((com.spire.presentation.packages.spryrc)(recoveredValue6)).spr_u252F__uFE3B_();
                           byte[] recoveredValue300 = com.spire.presentation.packages.sprkxc.spr_u222E__u2023_((com.spire.presentation.packages.sprsc)(recoveredValue298), (com.spire.presentation.packages.sprgg)(recoveredValue299), (byte[])(null));
                           byte[] recoveredValue301 = com.spire.presentation.packages.sprzsc.spr_u2243__u2023_((com.spire.presentation.packages.sprsc)(recoveredValue296), (java.lang.String)(recoveredValue297), (byte[])(recoveredValue300));
                           byte[] recoveredValue302 = recoveredValue301;
                           byte[] recoveredValue303 = ((com.spire.presentation.packages.spryrc)(recoveredValue6)).spr_u2578__uFE34_((short)((short)(20)));
                           ((com.spire.presentation.packages.sprerc)(this)).spr_u25A8__uFE34_((byte[])(recoveredValue303), (byte[])(recoveredValue302));
                           ((com.spire.presentation.packages.spryrc)(recoveredValue6)).spr_u2547__uFE34_();
                           com.spire.presentation.packages.sprzc recoveredValue304 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u00A7_;
                           joinrecoveredValue305: {
                     if (recoveredValue304 == null) {
                              
                              break joinrecoveredValue305;
                           } else {
                              com.spire.presentation.packages.sprsbd recoveredValue308 = new com.spire.presentation.packages.sprsbd();
                              int recoveredValue309 = ((com.spire.presentation.packages.sprgbd)(recoveredValue2)).spr_u2031_;
                              com.spire.presentation.packages.sprsbd recoveredValue310 = ((com.spire.presentation.packages.sprsbd)(recoveredValue308)).spr_u250C__uFE34_((int)(recoveredValue309));
                              short recoveredValue311 = ((com.spire.presentation.packages.sprgbd)(recoveredValue2)).spr_u201C_;
                              com.spire.presentation.packages.sprsbd recoveredValue312 = ((com.spire.presentation.packages.sprsbd)(recoveredValue310)).spr_u21C6__uFE3B_((short)(recoveredValue311));
                              byte[] recoveredValue313 = ((com.spire.presentation.packages.sprgbd)(recoveredValue2)).spr_u2019_;
                              com.spire.presentation.packages.sprsbd recoveredValue314 = ((com.spire.presentation.packages.sprsbd)(recoveredValue312)).spr_u2026__uFE3B_((byte[])(recoveredValue313));
                              com.spire.presentation.packages.sprsbd recoveredValue315 = ((com.spire.presentation.packages.sprsbd)(recoveredValue314)).spr_u2528__uFE34_((com.spire.presentation.packages.sprbbd)(recoveredValue118));
                              com.spire.presentation.packages.spruuc recoveredValue316 = ((com.spire.presentation.packages.sprsbd)(recoveredValue315)).spr_u2535__u2013_();
                              ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2022_ = recoveredValue316;
                              com.spire.presentation.packages.sprzc recoveredValue317 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u00A7_;
                              byte[] recoveredValue318 = ((com.spire.presentation.packages.sprzc)(recoveredValue317)).spr_u2585__uFEFF__u2014_();
                              com.spire.presentation.packages.spruuc recoveredValue319 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2022_;
                              com.spire.presentation.packages.sprzc recoveredValue320 = com.spire.presentation.packages.sprzsc.spr_u2556__u2023_((byte[])(recoveredValue318), (com.spire.presentation.packages.spruuc)(recoveredValue319));
                              ((com.spire.presentation.packages.sprquc)(arg0)).spr_u00A7_ = recoveredValue320;
                              com.spire.presentation.packages.sprdtc recoveredValue321 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2122_;
                              com.spire.presentation.packages.sprzc recoveredValue322 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u00A7_;
                              ((com.spire.presentation.packages.sprdtc)(recoveredValue321)).spr_u2021__u2023_((com.spire.presentation.packages.sprzc)(recoveredValue322));
                              
                              break joinrecoveredValue305;
                           }
                           }
                           com.spire.presentation.packages.sprek recoveredValue324 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2019_;
                           ((com.spire.presentation.packages.sprek)(recoveredValue324)).spr_u257B__uFEFF__u2014_();
                           com.spire.presentation.packages.sprmxc recoveredValue326 = new com.spire.presentation.packages.sprmxc((com.spire.presentation.packages.spresc)(arg1));
                           return (com.spire.presentation.packages.sprmxc)(recoveredValue326);
                        } else {
                           com.spire.presentation.packages.sprcvc recoveredValue327 = ((com.spire.presentation.packages.spryrc)(recoveredValue6)).spr_u3020__uFE34_();
                           com.spire.presentation.packages.sprcvc recoveredValue328 = recoveredValue327;
                           short recoveredValue329 = ((com.spire.presentation.packages.sprcvc)(recoveredValue327)).spr_u2583_();
                           if (recoveredValue329 != 4) {
                              com.spire.presentation.packages.spryad recoveredValue331 = new com.spire.presentation.packages.spryad((short)((short)(10)));
                              throw recoveredValue331;
                           } else {
                              byte[] recoveredValue332 = ((com.spire.presentation.packages.sprcvc)(recoveredValue328)).spr_u224B__uFE3B_();
                              ((com.spire.presentation.packages.sprerc)(this)).spr_u251A__uFE3B_((com.spire.presentation.packages.sprquc)(arg0), (byte[])(recoveredValue332));
                              com.spire.presentation.packages.sprdtc recoveredValue333 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2122_;
                              java.lang.String recoveredValue334 = "server finished";
                              com.spire.presentation.packages.sprdtc recoveredValue335 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2122_;
                              com.spire.presentation.packages.sprgg recoveredValue336 = ((com.spire.presentation.packages.spryrc)(recoveredValue6)).spr_u252F__uFE3B_();
                              byte[] recoveredValue337 = com.spire.presentation.packages.sprkxc.spr_u222E__u2023_((com.spire.presentation.packages.sprsc)(recoveredValue335), (com.spire.presentation.packages.sprgg)(recoveredValue336), (byte[])(null));
                              byte[] recoveredValue338 = com.spire.presentation.packages.sprzsc.spr_u2243__u2023_((com.spire.presentation.packages.sprsc)(recoveredValue333), (java.lang.String)(recoveredValue334), (byte[])(recoveredValue337));
                              byte[] recoveredValue339 = recoveredValue338;
                              byte[] recoveredValue340 = ((com.spire.presentation.packages.spryrc)(recoveredValue6)).spr_u2578__uFE34_((short)((short)(20)));
                              ((com.spire.presentation.packages.sprerc)(this)).spr_u25A8__uFE34_((byte[])(recoveredValue340), (byte[])(recoveredValue339));
                              ((com.spire.presentation.packages.spryrc)(recoveredValue6)).spr_u2547__uFE34_();
                              com.spire.presentation.packages.sprzc recoveredValue341 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u00A7_;
                              joinrecoveredValue342: {
                        if (recoveredValue341 == null) {
                                 
                                 break joinrecoveredValue342;
                              } else {
                                 com.spire.presentation.packages.sprsbd recoveredValue345 = new com.spire.presentation.packages.sprsbd();
                                 int recoveredValue346 = ((com.spire.presentation.packages.sprgbd)(recoveredValue2)).spr_u2031_;
                                 com.spire.presentation.packages.sprsbd recoveredValue347 = ((com.spire.presentation.packages.sprsbd)(recoveredValue345)).spr_u250C__uFE34_((int)(recoveredValue346));
                                 short recoveredValue348 = ((com.spire.presentation.packages.sprgbd)(recoveredValue2)).spr_u201C_;
                                 com.spire.presentation.packages.sprsbd recoveredValue349 = ((com.spire.presentation.packages.sprsbd)(recoveredValue347)).spr_u21C6__uFE3B_((short)(recoveredValue348));
                                 byte[] recoveredValue350 = ((com.spire.presentation.packages.sprgbd)(recoveredValue2)).spr_u2019_;
                                 com.spire.presentation.packages.sprsbd recoveredValue351 = ((com.spire.presentation.packages.sprsbd)(recoveredValue349)).spr_u2026__uFE3B_((byte[])(recoveredValue350));
                                 com.spire.presentation.packages.sprsbd recoveredValue352 = ((com.spire.presentation.packages.sprsbd)(recoveredValue351)).spr_u2528__uFE34_((com.spire.presentation.packages.sprbbd)(recoveredValue118));
                                 com.spire.presentation.packages.spruuc recoveredValue353 = ((com.spire.presentation.packages.sprsbd)(recoveredValue352)).spr_u2535__u2013_();
                                 ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2022_ = recoveredValue353;
                                 com.spire.presentation.packages.sprzc recoveredValue354 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u00A7_;
                                 byte[] recoveredValue355 = ((com.spire.presentation.packages.sprzc)(recoveredValue354)).spr_u2585__uFEFF__u2014_();
                                 com.spire.presentation.packages.spruuc recoveredValue356 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2022_;
                                 com.spire.presentation.packages.sprzc recoveredValue357 = com.spire.presentation.packages.sprzsc.spr_u2556__u2023_((byte[])(recoveredValue355), (com.spire.presentation.packages.spruuc)(recoveredValue356));
                                 ((com.spire.presentation.packages.sprquc)(arg0)).spr_u00A7_ = recoveredValue357;
                                 com.spire.presentation.packages.sprdtc recoveredValue358 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2122_;
                                 com.spire.presentation.packages.sprzc recoveredValue359 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u00A7_;
                                 ((com.spire.presentation.packages.sprdtc)(recoveredValue358)).spr_u2021__u2023_((com.spire.presentation.packages.sprzc)(recoveredValue359));
                                 
                                 break joinrecoveredValue342;
                              }
                              }
                              com.spire.presentation.packages.sprek recoveredValue361 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2019_;
                              ((com.spire.presentation.packages.sprek)(recoveredValue361)).spr_u257B__uFEFF__u2014_();
                              com.spire.presentation.packages.sprmxc recoveredValue363 = new com.spire.presentation.packages.sprmxc((com.spire.presentation.packages.spresc)(arg1));
                              return (com.spire.presentation.packages.sprmxc)(recoveredValue363);
                           }
                        }
                     } else {
                        com.spire.presentation.packages.sprsj recoveredValue364 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2046_;
                        com.spire.presentation.packages.sprzk recoveredValue365 = (com.spire.presentation.packages.sprzk)((java.lang.Object)(recoveredValue364));
                        com.spire.presentation.packages.sprzk recoveredValue366 = recoveredValue365;
                        com.spire.presentation.packages.sprdtc recoveredValue367 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2122_;
                        boolean recoveredValue368 = com.spire.presentation.packages.sprzsc.spr_u2553__u2023_((com.spire.presentation.packages.sprsc)(recoveredValue367));
                        if ((recoveredValue368 ? 1 : 0) == 0) {
                           java.lang.Object recoveredValue369 = null;
                           com.spire.presentation.packages.sprdtc recoveredValue370 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2122_;
                           byte[] recoveredValue371 = com.spire.presentation.packages.sprkxc.spr_u222E__u2023_((com.spire.presentation.packages.sprsc)(recoveredValue370), (com.spire.presentation.packages.sprgg)(recoveredValue208), (byte[])(null));
                           byte[] recoveredValue372 = recoveredValue371;
                           byte[] recoveredValue373 = ((com.spire.presentation.packages.sprzk)(recoveredValue366)).spr_u2539__uFEFF__u2014_((byte[])(recoveredValue372));
                           byte[] recoveredValue374 = recoveredValue373;
                           com.spire.presentation.packages.sprpbd recoveredValue376 = new com.spire.presentation.packages.sprpbd((com.spire.presentation.packages.sprzuc)((com.spire.presentation.packages.sprzuc)(recoveredValue369)), (byte[])(recoveredValue374));
                           com.spire.presentation.packages.sprpbd recoveredValue377 = recoveredValue376;
                           byte[] recoveredValue378 = ((com.spire.presentation.packages.sprerc)(this)).spr_u25D1__uFE34_((com.spire.presentation.packages.sprquc)(arg0), (com.spire.presentation.packages.sprpbd)(recoveredValue377));
                           byte[] recoveredValue379 = recoveredValue378;
                           ((com.spire.presentation.packages.spryrc)(recoveredValue6)).spr_u2013__uFE3B_((short)((short)(15)), (byte[])(recoveredValue379));
                           com.spire.presentation.packages.sprdtc recoveredValue380 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2122_;
                           java.lang.String recoveredValue381 = "client finished";
                           com.spire.presentation.packages.sprdtc recoveredValue382 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2122_;
                           com.spire.presentation.packages.sprgg recoveredValue383 = ((com.spire.presentation.packages.spryrc)(recoveredValue6)).spr_u252F__uFE3B_();
                           byte[] recoveredValue384 = com.spire.presentation.packages.sprkxc.spr_u222E__u2023_((com.spire.presentation.packages.sprsc)(recoveredValue382), (com.spire.presentation.packages.sprgg)(recoveredValue383), (byte[])(null));
                           byte[] recoveredValue385 = com.spire.presentation.packages.sprzsc.spr_u2243__u2023_((com.spire.presentation.packages.sprsc)(recoveredValue380), (java.lang.String)(recoveredValue381), (byte[])(recoveredValue384));
                           byte[] recoveredValue386 = recoveredValue385;
                           ((com.spire.presentation.packages.spryrc)(recoveredValue6)).spr_u2013__uFE3B_((short)((short)(20)), (byte[])(recoveredValue386));
                           boolean recoveredValue387 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_uFE3B_;
                           if ((recoveredValue387 ? 1 : 0) == 0) {
                              com.spire.presentation.packages.sprdtc recoveredValue388 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2122_;
                              java.lang.String recoveredValue389 = "server finished";
                              com.spire.presentation.packages.sprdtc recoveredValue390 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2122_;
                              com.spire.presentation.packages.sprgg recoveredValue391 = ((com.spire.presentation.packages.spryrc)(recoveredValue6)).spr_u252F__uFE3B_();
                              byte[] recoveredValue392 = com.spire.presentation.packages.sprkxc.spr_u222E__u2023_((com.spire.presentation.packages.sprsc)(recoveredValue390), (com.spire.presentation.packages.sprgg)(recoveredValue391), (byte[])(null));
                              byte[] recoveredValue393 = com.spire.presentation.packages.sprzsc.spr_u2243__u2023_((com.spire.presentation.packages.sprsc)(recoveredValue388), (java.lang.String)(recoveredValue389), (byte[])(recoveredValue392));
                              byte[] recoveredValue394 = recoveredValue393;
                              byte[] recoveredValue395 = ((com.spire.presentation.packages.spryrc)(recoveredValue6)).spr_u2578__uFE34_((short)((short)(20)));
                              ((com.spire.presentation.packages.sprerc)(this)).spr_u25A8__uFE34_((byte[])(recoveredValue395), (byte[])(recoveredValue394));
                              ((com.spire.presentation.packages.spryrc)(recoveredValue6)).spr_u2547__uFE34_();
                              com.spire.presentation.packages.sprzc recoveredValue396 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u00A7_;
                              joinrecoveredValue397: {
                        if (recoveredValue396 == null) {
                                 
                                 break joinrecoveredValue397;
                              } else {
                                 com.spire.presentation.packages.sprsbd recoveredValue400 = new com.spire.presentation.packages.sprsbd();
                                 int recoveredValue401 = ((com.spire.presentation.packages.sprgbd)(recoveredValue2)).spr_u2031_;
                                 com.spire.presentation.packages.sprsbd recoveredValue402 = ((com.spire.presentation.packages.sprsbd)(recoveredValue400)).spr_u250C__uFE34_((int)(recoveredValue401));
                                 short recoveredValue403 = ((com.spire.presentation.packages.sprgbd)(recoveredValue2)).spr_u201C_;
                                 com.spire.presentation.packages.sprsbd recoveredValue404 = ((com.spire.presentation.packages.sprsbd)(recoveredValue402)).spr_u21C6__uFE3B_((short)(recoveredValue403));
                                 byte[] recoveredValue405 = ((com.spire.presentation.packages.sprgbd)(recoveredValue2)).spr_u2019_;
                                 com.spire.presentation.packages.sprsbd recoveredValue406 = ((com.spire.presentation.packages.sprsbd)(recoveredValue404)).spr_u2026__uFE3B_((byte[])(recoveredValue405));
                                 com.spire.presentation.packages.sprsbd recoveredValue407 = ((com.spire.presentation.packages.sprsbd)(recoveredValue406)).spr_u2528__uFE34_((com.spire.presentation.packages.sprbbd)(recoveredValue118));
                                 com.spire.presentation.packages.spruuc recoveredValue408 = ((com.spire.presentation.packages.sprsbd)(recoveredValue407)).spr_u2535__u2013_();
                                 ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2022_ = recoveredValue408;
                                 com.spire.presentation.packages.sprzc recoveredValue409 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u00A7_;
                                 byte[] recoveredValue410 = ((com.spire.presentation.packages.sprzc)(recoveredValue409)).spr_u2585__uFEFF__u2014_();
                                 com.spire.presentation.packages.spruuc recoveredValue411 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2022_;
                                 com.spire.presentation.packages.sprzc recoveredValue412 = com.spire.presentation.packages.sprzsc.spr_u2556__u2023_((byte[])(recoveredValue410), (com.spire.presentation.packages.spruuc)(recoveredValue411));
                                 ((com.spire.presentation.packages.sprquc)(arg0)).spr_u00A7_ = recoveredValue412;
                                 com.spire.presentation.packages.sprdtc recoveredValue413 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2122_;
                                 com.spire.presentation.packages.sprzc recoveredValue414 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u00A7_;
                                 ((com.spire.presentation.packages.sprdtc)(recoveredValue413)).spr_u2021__u2023_((com.spire.presentation.packages.sprzc)(recoveredValue414));
                                 
                                 break joinrecoveredValue397;
                              }
                              }
                              com.spire.presentation.packages.sprek recoveredValue416 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2019_;
                              ((com.spire.presentation.packages.sprek)(recoveredValue416)).spr_u257B__uFEFF__u2014_();
                              com.spire.presentation.packages.sprmxc recoveredValue418 = new com.spire.presentation.packages.sprmxc((com.spire.presentation.packages.spresc)(arg1));
                              return (com.spire.presentation.packages.sprmxc)(recoveredValue418);
                           } else {
                              com.spire.presentation.packages.sprcvc recoveredValue419 = ((com.spire.presentation.packages.spryrc)(recoveredValue6)).spr_u3020__uFE34_();
                              com.spire.presentation.packages.sprcvc recoveredValue420 = recoveredValue419;
                              short recoveredValue421 = ((com.spire.presentation.packages.sprcvc)(recoveredValue419)).spr_u2583_();
                              if (recoveredValue421 != 4) {
                                 com.spire.presentation.packages.spryad recoveredValue423 = new com.spire.presentation.packages.spryad((short)((short)(10)));
                                 throw recoveredValue423;
                              } else {
                                 byte[] recoveredValue424 = ((com.spire.presentation.packages.sprcvc)(recoveredValue420)).spr_u224B__uFE3B_();
                                 ((com.spire.presentation.packages.sprerc)(this)).spr_u251A__uFE3B_((com.spire.presentation.packages.sprquc)(arg0), (byte[])(recoveredValue424));
                                 com.spire.presentation.packages.sprdtc recoveredValue425 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2122_;
                                 java.lang.String recoveredValue426 = "server finished";
                                 com.spire.presentation.packages.sprdtc recoveredValue427 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2122_;
                                 com.spire.presentation.packages.sprgg recoveredValue428 = ((com.spire.presentation.packages.spryrc)(recoveredValue6)).spr_u252F__uFE3B_();
                                 byte[] recoveredValue429 = com.spire.presentation.packages.sprkxc.spr_u222E__u2023_((com.spire.presentation.packages.sprsc)(recoveredValue427), (com.spire.presentation.packages.sprgg)(recoveredValue428), (byte[])(null));
                                 byte[] recoveredValue430 = com.spire.presentation.packages.sprzsc.spr_u2243__u2023_((com.spire.presentation.packages.sprsc)(recoveredValue425), (java.lang.String)(recoveredValue426), (byte[])(recoveredValue429));
                                 byte[] recoveredValue431 = recoveredValue430;
                                 byte[] recoveredValue432 = ((com.spire.presentation.packages.spryrc)(recoveredValue6)).spr_u2578__uFE34_((short)((short)(20)));
                                 ((com.spire.presentation.packages.sprerc)(this)).spr_u25A8__uFE34_((byte[])(recoveredValue432), (byte[])(recoveredValue431));
                                 ((com.spire.presentation.packages.spryrc)(recoveredValue6)).spr_u2547__uFE34_();
                                 com.spire.presentation.packages.sprzc recoveredValue433 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u00A7_;
                                 joinrecoveredValue434: {
                           if (recoveredValue433 == null) {
                                    
                                    break joinrecoveredValue434;
                                 } else {
                                    com.spire.presentation.packages.sprsbd recoveredValue437 = new com.spire.presentation.packages.sprsbd();
                                    int recoveredValue438 = ((com.spire.presentation.packages.sprgbd)(recoveredValue2)).spr_u2031_;
                                    com.spire.presentation.packages.sprsbd recoveredValue439 = ((com.spire.presentation.packages.sprsbd)(recoveredValue437)).spr_u250C__uFE34_((int)(recoveredValue438));
                                    short recoveredValue440 = ((com.spire.presentation.packages.sprgbd)(recoveredValue2)).spr_u201C_;
                                    com.spire.presentation.packages.sprsbd recoveredValue441 = ((com.spire.presentation.packages.sprsbd)(recoveredValue439)).spr_u21C6__uFE3B_((short)(recoveredValue440));
                                    byte[] recoveredValue442 = ((com.spire.presentation.packages.sprgbd)(recoveredValue2)).spr_u2019_;
                                    com.spire.presentation.packages.sprsbd recoveredValue443 = ((com.spire.presentation.packages.sprsbd)(recoveredValue441)).spr_u2026__uFE3B_((byte[])(recoveredValue442));
                                    com.spire.presentation.packages.sprsbd recoveredValue444 = ((com.spire.presentation.packages.sprsbd)(recoveredValue443)).spr_u2528__uFE34_((com.spire.presentation.packages.sprbbd)(recoveredValue118));
                                    com.spire.presentation.packages.spruuc recoveredValue445 = ((com.spire.presentation.packages.sprsbd)(recoveredValue444)).spr_u2535__u2013_();
                                    ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2022_ = recoveredValue445;
                                    com.spire.presentation.packages.sprzc recoveredValue446 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u00A7_;
                                    byte[] recoveredValue447 = ((com.spire.presentation.packages.sprzc)(recoveredValue446)).spr_u2585__uFEFF__u2014_();
                                    com.spire.presentation.packages.spruuc recoveredValue448 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2022_;
                                    com.spire.presentation.packages.sprzc recoveredValue449 = com.spire.presentation.packages.sprzsc.spr_u2556__u2023_((byte[])(recoveredValue447), (com.spire.presentation.packages.spruuc)(recoveredValue448));
                                    ((com.spire.presentation.packages.sprquc)(arg0)).spr_u00A7_ = recoveredValue449;
                                    com.spire.presentation.packages.sprdtc recoveredValue450 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2122_;
                                    com.spire.presentation.packages.sprzc recoveredValue451 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u00A7_;
                                    ((com.spire.presentation.packages.sprdtc)(recoveredValue450)).spr_u2021__u2023_((com.spire.presentation.packages.sprzc)(recoveredValue451));
                                    
                                    break joinrecoveredValue434;
                                 }
                                 }
                                 com.spire.presentation.packages.sprek recoveredValue453 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2019_;
                                 ((com.spire.presentation.packages.sprek)(recoveredValue453)).spr_u257B__uFEFF__u2014_();
                                 com.spire.presentation.packages.sprmxc recoveredValue455 = new com.spire.presentation.packages.sprmxc((com.spire.presentation.packages.spresc)(arg1));
                                 return (com.spire.presentation.packages.sprmxc)(recoveredValue455);
                              }
                           }
                        } else {
                           com.spire.presentation.packages.sprzuc recoveredValue456 = ((com.spire.presentation.packages.sprzk)(recoveredValue366)).spr_u250A__uFEFF__u2014_();
                           com.spire.presentation.packages.sprzuc recoveredValue457 = recoveredValue456;
                           if (!(recoveredValue456 != null)) {
                              com.spire.presentation.packages.spryad recoveredValue459 = new com.spire.presentation.packages.spryad((short)((short)(80)));
                              throw recoveredValue459;
                           }
                           short recoveredValue460 = ((com.spire.presentation.packages.sprzuc)(recoveredValue457)).spr_u322B__u20E1__uFE34_();
                           byte[] recoveredValue461 = ((com.spire.presentation.packages.sprgg)(recoveredValue208)).spr_u253B_((short)(recoveredValue460));
                           byte[] recoveredValue462 = recoveredValue461;
                           byte[] recoveredValue463 = ((com.spire.presentation.packages.sprzk)(recoveredValue366)).spr_u2539__uFEFF__u2014_((byte[])(recoveredValue462));
                           byte[] recoveredValue464 = recoveredValue463;
                           com.spire.presentation.packages.sprpbd recoveredValue466 = new com.spire.presentation.packages.sprpbd((com.spire.presentation.packages.sprzuc)(recoveredValue457), (byte[])(recoveredValue464));
                           com.spire.presentation.packages.sprpbd recoveredValue467 = recoveredValue466;
                           byte[] recoveredValue468 = ((com.spire.presentation.packages.sprerc)(this)).spr_u25D1__uFE34_((com.spire.presentation.packages.sprquc)(arg0), (com.spire.presentation.packages.sprpbd)(recoveredValue467));
                           byte[] recoveredValue469 = recoveredValue468;
                           ((com.spire.presentation.packages.spryrc)(recoveredValue6)).spr_u2013__uFE3B_((short)((short)(15)), (byte[])(recoveredValue469));
                           com.spire.presentation.packages.sprdtc recoveredValue470 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2122_;
                           java.lang.String recoveredValue471 = "client finished";
                           com.spire.presentation.packages.sprdtc recoveredValue472 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2122_;
                           com.spire.presentation.packages.sprgg recoveredValue473 = ((com.spire.presentation.packages.spryrc)(recoveredValue6)).spr_u252F__uFE3B_();
                           byte[] recoveredValue474 = com.spire.presentation.packages.sprkxc.spr_u222E__u2023_((com.spire.presentation.packages.sprsc)(recoveredValue472), (com.spire.presentation.packages.sprgg)(recoveredValue473), (byte[])(null));
                           byte[] recoveredValue475 = com.spire.presentation.packages.sprzsc.spr_u2243__u2023_((com.spire.presentation.packages.sprsc)(recoveredValue470), (java.lang.String)(recoveredValue471), (byte[])(recoveredValue474));
                           byte[] recoveredValue476 = recoveredValue475;
                           ((com.spire.presentation.packages.spryrc)(recoveredValue6)).spr_u2013__uFE3B_((short)((short)(20)), (byte[])(recoveredValue476));
                           boolean recoveredValue477 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_uFE3B_;
                           if ((recoveredValue477 ? 1 : 0) == 0) {
                              com.spire.presentation.packages.sprdtc recoveredValue478 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2122_;
                              java.lang.String recoveredValue479 = "server finished";
                              com.spire.presentation.packages.sprdtc recoveredValue480 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2122_;
                              com.spire.presentation.packages.sprgg recoveredValue481 = ((com.spire.presentation.packages.spryrc)(recoveredValue6)).spr_u252F__uFE3B_();
                              byte[] recoveredValue482 = com.spire.presentation.packages.sprkxc.spr_u222E__u2023_((com.spire.presentation.packages.sprsc)(recoveredValue480), (com.spire.presentation.packages.sprgg)(recoveredValue481), (byte[])(null));
                              byte[] recoveredValue483 = com.spire.presentation.packages.sprzsc.spr_u2243__u2023_((com.spire.presentation.packages.sprsc)(recoveredValue478), (java.lang.String)(recoveredValue479), (byte[])(recoveredValue482));
                              byte[] recoveredValue484 = recoveredValue483;
                              byte[] recoveredValue485 = ((com.spire.presentation.packages.spryrc)(recoveredValue6)).spr_u2578__uFE34_((short)((short)(20)));
                              ((com.spire.presentation.packages.sprerc)(this)).spr_u25A8__uFE34_((byte[])(recoveredValue485), (byte[])(recoveredValue484));
                              ((com.spire.presentation.packages.spryrc)(recoveredValue6)).spr_u2547__uFE34_();
                              com.spire.presentation.packages.sprzc recoveredValue486 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u00A7_;
                              joinrecoveredValue487: {
                        if (recoveredValue486 == null) {
                                 
                                 break joinrecoveredValue487;
                              } else {
                                 com.spire.presentation.packages.sprsbd recoveredValue490 = new com.spire.presentation.packages.sprsbd();
                                 int recoveredValue491 = ((com.spire.presentation.packages.sprgbd)(recoveredValue2)).spr_u2031_;
                                 com.spire.presentation.packages.sprsbd recoveredValue492 = ((com.spire.presentation.packages.sprsbd)(recoveredValue490)).spr_u250C__uFE34_((int)(recoveredValue491));
                                 short recoveredValue493 = ((com.spire.presentation.packages.sprgbd)(recoveredValue2)).spr_u201C_;
                                 com.spire.presentation.packages.sprsbd recoveredValue494 = ((com.spire.presentation.packages.sprsbd)(recoveredValue492)).spr_u21C6__uFE3B_((short)(recoveredValue493));
                                 byte[] recoveredValue495 = ((com.spire.presentation.packages.sprgbd)(recoveredValue2)).spr_u2019_;
                                 com.spire.presentation.packages.sprsbd recoveredValue496 = ((com.spire.presentation.packages.sprsbd)(recoveredValue494)).spr_u2026__uFE3B_((byte[])(recoveredValue495));
                                 com.spire.presentation.packages.sprsbd recoveredValue497 = ((com.spire.presentation.packages.sprsbd)(recoveredValue496)).spr_u2528__uFE34_((com.spire.presentation.packages.sprbbd)(recoveredValue118));
                                 com.spire.presentation.packages.spruuc recoveredValue498 = ((com.spire.presentation.packages.sprsbd)(recoveredValue497)).spr_u2535__u2013_();
                                 ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2022_ = recoveredValue498;
                                 com.spire.presentation.packages.sprzc recoveredValue499 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u00A7_;
                                 byte[] recoveredValue500 = ((com.spire.presentation.packages.sprzc)(recoveredValue499)).spr_u2585__uFEFF__u2014_();
                                 com.spire.presentation.packages.spruuc recoveredValue501 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2022_;
                                 com.spire.presentation.packages.sprzc recoveredValue502 = com.spire.presentation.packages.sprzsc.spr_u2556__u2023_((byte[])(recoveredValue500), (com.spire.presentation.packages.spruuc)(recoveredValue501));
                                 ((com.spire.presentation.packages.sprquc)(arg0)).spr_u00A7_ = recoveredValue502;
                                 com.spire.presentation.packages.sprdtc recoveredValue503 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2122_;
                                 com.spire.presentation.packages.sprzc recoveredValue504 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u00A7_;
                                 ((com.spire.presentation.packages.sprdtc)(recoveredValue503)).spr_u2021__u2023_((com.spire.presentation.packages.sprzc)(recoveredValue504));
                                 
                                 break joinrecoveredValue487;
                              }
                              }
                              com.spire.presentation.packages.sprek recoveredValue506 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2019_;
                              ((com.spire.presentation.packages.sprek)(recoveredValue506)).spr_u257B__uFEFF__u2014_();
                              com.spire.presentation.packages.sprmxc recoveredValue508 = new com.spire.presentation.packages.sprmxc((com.spire.presentation.packages.spresc)(arg1));
                              return (com.spire.presentation.packages.sprmxc)(recoveredValue508);
                           } else {
                              com.spire.presentation.packages.sprcvc recoveredValue509 = ((com.spire.presentation.packages.spryrc)(recoveredValue6)).spr_u3020__uFE34_();
                              com.spire.presentation.packages.sprcvc recoveredValue510 = recoveredValue509;
                              short recoveredValue511 = ((com.spire.presentation.packages.sprcvc)(recoveredValue509)).spr_u2583_();
                              if (recoveredValue511 != 4) {
                                 com.spire.presentation.packages.spryad recoveredValue513 = new com.spire.presentation.packages.spryad((short)((short)(10)));
                                 throw recoveredValue513;
                              } else {
                                 byte[] recoveredValue514 = ((com.spire.presentation.packages.sprcvc)(recoveredValue510)).spr_u224B__uFE3B_();
                                 ((com.spire.presentation.packages.sprerc)(this)).spr_u251A__uFE3B_((com.spire.presentation.packages.sprquc)(arg0), (byte[])(recoveredValue514));
                                 com.spire.presentation.packages.sprdtc recoveredValue515 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2122_;
                                 java.lang.String recoveredValue516 = "server finished";
                                 com.spire.presentation.packages.sprdtc recoveredValue517 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2122_;
                                 com.spire.presentation.packages.sprgg recoveredValue518 = ((com.spire.presentation.packages.spryrc)(recoveredValue6)).spr_u252F__uFE3B_();
                                 byte[] recoveredValue519 = com.spire.presentation.packages.sprkxc.spr_u222E__u2023_((com.spire.presentation.packages.sprsc)(recoveredValue517), (com.spire.presentation.packages.sprgg)(recoveredValue518), (byte[])(null));
                                 byte[] recoveredValue520 = com.spire.presentation.packages.sprzsc.spr_u2243__u2023_((com.spire.presentation.packages.sprsc)(recoveredValue515), (java.lang.String)(recoveredValue516), (byte[])(recoveredValue519));
                                 byte[] recoveredValue521 = recoveredValue520;
                                 byte[] recoveredValue522 = ((com.spire.presentation.packages.spryrc)(recoveredValue6)).spr_u2578__uFE34_((short)((short)(20)));
                                 ((com.spire.presentation.packages.sprerc)(this)).spr_u25A8__uFE34_((byte[])(recoveredValue522), (byte[])(recoveredValue521));
                                 ((com.spire.presentation.packages.spryrc)(recoveredValue6)).spr_u2547__uFE34_();
                                 com.spire.presentation.packages.sprzc recoveredValue523 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u00A7_;
                                 joinrecoveredValue524: {
                           if (recoveredValue523 == null) {
                                    
                                    break joinrecoveredValue524;
                                 } else {
                                    com.spire.presentation.packages.sprsbd recoveredValue527 = new com.spire.presentation.packages.sprsbd();
                                    int recoveredValue528 = ((com.spire.presentation.packages.sprgbd)(recoveredValue2)).spr_u2031_;
                                    com.spire.presentation.packages.sprsbd recoveredValue529 = ((com.spire.presentation.packages.sprsbd)(recoveredValue527)).spr_u250C__uFE34_((int)(recoveredValue528));
                                    short recoveredValue530 = ((com.spire.presentation.packages.sprgbd)(recoveredValue2)).spr_u201C_;
                                    com.spire.presentation.packages.sprsbd recoveredValue531 = ((com.spire.presentation.packages.sprsbd)(recoveredValue529)).spr_u21C6__uFE3B_((short)(recoveredValue530));
                                    byte[] recoveredValue532 = ((com.spire.presentation.packages.sprgbd)(recoveredValue2)).spr_u2019_;
                                    com.spire.presentation.packages.sprsbd recoveredValue533 = ((com.spire.presentation.packages.sprsbd)(recoveredValue531)).spr_u2026__uFE3B_((byte[])(recoveredValue532));
                                    com.spire.presentation.packages.sprsbd recoveredValue534 = ((com.spire.presentation.packages.sprsbd)(recoveredValue533)).spr_u2528__uFE34_((com.spire.presentation.packages.sprbbd)(recoveredValue118));
                                    com.spire.presentation.packages.spruuc recoveredValue535 = ((com.spire.presentation.packages.sprsbd)(recoveredValue534)).spr_u2535__u2013_();
                                    ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2022_ = recoveredValue535;
                                    com.spire.presentation.packages.sprzc recoveredValue536 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u00A7_;
                                    byte[] recoveredValue537 = ((com.spire.presentation.packages.sprzc)(recoveredValue536)).spr_u2585__uFEFF__u2014_();
                                    com.spire.presentation.packages.spruuc recoveredValue538 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2022_;
                                    com.spire.presentation.packages.sprzc recoveredValue539 = com.spire.presentation.packages.sprzsc.spr_u2556__u2023_((byte[])(recoveredValue537), (com.spire.presentation.packages.spruuc)(recoveredValue538));
                                    ((com.spire.presentation.packages.sprquc)(arg0)).spr_u00A7_ = recoveredValue539;
                                    com.spire.presentation.packages.sprdtc recoveredValue540 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2122_;
                                    com.spire.presentation.packages.sprzc recoveredValue541 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u00A7_;
                                    ((com.spire.presentation.packages.sprdtc)(recoveredValue540)).spr_u2021__u2023_((com.spire.presentation.packages.sprzc)(recoveredValue541));
                                    
                                    break joinrecoveredValue524;
                                 }
                                 }
                                 com.spire.presentation.packages.sprek recoveredValue543 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2019_;
                                 ((com.spire.presentation.packages.sprek)(recoveredValue543)).spr_u257B__uFEFF__u2014_();
                                 com.spire.presentation.packages.sprmxc recoveredValue545 = new com.spire.presentation.packages.sprmxc((com.spire.presentation.packages.spresc)(arg1));
                                 return (com.spire.presentation.packages.sprmxc)(recoveredValue545);
                              }
                           }
                        }
                     }
                  }
               }
            }
         } else {
            com.spire.presentation.packages.sprpxc recoveredValue546 = ((com.spire.presentation.packages.spresc)(arg1)).spr_u2538__uFE34_();
            com.spire.presentation.packages.sprpxc recoveredValue547 = recoveredValue546;
            com.spire.presentation.packages.sprdtc recoveredValue548 = ((com.spire.presentation.packages.sprquc)(arg0)).spr_u2122_;
            com.spire.presentation.packages.sprpxc recoveredValue549 = ((com.spire.presentation.packages.sprdtc)(recoveredValue548)).spr_u2593_();
            com.spire.presentation.packages.sprpxc recoveredValue550 = recoveredValue549;
            boolean recoveredValue551 = ((com.spire.presentation.packages.sprpxc)(recoveredValue547)).spr_u2514__uFE3B_((com.spire.presentation.packages.sprpxc)(recoveredValue550));
            if (!((recoveredValue551 ? 1 : 0) != 0)) {
               com.spire.presentation.packages.spryad recoveredValue553 = new com.spire.presentation.packages.spryad((short)((short)(47)));
               throw recoveredValue553;
            }
            byte[] recoveredValue554 = ((com.spire.presentation.packages.sprcvc)(recoveredValue12)).spr_u224B__uFE3B_();
            byte[] recoveredValue555 = ((com.spire.presentation.packages.sprerc)(this)).spr_u2121__uFE34_((com.spire.presentation.packages.sprquc)(arg0), (byte[])(recoveredValue554));
            byte[] recoveredValue556 = recoveredValue555;
            byte[] recoveredValue557 = com.spire.presentation.packages.sprerc.spr_u2506__uFE34_((byte[])(recoveredValue9), (byte[])(recoveredValue556));
            byte[] recoveredValue558 = recoveredValue557;
            ((com.spire.presentation.packages.spryrc)(recoveredValue6)).spr_u2525__uFE34_();
            ((com.spire.presentation.packages.spryrc)(recoveredValue6)).spr_u2013__uFE3B_((short)((short)(1)), (byte[])(recoveredValue558));
            com.spire.presentation.packages.sprcvc recoveredValue559 = ((com.spire.presentation.packages.spryrc)(recoveredValue6)).spr_u3020__uFE34_();
            com.spire.presentation.packages.sprcvc recoveredValue560 = recoveredValue559;
            com.spire.presentation.packages.sprcvc recoveredValue561 = (com.spire.presentation.packages.sprcvc)(recoveredValue560);
            com.spire.presentation.packages.sprcvc recoveredValue562 = (com.spire.presentation.packages.sprcvc)(recoveredValue559);
            recoveredValue12 = recoveredValue561;
            recoveredValue13 = recoveredValue562;
            continue looprecoveredValue14;
         }
      }
   }

   public void spr_u2545__uFE34_/* $VF was: spr╅︴ */(sprquc sprquc, byte[] abyte) throws IOException {
      ByteArrayInputStream bytearrayinputstream = new ByteArrayInputStream(abyte);
      sprquc.spr_u00A9_.spr_u2534__uFEFF__u2014_/* $VF was: spr┴﻿— */(bytearrayinputstream);
      sprkxc.spr_uFE3B__uFE34_/* $VF was: spr︻︴ */(bytearrayinputstream);
   }

   public void spr_u251B__uFE34_/* $VF was: spr┛︴ */(sprquc sprquc) {
      if (sprquc.spr_u2022_ != null) {
         sprquc.spr_u2022_.spr_u222D_/* $VF was: spr∭ */();
         sprquc.spr_u2022_ = null;
      }

      if (sprquc.spr_u00A7_ != null) {
         sprquc.spr_u00A7_.spr_u215E_/* $VF was: spr⅞ */();
         sprquc.spr_u00A7_ = null;
      }
   }

   public byte[] spr_u00AC__uFE3B_/* $VF was: spr¬︻ */(sprquc sprquc) throws IOException {
      ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
      sprquc.spr_u00A9_.spr_u2519__uFEFF__u2014_/* $VF was: spr┙﻿— */(bytearrayoutputstream);
      return bytearrayoutputstream.toByteArray();
   }
}
