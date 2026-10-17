package com.spire.presentation.packages;

public final class sprzls implements sprkq {
   private sprwvn spr_u2031_ = new sprwvn();

   public void spr_u233B__u00A9_/* $VF was: spr⌻© */(int i) {
      this.spr_u2031_.remove(i);
   }

   public void spr_u2510__u2547_/* $VF was: spr┐╇ */(int i, sprvns sprvns) {
      if (sprvns == null) {
         throw new NullPointerException(spryeo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010G\u0007N'R\u001bV"));
      }

      this.spr_u2031_.add(i, sprvns);
   }

   public void spr_u251F__u2557_/* $VF was: spr┟╗ */(sprvns sprvns) {
      if (sprvns == null) {
         throw new NullPointerException(sprbuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016`\u0001i!u\u001dq"));
      }

      this.spr_u2031_.add(sprvns);
   }

   public void spr_u2031__u2557_/* $VF was: spr‱╗ */(sprvns sprvns) {
      this.spr_u2031_.remove(sprvns);
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u2031_.size();
   }

   public sprzls spr_u233E__u2544_/* $VF was: spr⌾╄ */() {
      sprzls sprzls = new sprzls();

      int a;
      for (int j = a = 0; j < this.spr_u2031_.size(); j = a) {
         sprzls.spr_u251F__u2557_/* $VF was: spr┟╗ */(this.spr_u2534_/* $VF was: spr┴ */(a++));
      }

      return sprzls;
   }

   public sprvns spr_u2534_/* $VF was: spr┴ */(int i) {
      return (sprvns)this.spr_u2031_.get(i);
   }

   @Override
   public Object spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      return this.spr_u233E__u2544_/* $VF was: spr⌾╄ */();
   }
}
