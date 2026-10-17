package com.spire.presentation.packages;

import java.util.Calendar;

public class spryiea extends sprtmea {
   private int spr_u2019_;
   private int spr_u00B6_;
   public static final String spr_u2018_ = "tIME";
   private int spr_u2020_;
   private int spr_u2026_;
   private int spr_u203C_;
   private int spr_u2031_;

   @Override
   public sprpfea spr_u2121__u2013__uFEFF__u2014_/* $VF was: spr℡–﻿— */() {
      sprpfea sprpfea = this.spr_u2594__u2013__uFEFF__u2014_/* $VF was: spr▔–﻿— */(7, true);
      spriiea.spr_u2503__u2013__uFEFF__u2014_/* $VF was: spr┃–﻿— */(this.spr_u2019_, sprpfea.spr_u2031_, 0);
      sprpfea.spr_u2031_[2] = (byte)this.spr_u2026_;
      sprpfea.spr_u2031_[3] = (byte)this.spr_u2020_;
      sprpfea.spr_u2031_[4] = (byte)this.spr_u00B6_;
      sprpfea.spr_u2031_[5] = (byte)this.spr_u203C_;
      sprpfea.spr_u2031_[6] = (byte)this.spr_u2031_;
      return sprpfea;
   }

   public void spr_u25A7__u2013__uFEFF__u2014_/* $VF was: spr▧–﻿— */(int i) {
      Calendar calendar;
      Calendar calendar1 = calendar = Calendar.getInstance();
      calendar1.setTimeInMillis(System.currentTimeMillis() - 1000L * i);
      this.spr_u2019_ = calendar.get(1);
      this.spr_u2026_ = calendar.get(2) + 1;
      this.spr_u2020_ = calendar.get(5);
      this.spr_u00B6_ = calendar.get(11);
      this.spr_u203C_ = calendar.get(12);
      this.spr_u2031_ = calendar1.get(13);
   }

   public void spr_u2022__u2013__uFEFF__u2014_/* $VF was: spr•–﻿— */(int i, int j, int k, int l, int i1, int j1) {
      this.spr_u2019_ = i;
      this.spr_u2026_ = j;
      this.spr_u2020_ = k;
      this.spr_u00B6_ = l;
      this.spr_u203C_ = i1;
      this.spr_u2031_ = j1;
   }

   @Override
   public sprtfea spr_u215B__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr⅛﻿—﻿— */() {
      return sprtfea.spr_u2020_;
   }

   public int spr_u2541__u2013__uFEFF__u2014_/* $VF was: spr╁–﻿— */() {
      return this.spr_u2020_;
   }

   public String spr_u246B__u2531_/* $VF was: spr⑫┱ */() {
      String s = sprboj.spr_u2156__u201C_/* $VF was: spr⅖“ */("/\u0018>L%\r:\u001an\u0007/\u00188L*\r:\u001an\u0012/\u00188L0\r:\u001an");
      Object[] aobject = new Object[6];
      boolean flag = true;
      aobject[0] = this.spr_u2019_;
      aobject[1] = this.spr_u2026_;
      aobject[2] = this.spr_u2020_;
      aobject[3] = this.spr_u00B6_;
      aobject[4] = this.spr_u203C_;
      aobject[5] = this.spr_u2031_;
      return String.format(s, aobject);
   }

   @Override
   public void spr_u253A__u2013__uFEFF__u2014_/* $VF was: spr┺–﻿— */(sprpfea sprpfea) {
      if (sprpfea.spr_u203C_ != 7) {
         throw new sprseea(
            new StringBuilder().insert(0, spruuc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013\b\u0015I\u0012\u0001\u0004\u0007\u001aI")).append(sprpfea).toString()
         );
      }

      this.spr_u2019_ = spriiea.spr_u2242__u2013__uFEFF__u2014_/* $VF was: spr≂–﻿— */(sprpfea.spr_u2031_, 0);
      this.spr_u2026_ = spriiea.spr_u2339__u2013__uFEFF__u2014_/* $VF was: spr⌹–﻿— */(sprpfea.spr_u2031_, 2);
      this.spr_u2020_ = spriiea.spr_u2339__u2013__uFEFF__u2014_/* $VF was: spr⌹–﻿— */(sprpfea.spr_u2031_, 3);
      this.spr_u00B6_ = spriiea.spr_u2339__u2013__uFEFF__u2014_/* $VF was: spr⌹–﻿— */(sprpfea.spr_u2031_, 4);
      this.spr_u203C_ = spriiea.spr_u2339__u2013__uFEFF__u2014_/* $VF was: spr⌹–﻿— */(sprpfea.spr_u2031_, 5);
      this.spr_u2031_ = spriiea.spr_u2339__u2013__uFEFF__u2014_/* $VF was: spr⌹–﻿— */(sprpfea.spr_u2031_, 6);
   }

   public int spr_u252E__u253D_/* $VF was: spr┮┽ */() {
      return this.spr_u203C_;
   }

   public int[] spr_u2526__u2013__uFEFF__u2014_/* $VF was: spr┦–﻿— */() {
      int[] aint = new int[6];
      boolean flag = true;
      aint[0] = this.spr_u2019_;
      aint[1] = this.spr_u2026_;
      aint[2] = this.spr_u2020_;
      aint[3] = this.spr_u00B6_;
      aint[4] = this.spr_u203C_;
      aint[5] = this.spr_u2031_;
      return aint;
   }

   public int spr_u2515__u2013__uFEFF__u2014_/* $VF was: spr┕–﻿— */() {
      return this.spr_u2031_;
   }

   @Override
   public void spr_u203C__u2013__uFEFF__u2014_/* $VF was: spr‼–﻿— */(sprwkea sprwkea) {
      spryiea spryieax;
      spryiea spryieax__local108_15 = spryieax = (spryiea)sprwkea;
      this.spr_u2019_ = spryieax__local108_15.spr_u2019_;
      this.spr_u2026_ = spryieax__local108_15.spr_u2026_;
      this.spr_u2020_ = spryieax__local108_15.spr_u2020_;
      this.spr_u00B6_ = spryieax__local108_15.spr_u00B6_;
      this.spr_u203C_ = spryieax__local108_15.spr_u203C_;
      this.spr_u2031_ = spryieax__local108_15.spr_u2031_;
   }

   public spryiea(sprndea sprndea) {
      super("tIME", sprndea);
   }

   public int spr_u25A4__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr▤﻿—﻿— */() {
      return this.spr_u2026_;
   }

   public int spr_u2155__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr⅕﻿—﻿— */() {
      return this.spr_u00B6_;
   }

   public int spr_u2580__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr▀﻿—﻿— */() {
      return this.spr_u2019_;
   }

   public boolean equals(java.lang.Object arg0) {
      boolean recoveredValue0 = super.equals((java.lang.Object)(arg0));
      return recoveredValue0;
   }

   public int hashCode() {
      int recoveredValue0 = super.hashCode();
      return (int)(recoveredValue0);
   }

}
