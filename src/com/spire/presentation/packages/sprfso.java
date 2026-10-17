package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public class sprfso implements sprpt {
   private spravp spr_u201D_;
   private int spr_u2031_ = 65536;

   @Override
   public void spr_u215E__u00AC_/* $VF was: spr⅞¬ */(int i) {
      this.spr_u2031_ = i;
   }

   @Override
   public void spr_u250A__u00AC_/* $VF was: spr┊¬ */(String s, byte[] abyte) {
      this.spr_u201D_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(s, abyte);
   }

   @Override
   public int spr_u2581__u00AC_/* $VF was: spr▁¬ */() {
      return this.spr_u2031_;
   }

   @Override
   public void spr_u251F__u00AC_/* $VF was: spr┟¬ */(spreen spreen) {
      sprruo sprruo = new sprruo(spreen);
      sprpxo sprpxo = new sprpxo();
      sprpxo.spr_u203C_ = this.spr_u2031_;
      sprpxo.spr_u2031_ = this.spr_u201D_.size();
      sprpxo.spr_u2590__u251C_/* $VF was: spr▐├ */(sprruo);
      long i = spreen.spr_u25A6_/* $VF was: spr▦ */() + 16 * this.spr_u201D_.size();
      long j = spreen.spr_u25A6_/* $VF was: spr▦ */();

      Iterator iterator;
      for (Iterator iterator1 = iterator = this.spr_u201D_.iterator(); iterator1.hasNext(); i = spreen.spr_u25A6_/* $VF was: spr▦ */()) {
         sprnyja sprnyjax;
         sprnyja sprnyjax__local38_18 = sprnyjax = (sprnyja)iterator.next();
         spreen.spr_u25CF__u2501_/* $VF was: spr●━ */(j);
         byte[] abyte = (byte[])sprnyjax__local38_18.getValue();
         sprkto sprkto;
         (sprkto = new sprkto()).spr_u2020_ = (String)sprnyjax__local38_18.getKey();
         sprkto.spr_u203C_ = abyte.length;
         sprkto.spr_u201D_ = i;
         sprkto.spr_u2031_ = sprkto.spr_u2547__u2524_/* $VF was: spr╇┤ */(abyte);
         sprkto.spr_u2590__u251C_/* $VF was: spr▐├ */(sprruo);
         j = spreen.spr_u25A6_/* $VF was: spr▦ */();
         spreen.spr_u25CF__u2501_/* $VF was: spr●━ */(i);
         sprruo.spr_u2581__u2513_/* $VF was: spr▁┓ */(abyte, 0, abyte.length);
         iterator1 = iterator;
         spr_u215A__u251C_/* $VF was: spr⅚├ */(sprruo);
      }
   }

   public sprfso() {
      this.spr_u201D_ = new spravp(true);
   }

   @Override
   public byte[] spr_u2519__u00A9_/* $VF was: spr┙© */() {
      sprpdja sprpdja = new sprpdja();

      try {
         this.spr_u251F__u00AC_/* $VF was: spr┟¬ */(sprpdja);
         return sprpdja.spr_u2584__u222B_/* $VF was: spr▄∫ */();
      } finally {
         if (sprpdja != null) {
            sprpdja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         }
      }
   }

   public sprfso(int i) {
      this();
      this.spr_u2031_ = i;
   }


    private static  void spr_u215A__u251C_(sprruo arg0) {
        sprmvo.spr_u2102__u2516_(arg0.spr_u251A__u250B_(), 4);
    }
}
