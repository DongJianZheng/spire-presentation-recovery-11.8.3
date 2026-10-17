package com.spire.presentation.packages;

public final class spruss implements sprhfa {
   public sprwvn spr_u2031_ = new sprwvn();

   public void spr_u2541__u2547_/* $VF was: spr╁╇ */(sprswr sprswr) {
      this.spr_u2031_.add(sprswr);
   }

   @Override
   public sprswr[] spr_u00AC__u00AE_/* $VF was: spr¬® */() {
      sprswr[] asprswr1 = new sprswr[this.spr_u2031_.size()];
      boolean flag = true;
      sprswr[] asprswr = asprswr1;

      int a;
      for (int j = a = 0; j < this.spr_u2031_.size(); j = a) {
         int k = a;
         sprswr sprswr = (sprswr)this.spr_u2031_.get(a);
         a++;
         asprswr[k] = sprswr;
      }

      return asprswr;
   }

   @Override
   public int spr_u250C__u00AE_/* $VF was: spr┌® */() {
      return this.spr_u2031_.size();
   }

   @Override
   public boolean spr_u25D0__u00AE_/* $VF was: spr◐® */(sprswr sprswr) {
      return this.spr_u2031_.contains(sprswr);
   }

   @Override
   public void spr_u252A__u00AE_/* $VF was: spr┪® */(sprswr sprswr) {
      this.spr_u2031_.remove(sprswr);
      this.spr_u2031_.add(sprswr);
   }

   @Override
   public void spr_u2158__u00A9_/* $VF was: spr⅘© */(sprswr sprswr) {
      this.spr_u2031_.remove(sprswr);
      this.spr_u2031_.add(0, sprswr);
   }

   @Override
   public sprswr spr_u2527__u00AE_/* $VF was: spr┧® */(sprswr sprswr) {
      int i = this.spr_u2031_.indexOf(sprswr) - 1;
      return 0 <= i ? (sprswr)this.spr_u2031_.get(i) : null;
   }

   @Override
   public sprswr spr_u3004__u00AE_/* $VF was: spr〄® */(sprswr sprswr) {
      int a;
      return (a = this.spr_u2031_.indexOf(sprswr) + 1) < this.spr_u2031_.size() ? (sprswr)this.spr_u2031_.get(a) : null;
   }
}
