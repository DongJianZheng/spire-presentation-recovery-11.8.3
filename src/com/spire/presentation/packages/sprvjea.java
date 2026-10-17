package com.spire.presentation.packages;

public class sprvjea extends sprtmea {
   private long spr_u2020_;
   private long spr_u2026_;
   private int spr_u203C_;
   public static final String spr_u2031_ = "oFFs";

   public void spr_u25CF__u2013__uFEFF__u2014_/* $VF was: spr●–﻿— */(long i) {
      this.spr_u2026_ = i;
   }

   public long spr_u25D1__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr◑﻿—﻿— */() {
      return this.spr_u2020_;
   }

   public long spr_u2120__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr℠﻿—﻿— */() {
      return this.spr_u2026_;
   }

   public void spr_u2159__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr⅙﻿—﻿— */(long i) {
      this.spr_u2020_ = i;
   }

   @Override
   public sprpfea spr_u2121__u2013__uFEFF__u2014_/* $VF was: spr℡–﻿— */() {
      sprpfea sprpfea = this.spr_u2594__u2013__uFEFF__u2014_/* $VF was: spr▔–﻿— */(9, true);
      spriiea.spr_u257F__u2013__uFEFF__u2014_/* $VF was: spr╿–﻿— */((int)this.spr_u2020_, sprpfea.spr_u2031_, 0);
      spriiea.spr_u257F__u2013__uFEFF__u2014_/* $VF was: spr╿–﻿— */((int)this.spr_u2026_, sprpfea.spr_u2031_, 4);
      sprpfea.spr_u2031_[8] = (byte)this.spr_u203C_;
      return sprpfea;
   }

   public void spr_u21A0__u2013__uFEFF__u2014_/* $VF was: spr↠–﻿— */(int i) {
      this.spr_u203C_ = i;
   }

   @Override
   public sprtfea spr_u215B__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr⅛﻿—﻿— */() {
      return sprtfea.spr_u2031_;
   }

   @Override
   public void spr_u203C__u2013__uFEFF__u2014_/* $VF was: spr‼–﻿— */(sprwkea sprwkea) {
      sprvjea sprvjeax;
      sprvjea sprvjeax__local46_15 = sprvjeax = (sprvjea)sprwkea;
      this.spr_u2020_ = sprvjeax__local46_15.spr_u2020_;
      this.spr_u2026_ = sprvjeax__local46_15.spr_u2026_;
      this.spr_u203C_ = sprvjeax__local46_15.spr_u203C_;
   }

   @Override
   public void spr_u253A__u2013__uFEFF__u2014_/* $VF was: spr┺–﻿— */(sprpfea sprpfea) {
      if (sprpfea.spr_u203C_ != 9) {
         throw new sprseea(
            new StringBuilder()
               .insert(0, sprnkea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010e\u0016$\u0011l\u0007j\u0019$\u001ea\u001cc\u0006lR"))
               .append(sprpfea)
               .toString()
         );
      }

      this.spr_u2020_ = spriiea.spr_u257E__u2013__uFEFF__u2014_/* $VF was: spr╾–﻿— */(sprpfea.spr_u2031_, 0);
      if (this.spr_u2020_ < 0L) {
         this.spr_u2020_ += 4294967296L;
      }

      this.spr_u2026_ = spriiea.spr_u257E__u2013__uFEFF__u2014_/* $VF was: spr╾–﻿— */(sprpfea.spr_u2031_, 4);
      if (this.spr_u2026_ < 0L) {
         this.spr_u2026_ += 4294967296L;
      }

      this.spr_u203C_ = spriiea.spr_u2339__u2013__uFEFF__u2014_/* $VF was: spr⌹–﻿— */(sprpfea.spr_u2031_, 8);
   }

   public sprvjea(sprndea sprndea) {
      super("oFFs", sprndea);
   }

   public int spr_u2154__u2013__uFEFF__u2014_/* $VF was: spr⅔–﻿— */() {
      return this.spr_u203C_;
   }
}
