package com.spire.presentation.packages;

import java.io.IOException;

public class spreok extends sprxnk {
   private spreok() { super(null); }

   public spreok(sprhkk ignored) { this(); }

   @Override
   public spryye spr_u2158__u222F_/* $VF was: spr⅘∯ */(sprvhm sprvhm, Object object) {
      sprcgm sprcgm;
      sprqxk sprqxk;
      sprvhm sprvhmx;
      if ((sprcgm = com.spire.presentation.packages.sprcgm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprvhm.spr_u250F_/* $VF was: spr┏ */().spr_u25D1_/* $VF was: spr◑ */())).spr_u258C__u21AE_/* $VF was: spr▌↮ */()) {
         sprlem sprlem;
         sprhfm sprhfmx;
         if ((sprhfmx = sprchl.spr_u2510__u2449_/* $VF was: spr┐⑉ */(sprlem = (sprlem)sprcgm.spr_u25D1_/* $VF was: spr◑ */())) == null) {
            sprhfmx = sprnhm.spr_u2510__u2449_/* $VF was: spr┐⑉ */(sprlem);
         }

         sprqxk = new sprxrk(sprlem, sprhfmx);
         sprvhmx = sprvhm;
      } else if (sprcgm.spr_u2544__u21AE_/* $VF was: spr╄↮ */()) {
         sprqxk = (sprqxk)object;
         sprvhmx = sprvhm;
      } else {
         sprhfm sprhfm = com.spire.presentation.packages.sprhfm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprcgm.spr_u25D1_/* $VF was: spr◑ */());
         sprqxk = new sprqxk(sprhfm);
         sprvhmx = sprvhm;
      }

      byte[] abyte = sprvhmx.spr_u2153__u21A0_/* $VF was: spr⅓↠ */().spr_u00A7__u00AC_/* $VF was: spr§¬ */();
      sproug sproug = new sprfvg(abyte);
      if (abyte[0] == 4
         && abyte[1] == abyte.length - 2
         && (abyte[2] == 2 || abyte[2] == 3)
         && new sprqjm().spr_u254B__u2500_/* $VF was: spr╋─ */(sprqxk.spr_u00AC__u203C_/* $VF was: spr¬‼ */()) >= abyte.length - 3) {
         try {
            sproug = (sproug)sprxgf.spr_u25D1__u2019_/* $VF was: spr◑’ */(abyte);
         } catch (IOException ioexception) {
            throw new IllegalArgumentException(sprfib.spr_u2156__u201C_/* $VF was: spr⅖“ */("$>3#3l3)\"#7)3%/+a<4.-%\"l*)8"));
         }
      }

      sprfim sprfim = new sprfim(sprqxk.spr_u00AC__u203C_/* $VF was: spr¬‼ */(), sproug);
      return new sprnzk(sprfim.spr_u25A8__u21A0_/* $VF was: spr▨↠ */(), sprqxk);
   }
}
