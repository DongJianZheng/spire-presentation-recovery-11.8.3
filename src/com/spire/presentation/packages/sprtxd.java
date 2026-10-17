package com.spire.presentation.packages;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class sprtxd extends sprvud {
   private List spr_u2031_ = new ArrayList();

   public sprfud spr_u201D__u21A0_/* $VF was: spr”↠ */(sprql sprql, boolean i) throws sprlqd {
      if (!this.spr_u2031_.isEmpty()) {
         throw new IllegalStateException(
            sprnxe.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\t\u0011\u0014\n]\u0014\u0018\r\u0015\u0016\u0019Y\u001e\u0018\u0013Y\u0012\u0017\u0011\u0000]\u001b\u0018Y\b\n\u0018\u001d]\u000e\u0014\r\u0015Y.\u0010\u001a\u0017\u0018\u000b4\u0017\u001b\u0016:\u001c\u0013\u001c\u000f\u0018\t\u0016\u000f"
            )
         );
      }

      sprlre sprlrex = new sprlre();
      sprlre sprlrex__local23_14 = new sprlre();
      this.spr_u2030_.clear();
      Iterator iterator;
      Iterator iterator1 = iterator = this.spr_u224B_.iterator();

      while (iterator1.hasNext()) {
         sprpod sprpod = (sprpod)iterator.next();
         iterator1 = iterator;
         sprlrex__local23_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(spraud.spr_u201D_.spr_u2525__u21A1_/* $VF was: spr┥↡ */(sprpod.spr_u250C__u21A0_/* $VF was: spr┌↠ */()));
         sprlrex__local23_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(sprpod.spr_u2509__u201D_/* $VF was: spr┉” */());
      }

      sprtzd sprtzd = sprql.spr_u322C__u20DD__uFEFF__u2014_/* $VF was: spr㈬⃝﻿— */();
      sprnle sprnle = null;
      if (sprql.spr_uFE34__uFEFF__u2014_/* $VF was: spr︴﻿— */() != null) {
         ByteArrayOutputStream bytearrayoutputstream = null;
         if (i) {
            bytearrayoutputstream = new ByteArrayOutputStream();
         }

         OutputStream outputstream = sprerd.spr_u224C__u21A0_/* $VF was: spr≌↠ */(sprerd.spr_u2592__u21A0_/* $VF was: spr▒↠ */(this.spr_u201D_, bytearrayoutputstream));

         try {
            sprql.spr_u21AE__uFEFF__u2014_/* $VF was: spr↮﻿— */(outputstream);
            outputstream.close();
         } catch (IOException ioexception) {
            throw new sprlqd(
               new StringBuilder()
                  .insert(0, sprakia.spr_u2156__u201C_/* $VF was: spr⅖“ */("\rT\u001dTIE\u001bZ\nP\u001aF\u0000[\u000e\u0015\fM\nP\u0019A\u0000Z\u0007\u000fI"))
                  .append(ioexception.getMessage())
                  .toString(),
               ioexception
            );
         }

         if (i) {
            sprnle = new sprnle(bytearrayoutputstream.toByteArray());
         }
      }

      for (Object __recoveredObject63 : this.spr_u201D_) { sprbod sprbod = (sprbod)__recoveredObject63;
         sprfve sprfve = sprbod.spr_u2510__u21A0_/* $VF was: spr┐↠ */(sprtzd);
         sprlrex__local23_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(sprfve.spr_u2555__u2013_/* $VF was: spr╕– */());
         sprlrex__local23_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(sprfve);
         byte[] abyte;
         if ((abyte = sprbod.spr_u25A6__u21A1_/* $VF was: spr▦↡ */()) != null) {
            this.spr_u2030_.put(sprfve.spr_u2555__u2013_/* $VF was: spr╕– */().spr_u250F_/* $VF was: spr┏ */().spr_u2539__u2018_/* $VF was: spr┹‘ */(), abyte);
         }
      }

      sprere sprerex = null;
      if (this.spr_u2046_.size() != 0) {
         sprerex = sprerd.spr_u25D0__u21A0_/* $VF was: spr◐↠ */(this.spr_u2046_);
      }

      sprere sprerex__local78_14 = null;
      if (this.spr_uFE34_.size() != 0) {
         sprerex__local78_14 = sprerd.spr_u25D0__u21A0_/* $VF was: spr◐↠ */(this.spr_uFE34_);
      }

      sprnte sprnte = new sprnte(sprtzd, sprnle);
      sprcue sprcue = new sprcue(new sprcwe(sprlrex__local23_14), sprnte, sprerex__local78_14, sprerex__local78_14, new sprcwe(sprlrex__local23_14));
      sprnte sprntex = new sprnte(sprgl.spr_u201D_, sprcue);
      return new sprfud(sprql, sprntex);
   }

   public sprfud spr_u2243__u21A0_/* $VF was: spr≃↠ */(sprql sprql) throws sprlqd {
      return this.spr_u201D__u21A0_/* $VF was: spr”↠ */(sprql, false);
   }

   public sprwvd spr_u2529__u21A1_/* $VF was: spr┩↡ */(sprpod sprpod) throws sprlqd {
      return this.spr_u201D__u21A0_/* $VF was: spr”↠ */(new sprard(null, sprpod.spr_u2046_/* $VF was: spr⁆ */()), false).spr_u25A8__u21A1_/* $VF was: spr▨↡ */();
   }
}
