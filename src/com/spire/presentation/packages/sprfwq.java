package com.spire.presentation.packages;

import com.spire.presentation.converter.equation.word.dls.collections.entityCollection.ObjectMethod;

public class sprfwq implements sproba {
   private static sprruha spr_u2031_ = new sprruha(sprgraa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001c>\brAcGd@UUf\nZu,n\\O7I(h*\u001c>\bg[o@OUlQ?\u001a+\u001d"));

   @Override
   public void spr_u224C__u00AE_/* $VF was: spr≌® */(String s, String[] astring, String[] astring1) {
      astring[0] = s;
      astring1[0] = "";
      sprxwha a;
      if ((a = spr_u2031_.spr_u215A__u21C6__uFEFF__u2014_/* $VF was: spr⅚⇆﻿— */(astring[0])).spr_u2587__u2019__uFEFF__u2014_/* $VF was: spr▇’﻿— */()) {
         astring[0] = a.spr_u2120__uFE34__uFEFF__u2014_/* $VF was: spr℠︴﻿— */()
            .spr_u2243__u253B_/* $VF was: spr≃┻ */(ObjectMethod.spr_u2156__u201C_/* $VF was: spr⅖“ */("%\u001a-\u0001\r\u0014.\u0010"))
            .spr_u2540_/* $VF was: spr╀ */();
         astring1[0] = a.spr_u2120__uFE34__uFEFF__u2014_/* $VF was: spr℠︴﻿— */().spr_u2243__u253B_/* $VF was: spr≃┻ */(sprgraa.spr_u2156__u201C_/* $VF was: spr⅖“ */("GtVrQu``S")).spr_u2540_/* $VF was: spr╀ */();
      }
   }

   @Override
   public sprsea spr_u257F__u00A9_/* $VF was: spr╿© */(sprgga sprgga) {
      sprsea sprsea = null;
      if (sprgga.spr_u203C__u00AE_/* $VF was: spr‼® */() == sprnwq.spr_u2023__u2539_/* $VF was: spr‣┹ */()) {
         return new sprnqq((sprrkq)sprgga);
      }

      if (sprgga.spr_u203C__u00AE_/* $VF was: spr‼® */() == sprnwq.spr_u215C__u2538_/* $VF was: spr⅜┸ */()) {
         if (sprgga instanceof spretq) {
            throw new sprmvq("Font type can not supported.");
         } else {
            return new sprkuq((sprbtq)sprgga);
         }
      } else if (sprgga.spr_u203C__u00AE_/* $VF was: spr‼® */() == sprnwq.spr_u2023__u2538_/* $VF was: spr‣┸ */()) {
         return new sprzyq((spruyq)sprgga);
      } else {
         throw new UnsupportedOperationException("Font type can not supported.");
      }
   }
}
