package com.spire.presentation.packages;

import java.io.IOException;

public class sprlzg implements sprrk {
   @Override
   public byte[] spr_u257E__u2013_/* $VF was: spr╾– */(sprifm sprifm) throws sprtqg {
      sprar sprar = sprifm.spr_u2447_/* $VF was: spr⑇ */();
      sprikl spriklx;
      sprikl spriklx__local10_14;
      if (sprifm.spr_u201D_/* $VF was: spr” */() <= 3) {
         sprwcm sprwcm = (sprwcm)sprar;

         try {
            spriklx__local10_14 = new sprudl();
            byte[] abyte = new sprghm(sprwcm.spr_u2542__uFE3B_/* $VF was: spr╂︻ */()).spr_u2018_/* $VF was: spr‘ */();
            spriklx__local10_14.spr_u2449_/* $VF was: spr⑉ */(abyte, 2, abyte.length - 2);
            abyte = new sprghm(sprwcm.spr_u2157__uFE34_/* $VF was: spr⅗︴ */()).spr_u2018_/* $VF was: spr‘ */();
            spriklx__local10_14.spr_u2449_/* $VF was: spr⑉ */(abyte, 2, abyte.length - 2);
         } catch (IOException ioexception) {
            throw new sprtqg(
               new StringBuilder().insert(0, sprcvz.spr_u2156__u201C_/* $VF was: spr⅖“ */("&c+%1\" l&m!gei {ea*o5m+g+v68e")).append(ioexception.getMessage()).toString(),
               ioexception
            );
         }

         spriklx__local10_14 = spriklx__local10_14;
      } else if (sprifm.spr_u201D_/* $VF was: spr” */() == 4) {
         try {
            byte[] abyte1 = sprifm.spr_uFE3B__u2500_/* $VF was: spr︻─ */();
            spriklx__local10_14 = new sprwil();
            spriklx__local10_14.spr_u244A_/* $VF was: spr⑊ */((byte)-103);
            spriklx__local10_14.spr_u244A_/* $VF was: spr⑊ */((byte)(abyte1.length >> 8));
            spriklx__local10_14.spr_u244A_/* $VF was: spr⑊ */((byte)abyte1.length);
            spriklx__local10_14.spr_u2449_/* $VF was: spr⑉ */(abyte1, 0, abyte1.length);
         } catch (IOException ioexception2) {
            throw new sprtqg(
               new StringBuilder().insert(0, sprfvd.spr_u2156__u201C_/* $VF was: spr⅖“ */("!o,)6.'`!a&kbe'wbm-c2a,k,z14b")).append(ioexception2.getMessage()).toString(),
               ioexception2
            );
         }

         spriklx__local10_14 = spriklx__local10_14;
      } else {
         if (sprifm.spr_u201D_/* $VF was: spr” */() != 6) {
            throw new sprwhm(
               new StringBuilder()
                  .insert(0, sprfvd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017`1{2~-|6k&.\u0012I\u0012.)k;.4k0}+a,4b"))
                  .append(sprifm.spr_u201D_/* $VF was: spr” */())
                  .toString()
            );
         }

         try {
            byte[] abyte2 = sprifm.spr_uFE3B__u2500_/* $VF was: spr︻─ */();
            spriklx__local10_14 = new sprohl();
            spriklx__local10_14.spr_u244A_/* $VF was: spr⑊ */((byte)-101);
            spriklx__local10_14.spr_u244A_/* $VF was: spr⑊ */((byte)(abyte2.length >> 24));
            spriklx__local10_14.spr_u244A_/* $VF was: spr⑊ */((byte)(abyte2.length >> 16));
            spriklx__local10_14.spr_u244A_/* $VF was: spr⑊ */((byte)(abyte2.length >> 8));
            spriklx__local10_14.spr_u244A_/* $VF was: spr⑊ */((byte)abyte2.length);
            spriklx__local10_14.spr_u2449_/* $VF was: spr⑉ */(abyte2, 0, abyte2.length);
         } catch (IOException ioexception1) {
            throw new sprtqg(
               new StringBuilder().insert(0, sprcvz.spr_u2156__u201C_/* $VF was: spr⅖“ */("&c+%1\" l&m!gei {ea*o5m+g+v68e")).append(ioexception1.getMessage()).toString(),
               ioexception1
            );
         }

         spriklx__local10_14 = spriklx__local10_14;
      }

      byte[] abyte4 = new byte[spriklx__local10_14.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag = true;
      byte[] abyte3 = abyte4;
      spriklx__local10_14.spr_u257E_/* $VF was: spr╾ */(abyte3, 0);
      return abyte3;
   }
}
