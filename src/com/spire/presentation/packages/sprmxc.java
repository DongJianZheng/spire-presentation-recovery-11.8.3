package com.spire.presentation.packages;

import java.io.IOException;

public class sprmxc implements sprgc {
   private final spresc spr_u2031_;

   @Override
   public int spr_u253F_/* $VF was: spr┿ */(byte[] abyte, int i, int j, int k) throws IOException {
      try {
         return this.spr_u2031_.spr_u253F_/* $VF was: spr┿ */(abyte, i, j, k);
      } catch (spryad spryad) {
         this.spr_u2031_.spr_u3028__uFE34_(spryad.spr_u253D__u2023_/* $VF was: spr┽‣ */());
         throw spryad;
      } catch (IOException ioexception) {
         this.spr_u2031_.spr_u3028__uFE34_((short)80);
         throw ioexception;
      } catch (RuntimeException runtimeexception) {
         this.spr_u2031_.spr_u3028__uFE34_((short)80);
         throw new spryad((short)80);
      }
   }

   @Override
   public void spr_u2520__uFEFF__u2014_/* $VF was: spr┠﻿— */(byte[] abyte, int i, int j) throws IOException {
      try {
         this.spr_u2031_.spr_u2520__uFEFF__u2014_/* $VF was: spr┠﻿— */(abyte, i, j);
      } catch (spryad spryad) {
         this.spr_u2031_.spr_u3028__uFE34_(spryad.spr_u253D__u2023_/* $VF was: spr┽‣ */());
         throw spryad;
      } catch (IOException ioexception) {
         this.spr_u2031_.spr_u3028__uFE34_((short)80);
         throw ioexception;
      } catch (RuntimeException runtimeexception) {
         this.spr_u2031_.spr_u3028__uFE34_((short)80);
         throw new spryad((short)80);
      }
   }

   @Override
   public void spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */() throws IOException {
      this.spr_u2031_.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
   }

   public sprmxc(spresc spresc) {
      this.spr_u2031_ = spresc;
   }

   @Override
   public int spr_u224B__uFEFF__u2014_/* $VF was: spr≋﻿— */() throws IOException {
      return this.spr_u2031_.spr_u224B__uFEFF__u2014_/* $VF was: spr≋﻿— */();
   }

   @Override
   public int spr_u2533_/* $VF was: spr┳ */() throws IOException {
      return this.spr_u2031_.spr_u2533_/* $VF was: spr┳ */();
   }
}
