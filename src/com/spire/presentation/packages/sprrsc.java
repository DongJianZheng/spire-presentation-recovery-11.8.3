package com.spire.presentation.packages;

import java.security.SecureRandom;

public class sprrsc {
   private int spr_u2020_;
   private int spr_u2026_ = 256;
   private final sprwh spr_u203C_;
   private final SecureRandom spr_u201D_;
   private byte[] spr_u2031_;

   public sprrsc() {
      this(new SecureRandom(), false);
   }

   public sprrsc spr_u215A__uFE34_/* $VF was: spr⅚︴ */(byte[] abyte) {
      this.spr_u2031_ = abyte;
      return this;
   }

   public sprrsc(SecureRandom securerandom, boolean i) {
      this.spr_u2020_ = 256;
      this.spr_u201D_ = securerandom;
      this.spr_u203C_ = new sprrvc(this.spr_u201D_, (boolean)i);
   }

   public sprqad spr_u2122__uFE34_/* $VF was: spr™︴ */(spruc spruc, byte[] abyte, boolean i) {
      return new sprqad(this.spr_u201D_, this.spr_u203C_.spr_u2534_/* $VF was: spr┴ */(this.spr_u2020_), new sprjcd(spruc, abyte, this.spr_u2031_, this.spr_u2026_), (boolean)i);
   }

   public sprrsc(sprwh sprwh) {
      this.spr_u2020_ = 256;
      this.spr_u201D_ = null;
      this.spr_u203C_ = sprwh;
   }

   public sprqad spr_u2019__uFE3B_/* $VF was: spr’︻ */(sprlc sprlc, byte[] abyte, boolean i) {
      return new sprqad(this.spr_u201D_, this.spr_u203C_.spr_u2534_/* $VF was: spr┴ */(this.spr_u2020_), new sprjbd(sprlc, abyte, this.spr_u2031_, this.spr_u2026_), (boolean)i);
   }

   public sprrsc spr_u251F__uFE34_/* $VF was: spr┟︴ */(int i) {
      this.spr_u2026_ = i;
      return this;
   }

   public sprqad spr_u215B__uFE34_/* $VF was: spr⅛︴ */(spratc[] aspratc, sprlc sprlc, byte[] abyte, boolean i) {
      return new sprqad(this.spr_u201D_, this.spr_u203C_.spr_u2534_/* $VF was: spr┴ */(this.spr_u2020_), new sprhyc(aspratc, sprlc, abyte, this.spr_u2031_, this.spr_u2026_), (boolean)i);
   }

   public sprrsc spr_u2529__uFE34_/* $VF was: spr┩︴ */(int i) {
      this.spr_u2020_ = i;
      return this;
   }

   public sprqad spr_u2440__uFE34_/* $VF was: spr⑀︴ */(sprlc sprlc, byte[] abyte, boolean i) {
      return new sprqad(this.spr_u201D_, this.spr_u203C_.spr_u2534_/* $VF was: spr┴ */(this.spr_u2020_), new sprgxc(sprlc, abyte, this.spr_u2031_, this.spr_u2026_), (boolean)i);
   }

   public sprqad spr_u252D__uFE34_/* $VF was: spr┭︴ */(sprff sprff, int i, byte[] abyte, boolean j) {
      return new sprqad(this.spr_u201D_, this.spr_u203C_.spr_u2534_/* $VF was: spr┴ */(this.spr_u2020_), new sprqsc(sprff, i, abyte, this.spr_u2031_, this.spr_u2026_), (boolean)j);
   }
}
